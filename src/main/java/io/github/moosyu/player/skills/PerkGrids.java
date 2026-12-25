package io.github.moosyu.player.skills;

import io.github.moosyu.Unshattered;
import io.github.moosyu.data.handlers.DataPackRegistryHandler;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;

import java.util.*;

public class PerkGrids {
    private static final int MAX_GRID_WIDTH = 7;

    private static final Map<Identifier, SkillTree.Perk[][]> grids = new HashMap<>();

    public static SkillTree.Perk[][] getGrid(Level level, Identifier treeId) {
        return grids.computeIfAbsent(treeId, _ -> build(level, treeId));
    }

    public static SkillTree.Perk[][] build(Level level, Identifier treeId) {
        SkillTree tree = level.registryAccess()
                .lookupOrThrow(DataPackRegistryHandler.SKILL_TREES_REGISTRY_KEY)
                .getValueOrThrow(ResourceKey.create(DataPackRegistryHandler.SKILL_TREES_REGISTRY_KEY, treeId));

        Solver solver = new Solver(tree.levels(), MAX_GRID_WIDTH);
        for (SkillTree.Perk perk : tree.perks()) {
            solver.add(perk);
        }

        if (!solver.solve()) {
            Unshattered.LOGGER.error("no valid grid could be built with {}", treeId);
            return solver.grid;
        }

        return solver.grid;
    }

    private record Cell(int row, int col) {
        List<Cell> around() {
            return List.of(new Cell(row - 1, col), new Cell(row + 1, col),
                    new Cell(row, col - 1), new Cell(row, col + 1));
        }

        boolean touches(Cell other) {
            return Math.abs(row - other.row) + Math.abs(col - other.col) == 1;
        }
    }

    private static class Solver {
        private final int height;
        private final int width;
        private final SkillTree.Perk[][] grid;
        private final Map<Identifier, SkillTree.Perk> perks = new LinkedHashMap<>();
        private final Map<Identifier, Set<Identifier>> graph = new LinkedHashMap<>();
        private final Map<Identifier, Cell> positions = new HashMap<>();
        private final List<Identifier> order = new ArrayList<>();

        Solver(int height, int width) {
            this.height = height;
            this.width = width;
            this.grid = new SkillTree.Perk[height][width];
        }

        private void add(SkillTree.Perk perk) {
            Identifier id = perk.identifier();
            perks.put(id, perk);
            graph.computeIfAbsent(id, _ -> new LinkedHashSet<>());

            for (Identifier other : perk.connections()) {
                graph.get(id).add(other);
                graph.computeIfAbsent(other, _ -> new LinkedHashSet<>()).add(id);
            }
        }

        private boolean solve() {
            for (Identifier id : graph.keySet()) {
                if (!perks.containsKey(id)) {
                    Unshattered.LOGGER.error("connection to unknown perk found: {}", id);
                    return false;
                }
            }

            buildOrder();
            return place(0);
        }

        private boolean place(int index) {
            if (index == order.size()) {
                return true;
            }

            Identifier id = order.get(index);

            for (Cell cell : candidates(index)) {
                positions.put(id, cell);
                grid[cell.row()][cell.col()] = perks.get(id);

                if (stillPossible(cell) && place(index + 1)) {
                    return true;
                }

                positions.remove(id);
                grid[cell.row()][cell.col()] = null;
            }
            return false;
        }

        private void buildOrder() {
            Set<Identifier> seen = new HashSet<>();
            for (Identifier start : perks.keySet()) {
                if (!seen.add(start)) {
                    continue;
                }

                int head = order.size();
                order.add(start);
                while (head < order.size()) {
                    for (Identifier next : graph.get(order.get(head++))) {
                        if (seen.add(next)) {
                            order.add(next);
                        }
                    }
                }
            }
        }

        private List<Cell> candidates(int index) {
            List<Cell> placed = graph.get(order.get(index)).stream()
                    .map(positions::get)
                    .filter(Objects::nonNull)
                    .toList();
            List<Cell> options = new ArrayList<>();

            if (index == 0) {
                for (int col = 0; col < width; col++) {
                    options.add(new Cell(height - 1, col));
                }

                options.sort(Comparator.comparingInt(c -> Math.abs(c.col() - width / 2)));
            } else if (placed.isEmpty()) {
                for (int row = height - 1; row >= 0; row--) {
                    for (int col = 0; col < width; col++) {
                        options.add(new Cell(row, col));
                    }
                }
            } else {
                options.addAll(placed.getFirst().around());
            }

            options.removeIf(c -> !isFree(c) || !placed.stream().allMatch(c::touches));
            return options;
        }

        private boolean isFree(Cell cell) {
            return cell.row() >= 0 && cell.row() < height
                    && cell.col() >= 0 && cell.col() < width
                    && grid[cell.row()][cell.col()] == null;
        }

        private boolean stillPossible(Cell newest) {
            List<Cell> affected = new ArrayList<>(newest.around());
            affected.add(newest);

            for (Cell cell : affected) {
                if (cell.row() < 0 || cell.row() >= height || cell.col() < 0 || cell.col() >= width) {
                    continue;
                }

                SkillTree.Perk perk = grid[cell.row()][cell.col()];
                if (perk == null) {
                    continue;
                }

                long needed = graph.get(perk.identifier()).stream()
                        .filter(n -> !positions.containsKey(n)).count();
                long free = cell.around().stream().filter(this::isFree).count();
                if (free < needed) {
                    return false;
                }
            }
            return true;
        }
    }
}