/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.face;

import net.donila.friend.face.Clip;
import net.minecraft.class_243;
import net.minecraft.class_2487;

public record Face(float pupilX, float pupilY, float pupilW, float pupilH, boolean aiming, float aimX, float aimY, float aimZ, float leftUp, float leftUpTilt, float leftDown, float leftDownTilt, float rightUp, float rightUpTilt, float rightDown, float rightDownTilt, float eyeW, float eyeH, float gap, float band, float bump, float flare, float flareH, float reach, boolean lensPupil, float lensPad, float sweep, float eyeSpeed, float pupilTime, float lidTime, float glintFrom, float glintSize, float glintX, float glintY, float glintSecond, boolean alive, float sway, float swayAlive, float swayWait, float swayPause, float swaySpeed, boolean swaySmooth, int trick, int trickId, float trickHold, float hurtBack, boolean rimPupil, boolean rimWhole, float spread, float lift, float ahead, float thick, int blink) {
    public static final long BLINK_MILLIS = 233L;
    public static final float BLINK_DEPTH = 96.0f;
    public static final Face CALM = new Face(0.0f, 0.0f, 231.0f, 248.0f, false, 0.0f, 0.0f, 0.0f, 6.0f, 0.0f, 4.0f, 0.0f, 6.0f, 0.0f, 4.0f, 0.0f, 320.5f, 503.5f, 270.5f, 244.5f, 0.0f, 0.64f, 276.5f, 1.0f, true, 0.0f, 1.5f, 500.0f, 0.03f, 0.07f, 240.0f, 22.0f, -0.45f, -0.45f, 45.0f, false, 5.0f, 35.0f, 1.2f, 0.5f, 40.0f, false, 0, 0, 0.35f, 3.0f, true, true, 8.0f, -0.95f, -0.83f, 0.89f, 0);
    public static final double HEAD_PIVOT = 1.501;
    public static final float FACE_MID_Y = -4.0f;

    public float leftUpWith(float blinkAmount) {
        return Math.min(100.0f, this.leftUp + blinkAmount);
    }

    public float rightUpWith(float blinkAmount) {
        return Math.min(100.0f, this.rightUp + blinkAmount);
    }

    public Face withBlink(int id) {
        return new Face(this.pupilX, this.pupilY, this.pupilW, this.pupilH, this.aiming, this.aimX, this.aimY, this.aimZ, this.leftUp, this.leftUpTilt, this.leftDown, this.leftDownTilt, this.rightUp, this.rightUpTilt, this.rightDown, this.rightDownTilt, this.eyeW, this.eyeH, this.gap, this.band, this.bump, this.flare, this.flareH, this.reach, this.lensPupil, this.lensPad, this.sweep, this.eyeSpeed, this.pupilTime, this.lidTime, this.glintFrom, this.glintSize, this.glintX, this.glintY, this.glintSecond, this.alive, this.sway, this.swayAlive, this.swayWait, this.swayPause, this.swaySpeed, this.swaySmooth, this.trick, this.trickId, this.trickHold, this.hurtBack, this.rimPupil, this.rimWhole, this.spread, this.lift, this.ahead, this.thick, id);
    }

    public Face withUpperLidsPlus(float ниже) {
        return ниже <= 0.0f ? this : this.withUpperLids(Math.min(100.0f, this.leftUp + ниже), Math.min(100.0f, this.rightUp + ниже));
    }

    public Face withUpperLids(float левое, float правое) {
        if (this.leftUp == левое && this.rightUp == правое) {
            return this;
        }
        return new Face(this.pupilX, this.pupilY, this.pupilW, this.pupilH, this.aiming, this.aimX, this.aimY, this.aimZ, левое, this.leftUpTilt, this.leftDown, this.leftDownTilt, правое, this.rightUpTilt, this.rightDown, this.rightDownTilt, this.eyeW, this.eyeH, this.gap, this.band, this.bump, this.flare, this.flareH, this.reach, this.lensPupil, this.lensPad, this.sweep, this.eyeSpeed, this.pupilTime, this.lidTime, this.glintFrom, this.glintSize, this.glintX, this.glintY, this.glintSecond, this.alive, this.sway, this.swayAlive, this.swayWait, this.swayPause, this.swaySpeed, this.swaySmooth, this.trick, this.trickId, this.trickHold, this.hurtBack, this.rimPupil, this.rimWhole, this.spread, this.lift, this.ahead, this.thick, this.blink);
    }

