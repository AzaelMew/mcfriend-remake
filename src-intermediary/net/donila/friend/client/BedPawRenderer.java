/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.client;

import net.donila.friend.McFriend;
import net.donila.friend.home.BoryaBeds;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.minecraft.class_1920;
import net.minecraft.class_1921;
import net.minecraft.class_2244;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2374;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_2742;
import net.minecraft.class_2769;
import net.minecraft.class_2960;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_4608;
import net.minecraft.class_638;
import net.minecraft.class_761;

@Environment(value=EnvType.CLIENT)
public final class BedPawRenderer {
    private static final class_2960 ЛАПКА = McFriend.id("textures/block/borya_paw.png");
    private static final float ПИКСЕЛЬ = 0.015625f;
    static final float ШИРЕ = 0.375f;
    static final float ДЛИНЕ = 0.328125f;
    static final float ОТ_ИЗГОЛОВЬЯ = 0.1015625f;
    static final float ВЫСОТА = 0.5665f;
    private static final double ВИДНО = 48.0;
    private static long[] кровати = new long[0];

    private BedPawRenderer() {
    }

    public static void accept(BoryaBeds пакет) {
        кровати = пакет.heads();
    }

    public static void forget() {
        кровати = new long[0];
    }

    static float[][] углы(class_2350 смотрит) {
        float кИзголовьюX = смотрит.method_10148();
        float кИзголовьюZ = смотрит.method_10165();
        float поперёкX = -кИзголовьюZ;
        float поперёкZ = кИзголовьюX;
        float[][] текстура = new float[][]{{0.0f, 0.0f}, {1.0f, 0.0f}, {1.0f, 1.0f}, {0.0f, 1.0f}};
        float[][] углы = new float[4][];
        for (int i = 0; i < 4; ++i) {
            float поперёк = (текстура[i][0] - 0.5f) * 0.375f;
            float отИзголовья = 0.1015625f + текстура[i][1] * 0.328125f;
            float x = 0.5f + кИзголовьюX * (0.5f - отИзголовья) + поперёкX * поперёк;
            float z = 0.5f + кИзголовьюZ * (0.5f - отИзголовья) + поперёкZ * поперёк;
            углы[i] = new float[]{x, z, текстура[i][0], текстура[i][1]};
        }
        return углы;
    }

    public static void render(WorldRenderContext context) {
        if (кровати.length == 0) {
            return;
        }
        class_638 мир = context.world();
        class_4597 буферы = context.consumers();
        if (мир == null || буферы == null) {
            return;
        }
        class_243 камера = context.camera().method_19326();
        class_4587 стопка = context.matrixStack();
        class_4588 кисть = null;
        for (long к : кровати) {
            class_2680 s;
            class_2338 где = class_2338.method_10092((long)к);
            if (где.method_19770((class_2374)камера) > 2304.0 || !((s = мир.method_8320(где)).method_26204() instanceof class_2244) || s.method_11654((class_2769)class_2244.field_9967) != class_2742.field_12560) continue;
            if (кисть == null) {
                кисть = буферы.getBuffer(class_1921.method_23578((class_2960)ЛАПКА));
            }
            int свет = class_761.method_23794((class_1920)мир, (class_2338)где);
            стопка.method_22903();
            стопка.method_22904((double)где.method_10263() - камера.field_1352, (double)где.method_10264() - камера.field_1351, (double)где.method_10260() - камера.field_1350);
            class_4587.class_4665 поза = стопка.method_23760();
            for (float[] у : BedPawRenderer.углы((class_2350)s.method_11654((class_2769)class_2244.field_11177))) {
                кисть.method_56824(поза, у[0], 0.5665f, у[1]).method_1336(255, 255, 255, 255).method_22913(у[2], у[3]).method_22922(class_4608.field_21444).method_60803(свет).method_60831(поза, 0.0f, 1.0f, 0.0f);
            }
            стопка.method_22909();
        }
    }
}

