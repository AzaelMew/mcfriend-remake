/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.client;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.donila.friend.debug.RouteReport;
import net.donila.friend.entity.ModEntities;
import net.donila.friend.move.Move;
import net.donila.friend.move.Moves;
import net.donila.friend.move.Terrain;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.minecraft.class_1297;
import net.minecraft.class_1921;
import net.minecraft.class_1922;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_293;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_757;
import net.minecraft.class_863;
import net.minecraft.class_9801;

@Environment(value=EnvType.CLIENT)
public final class RouteDebugRenderer {
    private static final class_1921 LINES = class_1921.method_49043((double)3.0);
    private static final Map<Long, RouteReport> ROUTES = new HashMap<Long, RouteReport>();
    private static int mode;
    private static final float[] HUMAN;
    private static final float[] START;
    private static final float[] WALK_THROUGH;
    private static final float[] DIGGING;

    private static long key(RouteReport report) {
        return (long)report.entityId() << 8 | (long)(report.channel() & 0xFF);
    }

    private RouteDebugRenderer() {
    }

    public static int cycle() {
        mode = (mode + 1) % 3;
        return mode;
    }

    public static void accept(RouteReport report) {
        if (report.steps().isEmpty()) {
            ROUTES.remove(RouteDebugRenderer.key(report));
        } else {
            ROUTES.put(RouteDebugRenderer.key(report), report);
            RouteDebugRenderer.clock(report);
        }
    }

    private static void clock(RouteReport report) {
        if (mode == 0 || report.cells() <= 0) {
            return;
        }
        class_310 client = class_310.method_1551();
        if (client.field_1724 == null) {
            return;
        }
        double perCell = (double)report.millis() * 1000.0 / (double)report.cells();
        client.field_1724.method_7353((class_2561)class_2561.method_43470((String)String.format("%s  %.1f мс · %d клеток · %.0f мкс/клетка", report.channel() == 1 ? "Указка:" : "Ходок:", Float.valueOf(report.millis()), report.cells(), perCell)), true);
    }

    public static void forget() {
        ROUTES.clear();
    }

    public static void render(WorldRenderContext context) {
        if (mode == 0 || ROUTES.isEmpty()) {
            return;
        }
        class_310 client = class_310.method_1551();
        class_4587 stack = context.matrixStack();
        if (client.field_1687 == null || stack == null) {
            return;
        }
        class_243 camera = context.camera().method_19326();
        class_4597 consumers = context.consumers();
        for (Map.Entry<Long, RouteReport> entry : ROUTES.entrySet()) {
            class_1297 author = client.field_1687.method_8469((int)(entry.getKey() >> 8));
            if (author == null) continue;
            RouteReport report = entry.getValue();
            boolean owned = report.step() >= 0;
            boolean human = report.channel() == 2;
            stack.method_22903();
            if (report.goal() != null) {
                class_863.method_23105((class_4587)stack, (class_4597)consumers, (String)"ЦЕЛЬ", (double)((double)report.goal().method_10263() + 0.5), (double)((double)report.goal().method_10264() + 1.2), (double)((double)report.goal().method_10260() + 0.5), (int)-1);
            }
            if (mode == 2) {
                List<class_2338> steps = report.steps();
                for (int i = 0; i < steps.size(); ++i) {
                    class_2338 pos = steps.get(i);
                    class_863.method_23105((class_4587)stack, (class_4597)consumers, (String)String.valueOf(i), (double)((double)pos.method_10263() + 0.5), (double)(RouteDebugRenderer.floor(pos) + 0.35), (double)((double)pos.method_10260() + 0.5), (int)-1);
                }
            }
            stack.method_22909();
            stack.method_22903();
            stack.method_22904(-camera.field_1352, -camera.field_1351, -camera.field_1350);
            class_2338 first = report.steps().isEmpty() ? null : report.steps().get(0);
            class_243 from = owned || first == null ? author.method_19538().method_1031(0.0, 0.5, 0.0) : new class_243((double)first.method_10263() + 0.5, (double)first.method_10264() + 0.2, (double)first.method_10260() + 0.5);
            RouteDebugRenderer.draw(stack, consumers, report, from, human, owned);
            stack.method_22909();
        }
    }

