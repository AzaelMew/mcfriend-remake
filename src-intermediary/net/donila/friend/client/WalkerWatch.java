/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.client;

import net.donila.friend.McFriend;
import net.donila.friend.entity.WalkerEntity;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1297;
import net.minecraft.class_243;
import net.minecraft.class_310;

@Environment(value=EnvType.CLIENT)
public final class WalkerWatch {
    private static final double STALL = 0.45;
    private static final double LEAP = 1.8;
    private static final double MOVING = 0.02;
    private static final int MEMORY = 10;
    private static final double[] recent = new double[10];
    private static class_243 previous;
    private static int filled;
    private static int at;
    private static int hiccups;
    private static long windowBegan;

    private WalkerWatch() {
    }

    public static void tick(class_310 client) {
        double average;
        if (client.field_1687 == null) {
            previous = null;
            return;
        }
        WalkerEntity walker = null;
        for (class_1297 entity : client.field_1687.method_18112()) {
            WalkerEntity found;
            if (!(entity instanceof WalkerEntity)) continue;
            walker = found = (WalkerEntity)entity;
            break;
        }
        if (walker == null) {
            previous = null;
            return;
        }
        class_243 now = walker.method_19538();
        if (previous == null) {
            previous = now;
            windowBegan = System.nanoTime();
            return;
        }
        double step = Math.sqrt((now.field_1352 - WalkerWatch.previous.field_1352) * (now.field_1352 - WalkerWatch.previous.field_1352) + (now.field_1350 - WalkerWatch.previous.field_1350) * (now.field_1350 - WalkerWatch.previous.field_1350));
        previous = now;
        double sum = 0.0;
        for (int i = 0; i < filled; ++i) {
            sum += recent[i];
        }
        double d = average = filled == 0 ? 0.0 : sum / (double)filled;
        if (average > 0.02 && step > 0.0) {
            if (step < average * 0.45) {
                ++hiccups;
                McFriend.LOGGER.warn("У КЛИЕНТА ЗАМИНКА: шаг {} при обычных {}", (Object)String.format("%.4f", step), (Object)String.format("%.4f", average));
            } else if (step > average * 1.8) {
                ++hiccups;
                McFriend.LOGGER.warn("У КЛИЕНТА РЫВОК ВДОГОНКУ: шаг {} при обычных {}", (Object)String.format("%.4f", step), (Object)String.format("%.4f", average));
            }
        }
        WalkerWatch.recent[WalkerWatch.at] = step;
        at = (at + 1) % 10;
        filled = Math.min(filled + 1, 10);
        long now_ns = System.nanoTime();
        if (now_ns - windowBegan >= 60000000000L) {
            if (hiccups > 0) {
                McFriend.LOGGER.warn("ЗА МИНУТУ у клиента: рывков {}", (Object)hiccups);
            }
            windowBegan = now_ns;
            hiccups = 0;
        }
    }
}

