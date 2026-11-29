/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.client;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.util.List;
import java.util.Locale;
import net.donila.friend.home.HomeGuess;
import net.donila.friend.home.HomeZones;
import net.donila.friend.home.PlacedAsk;
import net.donila.friend.home.PlacedMarks;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_293;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_757;
import net.minecraft.class_8710;
import net.minecraft.class_9801;

@Environment(value=EnvType.CLIENT)
public final class PlacedRenderer {
    private static final int ОКРЕСТ = 48;
    private static final int КАЖДЫЕ = 20;
    private static final float[] ЦВЕТ = new float[]{1.0f, 0.78f, 0.25f};
    private static int режим;
    private static int ждать;
    private static LongOpenHashSet клетки;
    private static int[] рёбра;
    private static List<HomeZones.Зона> зоны;

    private PlacedRenderer() {
    }

    public static int toggle() {
        режим = (режим + 1) % 3;
        ждать = 0;
        if (режим == 0) {
            PlacedRenderer.forget();
        }
        return режим;
    }

    public static void forget() {
        клетки = new LongOpenHashSet();
        рёбра = new int[0];
        зоны = List.of();
    }

    public static void tick(class_310 client) {
        if (режим == 0 || client.field_1724 == null || client.method_1562() == null) {
            return;
        }
        if (--ждать > 0) {
            return;
        }
        ждать = 20;
        ClientPlayNetworking.send((class_8710)new PlacedAsk(48));
    }

    public static void accept(PlacedMarks marks) {
        if (режим == 0) {
            return;
        }
        LongOpenHashSet новые = new LongOpenHashSet(marks.cells());
        if (!новые.equals((Object)клетки)) {
            клетки = новые;
            рёбра = PlacedRenderer.контур(новые);
        }
    }

    public static void accept(HomeZones оценки) {
        if (режим == 0) {
            return;
        }
        зоны = оценки.зоны();
        class_310 client = class_310.method_1551();
        if (режим != 2 || client.field_1724 == null) {
            return;
        }
        HomeZones.Зона здесь = PlacedRenderer.где(client.field_1724.method_23317(), client.field_1724.method_23321());
        client.field_1724.method_7353((class_2561)class_2561.method_43470((String)(здесь == null ? "[дом] зон рядом нет" : String.format(Locale.ROOT, "[дом] %.0f%%, %s — %s%s", (double)здесь.вероятность() * 100.0, HomeGuess.ступень((double)((double)здесь.вероятность())).слово, HomeGuess.словами(здесь.улики()), HomeGuess.материалом(здесь.доли()).isEmpty() ? "" : "; " + HomeGuess.материалом(здесь.доли())) + (здесь.природные() < 0.05f ? "" : String.format(Locale.ROOT, "; стены природные %.0f%%", Float.valueOf(здесь.природные() * 100.0f))) + (здесь.обжито() < 0.05f ? "" : String.format(Locale.ROOT, "; обжито %.0f%%", Float.valueOf(здесь.обжито() * 100.0f))) + (String)(здесь.боря() < 0 ? "" : "; Боря: «" + HomeGuess.Ступень.values()[здесь.боря()].слово + "»"))), true);
    }

    private static HomeZones.Зона где(double px, double pz) {
        HomeZones.Зона ближе = null;
        double лучше = Double.MAX_VALUE;
        for (HomeZones.Зона з : зоны) {
            if (PlacedRenderer.внутри(з, px, pz)) {
                return з;
            }
            double cx = 0.0;
            double cz = 0.0;
            for (int i = 0; i < з.x().length; ++i) {
                cx += (double)(з.x()[i] / (float)з.x().length);
                cz += (double)(з.z()[i] / (float)з.z().length);
            }
            double д = (cx - px) * (cx - px) + (cz - pz) * (cz - pz);
            if (!(д < лучше)) continue;
            лучше = д;
            ближе = з;
        }
        return ближе;
    }

    private static boolean внутри(HomeZones.Зона з, double px, double pz) {
        int n = з.x().length;
        for (int i = 0; i < n; ++i) {
            int j = (i + 1) % n;
            if (!((double)(з.x()[j] - з.x()[i]) * (pz - (double)з.z()[i]) - (double)(з.z()[j] - з.z()[i]) * (px - (double)з.x()[i]) < 0.0)) continue;
            return false;
        }
        return true;
    }