    private static void draw(class_4587 stack, class_4597 consumers, RouteReport report, class_243 from, boolean human, boolean owned) {
        List<class_2338> steps = report.steps();
        ArrayList<Ghost> ghosts = new ArrayList<Ghost>();
        ArrayList<class_243[]> threads = new ArrayList<class_243[]>();
        ArrayList<class_2338> cells = new ArrayList<class_2338>(3);
        ArrayList<class_243> line = new ArrayList<class_243>(steps.size() + 1);
        line.add(from);
        for (class_2338 pos : steps) {
            line.add(new class_243((double)pos.method_10263() + 0.5, RouteDebugRenderer.floor(pos) + 0.2, (double)pos.method_10260() + 0.5));
        }
        RouteDebugRenderer.strip(stack, consumers, line);
        for (int i = 0; i < steps.size(); ++i) {
            boolean passed;
            boolean bl = passed = i <= report.step();
            float[] rgb = human ? HUMAN : (i == 0 ? START : RouteDebugRenderer.colorOf(RouteDebugRenderer.kindAt(report, i - 1)));
            class_2338 pos = steps.get(i);
            class_238 shape = human ? new class_238(pos).method_1011(0.25) : (owned ? RouteDebugRenderer.tile(pos) : RouteDebugRenderer.footing(pos));
            class_863.method_23102((class_4587)stack, (class_4597)consumers, (class_238)shape, (float)rgb[0], (float)rgb[1], (float)rgb[2], (float)(human ? 0.55f : (passed ? 0.15f : 0.55f)));
            if (human || i <= 0) continue;
            class_2338 was = steps.get(i - 1);
            cells.clear();
            Moves.broken((class_1922)class_310.method_1551().field_1687, was, pos, RouteDebugRenderer.height(), RouteDebugRenderer.width(), Move.Kind.values()[RouteDebugRenderer.kindAt(report, i - 1)], cells);
            if (cells.isEmpty()) continue;
            for (class_2338 cell : cells) {
                ghosts.add(new Ghost(new class_238(cell).method_1014(0.006), DIGGING));
            }
            ghosts.add(new Ghost(new class_238((double)pos.method_10263() + 0.18, (double)pos.method_10264() + 0.03, (double)pos.method_10260() + 0.18, (double)pos.method_10263() + 0.82, (double)pos.method_10264() + 0.09, (double)pos.method_10260() + 0.82), WALK_THROUGH));
            threads.add(new class_243[]{new class_243((double)was.method_10263() + 0.5, RouteDebugRenderer.floor(was) + 0.06, (double)was.method_10260() + 0.5), new class_243((double)pos.method_10263() + 0.5, (double)pos.method_10264() + 0.06, (double)pos.method_10260() + 0.5)});
        }
        if (report.goal() != null) {
            class_863.method_23102((class_4587)stack, (class_4597)consumers, (class_238)new class_238(report.goal()).method_1011(0.2), (float)1.0f, (float)1.0f, (float)1.0f, (float)0.35f);
        }
        if (consumers instanceof class_4597.class_4598) {
            class_4597.class_4598 source = (class_4597.class_4598)consumers;
            source.method_22993();
        }
        RouteDebugRenderer.outline(stack, ghosts, threads);
    }

    private static int kindAt(RouteReport report, int index) {
        return index < 0 || index >= report.kinds().size() ? 0 : report.kinds().get(index);
    }

    private static double floor(class_2338 pos) {
        class_310 client = class_310.method_1551();
        return client.field_1687 == null ? (double)pos.method_10264() : Terrain.footHeight((class_1922)client.field_1687, pos);
    }

    private static class_238 tile(class_2338 pos) {
        double y = RouteDebugRenderer.floor(pos);
        return new class_238((double)pos.method_10263() + 0.2, y + 0.02, (double)pos.method_10260() + 0.2, (double)pos.method_10263() + 0.8, y + 0.12, (double)pos.method_10260() + 0.8);
    }

    private static class_238 footing(class_2338 pos) {
        class_310 client = class_310.method_1551();
        if (client.field_1687 == null) {
            return RouteDebugRenderer.tile(pos);
        }
        double y = RouteDebugRenderer.floor(pos);
        double east = Terrain.footingReach((class_1922)client.field_1687, pos, 1.0, 0.0);
        double west = Terrain.footingReach((class_1922)client.field_1687, pos, -1.0, 0.0);
        double south = Terrain.footingReach((class_1922)client.field_1687, pos, 0.0, 1.0);
        double north = Terrain.footingReach((class_1922)client.field_1687, pos, 0.0, -1.0);
        return new class_238((double)pos.method_10263() + 0.5 - west, y + 0.02, (double)pos.method_10260() + 0.5 - north, (double)pos.method_10263() + 0.5 + east, y + 0.14, (double)pos.method_10260() + 0.5 + south);
    }

    private static float[] colorOf(int kind) {
        float[] fArray;
        switch (kind) {
            case 0: {
                float[] fArray2 = new float[3];
                fArray2[0] = 0.25f;
                fArray2[1] = 1.0f;
                fArray = fArray2;
                fArray2[2] = 0.35f;
                break;
            }
            case 1: {
                float[] fArray3 = new float[3];
                fArray3[0] = 0.3f;
                fArray3[1] = 0.8f;
                fArray = fArray3;
                fArray3[2] = 1.0f;
                break;
            }
            case 2: {
                float[] fArray4 = new float[3];
                fArray4[0] = 1.0f;
                fArray4[1] = 0.9f;
                fArray = fArray4;
                fArray4[2] = 0.2f;
                break;
            }
            case 3: {
                float[] fArray5 = new float[3];
                fArray5[0] = 1.0f;
                fArray5[1] = 0.55f;
                fArray = fArray5;
                fArray5[2] = 0.15f;
                break;
            }
            case 4: {
                float[] fArray6 = new float[3];
                fArray6[0] = 1.0f;
                fArray6[1] = 0.2f;
                fArray = fArray6;
                fArray6[2] = 0.5f;
                break;
            }
            default: {
                float[] fArray7 = new float[3];
                fArray7[0] = 0.62f;
                fArray7[1] = 0.42f;
                fArray = fArray7;
                fArray7[2] = 0.22f;
            }
        }
        return fArray;
    }

