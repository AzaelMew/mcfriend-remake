/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.mixin;

import net.minecraft.class_2945;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={class_2945.class})
public interface SynchedEntityDataAccess {
    @Accessor(value="field_13331")
    public class_2945.class_2946<?>[] mcfriend$все();
}

