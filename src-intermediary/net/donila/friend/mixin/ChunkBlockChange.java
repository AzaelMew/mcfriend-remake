/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.mixin;

import net.donila.friend.home.Placed;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_2818;
import net.minecraft.class_3218;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={class_2818.class})
public abstract class ChunkBlockChange {
    @Inject(method={"method_12010"}, at={@At(value="RETURN")})
    private void mcfriend$сменился(class_2338 pos, class_2680 state, boolean moved, CallbackInfoReturnable<class_2680> cir) {
        class_1937 class_19372;
        class_2680 было = (class_2680)cir.getReturnValue();
        if (было != null && было.method_26204() != state.method_26204() && (class_19372 = ((class_2818)this).method_12200()) instanceof class_3218) {
            class_3218 server = (class_3218)class_19372;
            Placed.сменился(server, pos, было, state);
        }
    }
}