    private static double height() {
        return ModEntities.WALKER.method_18386().comp_2186();
    }

    private static double width() {
        return ModEntities.WALKER.method_18386().comp_2185();
    }

    private static void outline(class_4587 stack, List<Ghost> ghosts, List<class_243[]> threads) {
        if (ghosts.isEmpty() && threads.isEmpty()) {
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
        for (Ghost ghost : ghosts) {
            RouteDebugRenderer.edges(buffer, stack, ghost.box(), ghost.rgb());
        }
        for (class_243[] thread : threads) {
            RouteDebugRenderer.edge(buffer, stack, thread[0].field_1352, thread[0].field_1351, thread[0].field_1350, thread[1].field_1352, thread[1].field_1351, thread[1].field_1350, WALK_THROUGH);
        }
        class_286.method_43433((class_9801)buffer.method_60800());
        RenderSystem.enableDepthTest();
        RenderSystem.enableCull();
        RenderSystem.depthMask((boolean)true);
        RenderSystem.disableBlend();
    }

    private static void edges(class_287 buffer, class_4587 stack, class_238 b, float[] rgb) {
        double[][] corners = new double[][]{{b.field_1323, b.field_1321}, {b.field_1320, b.field_1321}, {b.field_1320, b.field_1324}, {b.field_1323, b.field_1324}};
        for (int i = 0; i < 4; ++i) {
            double[] a = corners[i];
            double[] c = corners[(i + 1) % 4];
            RouteDebugRenderer.edge(buffer, stack, a[0], b.field_1322, a[1], c[0], b.field_1322, c[1], rgb);
            RouteDebugRenderer.edge(buffer, stack, a[0], b.field_1325, a[1], c[0], b.field_1325, c[1], rgb);
            RouteDebugRenderer.edge(buffer, stack, a[0], b.field_1322, a[1], a[0], b.field_1325, a[1], rgb);
        }
    }

    private static void edge(class_287 buffer, class_4587 stack, double x1, double y1, double z1, double x2, double y2, double z2, float[] rgb) {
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
        buffer.method_56824(pose, (float)x1, (float)y1, (float)z1).method_22915(rgb[0], rgb[1], rgb[2], 1.0f).method_60831(pose, nx, ny, nz);
        buffer.method_56824(pose, (float)x2, (float)y2, (float)z2).method_22915(rgb[0], rgb[1], rgb[2], 1.0f).method_60831(pose, nx, ny, nz);
    }

    private static void strip(class_4587 stack, class_4597 consumers, List<class_243> points) {
        RouteDebugRenderer.strip(stack, consumers, points, null);
    }

    private static void strip(class_4587 stack, class_4597 consumers, List<class_243> points, float[] rgb) {
        if (points.size() < 2) {
            return;
        }
        class_4588 lines = consumers.getBuffer(LINES);
        class_4587.class_4665 pose = stack.method_23760();
        for (int i = 0; i < points.size(); ++i) {
            class_243 point = points.get(i);
            class_243 next = points.get(Math.min(i + 1, points.size() - 1));
            class_243 normal = next.method_1020(point);
            normal = normal.method_1027() < 1.0E-6 ? new class_243(0.0, 1.0, 0.0) : normal.method_1029();
            lines.method_56824(pose, (float)point.field_1352, (float)point.field_1351, (float)point.field_1350).method_22915(rgb == null ? 1.0f : rgb[0], rgb == null ? 1.0f : rgb[1], rgb == null ? 1.0f : rgb[2], 0.9f).method_60831(pose, (float)normal.field_1352, (float)normal.field_1351, (float)normal.field_1350);
        }
        if (consumers instanceof class_4597.class_4598) {
            class_4597.class_4598 source = (class_4597.class_4598)consumers;
            source.method_22994(LINES);
        }
    }

    static {
        HUMAN = new float[]{0.75f, 0.45f, 1.0f};
        START = new float[]{1.0f, 1.0f, 1.0f};
        WALK_THROUGH = new float[]{1.0f, 1.0f, 1.0f};
        DIGGING = new float[]{0.62f, 0.42f, 0.22f};
    }

    @Environment(value=EnvType.CLIENT)
    private record Ghost(class_238 box, float[] rgb) {
    }
}

