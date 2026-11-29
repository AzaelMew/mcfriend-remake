/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.move;

import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Predicate;
import net.donila.friend.move.Hazard;
import net.donila.friend.move.Snapshot;
import net.minecraft.class_1922;
import net.minecraft.class_1937;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2680;
import net.minecraft.class_2818;
import net.minecraft.class_2826;
import net.minecraft.class_3486;
import net.minecraft.class_3610;
import net.minecraft.class_3611;
import net.minecraft.class_3612;
import net.minecraft.class_4076;

public final class Heat
implements Hazard {
    public static final int REACH = 3;
    public static final int MARGIN = 5;
    public static final int COLD = 6;
    private static final int AHEAD_TICKS = 60;
    private static final double[] TOLL = new double[]{100.0, 20.0, 8.0, 3.0};
    public static final Heat NONE = new Heat(null, null, false);
    private static final Predicate<class_2680> HOT = Heat::hot;
    private static final byte[] COLD_FIELD = new byte[0];
    private static final long[] NOTHING = new long[0];
    private final class_1922 level;
    private final Sections sections;
    private final int dropOff;
    private final int steps;
    private final Map<Long, long[]> sources = new HashMap<Long, long[]>();
    private final Set<Long> future = new HashSet<Long>();
    private final Map<Long, byte[]> fields = new HashMap<Long, byte[]>();

    private Heat(class_1922 level, Sections sections, boolean ultraWarm) {
        this.level = level;
        this.sections = sections;
        this.dropOff = ultraWarm ? 1 : 2;
        this.steps = Math.max(1, 60 / (ultraWarm ? 10 : 30));
    }

    public static Heat of(class_1922 level) {
        class_1937 live;
        if (level instanceof Snapshot) {
            Snapshot snapshot = (Snapshot)level;
            return new Heat(level, snapshot::section, snapshot.ultraWarm());
        }
        if (level instanceof class_1937 && !(live = (class_1937)level).method_8608()) {
            return new Heat(level, (x, y, z) -> Heat.section(live, x, y, z), live.method_8597().comp_644());
        }
        return NONE;
    }

    private static class_2826 section(class_1937 level, int sectionX, int sectionY, int sectionZ) {
        class_2818 chunk = level.method_8398().method_12126(sectionX, sectionZ, false);
        if (!(chunk instanceof class_2818)) {
            return null;
        }
        class_2818 full = chunk;
        class_2826[] all = full.method_12006();
        int index = full.method_31603(sectionY);
        if (index < 0 || index >= all.length) {
            return null;
        }
        class_2826 section = all[index];
        return section == null || section.method_38292() ? null : section;
    }

    private static boolean hot(class_2680 state) {
        return state.method_26227().method_15767(class_3486.field_15518) || state.method_27852(class_2246.field_10036) || state.method_27852(class_2246.field_22089);
    }

    public int at(class_2338 pos) {
        if (this.sections == null) {
            return 6;
        }
        byte[] field = this.field(pos.method_10263() >> 4, pos.method_10264() >> 4, pos.method_10260() >> 4);
        if (field == COLD_FIELD) {
            return 6;
        }
        return field[Heat.index(pos.method_10263() & 0xF, pos.method_10264() & 0xF, pos.method_10260() & 0xF)];
    }

    @Override
    public int body(class_2338 feet) {
        return Math.min(this.at(feet), this.at(feet.method_10084()));
    }

    @Override
    public double toll(class_2338 feet, double walkCost) {
        int heat = this.body(feet);
        return heat > 3 ? 0.0 : TOLL[heat] * walkCost;
    }

    private static int index(int x, int y, int z) {
        return y << 8 | z << 4 | x;
    }

    private byte[] field(int sectionX, int sectionY, int sectionZ) {
        long key = class_4076.method_18685((int)sectionX, (int)sectionY, (int)sectionZ);
        byte[] known = this.fields.get(key);
        if (known != null) {
            return known;
        }
        int pad = 6;
        int size = 16 + 2 * pad;
        int baseX = (sectionX << 4) - pad;
        int baseY = (sectionY << 4) - pad;
        int baseZ = (sectionZ << 4) - pad;
        byte[] far = null;
        byte[] open = null;
        IntArrayList[] wave = null;
        for (int dx = -1; dx <= 1; ++dx) {
            for (int dy = -1; dy <= 1; ++dy) {
                for (int dz = -1; dz <= 1; ++dz) {
                    for (long packed : this.sources(sectionX + dx, sectionY + dy, sectionZ + dz)) {
                        int i;
                        byte start;
                        int x = class_2338.method_10061((long)packed) - baseX;
                        int y = class_2338.method_10071((long)packed) - baseY;
                        int z = class_2338.method_10083((long)packed) - baseZ;
                        if (x < 0 || y < 0 || z < 0 || x >= size || y >= size || z >= size) continue;
                        if (far == null) {
                            far = new byte[size * size * size];
                            open = new byte[far.length];
                            Arrays.fill(far, (byte)6);
                            wave = new IntArrayList[6];
                            for (int i2 = 0; i2 <= 5; ++i2) {
                                wave[i2] = new IntArrayList();
                            }
                        }
                        if ((start = this.future.contains(packed) ? (byte)1 : 0) >= far[i = (y * size + z) * size + x]) continue;
                        far[i] = start;
                        wave[start].add(i);
                    }
                }
            }
        }
        if (far == null) {
            this.fields.put(key, COLD_FIELD);
            return COLD_FIELD;
        }
        class_2338.class_2339 cell = new class_2338.class_2339();
        for (int level = 0; level < 5; ++level) {
            void now = wave[level];
            for (int k = 0; k < now.size(); ++k) {
                int i = now.getInt(k);
                if (far[i] != level) continue;
                int x = i % size;
                int z = i / size % size;
                int y = i / (size * size);
                for (int ox = -1; ox <= 1; ++ox) {
                    for (int oy = -1; oy <= 1; ++oy) {
                        for (int oz = -1; oz <= 1; ++oz) {
                            int n;
                            int nx = x + ox;
                            int ny = y + oy;
                            int nz = z + oz;
                            if (nx < 0 || ny < 0 || nz < 0 || nx >= size || ny >= size || nz >= size || far[n = (ny * size + nz) * size + nx] <= level + 1) continue;
                            if (open[n] == 0) {
                                cell.method_10103(baseX + nx, baseY + ny, baseZ + nz);
                                class_2680 state = this.level.method_8320((class_2338)cell);
                                int n2 = open[n] = state.method_26220(this.level, (class_2338)cell).method_1110() ? 1 : 2;
                            }
                            if (open[n] != 1) continue;
                            far[n] = (byte)(level + 1);
                            wave[level + 1].add(n);
                        }
                    }
                }
            }
        }
        byte[] field = null;
        for (int y = 0; y < 16; ++y) {
            for (int z = 0; z < 16; ++z) {
                for (int x = 0; x < 16; ++x) {
                    void heat = far[((y + pad) * size + (z + pad)) * size + (x + pad)];
                    if (heat >= 6) continue;
                    if (field == null) {
                        field = new byte[4096];
                        Arrays.fill(field, (byte)6);
                    }
                    field[Heat.index((int)x, (int)y, (int)z)] = heat;
                }
            }
        }
        byte[] made = field == null ? COLD_FIELD : field;
        this.fields.put(key, made);
        return made;
    }

    private long[] sources(int sectionX, int sectionY, int sectionZ) {
        long key = class_4076.method_18685((int)sectionX, (int)sectionY, (int)sectionZ);
        long[] known = this.sources.get(key);
        if (known != null) {
            return known;
        }
        class_2826 section = this.sections.at(sectionX, sectionY, sectionZ);
        if (section == null || !section.method_19523(HOT)) {
            this.sources.put(key, NOTHING);
            return NOTHING;
        }
        LongArrayList found = new LongArrayList();
        ArrayList<Flow> flows = new ArrayList<Flow>();
        int baseX = sectionX << 4;
        int baseY = sectionY << 4;
        int baseZ = sectionZ << 4;
        class_2338.class_2339 cell = new class_2338.class_2339();
        for (int y = 0; y < 16; ++y) {
            for (int z = 0; z < 16; ++z) {
                for (int x = 0; x < 16; ++x) {
                    class_2680 state = section.method_12254(x, y, z);
                    if (!Heat.hot(state)) continue;
                    cell.method_10103(baseX + x, baseY + y, baseZ + z);
                    class_3610 fluid = state.method_26227();
                    if (!fluid.method_15767(class_3486.field_15518)) {
                        found.add(cell.method_10063());
                        continue;
                    }
                    if (this.buried((class_2338)cell)) continue;
                    found.add(cell.method_10063());
                    flows.add(new Flow(cell.method_10062(), fluid.method_15771() ? 8 : fluid.method_15761(), fluid.method_15771()));
                }
            }
        }
        this.spread(flows, found);
        long[] made = found.toLongArray();
        this.sources.put(key, made);
        return made;
    }

    private boolean buried(class_2338 cell) {
        for (class_2350 side : class_2350.values()) {
            if (this.level.method_8316(cell.method_10093(side)).method_15767(class_3486.field_15518)) continue;
            return false;
        }
        return true;
    }

    private void spread(List<Flow> flows, LongArrayList found) {
        HashSet<Long> seen = new HashSet<Long>();
        List<Flow> frontier = flows;
        for (int step = 0; step < this.steps && !frontier.isEmpty(); ++step) {
            ArrayList<Flow> next = new ArrayList<Flow>();
            for (Flow flow : frontier) {
                int left;
                class_2338 below = flow.pos().method_10074();
                boolean falls = this.holds(below);
                if (falls) {
                    this.reach(below, 8, seen, found, next);
                }
                if (falls && !flow.source() || (left = flow.amount() - this.dropOff) <= 0) continue;
                for (class_2350 side : class_2350.class_2353.field_11062) {
                    class_2338 aside = flow.pos().method_10093(side);
                    if (!this.holds(aside)) continue;
                    this.reach(aside, left, seen, found, next);
                }
            }
            frontier = next;
        }
    }

    private void reach(class_2338 pos, int amount, Set<Long> seen, LongArrayList found, List<Flow> next) {
        long packed = pos.method_10063();
        if (!seen.add(packed)) {
            return;
        }
        found.add(packed);
        this.future.add(packed);
        next.add(new Flow(pos, amount, false));
    }

    private boolean holds(class_2338 pos) {
        class_2680 state = this.level.method_8320(pos);
        if (!state.method_26227().method_15769()) {
            return false;
        }
        return state.method_26188((class_3611)class_3612.field_15908);
    }

    @FunctionalInterface
    private static interface Sections {
        public class_2826 at(int var1, int var2, int var3);
    }

    private record Flow(class_2338 pos, int amount, boolean source) {
    }
}

