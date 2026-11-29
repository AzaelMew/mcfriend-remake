/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.face;

import java.util.List;
import net.donila.friend.face.Eyes;
import net.donila.friend.face.Faced;
import net.minecraft.class_1282;
import net.minecraft.class_1299;
import net.minecraft.class_1308;
import net.minecraft.class_1314;
import net.minecraft.class_1347;
import net.minecraft.class_1352;
import net.minecraft.class_1937;
import net.minecraft.class_2487;
import net.minecraft.class_2561;
import net.minecraft.class_2940;
import net.minecraft.class_2941;
import net.minecraft.class_2943;
import net.minecraft.class_2945;
import net.minecraft.class_5132;
import net.minecraft.class_5134;

public class Peeper
extends class_1314
implements Faced {
    private static final class_2940<class_2487> FACE = class_2945.method_12791(Peeper.class, (class_2941)class_2943.field_13318);
    private final Eyes eyes = new Eyes((class_1308)this, FACE);

    public Peeper(class_1299<? extends class_1314> type, class_1937 level) {
        super(type, level);
        this.method_5665((class_2561)class_2561.method_43470((String)"Лупоглазыч"));
        this.method_5880(true);
    }

    public static class_5132.class_5133 createAttributes() {
        return class_1314.method_26828().method_26868(class_5134.field_23716, 20.0).method_26868(class_5134.field_23719, 0.0);
    }

    @Override
    public Eyes eyes() {
        return this.eyes;
    }

    protected void method_5693(class_2945.class_9222 builder) {
        super.method_5693(builder);
        builder.method_56912(FACE, (Object)Eyes.начало());
    }

    protected void method_5959() {
        this.field_6201.method_6277(0, (class_1352)new class_1347((class_1308)this));
    }

    public void method_5773() {
        super.method_5773();
        this.eyes.tick();
    }

    public boolean method_5643(class_1282 откуда, float сколько) {
        boolean больно = super.method_5643(откуда, сколько);
        if (больно && !this.method_37908().field_9236) {
            this.eyes.ударили(откуда);
        }
        return больно;
    }

    public int method_20240() {
        return this.eyes.getHeadRotSpeed();
    }

    public int method_5986() {
        return this.eyes.getMaxHeadYRot();
    }

    public void method_5674(class_2940<?> ключ) {
        super.method_5674(ключ);
        if (this.eyes == null) {
            return;
        }
        this.eyes.число(ключ);
    }

    public void method_48850(List<class_2945.class_7834<?>> список) {
        super.method_48850(список);
        if (this.eyes == null) {
            return;
        }
        this.eyes.числа(список);
    }

    public boolean method_5810() {
        return false;
    }
}

