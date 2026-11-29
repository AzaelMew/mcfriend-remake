/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.task;

import java.util.Set;
import net.donila.friend.entity.BoryaEntity;
import net.donila.friend.meter.Tiredness;
import net.donila.friend.talk.Lines;
import net.donila.friend.talk.Remark;
import net.donila.friend.task.Ashore;
import net.donila.friend.task.Boom;
import net.donila.friend.task.Faint;
import net.donila.friend.task.Fallen;
import net.donila.friend.task.Fear;
import net.donila.friend.task.Fight;
import net.donila.friend.task.Foe;
import net.donila.friend.task.Sleep;
import net.donila.friend.task.Task;
import net.donila.friend.task.Tell;
import net.minecraft.class_1297;
import net.minecraft.class_1937;
import net.minecraft.class_2960;
import net.minecraft.class_3218;

public final class TiredTalk {
    public static final double ЗЕВАЕТ = 5.0;
    static final double РЯДОМ = 16.0;
    static final int УТРОМ_ЧЕРЕЗ = 100;
    static final int УТРОМ_РАЗБРОС = 100;
    private class_2960 утроВид;
    private long утроВ;

    public void утром(BoryaEntity who, class_2960 вид) {
        long сейчас = who.method_37908().method_8510();
        this.утроВид = вид;
        this.утроВ = сейчас + 100L + (long)who.method_59922().method_43048(101);
        if (Lines.НЕ_ВЫСПАЛСЯ.equals((Object)вид)) {
            who.said().сказал(Lines.УСТАЛ, сейчас);
        }
    }

    private void утроСказать(BoryaEntity who) {
        class_2960 вид = this.утроВид;
        this.утроВид = null;
        Task дело = who.tasks().current();
        if (!(who.method_6113() || who.вОбмороке() || дело instanceof Boom || дело instanceof Fear || дело instanceof Foe || дело instanceof Fight || дело instanceof Fallen)) {
            Remark.сказать(who, вид, null);
        }
    }

    public void tick(BoryaEntity who) {
        class_3218 мир2;
        class_3218 мир;
        class_3218 мирШ;
        class_3218 мир0;
        class_1937 class_19372;
        if (this.утроВид != null && who.method_37908().method_8510() >= this.утроВ) {
            this.утроСказать(who);
        }
        if (who.field_6012 % 20 != 0 || who.method_6113() || who.вОбмороке() || who.meters().value("энергия") >= 5.0 || who.bubble().говорит()) {
            return;
        }
        Task дело = who.tasks().current();
        if (дело instanceof Boom || дело instanceof Fear || дело instanceof Tell || дело instanceof Ashore || дело instanceof Faint || дело instanceof Foe || дело instanceof Fallen) {
            return;
        }
        double сил = who.meters().value("энергия");
        if (who.method_5799() && сил <= 1.0 && this.вместо(who, Lines.В_ВОДЕ_БЕЗ_СИЛ)) {
            return;
        }
        if (дело instanceof Sleep) {
            return;
        }
        if (!who.switched("ходить за мной") && (class_19372 = who.method_37908()) instanceof class_3218 && Sleep.ночь(мир0 = (class_3218)class_19372) && Sleep.кудаЛечь(мир0, who) != null) {
            return;
        }
        if (Tiredness.безСил(who) && who.шахта().заперта() && (class_19372 = who.method_37908()) instanceof class_3218 && (мирШ = (class_3218)class_19372).method_18460((class_1297)who, 16.0) != null && Sleep.кроватьВШахте(мирШ, who) == null && this.вместо(who, Lines.ШАХТА_БЕЗ_СИЛ)) {
            return;
        }
        if (Tiredness.устал(who) && !who.шахта().заперта() && (class_19372 = who.method_37908()) instanceof class_3218 && (мир = (class_3218)class_19372).method_18460((class_1297)who, 16.0) != null && Sleep.кудаЛечь(мир, who) == null && this.вместо(who, who.дом().дом() == null ? Lines.НЕТ_ДОМА : Lines.НЕТ_КРОВАТИ, Sleep.домОченьДалеко(who) ? Set.of("дом далеко") : Set.of("кровати нет"))) {
            return;
        }
        if (Tiredness.устал(who) && who.switched("ходить за мной")) {
            class_3218 мир3;
            class_19372 = who.method_37908();
            if (class_19372 instanceof class_3218 && (мир3 = (class_3218)class_19372).method_18460((class_1297)who, 16.0) != null) {
                this.вместо(who, Lines.УСТАЛ_ЗА_ТОБОЙ);
            }
            return;
        }
        if (who.ждётНочиУ() != null && (class_19372 = who.method_37908()) instanceof class_3218 && (мир2 = (class_3218)class_19372).method_18460((class_1297)who, 16.0) != null && this.вместо(who, Lines.ЖДУ_НОЧИ)) {
            return;
        }
        Remark.сказать(who, Lines.УСТАЛ, this);
    }

    private boolean вместо(BoryaEntity who, class_2960 вид) {
        return this.вместо(who, вид, Set.of());
    }

    private boolean вместо(BoryaEntity who, class_2960 вид, Set<String> есть) {
        if (!Remark.сказать(who, вид, this, есть)) {
            return false;
        }
        who.said().сказал(Lines.УСТАЛ, who.method_37908().method_8510());
        return true;
    }
}