    public static int[] контур(LongOpenHashSet s) {
        IntArrayList out = new IntArrayList();
        LongOpenHashSet[] видел = new LongOpenHashSet[]{new LongOpenHashSet(), new LongOpenHashSet(), new LongOpenHashSet()};
        LongIterator longIterator = s.iterator();
        while (longIterator.hasNext()) {
            long к = (Long)longIterator.next();
            int x = class_2338.method_10061((long)к);
            int y = class_2338.method_10071((long)к);
            int z = class_2338.method_10083((long)к);
            for (int ось = 0; ось < 3; ++ось) {
                for (int a = 0; a <= 1; ++a) {
                    for (int b = 0; b <= 1; ++b) {
                        boolean p11;
                        boolean p01;
                        boolean p10;
                        boolean p00;
                        int ez;
                        int ey;
                        int ex = x + (ось == 0 ? 0 : a);
                        if (!видел[ось].add(class_2338.method_10064((int)ex, (int)(ey = y + (ось == 1 ? 0 : (ось == 0 ? a : b))), (int)(ez = z + (ось == 2 ? 0 : b))))) continue;
                        if (ось == 0) {
                            p00 = s.contains(class_2338.method_10064((int)ex, (int)(ey - 1), (int)(ez - 1)));
                            p10 = s.contains(class_2338.method_10064((int)ex, (int)ey, (int)(ez - 1)));
                            p01 = s.contains(class_2338.method_10064((int)ex, (int)(ey - 1), (int)ez));
                            p11 = s.contains(class_2338.method_10064((int)ex, (int)ey, (int)ez));
                        } else if (ось == 1) {
                            p00 = s.contains(class_2338.method_10064((int)(ex - 1), (int)ey, (int)(ez - 1)));
                            p10 = s.contains(class_2338.method_10064((int)ex, (int)ey, (int)(ez - 1)));
                            p01 = s.contains(class_2338.method_10064((int)(ex - 1), (int)ey, (int)ez));
                            p11 = s.contains(class_2338.method_10064((int)ex, (int)ey, (int)ez));
                        } else {
                            p00 = s.contains(class_2338.method_10064((int)(ex - 1), (int)(ey - 1), (int)ez));
                            p10 = s.contains(class_2338.method_10064((int)ex, (int)(ey - 1), (int)ez));
                            p01 = s.contains(class_2338.method_10064((int)(ex - 1), (int)ey, (int)ez));
                            p11 = s.contains(class_2338.method_10064((int)ex, (int)ey, (int)ez));
                        }
                        int n = (p00 ? 1 : 0) + (p10 ? 1 : 0) + (p01 ? 1 : 0) + (p11 ? 1 : 0);
                        if (n != 1 && n != 3 && (n != 2 || p00 != p11)) continue;
                        out.add(ex);
                        out.add(ey);
                        out.add(ez);
                        out.add(ex + (ось == 0 ? 1 : 0));
                        out.add(ey + (ось == 1 ? 1 : 0));
                        out.add(ez + (ось == 2 ? 1 : 0));
                    }
                }
            }
        }
        return out.toIntArray();
    }

    public static void render(WorldRenderContext context) {
        if (режим == 0 || (режим == 1 ? рёбра.length == 0 : зоны.isEmpty())) {
            return;
        }
        class_4587 stack = context.matrixStack();
        class_243 камера = context.camera().method_19326();
        RenderSystem.enableBlend();
        RenderSystem.blendFuncSeparate((GlStateManager.class_4535)GlStateManager.class_4535.SRC_ALPHA, (GlStateManager.class_4534)GlStateManager.class_4534.ONE_MINUS_SRC_ALPHA, (GlStateManager.class_4535)GlStateManager.class_4535.ONE, (GlStateManager.class_4534)GlStateManager.class_4534.ZERO);
        RenderSystem.lineWidth((float)2.5f);
        RenderSystem.depthMask((boolean)false);
        RenderSystem.disableCull();
        RenderSystem.setShader(class_757::method_34535);
        RenderSystem.disableDepthTest();
        PlacedRenderer.показать(stack, камера, 0.3f);
        RenderSystem.enableDepthTest();
        PlacedRenderer.показать(stack, камера, 1.0f);
        RenderSystem.enableCull();
        RenderSystem.depthMask((boolean)true);
        RenderSystem.disableBlend();
    }

