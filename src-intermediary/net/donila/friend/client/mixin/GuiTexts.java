/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.client.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1799;
import net.minecraft.class_329;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Environment(value=EnvType.CLIENT)
@Mixin(value={class_329.class})
public interface GuiTexts {
    @Accessor(value="field_2040")
    public int mcfriend$таймерИмени();

    @Accessor(value="field_2031")
    public class_1799 mcfriend$предметИмени();

    @Accessor(value="field_2041")
    public int mcfriend$таймерСтроки();
}

