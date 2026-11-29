/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.food;

import net.minecraft.class_1263;
import net.minecraft.class_1799;
import net.minecraft.class_4174;
import net.minecraft.class_9334;

public final class Food {
    public static final double SCALE = 2.0;

    private Food() {
    }

    public static boolean edible(class_1799 stack) {
        return !stack.method_7960() && stack.method_57826(class_9334.field_50075);
    }

    public static double restores(class_1799 stack) {
        class_4174 food = (class_4174)stack.method_57824(class_9334.field_50075);
        return food == null ? 0.0 : (double)food.comp_2491() / 2.0;
    }

    public static class_1799 best(class_1263 bag, double room) {
        class_1799 best = class_1799.field_8037;
        double most = 0.0;
        if (bag == null || room <= 0.0) {
            return best;
        }
        for (int slot = 0; slot < bag.method_5439(); ++slot) {
            double gives;
            class_1799 stack = bag.method_5438(slot);
            if (!Food.edible(stack) || !((gives = Food.restores(stack)) <= room) || !(gives > most)) continue;
            most = gives;
            best = stack;
        }
        return best;
    }

    public static class_1799 modest(class_1263 bag, double room) {
        class_1799 best = class_1799.field_8037;
        double least = Double.MAX_VALUE;
        if (bag == null || room <= 0.0) {
            return best;
        }
        for (int slot = 0; slot < bag.method_5439(); ++slot) {
            double gives;
            class_1799 stack = bag.method_5438(slot);
            if (!Food.edible(stack) || !((gives = Food.restores(stack)) <= room) || !(gives < least)) continue;
            least = gives;
            best = stack;
        }
        return best;
    }

    public static class_1799 smallest(class_1263 bag) {
        class_1799 best = class_1799.field_8037;
        double least = Double.MAX_VALUE;
        if (bag == null) {
            return best;
        }
        for (int slot = 0; slot < bag.method_5439(); ++slot) {
            double gives;
            class_1799 stack = bag.method_5438(slot);
            if (!Food.edible(stack) || !((gives = Food.restores(stack)) < least)) continue;
            least = gives;
            best = stack;
        }
        return best;
    }

    public static int chewTicks(class_1799 stack) {
        class_4174 food = (class_4174)stack.method_57824(class_9334.field_50075);
        if (food == null) {
            return 0;
        }
        return Math.max(1, Math.round(food.comp_2494() * 20.0f));
    }

    public static double eat(class_1263 bag, class_1799 stack) {
        if (bag == null || !Food.edible(stack)) {
            return 0.0;
        }
        double gives = Food.restores(stack);
        stack.method_7934(1);
        for (int slot = 0; slot < bag.method_5439(); ++slot) {
            if (bag.method_5438(slot) != stack || !stack.method_7960()) continue;
            bag.method_5447(slot, class_1799.field_8037);
            break;
        }
        bag.method_5431();
        return gives;
    }
}

