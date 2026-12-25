package io.github.moosyu.player.skills;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import io.github.moosyu.util.UnshatteredUtils;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;

import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;

/**
 * the formulas for getting the next level cost
 */
public final class PerkFormulas {
    /**
     * integer is level
     */
    private static final Map<Identifier, PerkFormula> FORMULAS_BY_ID = new LinkedHashMap<>();
    private static final Map<PerkFormula, Identifier> IDS_BY_FORMULA = new IdentityHashMap<>();

    public static PerkFormula register(String id, PerkFormula formula) {
        Identifier identifier = UnshatteredUtils.getUnshatteredIdentifier(id);
        if (FORMULAS_BY_ID.putIfAbsent(identifier, formula) != null) {
            throw new IllegalArgumentException("duplicate perk formula id: " + identifier);
        }
        if (IDS_BY_FORMULA.putIfAbsent(formula, identifier) != null) {
            throw new IllegalArgumentException("perk formula registered under multiple ids: " + identifier);
        }
        return formula;
    }

    public static final Codec<PerkFormula> CODEC = Identifier.CODEC.flatXmap(
            id -> Optional.ofNullable(FORMULAS_BY_ID.get(id))
                    .map(DataResult::success)
                    .orElseGet(() -> DataResult.error(() -> "unknown perk formula: " + id)),
            formula -> Optional.ofNullable(IDS_BY_FORMULA.get(formula))
                    .map(DataResult::success)
                    .orElseGet(() -> DataResult.error(() -> "unregistered perk formula: " + formula))
    );

    public static final PerkFormula HOTM_MINING_SPEED = register("hotm_mining_speed", level -> (int) Mth.cube(level + 1));
    public static final PerkFormula HOTM_MINING_FORTUNE = register("hotm_mining_fortune", level -> (int) Math.pow(level, 3.05));
    public static final PerkFormula HOTM_TITANIUM_INSANIUM = register("hotm_titanium_insanium", level -> (int) Math.pow(level, 3.1));
    public static final PerkFormula HOTF_SWEEP = register("hotf_sweep", level -> (int) Mth.cube(level + 1));
    public static final PerkFormula HOTF_LUCK_OF_THE_FOREST = register("hotf_luck_of_the_forest", level -> (int) Math.pow(level, 3.07));
    public static final PerkFormula HOTF_FORAGING_FORTUNE = register("hotf_foraging_fortune", level -> (int) Math.pow(level, 3.05));
    public static final PerkFormula HOTF_COLLECTOR = register("hotf_collector", level -> (int) Math.pow(level, 2.9));
}
