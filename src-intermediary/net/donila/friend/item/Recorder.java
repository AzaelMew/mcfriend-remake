/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.item;

import net.donila.friend.McFriend;
import net.donila.friend.debug.TraceMode;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1271;
import net.minecraft.class_1657;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1838;
import net.minecraft.class_1937;
import net.minecraft.class_2561;
import net.minecraft.class_3222;
import net.minecraft.class_8710;

public class Recorder
extends class_1792 {
    private static boolean writing;

    public Recorder(class_1792.class_1793 properties) {
        super(properties);
    }

    public class_1271<class_1799> method_7836(class_1937 level, class_1657 player, class_1268 hand) {
        class_1799 held = player.method_5998(hand);
        if (!level.field_9236) {
            Recorder.toggle(player);
        }
        return class_1271.method_22427((Object)held);
    }

    public class_1269 method_7884(class_1838 context) {
        class_1657 player = context.method_8036();
        if (!context.method_8045().field_9236 && player != null) {
            Recorder.toggle(player);
        }
        return class_1269.field_5812;
    }

    private static void toggle(class_1657 player) {
        writing = !writing;
        String line = writing ? "самописец: пишу каждый тик — иди и прыгай" : "самописец: остановлен, итог в логе";
        McFriend.LOGGER.info(line);
        player.method_7353((class_2561)class_2561.method_43470((String)line), true);
        if (player instanceof class_3222) {
            class_3222 server = (class_3222)player;
            ServerPlayNetworking.send((class_3222)server, (class_8710)new TraceMode(writing));
        }
    }
}

