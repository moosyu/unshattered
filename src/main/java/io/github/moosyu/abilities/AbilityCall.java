package io.github.moosyu.abilities;

import io.github.moosyu.data.attachments.UnshatteredAttachments;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.jspecify.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

/**
 * context for a single ability invocation.
 * the same call is shared across the conditions, activate and deactivate phases of an event,
 * so it can also memoise expensive lookups for the duration of that event.
 */
public final class AbilityCall {
    private final AbilityEvent event;
    private final @Nullable ItemStack source;
    private Map<Object, Object> cache;

    public AbilityCall(AbilityEvent event, @Nullable ItemStack source) {
        this.event = event;
        this.source = source;
    }

    public AbilityEvent event() {
        return event;
    }

    public @Nullable ItemStack source() {
        return source;
    }

    public Player player() {
        return event.player();
    }

    @SuppressWarnings("unchecked")
    public <T> T getOrCompute(Object key, Supplier<T> supplier) {
        if (cache == null) {
            cache = new HashMap<>(4);
        }

        Object value = cache.get(key);
        if (value == null) {
            value = supplier.get();
            cache.put(key, value);
        }

        return (T) value;
    }
}