    public Face withUpperLids(float сколько) {
        if (this.leftUp == сколько && this.rightUp == сколько) {
            return this;
        }
        return new Face(this.pupilX, this.pupilY, this.pupilW, this.pupilH, this.aiming, this.aimX, this.aimY, this.aimZ, сколько, this.leftUpTilt, this.leftDown, this.leftDownTilt, сколько, this.rightUpTilt, this.rightDown, this.rightDownTilt, this.eyeW, this.eyeH, this.gap, this.band, this.bump, this.flare, this.flareH, this.reach, this.lensPupil, this.lensPad, this.sweep, this.eyeSpeed, this.pupilTime, this.lidTime, this.glintFrom, this.glintSize, this.glintX, this.glintY, this.glintSecond, this.alive, this.sway, this.swayAlive, this.swayWait, this.swayPause, this.swaySpeed, this.swaySmooth, this.trick, this.trickId, this.trickHold, this.hurtBack, this.rimPupil, this.rimWhole, this.spread, this.lift, this.ahead, this.thick, this.blink);
    }

    public Face withTrick(int какая, int номер, float держит) {
        if (какая == this.trick && номер == this.trickId && держит == this.trickHold) {
            return this;
        }
        return new Face(this.pupilX, this.pupilY, this.pupilW, this.pupilH, this.aiming, this.aimX, this.aimY, this.aimZ, this.leftUp, this.leftUpTilt, this.leftDown, this.leftDownTilt, this.rightUp, this.rightUpTilt, this.rightDown, this.rightDownTilt, this.eyeW, this.eyeH, this.gap, this.band, this.bump, this.flare, this.flareH, this.reach, this.lensPupil, this.lensPad, this.sweep, this.eyeSpeed, this.pupilTime, this.lidTime, this.glintFrom, this.glintSize, this.glintX, this.glintY, this.glintSecond, this.alive, this.sway, this.swayAlive, this.swayWait, this.swayPause, this.swaySpeed, this.swaySmooth, какая, номер, держит, this.hurtBack, this.rimPupil, this.rimWhole, this.spread, this.lift, this.ahead, this.thick, this.blink);
    }

    public Face withTrick(int какая, int номер) {
        if (какая == this.trick && номер == this.trickId) {
            return this;
        }
        return new Face(this.pupilX, this.pupilY, this.pupilW, this.pupilH, this.aiming, this.aimX, this.aimY, this.aimZ, this.leftUp, this.leftUpTilt, this.leftDown, this.leftDownTilt, this.rightUp, this.rightUpTilt, this.rightDown, this.rightDownTilt, this.eyeW, this.eyeH, this.gap, this.band, this.bump, this.flare, this.flareH, this.reach, this.lensPupil, this.lensPad, this.sweep, this.eyeSpeed, this.pupilTime, this.lidTime, this.glintFrom, this.glintSize, this.glintX, this.glintY, this.glintSecond, this.alive, this.sway, this.swayAlive, this.swayWait, this.swayPause, this.swaySpeed, this.swaySmooth, какая, номер, this.trickHold, this.hurtBack, this.rimPupil, this.rimWhole, this.spread, this.lift, this.ahead, this.thick, this.blink);
    }

