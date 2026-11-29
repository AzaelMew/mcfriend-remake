/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.box;

import java.util.function.Predicate;
import net.minecraft.class_1263;
import net.minecraft.class_1799;
import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_2281;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2382;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_2531;
import net.minecraft.class_2680;
import net.minecraft.class_2741;
import net.minecraft.class_2745;
import net.minecraft.class_2769;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_3708;
import net.minecraft.class_3726;
import net.minecraft.class_3959;
import net.minecraft.class_3965;

public final class Box {
    private Box() {
    }

    public static class_1263 at(class_1937 level, class_2338 where) {
        class_1263 box;
        if (Box.trapped(level, where)) {
            return null;
        }
        class_2680 state = level.method_8320(where);
        class_2248 class_22482 = state.method_26204();
        if (class_22482 instanceof class_2281) {
            class_2281 chest = (class_2281)class_22482;
            return class_2281.method_17458((class_2281)chest, (class_2680)state, (class_1937)level, (class_2338)where, (boolean)true);
        }
        class_22482 = level.method_8321(where);
        return class_22482 instanceof class_1263 ? (box = (class_1263)class_22482) : null;
    }

    public static boolean trapped(class_1937 level, class_2338 where) {
        return level.method_8320(where).method_26204() instanceof class_2531;
    }

    public static boolean visible(class_1937 level, class_243 eyes, class_2338 where) {
        class_3965 hit = level.method_17742(new class_3959(eyes, class_243.method_24953((class_2382)where), class_3959.class_3960.field_17558, class_3959.class_242.field_1348, class_3726.method_16194()));
        return hit.method_17783() == class_239.class_240.field_1333 || hit.method_17777().equals((Object)where);
    }

    public static int moveOne(class_1263 from, class_1263 into, Predicate<class_1799> fits) {
        if (from == null || into == null) {
            return 0;
        }
        for (int slot = 0; slot < from.method_5439(); ++slot) {
            int left;
            int was;
            int went;
            class_1799 stack = from.method_5438(slot);
            if (stack.method_7960() || !fits.test(stack) || (went = (was = stack.method_7947()) - (left = Box.fit(into, stack.method_46651(was)))) == 0) continue;
            stack.method_7934(went);
            from.method_5447(slot, stack.method_7960() ? class_1799.field_8037 : stack);
            from.method_5431();
            into.method_5431();
            return went;
        }
        return 0;
    }

    public static void open(class_1937 level, class_2338 where) {
        Box.lid(level, where, true);
    }

    public static void close(class_1937 level, class_2338 where) {
        Box.lid(level, where, false);
    }

    private static void lid(class_1937 level, class_2338 where, boolean open) {
        class_2680 state = level.method_8320(where);
        if (state.method_26204() instanceof class_2281) {
            level.method_8427(where, state.method_26204(), 1, open ? 1 : 0);
            class_2350 other = class_2281.method_9758((class_2680)state);
            if (state.method_11654((class_2769)class_2741.field_12506) != class_2745.field_12569) {
                class_2338 half = where.method_10093(other);
                level.method_8427(half, level.method_8320(half).method_26204(), 1, open ? 1 : 0);
            }
            Box.sound(level, where, open ? class_3417.field_14982 : class_3417.field_14823);
            return;
        }
        if (state.method_26204() instanceof class_3708) {
            Box.sound(level, where, open ? class_3417.field_17604 : class_3417.field_17603);
        }
    }

    private static void sound(class_1937 level, class_2338 where, class_3414 what) {
        level.method_43128(null, (double)where.method_10263() + 0.5, (double)where.method_10264() + 0.5, (double)where.method_10260() + 0.5, what, class_3419.field_15245, 0.5f, level.method_8409().method_43057() * 0.1f + 0.9f);
    }

    public static int count(class_1263 box, Predicate<class_1799> fits) {
        if (box == null) {
            return 0;
        }
        int total = 0;
        for (int slot = 0; slot < box.method_5439(); ++slot) {
            class_1799 stack = box.method_5438(slot);
            if (stack.method_7960() || !fits.test(stack)) continue;
            total += stack.method_7947();
        }
        return total;
    }

    public static boolean has(class_1263 box, Predicate<class_1799> fits) {
        if (box == null) {
            return false;
        }
        for (int slot = 0; slot < box.method_5439(); ++slot) {
            class_1799 stack = box.method_5438(slot);
            if (stack.method_7960() || !fits.test(stack)) continue;
            return true;
        }
        return false;
    }

    public static int move(class_1263 from, class_1263 into, Predicate<class_1799> fits, int howMany) {
        if (from == null || into == null || howMany <= 0) {
            return 0;
        }
        int moved = 0;
        for (int slot = 0; slot < from.method_5439() && moved < howMany; ++slot) {
            class_1799 part;
            int left;
            class_1799 stack = from.method_5438(slot);
            if (stack.method_7960() || !fits.test(stack)) continue;
            int want = Math.min(stack.method_7947(), howMany - moved);
            int went = want - (left = Box.fit(into, part = stack.method_46651(want)));
            if (went == 0) break;
            stack.method_7934(went);
            if (stack.method_7960()) {
                from.method_5447(slot, class_1799.field_8037);
            } else {
                from.method_5447(slot, stack);
            }
            moved += went;
        }
        if (moved > 0) {
            from.method_5431();
            into.method_5431();
        }
        return moved;
    }

    private static int fit(class_1263 into, class_1799 stack) {
        int slot;
        int left = stack.method_7947();
        for (slot = 0; slot < into.method_5439() && left > 0; ++slot) {
            int room;
            class_1799 there = into.method_5438(slot);
            if (there.method_7960() || !class_1799.method_31577((class_1799)there, (class_1799)stack) || (room = Math.min(there.method_7914(), into.method_5444()) - there.method_7947()) <= 0) continue;
            int put = Math.min(room, left);
            there.method_7933(put);
            into.method_5447(slot, there);
            left -= put;
        }
        for (slot = 0; slot < into.method_5439() && left > 0; ++slot) {
            class_1799 part;
            if (!into.method_5438(slot).method_7960() || !into.method_5437(slot, part = stack.method_46651(1))) continue;
            int put = Math.min(Math.min(stack.method_7914(), into.method_5444()), left);
            into.method_5447(slot, stack.method_46651(put));
            left -= put;
        }
        return left;
    }
}

