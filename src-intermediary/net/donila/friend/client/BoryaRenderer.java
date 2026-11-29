/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.client;

import net.donila.friend.McFriend;
import net.donila.friend.client.BoryaModel;
import net.donila.friend.client.BubbleHud;
import net.donila.friend.client.Bubbles;
import net.donila.friend.client.FaceLayer;
import net.donila.friend.client.WalkerRenderer;
import net.donila.friend.entity.WalkerEntity;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_243;
import net.minecraft.class_2960;
import net.minecraft.class_3883;
import net.minecraft.class_3887;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_5602;
import net.minecraft.class_5617;
import net.minecraft.class_572;
import net.minecraft.class_591;
import net.minecraft.class_970;

@Environment(value=EnvType.CLIENT)
public class BoryaRenderer
extends WalkerRenderer {
    private static final class_2960 SKIN = McFriend.id("textures/entity/borya2.png");

    public BoryaRenderer(class_5617.class_5618 context) {
        super(context, SKIN, new BoryaModel(context.method_32167(class_5602.field_27581)));
        this.method_4046(new FaceLayer(this));
        this.method_4046((class_3887)new class_970((class_3883)this, new class_572(context.method_32167(class_5602.field_27582)), new class_572(context.method_32167(class_5602.field_27583)), context.method_48481()));
    }

    public class_243 getRenderOffset(WalkerEntity who, float доляКадра) {
        return who.method_18276() ? new class_243(0.0, -0.125, 0.0) : super.method_23169((class_1297)who, доляКадра);
    }

    public void render(WalkerEntity who, float поворот, float доляКадра, class_4587 поза, class_4597 буферы, int свет) {
        ((class_591)this.method_4038()).field_3400 = who.method_18276();
        super.method_4054((class_1309)who, поворот, доляКадра, поза, буферы, свет);
        if (BubbleHud.надГоловой()) {
            Bubbles.draw((class_1297)who, поза, буферы, свет);
        }
    }
}

