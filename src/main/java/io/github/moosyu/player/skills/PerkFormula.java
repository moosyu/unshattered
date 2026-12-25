package io.github.moosyu.player.skills;

@FunctionalInterface
public interface PerkFormula {
    /**
     * @param level the 1-based level of the perk
     * @return the price for the given level
     */
    int priceFor(int level);
}
