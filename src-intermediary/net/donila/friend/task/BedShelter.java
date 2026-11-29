/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.task;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import net.donila.friend.McFriend;
import net.donila.friend.entity.BoryaEntity;
import net.donila.friend.home.BoryaBed;
import net.donila.friend.home.HomeMemory;
import net.donila.friend.move.Route;
import net.donila.friend.move.Terrain;
import net.donila.friend.move.Thinker;
import net.minecraft.class_1922;
import net.minecraft.class_1937;
import net.minecraft.class_2323;
import net.minecraft.class_2338;
import net.minecraft.class_2349;
import net.minecraft.class_2350;
import net.minecraft.class_2382;
import net.minecraft.class_2533;
import net.minecraft.class_2680;
import net.minecraft.class_2902;
import net.minecraft.class_3218;
import net.minecraft.class_3481;

public final class BedShelter {
    static final int ДАЛЬ = 50;
    static final int ЗА_ТИК = 400;
    static final int ВНИЗ = 12;
    static final int ПО_ВЫСОТЕ = 24;
    static final int ПУТЕЙ = 8;
    static final int РЯДОМ_С_НЕУДАЧЕЙ = 3;
    private Шаг шаг = Шаг.НЕ_ИЩЕТ;
    private class_2338 откуда;
    private HomeMemory.Дом дом;
    private int кольцо;
    private int вКольце;
    private final List<Место> кандидаты = new ArrayList<Место>();
    private final List<class_2338> неудачи = new ArrayList<class_2338>();
    private Thinker дорога;
    private Место пробуем;
    private Место нашёл;
    private int путей;
    private int столбов;
    private String итог = "";

    Место место() {
        return this.шаг == Шаг.НАШЁЛ ? this.нашёл : null;
    }

    boolean нет() {
        return this.шаг == Шаг.НЕТ;
    }

    String итог() {
        return this.итог;
    }

    void искать(BoryaEntity who, class_2338 откуда, Set<class_2338> кроме) {
        this.бросить();
        this.откуда = откуда.method_10062();
        this.дом = who.дом().дом();
        this.кольцо = 0;
        this.вКольце = 0;
        this.путей = 0;
        this.столбов = 0;
        this.кандидаты.clear();
        this.неудачи.clear();
        this.неудачи.addAll(кроме);
        this.нашёл = null;
        this.итог = "";
        this.шаг = Шаг.КОЛЬЦА;
    }

    void бросить() {
        if (this.дорога != null) {
            this.дорога.drop();
            this.дорога = null;
        }
        this.шаг = Шаг.НЕ_ИЩЕТ;
    }

    void tick(BoryaEntity who) {
        class_1937 class_19372 = who.method_37908();
        if (!(class_19372 instanceof class_3218)) {
            return;
        }
        class_3218 мир = (class_3218)class_19372;
        switch (this.шаг.ordinal()) {
            case 1: {
                this.кольца(who, мир);
                break;
            }
            case 2: {
                this.ждатьДорогу(who);
                break;
            }
        }
    }

    private void кольца(BoryaEntity who, class_3218 мир) {
        int осталось = 400;
        while (осталось > 0) {
            int длина;
            if (this.кольцо > 50) {
                this.кандидаты.sort(Comparator.comparing(м -> !м.вДоме()).thenComparingDouble(Место::даль));
                this.следующий(who);
                return;
            }
            int r = this.кольцо;
            int n = длина = r == 0 ? 1 : 8 * r;
            while (this.вКольце < длина && осталось > 0) {
                int[] dxz = BedShelter.наКольце(r, this.вКольце);
                if (dxz[0] * dxz[0] + dxz[1] * dxz[1] <= 2500) {
                    ++this.столбов;
                    Место м2 = this.вСтолбе(мир, this.откуда.method_10263() + dxz[0], this.откуда.method_10260() + dxz[1], who.method_17682());
                    if (м2 != null) {
                        this.кандидаты.add(м2);
                    }
                }
                ++this.вКольце;
                --осталось;
            }
            if (this.вКольце < длина) {
                return;
            }
            ++this.кольцо;
            this.вКольце = 0;
        }
    }

    private static int[] наКольце(int r, int i) {
        int[] nArray;
        if (r == 0) {
            return new int[]{0, 0};
        }
        int сторона = 2 * r;
        int грань = i / сторона;
        int шаг = i % сторона;
        switch (грань) {
            case 0: {
                int[] nArray2 = new int[2];
                nArray2[0] = -r + шаг;
                nArray = nArray2;
                nArray2[1] = -r;
                break;
            }
            case 1: {
                int[] nArray3 = new int[2];
                nArray3[0] = r;
                nArray = nArray3;
                nArray3[1] = -r + шаг;
                break;
            }
            case 2: {
                int[] nArray4 = new int[2];
                nArray4[0] = r - шаг;
                nArray = nArray4;
                nArray4[1] = r;
                break;
            }
            default: {
                int[] nArray5 = new int[2];
                nArray5[0] = -r;
                nArray = nArray5;
                nArray5[1] = r - шаг;
            }
        }
        return nArray;
    }

    private Место вСтолбе(class_3218 мир, int x, int z, double рост) {
        if (!мир.method_8393(x >> 4, z >> 4)) {
            return null;
        }
        int верх = мир.method_8624(class_2902.class_2903.field_13203, x, z);
        int низ = Math.max(верх - 12, this.откуда.method_10264() - 24);
        class_2338.class_2339 где = new class_2338.class_2339();
        for (int y = Math.min(верх, this.откуда.method_10264() + 24); y >= низ; --y) {
            Место м;
            где.method_10103(x, y, z);
            if (где.method_10262((class_2382)this.откуда) > 2500.0 || (м = BedShelter.место(мир, где.method_10062(), рост, this.дом, this.откуда)) == null) continue;
            return м;
        }
        return null;
    }

