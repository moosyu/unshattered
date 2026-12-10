package io.github.moosyu.abilities;

import io.github.moosyu.Unshattered;
import io.github.moosyu.data.attachments.PlayerAbilityEffectsAttachment;
import io.github.moosyu.data.attachments.UnshatteredAttachments;
import io.github.moosyu.util.UnshatteredUtils;
import net.minecraft.server.level.ServerPlayer;

import java.util.ArrayList;
import java.util.List;

public final class AbilityScope implements AutoCloseable {
    private record Triggered(Ability ability, AbilityCall call, List<UnshatteredUtils.AttributeGroup> bonuses) {}

    private static final AbilityScope EMPTY = new AbilityScope(List.of(), new AbilityResults());

    private final List<Triggered> triggeredAbilities;
    public final AbilityResults results;
    private boolean closed;

    private AbilityScope(List<Triggered> triggeredAbilities, AbilityResults results) {
        this.triggeredAbilities = triggeredAbilities;
        this.results = results;
    }

    public static AbilityScope open(ServerPlayer player, AbilityTriggerType type, AbilityEvent event) {
        PlayerAbilityEffectsAttachment attachment = player.getData(UnshatteredAttachments.PLAYER_ABILITIES.get());

        List<Ability> abilities = attachment.triggerTypeAbilities.getOrDefault(type, List.of());
        if (abilities.isEmpty()) {
            return EMPTY;
        }

        List<Triggered> triggered = null;
        AbilityResults results = null;

        for (Ability ability : abilities) {
            AbilityCall call = new AbilityCall(event, attachment.abilityItemStacks.get(ability));
            if (!ability.conditionsMet(call)) {
                continue;
            }

            if (triggered == null) {
                triggered = new ArrayList<>(abilities.size());
                results = new AbilityResults();
            }

            List<UnshatteredUtils.AttributeGroup> bonuses;
            try {
                bonuses = ability.attributeBonuses(call);
            } catch (RuntimeException exception) {
                new AbilityScope(triggered, results).close();
                throw exception;
            }

            triggered.add(new Triggered(ability, call, bonuses));
            try {
                ability.activate(call, bonuses);
            } catch (RuntimeException exception) {
                new AbilityScope(triggered, results).close();
                throw exception;
            }
            results.merge(ability.abilityResults);
        }

        return triggered == null ? EMPTY : new AbilityScope(triggered, results);
    }

    /**
     * for simple ability scopes that dont require separate starts and ends, both of them firing back to back
     */
    public static AbilityResults fire(ServerPlayer player, AbilityTriggerType type, AbilityEvent event) {
        try (AbilityScope scope = open(player, type, event)) {
            return scope.results;
        }
    }

    @Override
    public void close() {
        if (closed) {
            return;
        }

        closed = true;

        for (Triggered triggered : triggeredAbilities) {
            try {
                triggered.ability().deactivate(triggered.call(), triggered.bonuses());
            } catch (RuntimeException exception) {
                Unshattered.LOGGER.error("onFinish failed for {}", triggered.ability().id(), exception);
            }
        }
    }
}