/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.face;

import net.donila.friend.face.Aim;
import net.minecraft.class_124;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1271;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1838;
import net.minecraft.class_1937;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_5321;

public class EyeWand
extends class_1792 {
    private static volatile class_243 target;
    private static volatile class_5321<class_1937> where;
    private static volatile class_1297 живое;

    public EyeWand(class_1792.class_1793 properties) {
        super(properties);
    }

    public static class_243 target(class_1937 level) {
        class_5321<class_1937> мир = where;
        if (мир == null || !мир.equals((Object)level.method_27983())) {
            return null;
        }
        class_1297 кто = живое;
        if (кто != null) {
            if (кто.method_31481() || кто.method_37908() != level) {
                живое = null;
            } else {
                return кто.method_33571();
            }
        }
        return target;
    }

    public static boolean alive() {
        class_1297 кто = живое;
        return кто != null && !кто.method_31481();
    }

    public static void forget() {
        target = null;
        where = null;
        живое = null;
    }

    public class_1269 method_7884(class_1838 context) {
        class_1937 level = context.method_8045();
        if (level.field_9236) {
            return class_1269.field_5812;
        }
        target = context.method_17698();
        where = level.method_27983();
        живое = null;
        EyeWand.сказать(context.method_8036(), String.format("[глаза] смотрит сюда: %.1f %.1f %.1f", EyeWand.target.field_1352, EyeWand.target.field_1351, EyeWand.target.field_1350));
        return class_1269.field_21466;
    }

    public class_1269 method_7847(class_1799 stack, class_1657 player, class_1309 кто, class_1268 hand) {
        class_1937 level = player.method_37908();
        if (level.field_9236) {
            return class_1269.field_5812;
        }
        живое = кто;
        target = кто.method_33571();
        where = level.method_27983();
        EyeWand.сказать(player, "[глаза] смотрит на " + кто.method_5477().getString() + " — цель живая, плавание слабее");
        return class_1269.field_21466;
    }

    public class_1271<class_1799> method_7836(class_1937 level, class_1657 player, class_1268 hand) {
        if (!level.field_9236) {
            EyeWand.forget();
            EyeWand.сказать(player, "[глаза] отпустил, взгляд снова по ползункам");
        }
        return class_1271.method_29237((Object)player.method_5998(hand), (boolean)level.field_9236);
    }

    private static void сказать(class_1657 кому, String что) {
        if (кому != null) {
            кому.method_7353((class_2561)class_2561.method_43470((String)что).method_27692(class_124.field_1080), true);
        }
    }

    public static float[] aim(class_243 eye, class_243 at, float headYaw, float headPitch, float sweep) {
        return Aim.pupil(eye.field_1352, eye.field_1351, eye.field_1350, at.field_1352, at.field_1351, at.field_1350, headYaw, headPitch, sweep);
    }
}

