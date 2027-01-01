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

    public static final PerkFormula MINING_SPEED = register("mining_speed", level -> (int) Mth.cube(level + 1));
    public static final PerkFormula MINING_FORTUNE = register("mining_fortune", level -> (int) Math.pow(level + 1, 3.05));
    public static final PerkFormula TITANIUM_INSANIUM = register("titanium_insanium", level -> (int) Math.pow(level + 1, 3.1));
    public static final PerkFormula LUCK_OF_THE_CAVE = register("luck_of_the_cave", level -> (int) Math.pow(level + 1, 3.07));
    public static final PerkFormula EFFICIENT_MINER = register("efficient_miner", level -> (int) Math.pow(level + 1, 2.6));
    public static final PerkFormula QUICK_FORGE = register("quick_forge", level -> (int) Math.pow(level + 1, 3.2));
    public static final PerkFormula OLD_SCHOOL = register("old_school", level -> (int) Math.pow(level + 1, 4));
    public static final PerkFormula PROFESSIONAL = register("professional", level -> (int) Math.pow(level + 1, 2.3));
    public static final PerkFormula MOLE = register("mole", level -> (int) Math.pow(level + 1, 2.17883));
    public static final PerkFormula GEM_LOVER = register("gem_lover", level -> (int) Math.pow(level + 1, 4));
    public static final PerkFormula SEASONED_MINEMAN = register("seasoned_mineman", level -> (int) Math.pow(level + 1, 2.3));

    public static final PerkFormula SWEEP = register("sweep", level -> (int) Mth.cube(level + 1));
    public static final PerkFormula LUCK_OF_THE_FOREST = register("luck_of_the_forest", level -> (int) Math.pow(level + 1, 3.07));
    public static final PerkFormula FORAGING_FORTUNE = register("foraging_fortune", level -> (int) Math.pow(level + 1, 3.05));
    public static final PerkFormula COLLECTOR = register("collector", level -> (int) Math.pow(level + 1, 2.9));
    public static final PerkFormula DEEP_WATERS = register("deep_waters", level -> (int) Math.pow(level + 1, 2.9));
    public static final PerkFormula IRON_LUNGS = register("iron_lungs", level -> (int) Math.pow(level + 1, 2.9));
    public static final PerkFormula EFFICIENT_FORAGER = register("efficient_forager", level -> (int) Math.pow(level + 1, 2.6));
    public static final PerkFormula FOREST_FISHER = register("forest_fisher", level -> (int) Math.pow(level + 1, 3.07));
    public static final PerkFormula SPEED_BOOST = register("speed_boost", level -> (int) Math.pow(level + 1, 3.1));
}
