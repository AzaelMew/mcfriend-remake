/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.home;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.donila.friend.entity.ModEntities;
import net.donila.friend.home.BoryaBed;
import net.donila.friend.home.BoryaBeds;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.class_1309;
import net.minecraft.class_2338;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_8710;
import net.minecraft.server.MinecraftServer;

public final class BoryaBedSync {
    private static final int КАЖДЫЕ = 20;
    private static final Map<UUID, long[]> ПОСЛАНО = new HashMap<UUID, long[]>();

    private BoryaBedSync() {
    }

    public static void тик(MinecraftServer server) {
        if (server.method_3780() % 20 != 0) {
            return;
        }
        for (class_3218 мир : server.method_3738()) {
            List игроки = мир.method_18456();
            if (игроки.isEmpty()) continue;
            long[] кровати = BoryaBedSync.кровати(мир);
            for (class_3222 игрок : игроки) {
                if (Arrays.equals(ПОСЛАНО.get(игрок.method_5667()), кровати) || !ServerPlayNetworking.canSend((class_3222)игрок, BoryaBeds.TYPE)) continue;
                ServerPlayNetworking.send((class_3222)игрок, (class_8710)new BoryaBeds(кровати));
                ПОСЛАНО.put(игрок.method_5667(), кровати);
            }
        }
    }

    public static void забыть(class_3222 игрок) {
        ПОСЛАНО.remove(игрок.method_5667());
    }

    public static long[] кровати(class_3218 мир) {
        return мир.method_18198(ModEntities.BORYA, class_1309::method_5805).stream().map(боря -> боря.кровать().где()).filter(где -> где != null && мир.method_8477(где) && BoryaBed.изголовье(мир, где)).mapToLong(class_2338::method_10063).sorted().distinct().toArray();
    }
}

