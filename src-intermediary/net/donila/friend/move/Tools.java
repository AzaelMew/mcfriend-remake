/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.move;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Predicate;
import net.donila.friend.move.Breaking;
import net.minecraft.class_1263;
import net.minecraft.class_1799;
import net.minecraft.class_2680;

public final class Tools {
    public static final Tools BARE = new Tools(List.of(), 0.0);
    private final List<class_1799> kit;
    private final double efficiency;
    private final Map<class_2680, class_1799> memory = new ConcurrentHashMap<class_2680, class_1799>();

    private Tools(List<class_1799> kit, double efficiency) {
        this.kit = kit;
        this.efficiency = efficiency;
    }

    public static Tools of(class_1799 hand, class_1263 bag, double efficiency) {
        ArrayList<class_1799> kit = new ArrayList<class_1799>();
        Tools.add(kit, hand);
        if (bag != null) {
            for (int slot = 0; slot < bag.method_5439(); ++slot) {
                Tools.add(kit, bag.method_5438(slot));
            }
        }
        return new Tools(List.copyOf(kit), efficiency);
    }

    public static Tools of(class_1799 hand, class_1263 bag, double efficiency, Predicate<class_1799> можно) {
        ArrayList<class_1799> kit = new ArrayList<class_1799>();
        if (можно.test(hand)) {
            Tools.add(kit, hand);
        }
        if (bag != null) {
            for (int slot = 0; slot < bag.method_5439(); ++slot) {
                class_1799 stack = bag.method_5438(slot);
                if (!можно.test(stack)) continue;
                Tools.add(kit, stack);
            }
        }
        return new Tools(List.copyOf(kit), efficiency);
    }

    public static Tools of(List<class_1799> stacks, double efficiency) {
        ArrayList<class_1799> kit = new ArrayList<class_1799>();
        for (class_1799 stack : stacks) {
            Tools.add(kit, stack);
        }
        return new Tools(List.copyOf(kit), efficiency);
    }

    private static void add(List<class_1799> kit, class_1799 stack) {
        if (stack == null || stack.method_7960()) {
            return;
        }
        for (class_1799 had : kit) {
            if (!class_1799.method_31577((class_1799)had, (class_1799)stack)) continue;
            return;
        }
        kit.add(stack.method_7972());
    }

    public class_1799 best(class_2680 state) {
        if (this.kit.isEmpty()) {
            return class_1799.field_8037;
        }
        class_1799 known = this.memory.get(state);
        if (known != null) {
            return known;
        }
        class_1799 pick = class_1799.field_8037;
        double cheapest = Breaking.perHardness(state, class_1799.field_8037, this.efficiency, 1.0, true);
        boolean добыча = Breaking.сДобычей(state, class_1799.field_8037);
        for (class_1799 stack : this.kit) {
            double price = Breaking.perHardness(state, stack, this.efficiency, 1.0, true);
            boolean сДобычей = Breaking.сДобычей(state, stack);
            if (!Breaking.лучшеДляДобычи(сДобычей, price, добыча, cheapest)) continue;
            cheapest = price;
            pick = stack;
            добыча = сДобычей;
        }
        this.memory.put(state, pick);
        return pick;
    }

    public boolean isEmpty() {
        return this.kit.isEmpty();
    }

    public int size() {
        return this.kit.size();
    }

    public String toString() {
        if (this.kit.isEmpty()) {
            return "набор пуст";
        }
        StringBuilder sb = new StringBuilder("набор из " + this.kit.size() + ": ");
        for (int i = 0; i < this.kit.size(); ++i) {
            sb.append(i == 0 ? "" : ", ").append(this.kit.get(i).method_7909());
        }
        return sb.toString();
    }
}

