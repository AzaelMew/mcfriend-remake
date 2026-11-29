/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.client;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import net.donila.friend.debug.BoxReport;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_293;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_757;
import net.minecraft.class_863;
import net.minecraft.class_9801;

@Environment(value=EnvType.CLIENT)
public final class BoxRenderer {
    private static final float[] EDGE = new float[]{1.0f, 0.82f, 0.15f};
    private static final float[] FIRST = new float[]{0.35f, 0.85f, 1.0f};
    private static final float[] SECOND = new float[]{1.0f, 0.45f, 0.35f};
    private static final double FAR = 192.0;
    private static BoxReport shown = BoxReport.none();

    private BoxRenderer() {
    }

    public static void accept(BoxReport report) {
        shown = report;
    }

    public static void forget() {
        shown = BoxReport.none();
    }

    public static void render(WorldRenderContext context) {
        class_238 whole;
        BoxReport box = shown;
        if (!box.hasA() && !box.hasB()) {
            return;
        }
        class_310 client = class_310.method_1551();
        class_4587 stack = context.matrixStack();
        if (client.field_1687 == null || stack == null) {
            return;
        }
        class_243 camera = context.camera().method_19326();
        class_4597 consumers = context.consumers();
        stack.method_22903();
        stack.method_22904(-camera.field_1352, -camera.field_1351, -camera.field_1350);
        if (box.hasA() && box.hasB() && (whole = BoxRenderer.whole(box.a(), box.b())).method_1005().method_1022(camera) < 192.0) {
            class_863.method_23102((class_4587)stack, (class_4597)consumers, (class_238)whole.method_1011(0.01), (float)EDGE[0], (float)EDGE[1], (float)EDGE[2], (float)0.06f);
        }
        if (box.hasA()) {
            class_863.method_23102((class_4587)stack, (class_4597)consumers, (class_238)new class_238(box.a()).method_1014(0.01), (float)FIRST[0], (float)FIRST[1], (float)FIRST[2], (float)0.55f);
        }
        if (box.hasB()) {
            class_863.method_23102((class_4587)stack, (class_4597)consumers, (class_238)new class_238(box.b()).method_1014(0.01), (float)SECOND[0], (float)SECOND[1], (float)SECOND[2], (float)0.55f);
        }
        BoxRenderer.lines(stack, box);
        stack.method_22909();
    }

    private static void lines(class_4587 stack, BoxReport box) {
        if (!box.hasA() || !box.hasB()) {
            return;
        }
        RenderSystem.enableBlend();
        RenderSystem.blendFuncSeparate((GlStateManager.class_4535)GlStateManager.class_4535.SRC_ALPHA, (GlStateManager.class_4534)GlStateManager.class_4534.ONE_MINUS_SRC_ALPHA, (GlStateManager.class_4535)GlStateManager.class_4535.ONE, (GlStateManager.class_4534)GlStateManager.class_4534.ZERO);
        RenderSystem.lineWidth((float)3.0f);
        RenderSystem.depthMask((boolean)false);
        RenderSystem.disableCull();
        RenderSystem.disableDepthTest();
        RenderSystem.setShader(class_757::method_34535);
        class_287 buffer = class_289.method_1348().method_60827(class_293.class_5596.field_27377, class_290.field_29337);
        BoxRenderer.edges(buffer, stack, BoxRenderer.whole(box.a(), box.b()));
        class_286.method_43433((class_9801)buffer.method_60800());
        RenderSystem.enableDepthTest();
        RenderSystem.enableCull();
        RenderSystem.depthMask((boolean)true);
        RenderSystem.disableBlend();
    }

    private static class_238 whole(class_2338 a, class_2338 b) {
        return new class_238((double)Math.min(a.method_10263(), b.method_10263()), (double)Math.min(a.method_10264(), b.method_10264()), (double)Math.min(a.method_10260(), b.method_10260()), (double)Math.max(a.method_10263(), b.method_10263()) + 1.0, (double)Math.max(a.method_10264(), b.method_10264()) + 1.0, (double)Math.max(a.method_10260(), b.method_10260()) + 1.0);
    }

    private static void edges(class_287 buffer, class_4587 stack, class_238 b) {
        double[][] corners = new double[][]{{b.field_1323, b.field_1321}, {b.field_1320, b.field_1321}, {b.field_1320, b.field_1324}, {b.field_1323, b.field_1324}};
        for (int i = 0; i < 4; ++i) {
            double[] a = corners[i];
            double[] c = corners[(i + 1) % 4];
            BoxRenderer.edge(buffer, stack, a[0], b.field_1322, a[1], c[0], b.field_1322, c[1]);
            BoxRenderer.edge(buffer, stack, a[0], b.field_1325, a[1], c[0], b.field_1325, c[1]);
            BoxRenderer.edge(buffer, stack, a[0], b.field_1322, a[1], a[0], b.field_1325, a[1]);
        }
    }

    private static void edge(class_287 buffer, class_4587 stack, double x1, double y1, double z1, double x2, double y2, double z2) {
        double dx = x2 - x1;
        double dy = y2 - y1;
        double dz = z2 - z1;
        double len = Math.sqrt(dx * dx + dy * dy + dz * dz);
        if (len < 1.0E-9) {
            return;
        }
        float nx = (float)(dx / len);
        float ny = (float)(dy / len);
        float nz = (float)(dz / len);
        class_4587.class_4665 pose = stack.method_23760();
        buffer.method_56824(pose, (float)x1, (float)y1, (float)z1).method_22915(EDGE[0], EDGE[1], EDGE[2], 1.0f).method_60831(pose, nx, ny, nz);
        buffer.method_56824(pose, (float)x2, (float)y2, (float)z2).method_22915(EDGE[0], EDGE[1], EDGE[2], 1.0f).method_60831(pose, nx, ny, nz);
    }
}

