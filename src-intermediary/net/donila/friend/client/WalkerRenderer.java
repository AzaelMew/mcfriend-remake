/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.client;

import net.donila.friend.entity.WalkerEntity;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1309;
import net.minecraft.class_2960;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_5602;
import net.minecraft.class_5617;
import net.minecraft.class_591;
import net.minecraft.class_7833;
import net.minecraft.class_909;

@Environment(value=EnvType.CLIENT)
public class WalkerRenderer
extends class_909<WalkerEntity, class_591<WalkerEntity>> {
    private static final class_2960 TEXTURE = class_2960.method_60656((String)"textures/entity/player/slim/alex.png");
    private final class_2960 skin;

    public WalkerRenderer(class_5617.class_5618 context) {
        this(context, TEXTURE);
    }

    protected WalkerRenderer(class_5617.class_5618 context, class_2960 skin) {
        this(context, skin, (class_591<WalkerEntity>)new class_591(context.method_32167(class_5602.field_27581), true));
    }

    protected WalkerRenderer(class_5617.class_5618 context, class_2960 skin, class_591<WalkerEntity> модель) {
        super(context, модель, 0.5f);
        this.skin = skin;
    }

    public class_2960 getTextureLocation(WalkerEntity entity) {
        return this.skin;
    }

    protected void setupRotations(WalkerEntity walker, class_4587 stack, float bob, float bodyRot, float partial, float scale) {
        float swim = walker.method_6024(partial);
        if (swim <= 0.0f) {
            super.method_4058((class_1309)walker, stack, bob, bodyRot, partial, scale);
            return;
        }
        super.method_4058((class_1309)walker, stack, bob, bodyRot, partial, scale);
        float lie = walker.method_5799() ? -90.0f - walker.method_5695(partial) : -90.0f;
        stack.method_22907(class_7833.field_40714.rotationDegrees(class_3532.method_16439((float)swim, (float)0.0f, (float)lie)));
        if (walker.method_20232()) {
            stack.method_46416(0.0f, -1.0f, 0.3f);
        }
    }
}

