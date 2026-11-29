/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.mixin;

import net.minecraft.class_1530;
import net.minecraft.class_2350;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(value={class_1530.class})
public interface HangingAccess {
    @Invoker(value="method_6892")
    public void mcfriend$сторона(class_2350 var1);
}

