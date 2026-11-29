/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.client.mixin;

import net.donila.friend.client.okno.МирКопия;
import net.donila.friend.client.okno.ОкноБориScreen;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1920;
import net.minecraft.class_2338;
import net.minecraft.class_310;
import net.minecraft.class_638;
import net.minecraft.class_703;
import net.minecraft.class_761;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Environment(value=EnvType.CLIENT)
@Mixin(value={class_703.class})
public abstract class ParticleLightFromWindow {
    @Shadow
    protected double field_3874;
    @Shadow
    protected double field_3854;
    @Shadow
    protected double field_3871;
    @Shadow
    @Final
    protected class_638 field_3851;

    @Inject(method={"method_3068"}, at={@At(value="HEAD")}, cancellable=true)
    private void mcfriend$светОкна(float доля, CallbackInfoReturnable<Integer> ответ) {
        if (!(class_310.method_1551().field_1755 instanceof ОкноБориScreen)) {
            return;
        }
        class_2338 где = class_2338.method_49637((double)this.field_3874, (double)this.field_3854, (double)this.field_3871);
        if (!this.field_3851.method_22340(где) && МирКопия.ОН.есть(где)) {
            ответ.setReturnValue((Object)class_761.method_23794((class_1920)МирКопия.ОН, (class_2338)где));
        }
    }
}