    private static void показать(class_4587 stack, class_243 камера, float альфа) {
        class_287 buffer = class_289.method_1348().method_60827(class_293.class_5596.field_27377, class_290.field_29337);
        class_4587.class_4665 pose = stack.method_23760();
        if (режим == 1) {
            int i = 0;
            while (i + 5 < рёбра.length) {
                PlacedRenderer.линия(buffer, pose, камера, ЦВЕТ, альфа, рёбра[i], рёбра[i + 1], рёбра[i + 2], рёбра[i + 3], рёбра[i + 4], рёбра[i + 5]);
                i += 6;
            }
        } else {
            for (HomeZones.Зона з : зоны) {
                float[] цвет = PlacedRenderer.цвет(з.вероятность());
                int n = з.x().length;
                for (int i = 0; i < n; ++i) {
                    int j = (i + 1) % n;
                    PlacedRenderer.линия(buffer, pose, камера, цвет, альфа, з.x()[i], з.низ(), з.z()[i], з.x()[j], з.низ(), з.z()[j]);
                    PlacedRenderer.линия(buffer, pose, камера, цвет, альфа, з.x()[i], з.верх(), з.z()[i], з.x()[j], з.верх(), з.z()[j]);
                    PlacedRenderer.линия(buffer, pose, камера, цвет, альфа, з.x()[i], з.низ(), з.z()[i], з.x()[i], з.верх(), з.z()[i]);
                }
            }
        }
        class_286.method_43433((class_9801)buffer.method_60800());
    }

    private static float[] цвет(float p) {
        float[] fArray;
        switch (HomeGuess.ступень(p)) {
            default: {
                throw new MatchException(null, null);
            }
            case ПОСТРОЙКА: {
                float[] fArray2 = new float[3];
                fArray2[0] = 0.6f;
                fArray2[1] = 0.6f;
                fArray = fArray2;
                fArray2[2] = 0.6f;
                break;
            }
            case ВРЕМЯНКА: {
                float[] fArray3 = new float[3];
                fArray3[0] = 1.0f;
                fArray3[1] = 0.65f;
                fArray = fArray3;
                fArray3[2] = 0.2f;
                break;
            }
            case ПОЧТИ_ДОМ: {
                float[] fArray4 = new float[3];
                fArray4[0] = 0.75f;
                fArray4[1] = 0.95f;
                fArray = fArray4;
                fArray4[2] = 0.3f;
                break;
            }
            case ДОМ: {
                float[] fArray5 = new float[3];
                fArray5[0] = 0.25f;
                fArray5[1] = 1.0f;
                fArray = fArray5;
                fArray5[2] = 0.35f;
            }
        }
        return fArray;
    }

    private static void линия(class_287 buffer, class_4587.class_4665 pose, class_243 камера, float[] цвет, float альфа, double x1, double y1, double z1, double x2, double y2, double z2) {
        double dx = x2 - x1;
        double dy = y2 - y1;
        double dz = z2 - z1;
        double длина = Math.sqrt(dx * dx + dy * dy + dz * dz);
        if (длина < 1.0E-9) {
            return;
        }
        float nx = (float)(dx / длина);
        float ny = (float)(dy / длина);
        float nz = (float)(dz / длина);
        buffer.method_56824(pose, (float)(x1 - камера.field_1352), (float)(y1 - камера.field_1351), (float)(z1 - камера.field_1350)).method_22915(цвет[0], цвет[1], цвет[2], альфа).method_60831(pose, nx, ny, nz);
        buffer.method_56824(pose, (float)(x2 - камера.field_1352), (float)(y2 - камера.field_1351), (float)(z2 - камера.field_1350)).method_22915(цвет[0], цвет[1], цвет[2], альфа).method_60831(pose, nx, ny, nz);
    }

    static {
        клетки = new LongOpenHashSet();
        рёбра = new int[0];
        зоны = List.of();
    }
}

