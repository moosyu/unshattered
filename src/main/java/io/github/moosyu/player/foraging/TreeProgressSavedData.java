package io.github.moosyu.player.foraging;

import net.minecraft.resources.Identifier;
import net.minecraft.world.level.saveddata.SavedData;

import java.util.HashMap;

public class TreeProgressSavedData extends SavedData {
    public final HashMap<Identifier, TreeProgress> modifiedTrees = new HashMap<>();
}