    public Face looking(class_243 at, boolean живая) {
        return new Face(this.pupilX, this.pupilY, this.pupilW, this.pupilH, true, (float)at.field_1352, (float)at.field_1351, (float)at.field_1350, this.leftUp, this.leftUpTilt, this.leftDown, this.leftDownTilt, this.rightUp, this.rightUpTilt, this.rightDown, this.rightDownTilt, this.eyeW, this.eyeH, this.gap, this.band, this.bump, this.flare, this.flareH, this.reach, this.lensPupil, this.lensPad, this.sweep, this.eyeSpeed, this.pupilTime, this.lidTime, this.glintFrom, this.glintSize, this.glintX, this.glintY, this.glintSecond, живая, this.sway, this.swayAlive, this.swayWait, this.swayPause, this.swaySpeed, this.swaySmooth, this.trick, this.trickId, this.trickHold, this.hurtBack, this.rimPupil, this.rimWhole, this.spread, this.lift, this.ahead, this.thick, this.blink);
    }

    public Clip.Rect eye(boolean left) {
        return Clip.eye(left, this.eyeW, this.eyeH, this.gap);
    }

    public double eyeSideX(boolean left) {
        return (this.eye(left).midX() - 450.0) * this.вКлетку() / 16.0;
    }

    public double eyeSideY(boolean left) {
        return -((this.eye(left).midY() - 210.0) * this.вКлетку() + -4.0 - (double)this.lift) / 16.0;
    }

    private double вКлетку() {
        return (double)this.spread / 900.0;
    }

    public float pupilReach() {
        if (this.sweep <= 0.0f) {
            return Float.MAX_VALUE;
        }
        float вЧислах = Math.max(0.0f, (float)(this.eye(true).w() - (double)this.pupilW) / 2.0f);
        return вЧислах / this.sweep;
    }

    public class_2487 save() {
        class_2487 tag = new class_2487();
        tag.method_10548("зх", this.pupilX);
        tag.method_10548("зу", this.pupilY);
        tag.method_10556("целимся", this.aiming);
        tag.method_10548("цх", this.aimX);
        tag.method_10548("цу", this.aimY);
        tag.method_10548("цз", this.aimZ);
        tag.method_10548("зш", this.pupilW);
        tag.method_10548("зв", this.pupilH);
        tag.method_10548("лвв", this.leftUp);
        tag.method_10548("лвн", this.leftUpTilt);
        tag.method_10548("лнв", this.leftDown);
        tag.method_10548("лнн", this.leftDownTilt);
        tag.method_10548("пвв", this.rightUp);
        tag.method_10548("пвн", this.rightUpTilt);
        tag.method_10548("пнв", this.rightDown);
        tag.method_10548("пнн", this.rightDownTilt);
        tag.method_10548("гш", this.eyeW);
        tag.method_10548("гв", this.eyeH);
        tag.method_10548("промежуток", this.gap);
        tag.method_10548("полоса", this.band);
        tag.method_10548("выступ", this.bump);
        tag.method_10548("вылет", this.flare);
        tag.method_10548("вылетВысота", this.flareH);
        tag.method_10548("заход", this.reach);
        tag.method_10556("поЗрачку", this.lensPupil);
        tag.method_10548("запас", this.lensPad);
        tag.method_10548("размах", this.sweep);
        tag.method_10548("скоростьЗрачка", this.eyeSpeed);
        tag.method_10548("размерЗа", this.pupilTime);
        tag.method_10548("векиЗа", this.lidTime);
        tag.method_10548("бликОт", this.glintFrom);
        tag.method_10548("бликРазмер", this.glintSize);
        tag.method_10548("бликХ", this.glintX);
        tag.method_10548("бликУ", this.glintY);
        tag.method_10548("бликВторой", this.glintSecond);
        tag.method_10556("живая", this.alive);
        tag.method_10548("плавРазмах", this.sway);
        tag.method_10548("плавНаЖивом", this.swayAlive);
        tag.method_10548("плавЖдёт", this.swayWait);
        tag.method_10548("плавПауза", this.swayPause);
        tag.method_10548("плавСкорость", this.swaySpeed);
        tag.method_10556("плавРовно", this.swaySmooth);
        tag.method_10569("выходка", this.trick);
        tag.method_10569("выходкаНомер", this.trickId);
        tag.method_10548("выходкаДержит", this.trickHold);
        tag.method_10548("отпускатьЗа", this.hurtBack);
        tag.method_10556("торецЗрачком", this.rimPupil);
        tag.method_10556("торецЦеликом", this.rimWhole);
        tag.method_10548("ширина", this.spread);
        tag.method_10548("выше", this.lift);
        tag.method_10548("вперёд", this.ahead);
        tag.method_10548("толщина", this.thick);
        tag.method_10569("моргание", this.blink);
        return tag;
    }

