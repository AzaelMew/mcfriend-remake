/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.mixin;

import net.minecraft.class_1542;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={class_1542.class})
public interface ItemAgeAccess {
    @Accessor(value="field_7204")
    public void mcfriend$возраст(int var1);
}

