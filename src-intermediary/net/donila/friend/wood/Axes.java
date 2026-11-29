/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.wood;

import net.donila.friend.entity.WalkerEntity;
import net.donila.friend.item.Чары;
import net.donila.friend.skills.OpenSkills;
import net.minecraft.class_1743;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1831;
import net.minecraft.class_1834;
import net.minecraft.class_2246;

public final class Axes {
    private Axes() {
    }

    public static int ступень(class_1799 чем) {
        class_1792 class_17922;
        if (чем.method_7960() || !(чем.method_7909() instanceof class_1743) || !((class_17922 = чем.method_7909()) instanceof class_1831)) {
            return 0;
        }
        class_1831 t = (class_1831)class_17922;
        if (t.method_8022() == class_1834.field_8922) {
            return 1;
        }
        if (t.method_8022() == class_1834.field_8927 || t.method_8022() == class_1834.field_8929) {
            return 2;
        }
        if (t.method_8022() == class_1834.field_8923) {
            return 3;
        }
        if (t.method_8022() == class_1834.field_8930) {
            return 4;
        }
        return 5;
    }

    public static int умеет() {
        return OpenSkills.инструменты();
    }

    public static boolean годится(class_1799 чем) {
        int с = Axes.ступень(чем);
        return с > 0 && с <= Axes.умеет();
    }

    public static double скорость(class_1799 топор) {
        double с = топор.method_7924(class_2246.field_10431.method_9564());
        return с > 1.0 ? с + Чары.эффективность(топор) : с;
    }

    public static int ранг(class_1799 топор) {
        if (Axes.ступень(топор) == 0) {
            return 0;
        }
        int быстрота = (int)Math.min(499L, Math.round(Axes.скорость(топор) * 10.0));
        return (Axes.золотой(топор) ? 1 : 500) + быстрота;
    }

    private static boolean золотой(class_1799 топор) {
        class_1831 t;
        class_1792 class_17922 = топор.method_7909();
        return class_17922 instanceof class_1831 && (t = (class_1831)class_17922).method_8022() == class_1834.field_8929;
    }

    public static class_1799 лучший(WalkerEntity who) {
        class_1799 лучший = Axes.годится(who.method_6047()) ? who.method_6047() : class_1799.field_8037;
        for (int i = 0; i < who.bag().method_5439(); ++i) {
            class_1799 s = who.bag().method_5438(i);
            if (!Axes.годится(s) || Axes.ранг(s) <= Axes.ранг(лучший)) continue;
            лучший = s;
        }
        return лучший;
    }

    public static int ступеньУ(WalkerEntity who) {
        int с = Axes.годится(who.method_6047()) ? Axes.ступень(who.method_6047()) : 0;
        for (int i = 0; i < who.bag().method_5439(); ++i) {
            class_1799 s = who.bag().method_5438(i);
            if (!Axes.годится(s)) continue;
            с = Math.max(с, Axes.ступень(s));
        }
        return с;
    }

    public static int сколько(int ступень, int выбрано) {
        if (ступень >= 4) {
            boolean можно = выбрано == 16 || выбрано == 32 || выбрано == 64 || ступень >= 5 && выбрано == 128;
            return можно ? выбрано : 32;
        }
        return ступень >= 2 ? 32 : 16;
    }
}

