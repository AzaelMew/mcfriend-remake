/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.client;

import net.donila.friend.move.Breaking;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.minecraft.class_1309;
import net.minecraft.class_1922;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_239;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import net.minecraft.class_3965;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_863;

@Environment(value=EnvType.CLIENT)
public final class ChiselRenderer {
    private static boolean showing;

    private ChiselRenderer() {
    }

    public static void showing(boolean on) {
        showing = on;
    }

    public static void render(WorldRenderContext context) {
        class_3965 hit;
        class_310 client;
        block6: {
            block5: {
                class_239 class_2392;
                if (!showing) {
                    return;
                }
                client = class_310.method_1551();
                if (client.field_1687 == null || client.field_1724 == null || !((class_2392 = client.field_1765) instanceof class_3965)) break block5;
                hit = (class_3965)class_2392;
                if (client.field_1765.method_17783() == class_239.class_240.field_1332) break block6;
            }
            return;
        }
        class_2338 pos = hit.method_17777();
        class_2680 state = client.field_1687.method_8320(pos);
        if (state.method_26215()) {
            return;
        }
        double ticks = Breaking.ticks((class_1922)client.field_1687, pos, state, (class_1309)client.field_1724);
        String line = ticks >= 1000000.0 ? "не сломать" : String.format("%.1f тика · %.2f сек", ticks, ticks / 20.0);
        double top = state.method_26218((class_1922)client.field_1687, pos).method_1110() ? 1.0 : state.method_26218((class_1922)client.field_1687, pos).method_1105(class_2350.class_2351.field_11052);
        class_863.method_23106((class_4587)context.matrixStack(), (class_4597)context.consumers(), (String)line, (double)((double)pos.method_10263() + 0.5), (double)((double)pos.method_10264() + top + 0.55), (double)((double)pos.method_10260() + 0.5), (int)-1, (float)0.012f);
    }
}