    static Место место(class_3218 мир, class_2338 голова, double рост, HomeMemory.Дом дом, class_2338 откуда) {
        if (!BedShelter.клетка(мир, голова)) {
            return null;
        }
        Место наКровать = null;
        for (class_2350 смотрит : class_2350.class_2353.field_11062) {
            class_2338 встать = BedShelter.годится(мир, голова, смотрит, рост);
            if (встать == null) continue;
            Место м = new Место(голова, смотрит, встать, дом != null && BoryaBed.вДоме(дом, голова), Math.sqrt(голова.method_10262((class_2382)откуда)));
            if (!встать.equals((Object)голова)) {
                return м;
            }
            if (наКровать != null) continue;
            наКровать = м;
        }
        return наКровать;
    }

    public static class_2338 годится(class_3218 мир, class_2338 голова, class_2350 смотрит, double рост) {
        class_2338 ноги = голова.method_10093(смотрит.method_10153());
        if (!BedShelter.клетка(мир, голова) || !BedShelter.клетка(мир, ноги)) {
            return null;
        }
        for (class_2338 половина : new class_2338[]{голова, ноги}) {
            for (class_2350 d : class_2350.class_2353.field_11062) {
                class_2338 рядом = половина.method_10093(d);
                if (рядом.equals((Object)голова) || рядом.equals((Object)ноги) || !мир.method_8316(рядом).method_15769() || !Terrain.standable((class_1922)мир, рядом, рост)) continue;
                return рядом.method_10062();
            }
        }
        if (BedShelter.пусто(мир, голова.method_10084()) && BedShelter.пусто(мир, голова.method_10086(2))) {
            return голова.method_10062();
        }
        return null;
    }

    static boolean клетка(class_3218 мир, class_2338 к) {
        class_2680 s = мир.method_8320(к);
        if (!s.method_26227().method_15769() || s.method_26164(class_3481.field_21952) || !s.method_26215() && !s.method_45474()) {
            return false;
        }
        class_2338 под = к.method_10074();
        if (!мир.method_8320(под).method_26206((class_1922)мир, под, class_2350.field_11036)) {
            return false;
        }
        return BedShelter.подКрышей(мир, к) && !BedShelter.уДвери(мир, к);
    }

    static boolean подКрышей(class_3218 мир, class_2338 к) {
        return мир.method_8598(class_2902.class_2903.field_13197, к).method_10264() > к.method_10264() + 1;
    }

    private static boolean уДвери(class_3218 мир, class_2338 к) {
        for (class_2350 d : class_2350.class_2353.field_11062) {
            class_2680 s = мир.method_8320(к.method_10093(d));
            if (!(s.method_26204() instanceof class_2323) && !(s.method_26204() instanceof class_2349) && !(s.method_26204() instanceof class_2533)) continue;
            return true;
        }
        return false;
    }

    private static boolean пусто(class_3218 мир, class_2338 к) {
        return мир.method_8320(к).method_26220((class_1922)мир, к).method_1110() && мир.method_8316(к).method_15769();
    }

    private void следующий(BoryaEntity who) {
        this.кандидаты.removeIf(м -> this.уНеудачи(м.голова()));
        if (this.кандидаты.isEmpty()) {
            this.кончить(String.format(Locale.ROOT, "под крышей мест нет до %d бл, столбов %d, путей %d", 50, this.столбов, this.путей));
            return;
        }
        if (this.путей >= 8) {
            this.кончить(String.format(Locale.ROOT, "до %d ближних не дойти, столбов %d", this.путей, this.столбов));
            return;
        }
        this.пробуем = this.кандидаты.remove(0);
        ++this.путей;
        this.дорога = Thinker.start(who.method_37908(), who.method_24515(), this.пробуем.встать(), who.body(), 0.0, false);
        this.шаг = Шаг.ПУТЬ;
    }

    private void ждатьДорогу(BoryaEntity who) {
        if (this.дорога == null || !this.дорога.ready()) {
            return;
        }
        Route ответ = this.дорога.answer();
        this.дорога = null;
        if (ответ.reached()) {
            this.нашёл = this.пробуем;
            this.шаг = Шаг.НАШЁЛ;
            McFriend.LOGGER.info("Боря: навес для кровати — {} (столбов {}, путей {})", new Object[]{this.нашёл.словами(), this.столбов, this.путей});
            return;
        }
        McFriend.LOGGER.info("Боря: навес для кровати {} — не дойти: {}", (Object)this.пробуем.голова().method_23854(), (Object)ответ.why());
        this.неудачи.add(this.пробуем.голова());
        this.следующий(who);
    }

    private boolean уНеудачи(class_2338 где) {
        for (class_2338 н : this.неудачи) {
            if (н.method_19455((class_2382)где) > 3) continue;
            return true;
        }
        return false;
    }

    private void кончить(String почему) {
        this.шаг = Шаг.НЕТ;
        this.итог = почему;
        McFriend.LOGGER.info("Боря: навеса для кровати нет — {}", (Object)почему);
    }

    private static enum Шаг {
        НЕ_ИЩЕТ,
        КОЛЬЦА,
        ПУТЬ,
        НАШЁЛ,
        НЕТ;

    }

    record Место(class_2338 голова, class_2350 смотрит, class_2338 встать, boolean вДоме, double даль) {
        class_2338 ноги() {
            return this.голова.method_10093(this.смотрит.method_10153());
        }

        String словами() {
            return String.format(Locale.ROOT, "%s%s, %.0f бл от старой, встать %s", this.голова.method_23854(), this.вДоме ? " в доме" : "", this.даль, this.встать.equals((Object)this.голова) ? "на кровать" : "рядом");
        }
    }
}

