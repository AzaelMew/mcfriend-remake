/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.move;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.donila.friend.move.Hazard;
import net.donila.friend.move.Terrain;
import net.minecraft.class_1922;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2680;
import net.minecraft.class_2818;
import net.minecraft.class_2826;
import net.minecraft.class_3218;
import net.minecraft.class_3486;
import net.minecraft.class_3610;
import net.minecraft.class_3611;
import net.minecraft.class_3612;
import net.minecraft.class_4076;

public final class Flood
implements Hazard {
    public static final int CLEAR = 3;
    public static final int COLD = 4;
    private static final int RADIUS = 8;
    private static final int AHEAD_TICKS = 40;
    public static final Flood NONE = new Flood(Map.of());
    private static final double[] TOLL = new double[]{10.0, 5.0, 2.0};
    private final Map<Long, Byte> levels;

    private Flood(Map<Long, Byte> levels) {
        this.levels = levels;
    }

    public boolean flowing() {
        return !this.levels.isEmpty();
    }

    public static Hazard wet(final class_1922 level) {
        return new Hazard(){

            @Override
            public int body(class_2338 feet) {
                return Terrain.wet(level, feet) || Terrain.wet(level, feet.method_10084()) ? 0 : 4;
            }

            @Override
            public double toll(class_2338 feet, double walkCost) {
                return 0.0;
            }
        };
    }

    @Override
    public int body(class_2338 feet) {
        return Math.min(this.at(feet), this.at(feet.method_10084()));
    }

    @Override
    public double toll(class_2338 feet, double walkCost) {
        int level = this.body(feet);
        return level >= 3 ? 0.0 : TOLL[level] * walkCost;
    }

    private int at(class_2338 pos) {
        Byte level = this.levels.get(pos.method_10063());
        return level == null ? 4 : (int)level.byteValue();
    }

    public static Flood around(class_3218 level, class_2338 centre) {
        ArrayList<class_2338> flowing = new ArrayList<class_2338>();
        class_2338.class_2339 cell = new class_2338.class_2339();
        int fromX = centre.method_10263() - 8 >> 4;
        int toX = centre.method_10263() + 8 >> 4;
        int fromY = centre.method_10264() - 8 >> 4;
        int toY = centre.method_10264() + 8 >> 4;
        int fromZ = centre.method_10260() - 8 >> 4;
        int toZ = centre.method_10260() + 8 >> 4;
        for (int sx = fromX; sx <= toX; ++sx) {
            for (int sz = fromZ; sz <= toZ; ++sz) {
                class_2818 chunk = level.method_14178().method_12126(sx, sz, false);
                if (!(chunk instanceof class_2818)) continue;
                class_2818 full = chunk;
                for (int sy = fromY; sy <= toY; ++sy) {
                    class_2826 section;
                    int index = full.method_31603(sy);
                    if (index < 0 || index >= full.method_12006().length || (section = full.method_12006()[index]) == null || section.method_38292() || !section.method_19523(state -> state.method_26227().method_15767(class_3486.field_15517))) continue;
                    int baseX = class_4076.method_18688((int)sx);
                    int baseY = class_4076.method_18688((int)sy);
                    int baseZ = class_4076.method_18688((int)sz);
                    for (int y = 0; y < 16; ++y) {
                        for (int z = 0; z < 16; ++z) {
                            for (int x = 0; x < 16; ++x) {
                                class_3610 fluid = section.method_12254(x, y, z).method_26227();
                                if (!fluid.method_15767(class_3486.field_15517)) continue;
                                cell.method_10103(baseX + x, baseY + y, baseZ + z);
                                if (Math.abs(cell.method_10263() - centre.method_10263()) > 8 || Math.abs(cell.method_10264() - centre.method_10264()) > 8 || Math.abs(cell.method_10260() - centre.method_10260()) > 8 || !level.method_14179().method_8674((class_2338)cell, (Object)class_3612.field_15910) && !level.method_14179().method_8674((class_2338)cell, (Object)class_3612.field_15909) || !Flood.moves(level, (class_2338)cell, fluid)) continue;
                                flowing.add(cell.method_10062());
                            }
                        }
                    }
                }
            }
        }
        if (flowing.isEmpty()) {
            return NONE;
        }
        HashMap<Long, Byte> levels = new HashMap<Long, Byte>();
        ArrayList<class_2338> wave = new ArrayList<class_2338>();
        for (class_2338 pos : flowing) {
            if (levels.put(pos.method_10063(), (byte)0) != null) continue;
            wave.add(pos);
        }
        Flood.spread(level, flowing, levels, wave);
        for (int step = 1; step <= 2 && !wave.isEmpty(); ++step) {
            ArrayList<class_2338> next = new ArrayList<class_2338>();
            for (class_2338 from : wave) {
                for (int ox = -1; ox <= 1; ++ox) {
                    for (int oy = -1; oy <= 1; ++oy) {
                        for (int oz = -1; oz <= 1; ++oz) {
                            class_2680 state2;
                            class_2338 to = from.method_10069(ox, oy, oz);
                            long key = to.method_10063();
                            if (levels.containsKey(key) || !(state2 = level.method_8320(to)).method_26220((class_1922)level, to).method_1110()) continue;
                            levels.put(key, (byte)step);
                            next.add(to);
                        }
                    }
                }
            }
            wave = next;
        }
        return new Flood(levels);
    }

    private static void spread(class_3218 level, List<class_2338> flowing, Map<Long, Byte> levels, List<class_2338> wave) {
        ArrayList<Flow> frontier = new ArrayList<Flow>();
        Iterator<class_2338> iterator = flowing.iterator();
        while (iterator.hasNext()) {
            class_2338 pos;
            class_3610 fluid = level.method_8316(pos = iterator.next());
            frontier.add(new Flow(pos, fluid.method_15771() ? 8 : fluid.method_15761(), fluid.method_15771()));
        }
        for (int step = 0; step < 8 && !frontier.isEmpty(); ++step) {
            ArrayList<Flow> next = new ArrayList<Flow>();
            for (Flow flow : frontier) {
                int left;
                class_2338 below = flow.pos().method_10074();
                boolean falls = Flood.holds(level, below);
                if (falls) {
                    Flood.reach(below, 8, levels, wave, next);
                }
                if (falls && !flow.source() || (left = flow.amount() - 1) <= 0) continue;
                for (class_2350 side : class_2350.class_2353.field_11062) {
                    class_2338 aside = flow.pos().method_10093(side);
                    if (!Flood.holds(level, aside)) continue;
                    Flood.reach(aside, left, levels, wave, next);
                }
            }
            frontier = next;
        }
    }

    private static void reach(class_2338 pos, int amount, Map<Long, Byte> levels, List<class_2338> wave, List<Flow> next) {
        if (levels.containsKey(pos.method_10063())) {
            return;
        }
        levels.put(pos.method_10063(), (byte)0);
        wave.add(pos);
        next.add(new Flow(pos, amount, false));
    }

    private static boolean moves(class_3218 level, class_2338 pos, class_3610 fluid) {
        if (Flood.holds(level, pos.method_10074())) {
            return true;
        }
        if (!fluid.method_15771() && fluid.method_15761() <= 1) {
            return false;
        }
        for (class_2350 side : class_2350.class_2353.field_11062) {
            if (!Flood.holds(level, pos.method_10093(side))) continue;
            return true;
        }
        return false;
    }

    private static boolean holds(class_3218 level, class_2338 pos) {
        class_2680 state = level.method_8320(pos);
        return state.method_26227().method_15769() && state.method_26188((class_3611)class_3612.field_15910);
    }

    private record Flow(class_2338 pos, int amount, boolean source) {
    }
}

