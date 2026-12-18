package io.github.moosyu.player.foraging;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.UUIDUtil;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.StringRepresentable;
import org.jspecify.annotations.NonNull;

import java.util.*;

public class TreeProgress {
    public enum State implements StringRepresentable {
        BREAKABLE,
        FELLING,
        REGENERATING;

        public static final Codec<State> CODEC = StringRepresentable.fromEnum(State::values);

        @Override
        public @NonNull String getSerializedName() {
            return name().toLowerCase(Locale.ROOT);
        }
    }

    public Queue<TreeDefinition.Entry> brokenFoliage;
    public Queue<TreeDefinition.Entry> brokenLogs;
    public long lastBreakTick;
    public State state;
    // stays true once the tree reached its progress threshold, so restoring blocks doesnt change the regen timer
    public boolean progressed;
    public final HashMap<UUID, Integer> interactedPlayers;
    public final TreeType treeType;
    public final int maxLogs;

    public static final Codec<HashMap<UUID, Integer>> MAP_CODEC = Codec.unboundedMap(UUIDUtil.STRING_CODEC, Codec.INT)
            .xmap(HashMap::new, map -> map);

    public static final Codec<TreeProgress> CODEC = RecordCodecBuilder.create(instance ->
            instance.group(
                    TreeDefinition.Entry.CODEC.listOf().fieldOf("logs").forGetter(progress -> List.copyOf(progress.brokenLogs)),
                    TreeDefinition.Entry.CODEC.listOf().fieldOf("foliage").forGetter(progress -> List.copyOf(progress.brokenFoliage)),
                    Codec.LONG.fieldOf("last_break_tick").forGetter(progress -> progress.lastBreakTick),
                    State.CODEC.optionalFieldOf("state", State.BREAKABLE).forGetter(progress -> progress.state),
                    Codec.BOOL.optionalFieldOf("progressed", false).forGetter(progress -> progress.progressed),
                    MAP_CODEC.fieldOf("interacted_players").forGetter(progress -> progress.interactedPlayers),
                    TreeType.CODEC.fieldOf("tree_type").forGetter(progress -> progress.treeType),
                    Codec.INT.fieldOf("max_logs").forGetter(progress -> progress.maxLogs)
            ).apply(instance, TreeProgress::new)
    );

    public TreeProgress(int maxLogs, TreeType treeType) {
        this(List.of(), List.of(), -1L, State.BREAKABLE, false, new HashMap<>(), treeType, maxLogs);
    }

    public TreeProgress(List<TreeDefinition.Entry> logs, List<TreeDefinition.Entry> foliage, long lastBreakTick, State state, boolean progressed, HashMap<UUID, Integer> interactedPlayers, TreeType treeType, int maxLogs) {
        this.brokenLogs = new ArrayDeque<>(logs);
        this.brokenFoliage = new ArrayDeque<>(foliage);
        this.lastBreakTick = lastBreakTick;
        this.state = state;
        this.progressed = progressed;
        this.interactedPlayers = interactedPlayers;
        this.treeType = treeType;
        this.maxLogs = maxLogs;
    }

    public boolean reachedThreshold() {
        return progressed || (maxLogs <= 0 ? 0.0f : brokenLogs.size() / (float) maxLogs) >= treeType.progressThreshold;
    }

    public boolean isLocked() {
        return state != State.BREAKABLE;
    }

    public void addLog(TreeDefinition.Entry entry, ServerLevel level) {
        brokenLogs.add(entry);
        lastBreakTick = level.getGameTime();
    }

    public void addFoliage(TreeDefinition.Entry entry, ServerLevel level) {
        brokenFoliage.add(entry);
        lastBreakTick = level.getGameTime();
    }

    public boolean isEmpty() {
        return brokenLogs.isEmpty() && brokenFoliage.isEmpty();
    }
}
