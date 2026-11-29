/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.mixin;

import net.minecraft.class_1309;
import net.minecraft.class_1361;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={class_1361.class})
public interface LookAtPlayerGoalAccess {
    @Accessor(value="field_6485")
    public Class<? extends class_1309> mcfriend$наКого();

    @Accessor(value="field_6482")
    public float mcfriend$докуда();

    @Accessor(value="field_6481")
    public float mcfriend$часто();

    @Accessor(value="field_33761")
    public boolean mcfriend$толькоВбок();
}

