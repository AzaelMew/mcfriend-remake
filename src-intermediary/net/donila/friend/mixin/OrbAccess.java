/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.mixin;

import net.minecraft.class_1303;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={class_1303.class})
public interface OrbAccess {
    @Accessor(value="field_6159")
    @Mutable
    public void mcfriend$опыт(int var1);
}