    public static Face load(class_2487 tag) {
        if (tag == null || tag.method_33133()) {
            return CALM;
        }
        return new Face(Face.get(tag, "зх", Face.CALM.pupilX), Face.get(tag, "зу", Face.CALM.pupilY), Face.get(tag, "зш", Face.CALM.pupilW), Face.get(tag, "зв", Face.CALM.pupilH), tag.method_10545("целимся") && tag.method_10577("целимся"), Face.get(tag, "цх", 0.0f), Face.get(tag, "цу", 0.0f), Face.get(tag, "цз", 0.0f), Face.get(tag, "лвв", Face.CALM.leftUp), Face.get(tag, "лвн", Face.CALM.leftUpTilt), Face.get(tag, "лнв", Face.CALM.leftDown), Face.get(tag, "лнн", Face.CALM.leftDownTilt), Face.get(tag, "пвв", Face.CALM.rightUp), Face.get(tag, "пвн", Face.CALM.rightUpTilt), Face.get(tag, "пнв", Face.CALM.rightDown), Face.get(tag, "пнн", Face.CALM.rightDownTilt), Face.get(tag, "гш", Face.CALM.eyeW), Face.get(tag, "гв", Face.CALM.eyeH), Face.get(tag, "промежуток", Face.CALM.gap), Face.get(tag, "полоса", Face.CALM.band), Face.get(tag, "выступ", Face.CALM.bump), Face.get(tag, "вылет", Face.CALM.flare), Face.get(tag, "вылетВысота", Face.CALM.flareH), Face.get(tag, "заход", Face.CALM.reach), tag.method_10545("поЗрачку") ? tag.method_10577("поЗрачку") : Face.CALM.lensPupil, Face.get(tag, "запас", Face.CALM.lensPad), Face.get(tag, "размах", Face.CALM.sweep), Face.get(tag, "скоростьЗрачка", Face.CALM.eyeSpeed), Face.get(tag, "размерЗа", Face.CALM.pupilTime), Face.get(tag, "векиЗа", Face.CALM.lidTime), Face.get(tag, "бликОт", Face.CALM.glintFrom), Face.get(tag, "бликРазмер", Face.CALM.glintSize), Face.get(tag, "бликХ", Face.CALM.glintX), Face.get(tag, "бликУ", Face.CALM.glintY), Face.get(tag, "бликВторой", Face.CALM.glintSecond), tag.method_10545("живая") && tag.method_10577("живая"), Face.get(tag, "плавРазмах", Face.CALM.sway), Face.get(tag, "плавНаЖивом", Face.CALM.swayAlive), Face.get(tag, "плавЖдёт", Face.CALM.swayWait), Face.get(tag, "плавПауза", Face.CALM.swayPause), Face.get(tag, "плавСкорость", Face.CALM.swaySpeed), tag.method_10545("плавРовно") ? tag.method_10577("плавРовно") : Face.CALM.swaySmooth, tag.method_10550("выходка"), tag.method_10550("выходкаНомер"), Face.get(tag, "выходкаДержит", Face.CALM.trickHold), Face.get(tag, "отпускатьЗа", Face.CALM.hurtBack), !tag.method_10545("торецЗрачком") || tag.method_10577("торецЗрачком"), tag.method_10545("торецЦеликом") && tag.method_10577("торецЦеликом"), Face.get(tag, "ширина", Face.CALM.spread), Face.get(tag, "выше", Face.CALM.lift), Face.get(tag, "вперёд", Face.CALM.ahead), Face.get(tag, "толщина", Face.CALM.thick), tag.method_10550("моргание"));
    }

    private static float get(class_2487 tag, String key, float fallback) {
        return tag.method_10545(key) ? tag.method_10583(key) : fallback;
    }
}

