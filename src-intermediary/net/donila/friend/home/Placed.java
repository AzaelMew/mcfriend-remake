/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.home;

import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_18;
import net.minecraft.class_1922;
import net.minecraft.class_1923;
import net.minecraft.class_2338;
import net.minecraft.class_2404;
import net.minecraft.class_2487;
import net.minecraft.class_2499;
import net.minecraft.class_2501;
import net.minecraft.class_2520;
import net.minecraft.class_2680;
import net.minecraft.class_3218;
import net.minecraft.class_3481;
import net.minecraft.class_7225;

public final class Placed
extends class_18 {
    private static final String ИМЯ = "mcfriend_placed";
    public static final class_18.class_8645<Placed> FACTORY = new class_18.class_8645(Placed::new, Placed::load, null);
    private static final int ПРЕДЕЛ = 16384;
    private final Long2ObjectOpenHashMap<LongOpenHashSet> куски = new Long2ObjectOpenHashMap();
    private static int ставит;
    private final LongOpenHashSet выросло = new LongOpenHashSet();
    private long саженецУбран = Long.MIN_VALUE;
    private long саженецКогда = -1L;
    private final LongArrayList свежиеГде = new LongArrayList();
    private final LongArrayList свежиеКогда = new LongArrayList();
    public static final long ПОМНИТ_СВЕЖЕЕ = 6000L;

    public static void ставитНачал() {
        ++ставит;
    }

    public static void ставитКончил() {
        if (ставит > 0) {
            --ставит;
        }
    }

    public static void сброс() {
        ставит = 0;
    }

    public static Placed of(class_3218 level) {
        return (Placed)level.method_17983().method_17924(FACTORY, ИМЯ);
    }

    public static void сменился(class_3218 level, class_2338 pos, class_2680 было, class_2680 стало) {
        if (было.method_26204() == стало.method_26204()) {
            return;
        }
        Placed отметки = Placed.of(level);
        if (ставит > 0 && !стало.method_26215() && !(стало.method_26204() instanceof class_2404)) {
            отметки.отметить(pos);
            отметки.запомнить(pos, level.method_8510());
            return;
        }
        if (стало.method_26164(class_3481.field_15475) && отметки.саженецУбран == pos.method_10063() && отметки.саженецКогда == level.method_8510() && отметки.выросло.add(pos.method_10063())) {
            отметки.method_80();
        }
        if (!отметки.выросло.isEmpty() && !стало.method_26164(class_3481.field_15475) && отметки.выросло.remove(pos.method_10063())) {
            отметки.method_80();
        }
        if (!отметки.есть(pos)) {
            return;
        }
        if (было.method_26164(class_3481.field_15462) && стало.method_26215()) {
            отметки.саженецУбран = pos.method_10063();
            отметки.саженецКогда = level.method_8510();
        }
        if (было.method_26164(class_3481.field_15462) && стало.method_26164(class_3481.field_15475) && отметки.выросло.add(pos.method_10063())) {
            отметки.method_80();
        }
        if (!(стало.method_26215() || стало.method_26204() instanceof class_2404 || было.method_26220((class_1922)level, pos).method_1110() || стало.method_26220((class_1922)level, pos).method_1110())) {
            return;
        }
        отметки.снять(pos);
    }

    public boolean есть(class_2338 pos) {
        LongOpenHashSet клетки = (LongOpenHashSet)this.куски.get(class_1923.method_8331((int)(pos.method_10263() >> 4), (int)(pos.method_10260() >> 4)));
        return клетки != null && клетки.contains(pos.method_10063());
    }

    public boolean выросло(class_2338 pos) {
        return this.выросло.contains(pos.method_10063());
    }

    void запомнить(class_2338 pos, long когда) {
        int старых;
        this.свежиеГде.add(pos.method_10063());
        this.свежиеКогда.add(когда);
        for (старых = 0; старых < this.свежиеКогда.size() && когда - this.свежиеКогда.getLong(старых) > 6000L; ++старых) {
        }
        if (старых > 0) {
            this.свежиеГде.removeElements(0, старых);
            this.свежиеКогда.removeElements(0, старых);
        }
    }

    public List<class_2338> свежие(class_2338 центр, int радиус, long сЧего) {
        ArrayList<class_2338> найдено = new ArrayList<class_2338>();
        for (int i = 0; i < this.свежиеГде.size(); ++i) {
            class_2338 p;
            if (this.свежиеКогда.getLong(i) < сЧего || Math.abs((p = class_2338.method_10092((long)this.свежиеГде.getLong(i))).method_10263() - центр.method_10263()) > радиус || Math.abs(p.method_10264() - центр.method_10264()) > радиус || Math.abs(p.method_10260() - центр.method_10260()) > радиус) continue;
            найдено.add(p);
        }
        return найдено;
    }

    public boolean естьРядом(class_2338 центр, int радиус) {
        for (int dx = -радиус; dx <= радиус; ++dx) {
            for (int dz = -радиус; dz <= радиус; ++dz) {
                int z;
                int x = центр.method_10263() + dx;
                LongOpenHashSet клетки = (LongOpenHashSet)this.куски.get(class_1923.method_8331((int)(x >> 4), (int)((z = центр.method_10260() + dz) >> 4)));
                if (клетки == null) continue;
                for (int dy = -радиус; dy <= радиус; ++dy) {
                    if (!клетки.contains(class_2338.method_10064((int)x, (int)(центр.method_10264() + dy), (int)z))) continue;
                    return true;
                }
            }
        }
        return false;
    }

    public void отметить(class_2338 pos) {
        long кусок = class_1923.method_8331((int)(pos.method_10263() >> 4), (int)(pos.method_10260() >> 4));
        if (((LongOpenHashSet)this.куски.computeIfAbsent(кусок, к -> new LongOpenHashSet())).add(pos.method_10063())) {
            this.method_80();
        }
    }

    public void снять(class_2338 pos) {
        long кусок = class_1923.method_8331((int)(pos.method_10263() >> 4), (int)(pos.method_10260() >> 4));
        LongOpenHashSet клетки = (LongOpenHashSet)this.куски.get(кусок);
        if (клетки != null && клетки.remove(pos.method_10063())) {
            if (клетки.isEmpty()) {
                this.куски.remove(кусок);
            }
            this.method_80();
        }
    }

    public long[] рядом(class_2338 центр, int радиус) {
        LongArrayList найдено = new LongArrayList();
        int кx0 = центр.method_10263() - радиус >> 4;
        int кx1 = центр.method_10263() + радиус >> 4;
        int кz0 = центр.method_10260() - радиус >> 4;
        int кz1 = центр.method_10260() + радиус >> 4;
        for (int кx = кx0; кx <= кx1; ++кx) {
            for (int кz = кz0; кz <= кz1; ++кz) {
                LongOpenHashSet клетки = (LongOpenHashSet)this.куски.get(class_1923.method_8331((int)кx, (int)кz));
                if (клетки == null) continue;
                LongIterator longIterator = клетки.iterator();
                while (longIterator.hasNext()) {
                    long к = (Long)longIterator.next();
                    if (Math.abs(class_2338.method_10061((long)к) - центр.method_10263()) > радиус || Math.abs(class_2338.method_10071((long)к) - центр.method_10264()) > радиус || Math.abs(class_2338.method_10083((long)к) - центр.method_10260()) > радиус) continue;
                    найдено.add(к);
                    if (найдено.size() < 16384) continue;
                    return найдено.toLongArray();
                }
            }
        }
        return найдено.toLongArray();
    }

    public class_2487 method_75(class_2487 tag, class_7225.class_7874 registries) {
        class_2499 список = new class_2499();
        for (LongOpenHashSet клетки : this.куски.values()) {
            список.add((Object)new class_2501(клетки.toLongArray()));
        }
        tag.method_10566("cells", (class_2520)список);
        tag.method_10566("grown", (class_2520)new class_2501(this.выросло.toLongArray()));
        return tag;
    }

    public static Placed load(class_2487 tag, class_7225.class_7874 registries) {
        Placed отметки = new Placed();
        class_2499 список = tag.method_10554("cells", 12);
        for (int i = 0; i < список.size(); ++i) {
            long[] lArray = ((class_2501)список.method_10534(i)).method_10615();
            int n = lArray.length;
            for (int j = 0; j < n; ++j) {
                long к = lArray[j];
                отметки.отметить(class_2338.method_10092((long)к));
            }
        }
        for (long к : tag.method_10565("grown")) {
            отметки.выросло.add(к);
        }
        return отметки;
    }
}

