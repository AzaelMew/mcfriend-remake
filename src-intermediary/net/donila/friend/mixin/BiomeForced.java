/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.mixin;

import net.donila.friend.perception.Weather;
import net.minecraft.class_1959;
import net.minecraft.class_2338;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={class_1959.class})
public abstract class BiomeForced {
    @Inject(method={"method_48163"}, at={@At(value="HEAD")}, cancellable=true)
    private void mcfriend$естьОсадки(CallbackInfoReturnable<Boolean> cir) {
        if (Weather.навязано != null) {
            cir.setReturnValue((Object)true);
        }
    }

    @Inject(method={"method_48162"}, at={@At(value="HEAD")}, cancellable=true)
    private void mcfriend$какиеОсадки(class_2338 pos, CallbackInfoReturnable<class_1959.class_1963> cir) {
        class_1959.class_1963 навязано = Weather.навязано;
        if (навязано != null) {
            cir.setReturnValue((Object)навязано);
        }
    }
}

