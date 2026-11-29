/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.client;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.donila.friend.debug.PathReport;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.minecraft.class_1297;
import net.minecraft.class_1921;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_2382;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_863;

@Environment(value=EnvType.CLIENT)
public final class PathDebugRenderer {
    private static final class_1921 LINES = class_1921.method_49043((double)2.5);
    private static final Map<Integer, PathReport> REPORTS = new HashMap<Integer, PathReport>();
    private static boolean enabled = false;

    private PathDebugRenderer() {
    }

    public static void toggle() {
        enabled = !enabled;
    }

    public static boolean isEnabled() {
        return enabled;
    }

    public static void accept(PathReport report) {
        REPORTS.put(report.entityId(), report);
    }

    public static void forget() {
        REPORTS.clear();
    }

    public static void render(WorldRenderContext context) {
        if (!enabled || REPORTS.isEmpty()) {
            return;
        }
        class_310 client = class_310.method_1551();
        class_4587 stack = context.matrixStack();
        if (client.field_1687 == null || stack == null) {
            return;
        }
        class_243 camera = context.camera().method_19326();
        class_4597 consumers = context.consumers();
        for (Map.Entry<Integer, PathReport> entry : REPORTS.entrySet()) {
            class_1297 friend = client.field_1687.method_8469(entry.getKey().intValue());
            if (friend == null) continue;
            PathReport report = entry.getValue();
            stack.method_22903();
            PathDebugRenderer.labels(stack, consumers, report);
            stack.method_22909();
            stack.method_22903();
            stack.method_22904(-camera.field_1352, -camera.field_1351, -camera.field_1350);
            class_243 from = friend.method_19538().method_1031(0.0, 0.6, 0.0);
            PathDebugRenderer.boxes(stack, consumers, report);
            PathDebugRenderer.route(stack, consumers, report, from);
            PathDebugRenderer.attempt(stack, consumers, report, from);
            stack.method_22909();
        }
    }

    private static void boxes(class_4587 stack, class_4597 consumers, PathReport report) {
        for (class_2338 pos : report.rejected()) {
            class_863.method_23102((class_4587)stack, (class_4597)consumers, (class_238)new class_238(pos).method_1014(0.004), (float)1.0f, (float)0.15f, (float)0.15f, (float)0.4f);
        }
        for (class_2338 pos : report.queued()) {
            class_863.method_23102((class_4587)stack, (class_4597)consumers, (class_238)new class_238(pos).method_1014(0.004), (float)1.0f, (float)0.9f, (float)0.2f, (float)0.3f);
        }
        if (report.target() != null) {
            class_863.method_23102((class_4587)stack, (class_4597)consumers, (class_238)new class_238(report.target()).method_1014(0.02), (float)0.2f, (float)1.0f, (float)0.35f, (float)0.55f);
        }
    }

    private static void route(class_4587 stack, class_4597 consumers, PathReport report, class_243 from) {
        List<class_2338> points = report.route();
        if (points.isEmpty()) {
            if (report.target() != null) {
                PathDebugRenderer.strip(stack, consumers, List.of(from, class_243.method_24953((class_2382)report.target())), 0.2f, 1.0f, 0.35f);
            }
            return;
        }
        ArrayList<class_243> line = new ArrayList<class_243>();
        line.add(from);
        for (class_2338 pos : points) {
            line.add(PathDebugRenderer.step(pos));
        }
        PathDebugRenderer.strip(stack, consumers, line, 0.2f, 1.0f, 0.35f);
        for (int i = 0; i < points.size(); ++i) {
            boolean passed = i < report.nextNode();
            class_863.method_23102((class_4587)stack, (class_4597)consumers, (class_238)PathDebugRenderer.box(points.get(i)), (float)0.2f, (float)1.0f, (float)0.35f, (float)(passed ? 0.15f : 0.45f));
        }
    }

    private static void attempt(class_4587 stack, class_4597 consumers, PathReport report, class_243 from) {
        List<class_2338> points = report.attempt();
        if (points.isEmpty()) {
            return;
        }
        ArrayList<class_243> line = new ArrayList<class_243>();
        line.add(from);
        for (class_2338 pos : points) {
            line.add(PathDebugRenderer.step(pos));
        }
        PathDebugRenderer.strip(stack, consumers, line, 1.0f, 0.45f, 0.05f);
        class_863.method_23102((class_4587)stack, (class_4597)consumers, (class_238)PathDebugRenderer.box(points.get(points.size() - 1)).method_1011(0.28), (float)1.0f, (float)0.25f, (float)0.05f, (float)0.85f);
    }

    private static class_243 step(class_2338 pos) {
        return new class_243((double)pos.method_10263() + 0.5, (double)pos.method_10264() + 0.15, (double)pos.method_10260() + 0.5);
    }

    private static class_238 box(class_2338 pos) {
        return new class_238((double)pos.method_10263() + 0.25, (double)pos.method_10264() + 0.02, (double)pos.method_10260() + 0.25, (double)pos.method_10263() + 0.75, (double)pos.method_10264() + 0.1, (double)pos.method_10260() + 0.75);
    }

    private static void strip(class_4587 stack, class_4597 consumers, List<class_243> points, float r, float g, float b) {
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
            lines.method_56824(pose, (float)point.field_1352, (float)point.field_1351, (float)point.field_1350).method_22915(r, g, b, 0.9f).method_60831(pose, (float)normal.field_1352, (float)normal.field_1351, (float)normal.field_1350);
        }
        if (consumers instanceof class_4597.class_4598) {
            class_4597.class_4598 source = (class_4597.class_4598)consumers;
            source.method_22994(LINES);
        }
    }

    private static void labels(class_4587 stack, class_4597 consumers, PathReport report) {
        if (report.target() != null) {
            PathDebugRenderer.text(stack, consumers, "ЦЕЛЬ", report.target(), -13369515);
        }
        for (class_2338 pos : report.rejected()) {
            PathDebugRenderer.text(stack, consumers, "НЕТ ПУТИ", pos, -48060);
        }
        for (class_2338 pos : report.queued()) {
            PathDebugRenderer.text(stack, consumers, "в очереди", pos, -8909);
        }
    }

    private static void text(class_4587 stack, class_4597 consumers, String label, class_2338 pos, int color) {
        class_863.method_23105((class_4587)stack, (class_4597)consumers, (String)label, (double)((double)pos.method_10263() + 0.5), (double)((double)pos.method_10264() + 1.1), (double)((double)pos.method_10260() + 0.5), (int)color);
    }
}

