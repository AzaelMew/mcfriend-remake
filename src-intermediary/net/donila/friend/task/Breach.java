/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.task;

import it.unimi.dsi.fastutil.longs.Long2DoubleOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.util.List;
import java.util.Set;
import net.donila.friend.move.Terrain;
import net.minecraft.class_1922;
import net.minecraft.class_2323;
import net.minecraft.class_2338;
import net.minecraft.class_2349;
import net.minecraft.class_2350;
import net.minecraft.class_2680;
import net.minecraft.class_2756;
import net.minecraft.class_2769;
import net.minecraft.class_3218;

public final class Breach {
    static final double РОСТ = 1.95;
    static final double ШИРИНА = 0.6;
    static final double ШАГ = 0.6;
    static final double ПРЫЖОК = 1.125;
    static final int УЛИЦА = 8;
    static final int КЛЕТОК = 20000;

    private Breach() {
    }

    public static Итог найти(class_3218 мир, class_2338 боря, Set<class_2338> дом, List<class_2338> злые, int падение, Set<class_2338> мимо) {
        if (дом.isEmpty()) {
            return new Итог(Вид.ЗАКРЫТО, null, null, 0);
        }
        int x0 = Integer.MAX_VALUE;
        int x1 = Integer.MIN_VALUE;
        int y0 = Integer.MAX_VALUE;
        int y1 = Integer.MIN_VALUE;
        int z0 = Integer.MAX_VALUE;
        int z1 = Integer.MIN_VALUE;
        for (class_2338 п : дом) {
            x0 = Math.min(x0, п.method_10263());
            x1 = Math.max(x1, п.method_10263());
            y0 = Math.min(y0, п.method_10264());
            y1 = Math.max(y1, п.method_10264());
            z0 = Math.min(z0, п.method_10260());
            z1 = Math.max(z1, п.method_10260());
        }
        int[] пределы = new int[]{x0 - 8, x1 + 8, y0 - 8, y1 + 8, z0 - 8, z1 + 8};
        Long2IntOpenHashMap цена = new Long2IntOpenHashMap();
        цена.defaultReturnValue(Integer.MAX_VALUE);
        Long2LongOpenHashMap откуда = new Long2LongOpenHashMap();
        Long2DoubleOpenHashMap ноги = new Long2DoubleOpenHashMap();
        LongOpenHashSet готово = new LongOpenHashSet();
        LongArrayFIFOQueue очередь = new LongArrayFIFOQueue();
        long старт = боря.method_10063();
        цена.put(старт, 0);
        ноги.put(старт, Terrain.footHeight((class_1922)мир, боря));
        очередь.enqueue(старт);
        while (!очередь.isEmpty()) {
            long к = очередь.dequeueLong();
            if (!готово.add(к)) continue;
            class_2338 сюда = class_2338.method_10092((long)к);
            int ц = цена.get(к);
            if (готово.size() > 20000 || Breach.улица(мир, сюда, пределы, злые)) {
                return Breach.итог(мир, к, ц, откуда, дом, готово.size(), цена);
            }
            double ногиСюда = ноги.get(к);
            for (class_2350 ход : class_2350.class_2353.field_11062) {
                if (Breach.дверьМешает(мир, сюда, ход, true)) continue;
                class_2338 колонна = сюда.method_10093(ход.method_10153());
                for (int dy = -1; dy <= падение + 1 && (dy < 2 || Terrain.clearBand((class_1922)мир, сюда, ногиСюда, (double)(сюда.method_10264() + dy) + 1.95)); ++dy) {
                    int новая;
                    double h;
                    double ногиОттуда;
                    class_2338 оттуда = колонна.method_10086(dy);
                    long о = оттуда.method_10063();
                    if (готово.contains(о) || мимо.contains(оттуда)) continue;
                    if (ноги.containsKey(о)) {
                        ногиОттуда = ноги.get(о);
                    } else {
                        ногиОттуда = Breach.ноги(мир, оттуда);
                        ноги.put(о, ногиОттуда);
                    }
                    if (Double.isNaN(ногиОттуда) || (h = ногиСюда - ногиОттуда) > 1.125 || h > 0.6 && !Terrain.clearBand((class_1922)мир, оттуда, ногиОттуда, ногиСюда + 1.95) || -h > (double)падение || -h > 0.6 && !Terrain.clearBand((class_1922)мир, сюда, ногиСюда, ногиОттуда + 1.95) || Breach.дверьМешает(мир, оттуда, ход, false) || (новая = ц + (Breach.дверьДома(мир, оттуда, дом) ? 1 : 0)) >= цена.get(о)) continue;
                    цена.put(о, новая);
                    откуда.put(о, к);
                    if (новая == ц) {
                        очередь.enqueueFirst(о);
                        continue;
                    }
                    очередь.enqueue(о);
                }
            }
        }
        return new Итог(Вид.ЗАКРЫТО, null, null, готово.size());
    }

