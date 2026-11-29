/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.drop;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import java.util.function.UnaryOperator;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1542;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_238;
import net.minecraft.class_3417;
import net.minecraft.class_3419;

public final class Drops {
    public static final Predicate<class_1542> ЛЮБОЕ = dropped -> true;
    public static final Predicate<class_1542> ОТЛЕЖАВШЕЕСЯ = dropped -> !dropped.method_6977();

    private Drops() {
    }

    public static List<Taken> gather(class_1309 who, class_238 where, UnaryOperator<class_1799> into, Predicate<class_1542> wanted) {
        ArrayList<Taken> took = new ArrayList<Taken>();
        for (class_1542 dropped : who.method_37908().method_18467(class_1542.class, where)) {
            class_1657 thrower;
            class_1799 left;
            class_1799 lying;
            int had;
            int taken;
            if (!dropped.method_5805() || !wanted.test(dropped) || (taken = (had = (lying = dropped.method_6983()).method_7947()) - (left = (class_1799)into.apply(lying)).method_7947()) <= 0) continue;
            who.method_6103((class_1297)dropped, taken);
            if (left.method_7960()) {
                dropped.method_31472();
            } else {
                dropped.method_6979(left);
            }
            Drops.pop(who);
            class_1297 class_12972 = dropped.method_24921();
            took.add(new Taken(lying.method_46651(taken), class_12972 instanceof class_1657 ? (thrower = (class_1657)class_12972) : null, dropped.method_6985()));
        }
        return took;
    }

    private static void pop(class_1309 who) {
        float pitch = ((who.method_59922().method_43057() - who.method_59922().method_43057()) * 0.7f + 1.0f) * 2.0f;
        who.method_37908().method_43128(null, who.method_23317(), who.method_23318(), who.method_23321(), class_3417.field_15197, class_3419.field_15254, 0.2f, pitch);
    }

    public static Predicate<class_1542> notFrom(class_1297 who) {
        return dropped -> dropped.method_24921() != who;
    }

    public record Taken(class_1799 what, class_1657 from, int возраст) {
    }
}

