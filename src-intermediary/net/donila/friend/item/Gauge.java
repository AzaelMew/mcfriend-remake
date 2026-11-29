/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.item;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.donila.friend.debug.JumpTest;
import net.donila.friend.debug.SpeedTest;
import net.donila.friend.entity.WalkerEntity;
import net.donila.friend.move.Terrain;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1271;
import net.minecraft.class_1657;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1838;
import net.minecraft.class_1922;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2382;
import net.minecraft.class_2561;
import net.minecraft.class_3222;

public class Gauge
extends class_1792 {
    private static final Map<UUID, class_2338> STARTS = new HashMap<UUID, class_2338>();
    private static final Map<UUID, class_2338> FINISHES = new HashMap<UUID, class_2338>();

    public Gauge(class_1792.class_1793 properties) {
        super(properties);
    }

    public class_1269 method_7884(class_1838 context) {
        if (context.method_8045().field_9236) {
            return class_1269.field_5812;
        }
        class_1657 class_16572 = context.method_8036();
        if (!(class_16572 instanceof class_3222)) {
            return class_1269.field_5811;
        }
        class_3222 player = (class_3222)class_16572;
        class_2338 spot = Terrain.footing((class_1922)context.method_8045(), context.method_8037().method_10093(context.method_8038()), 1.8);
        return player.method_5715() ? this.begin(player) : this.mark((class_1657)player, spot);
    }

    private class_1269 mark(class_1657 player, class_2338 spot) {
        UUID id = player.method_5667();
        if (STARTS.get(id) == null) {
            STARTS.put(id, spot);
            FINISHES.remove(id);
            Gauge.say(player, "Старт: " + spot.method_23854() + ". Теперь ткни в конец");
            return class_1269.field_21466;
        }
        if (FINISHES.get(id) == null) {
            FINISHES.put(id, spot);
            double length = Math.sqrt(STARTS.get(id).method_10262((class_2382)spot));
            Gauge.say(player, "Финиш: " + spot.method_23854() + ", длина " + String.format("%.0f", length) + " бл. Шифт — поехали");
            return class_1269.field_21466;
        }
        STARTS.put(id, spot);
        FINISHES.remove(id);
        Gauge.say(player, "Начинаю заново. Старт: " + spot.method_23854());
        return class_1269.field_21466;
    }

    private class_1269 begin(class_3222 player) {
        if (SpeedTest.running()) {
            SpeedTest.stop();
            Gauge.say((class_1657)player, "Прежний замер оборван");
            return class_1269.field_21466;
        }
        class_2338 start = STARTS.get(player.method_5667());
        class_2338 finish = FINISHES.get(player.method_5667());
        if (start == null || finish == null) {
            Gauge.say((class_1657)player, "Нужны обе точки: ткни в начало, потом в конец");
            return class_1269.field_5814;
        }
        SpeedTest.start(player, start, finish);
        return class_1269.field_21466;
    }

    public class_1271<class_1799> method_7836(class_1937 level, class_1657 player, class_1268 hand) {
        class_1799 held = player.method_5998(hand);
        if (level.field_9236 || !(player instanceof class_3222)) {
            return class_1271.method_22427((Object)held);
        }
        class_3222 server = (class_3222)player;
        if (player.method_5715()) {
            WalkerEntity.tracing = !WalkerEntity.tracing;
            Gauge.say(player, WalkerEntity.tracing ? "След включён — теперь каждый тик пишется в лог" : "След выключен");
            return class_1271.method_22428((Object)held);
        }
        if (JumpTest.running()) {
            JumpTest.stop();
            Gauge.say(player, "Прежний замер прыжка оборван");
            return class_1271.method_22428((Object)held);
        }
        class_2338 start = STARTS.get(player.method_5667());
        class_2338 line = FINISHES.get(player.method_5667());
        if (start == null || line == null) {
            Gauge.say(player, "Нужны обе точки: начало разбега и черта, с которой прыгать");
            return class_1271.method_22431((Object)held);
        }
        JumpTest.start(server, start, line);
        return class_1271.method_22428((Object)held);
    }

    private static void say(class_1657 player, String text) {
        player.method_7353((class_2561)class_2561.method_43470((String)("[мерка] " + text)), true);
    }
}

