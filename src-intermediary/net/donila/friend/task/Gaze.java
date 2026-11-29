/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.task;

import net.donila.friend.entity.BoryaEntity;
import net.donila.friend.entity.WalkerEntity;
import net.minecraft.class_1297;
import net.minecraft.class_1308;
import net.minecraft.class_243;
import net.minecraft.class_3532;
import net.minecraft.class_4050;

public final class Gaze {
    public static final float HEAD_SLACK = 10.0f;
    static final float BODY_STEP = 9.0f;
    public static boolean ТЕЛО_У_НОГ = true;
    static final double ТА_ЖЕ_ТОЧКА = 1.0E-4;

    private Gaze() {
    }

    public static double вбокДо(class_1308 who, class_243 point) {
        double dz;
        double dx = point.field_1352 - who.method_23317();
        if (dx * dx + (dz = point.field_1350 - who.method_23321()) * dz < 1.0E-6) {
            return 0.0;
        }
        float надо = (float)(class_3532.method_15349((double)dz, (double)dx) * 57.29577951308232) - 90.0f;
        return Math.abs(class_3532.method_15393((float)(надо - who.method_5791())));
    }

    public static void глазами(BoryaEntity who, class_243 point) {
        class_243 было = who.eyes().точка();
        if (было == null || было.method_1025(point) > 1.0E-4) {
            who.eyes().смотреть(point, false);
        }
    }

    public static class_243 вПределахЗрачков(BoryaEntity who, class_243 point) {
        class_243 глаза = who.method_33571();
        double dx = point.field_1352 - глаза.field_1352;
        double dz = point.field_1350 - глаза.field_1350;
        double даль = Math.hypot(dx, dz);
        if (даль < 0.001) {
            return point;
        }
        float надо = (float)(class_3532.method_15349((double)dz, (double)dx) * 57.29577951308232) - 90.0f;
        float мимо = class_3532.method_15393((float)(надо - who.method_5791()));
        float ход = who.eyes().ходЗрачков() * 0.9f;
        if (Math.abs(мимо) <= ход) {
            return point;
        }
        double поворот = Math.toRadians(who.method_5791() + Math.copySign(ход, мимо));
        return new class_243(глаза.field_1352 - Math.sin(поворот) * даль, point.field_1351, глаза.field_1350 + Math.cos(поворот) * даль);
    }

    public static void глазами(BoryaEntity who, class_1297 кто) {
        if (who.eyes().кто() != кто) {
            who.eyes().смотреть(кто);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static void отпустить(BoryaEntity who, Object куда) {
        boolean bl;
        if (куда == null) {
            return;
        }
        class_243 глаза = who.eyes().точка();
        if (куда instanceof class_1297) {
            class_1297 кто = (class_1297)куда;
            if (who.eyes().кто() != кто) return;
            bl = true;
        } else {
            if (!(куда instanceof class_243)) return;
            class_243 точка = (class_243)куда;
            if (глаза == null) return;
            if (!(глаза.method_1025(точка) <= 1.0E-4)) return;
            bl = true;
        }
        boolean наш = bl;
        if (!наш) return;
        who.eyes().отпустить();
    }

    public static void at(class_1308 who, class_243 point) {
        BoryaEntity боря;
        WalkerEntity ходок;
        if (who.method_41328(class_4050.field_18078)) {
            return;
        }
        who.method_5988().method_20248(point.field_1352, point.field_1351, point.field_1350);
        double dx = point.field_1352 - who.method_23317();
        double dz = point.field_1350 - who.method_23321();
        if (dx * dx + dz * dz < 1.0E-4) {
            return;
        }
        float want = (float)(class_3532.method_15349((double)dz, (double)dx) * 57.29577951308232) - 90.0f;
        float off = class_3532.method_15393((float)(want - who.field_6283));
        float reach = (float)who.method_5986() - 10.0f;
        if (Math.abs(off) <= reach) {
            return;
        }
        if (ТЕЛО_У_НОГ && who instanceof WalkerEntity && (ходок = (WalkerEntity)who).ногиВедутТело()) {
            return;
        }
        if (who instanceof BoryaEntity && (боря = (BoryaEntity)who).бежитОтЗлого()) {
            return;
        }
        float turn = class_3532.method_15363((float)(off - Math.copySign(reach, off)), (float)-9.0f, (float)9.0f);
        float yaw = who.field_6283 + turn;
        who.method_5636(yaw);
        who.method_36456(yaw);
    }
}

