/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.item;

import java.util.Comparator;
import java.util.List;
import java.util.concurrent.Executor;
import net.donila.friend.entity.WalkerEntity;
import net.donila.friend.move.Surface;
import net.minecraft.class_1268;
import net.minecraft.class_1271;
import net.minecraft.class_1657;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2561;
import net.minecraft.class_3218;

public class Exit
extends class_1792 {
    private static final double SEARCH = 256.0;

    public Exit(class_1792.class_1793 properties) {
        super(properties);
    }

    public class_1271<class_1799> method_7836(class_1937 level, class_1657 player, class_1268 hand) {
        class_1799 held = player.method_5998(hand);
        if (level.field_9236) {
            return class_1271.method_22427((Object)held);
        }
        List walkers = level.method_18467(WalkerEntity.class, player.method_5829().method_1014(256.0));
        if (walkers.isEmpty()) {
            Exit.say(player, "Ходока рядом нет");
            return class_1271.method_22431((Object)held);
        }
        walkers.sort(Comparator.comparingDouble(arg_0 -> ((class_1657)player).method_5858(arg_0)));
        WalkerEntity walker = (WalkerEntity)((Object)walkers.get(0));
        class_2338 where = walker.method_24515();
        if (Surface.outside((class_3218)level, where)) {
            Exit.say(player, "Он и так под открытым небом");
            return class_1271.method_22431((Object)held);
        }
        Surface.Exit exit = Surface.near((class_3218)level, where);
        if (exit != null) {
            Exit.go(walker, player, where, exit);
            return class_1271.method_22427((Object)held);
        }
        Exit.say(player, "Рядом выхода нет — ищу сушу по карте мира…");
        Surface.farLater((class_3218)level, where).thenAcceptAsync(far -> {
            if (!walker.method_5805() || player.method_31481()) {
                return;
            }
            if (far == null) {
                Exit.say(player, "Выхода наверх не нашёл даже по карте мира — вокруг вода");
                return;
            }
            Exit.go(walker, player, where, far);
        }, (Executor)((class_3218)level).method_8503());
        return class_1271.method_22427((Object)held);
    }

    private static void go(WalkerEntity walker, class_1657 player, class_2338 where, Surface.Exit exit) {
        class_2338 top = exit.feet();
        walker.sendTo(top, player);
        Exit.say(player, "Наверх, до " + top.method_23854() + " (" + (top.method_10264() - where.method_10264()) + " блоков вверх, " + exit.how() + ")");
    }

    private static void say(class_1657 player, String text) {
        player.method_7353((class_2561)class_2561.method_43470((String)("[выход] " + text)), true);
    }
}