    private static Итог итог(class_3218 мир, long конец, int цена, Long2LongOpenHashMap откуда, Set<class_2338> дом, int клеток, Long2IntOpenHashMap цены) {
        if (цена == 0) {
            return new Итог(Вид.ДЫРЯВЫЙ, null, null, клеток);
        }
        long к = конец;
        while (откуда.containsKey(к)) {
            class_2338 изнутри;
            class_2338 где = class_2338.method_10092((long)к);
            class_2338 class_23382 = изнутри = Breach.дверьДома(мир, где, дом) ? Breach.изнутри(мир, где, дом, цены) : null;
            if (изнутри != null) {
                return new Итог(Вид.ДВЕРЬ, где, изнутри, клеток);
            }
            к = откуда.get(к);
        }
        return new Итог(Вид.ДЫРЯВЫЙ, null, null, клеток);
    }

    private static class_2338 изнутри(class_3218 мир, class_2338 дверь, Set<class_2338> дом, Long2IntOpenHashMap цены) {
        class_2350 вдоль = (class_2350)мир.method_8320(дверь).method_11654((class_2769)class_2323.field_10938);
        int своя = цены.get(дверь.method_10063());
        class_2338 лучшая = null;
        int дешевле = своя;
        for (class_2338 рядом : new class_2338[]{дверь.method_10093(вдоль), дверь.method_10093(вдоль.method_10153())}) {
            int ц = цены.get(рядом.method_10063());
            if (!дом.contains(рядом) || ц >= дешевле) continue;
            дешевле = ц;
            лучшая = рядом;
        }
        return лучшая;
    }

    private static boolean улица(class_3218 мир, class_2338 где, int[] пределы, List<class_2338> злые) {
        int x = где.method_10263();
        int y = где.method_10264();
        int z = где.method_10260();
        if (x < пределы[0] || x > пределы[1] || y < пределы[2] || y > пределы[3] || z < пределы[4] || z > пределы[5]) {
            return true;
        }
        for (class_2338 з : злые) {
            if (Math.abs(x - з.method_10263()) > 1 || Math.abs(z - з.method_10260()) > 1 || Math.abs(y - з.method_10264()) > 2) continue;
            return true;
        }
        for (class_2350 к : class_2350.class_2353.field_11062) {
            if (мир.method_14178().method_21730(x + к.method_10148() >> 4, z + к.method_10165() >> 4) != null) continue;
            return true;
        }
        return false;
    }

    private static double ноги(class_3218 мир, class_2338 где) {
        class_2680 s = мир.method_8320(где);
        if (Breach.закрытаяКалитка(s) || Breach.закрытаяКалитка(мир.method_8320(где.method_10084())) || s.method_26204() instanceof class_2323 && s.method_11654((class_2769)class_2323.field_10946) == class_2756.field_12609 || мир.method_8320(где.method_10074()).method_26204() instanceof class_2323) {
            return Double.NaN;
        }
        boolean можно = Terrain.wet(s) ? !Terrain.wet((class_1922)мир, где.method_10084()) && Terrain.fits((class_1922)мир, где, 1.95, s) : Terrain.fits((class_1922)мир, где, 1.95, s) && Terrain.supported((class_1922)мир, где, s);
        return можно ? Terrain.footHeight((class_1922)мир, где, s) : Double.NaN;
    }

    private static boolean закрытаяКалитка(class_2680 s) {
        return s.method_26204() instanceof class_2349 && (Boolean)s.method_11654((class_2769)class_2349.field_11026) == false;
    }

    private static boolean дверьМешает(class_3218 мир, class_2338 клетка, class_2350 ход, boolean входит) {
        return Terrain.doorBars((class_1922)мир, клетка, ход, входит, 0.6) || Terrain.doorBars((class_1922)мир, клетка.method_10084(), ход, входит, 0.6);
    }

    static boolean дверьДома(class_3218 мир, class_2338 где, Set<class_2338> дом) {
        class_2680 s = мир.method_8320(где);
        if (!Terrain.openableDoor(s) || s.method_11654((class_2769)class_2323.field_10946) != class_2756.field_12607 || !((Boolean)s.method_11654((class_2769)class_2323.field_10945)).booleanValue()) {
            return false;
        }
        class_2350 вдоль = (class_2350)s.method_11654((class_2769)class_2323.field_10938);
        return дом.contains(где.method_10093(вдоль)) || дом.contains(где.method_10093(вдоль.method_10153()));
    }

    public record Итог(Вид вид, class_2338 дверь, class_2338 изнутри, int клеток) {
    }

    public static enum Вид {
        ЗАКРЫТО,
        ДЫРЯВЫЙ,
        ДВЕРЬ;

    }
}

