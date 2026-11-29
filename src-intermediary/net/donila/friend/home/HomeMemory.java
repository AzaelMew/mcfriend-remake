/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.home;

import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import net.donila.friend.diary.Diary;
import net.donila.friend.entity.BoryaEntity;
import net.donila.friend.home.HomeGuess;
import net.donila.friend.home.Presence;
import net.donila.friend.home.Zones;
import net.minecraft.class_1301;
import net.minecraft.class_1657;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2487;
import net.minecraft.class_2495;
import net.minecraft.class_2520;
import net.minecraft.class_3218;
import net.minecraft.class_3222;

public final class HomeMemory {
    public static final int КАЖДЫЕ = 200;
    private static final int РАДИУС = 48;
    private static final int ВИДНО = 44;
    private static final double ИГРОК_ДАЛЬШЕ = 128.0;
    private static final double ТОТ_ЖЕ = 3.0;
    public static final String НАШЁЛ = "дом нашёл";
    public static final String ПЕРЕЕЗД = "дом переезд";
    public static final String СТУПЕНЬ = "дом ступень";
    private Дом дом;
    private Дом ждёт;
    private int тиков;
    private List<HomeGuess.Оценка> последние = List.of();
    private class_3222 игрок;
    static final double ДРУГИЕ_ЗА = 0.5;
    static final int НОЧЕЙ_ПОДРЯД = 2;
    static final long НЕ_БЫЛ = 72000L;
    static final double БЫЛ_У = 16.0;
    private int ночей;
    private double другойX;
    private double другойZ;
    private long день = -1L;

    public Дом дом() {
        return this.дом;
    }

    public void поставить(Дом дом) {
        this.дом = дом;
        this.ждёт = null;
    }

    public void забыть() {
        this.дом = null;
        this.ждёт = null;
        this.ночей = 0;
    }

    public List<HomeGuess.Оценка> последние() {
        return this.последние;
    }

    public class_3222 игрок() {
        return this.игрок;
    }

    public boolean tick(BoryaEntity who) {
        class_3222 игрок;
        class_1937 class_19372;
        if (++this.тиков < 200 || !((class_19372 = who.method_37908()) instanceof class_3218)) {
            return false;
        }
        class_3218 мир = (class_3218)class_19372;
        this.тиков = 0;
        class_1657 class_16572 = мир.method_8604(who.method_23317(), who.method_23318(), who.method_23321(), 128.0, class_1301.field_6155);
        if (class_16572 instanceof class_3222 && (игрок = (class_3222)class_16572).method_5805()) {
            this.проверить(who, игрок);
            return true;
        }
        return false;
    }

    public void проверить(BoryaEntity who, class_3222 игрок) {
        class_3218 мир = игрок.method_51469();
        long сейчас = мир.method_8510();
        List<HomeGuess.Оценка> рядом = HomeGuess.оценить(мир, игрок.method_24515(), 48, игрок);
        this.последние = рядом;
        this.игрок = игрок;
        this.ночи(игрок, рядом);
        Дом предложено = this.предложить(игрок, рядом, сейчас);
        if (HomeMemory.одно(предложено, this.дом)) {
            this.дом = предложено;
            this.ждёт = null;
            return;
        }
        if (this.ждёт != null && HomeMemory.одно(предложено, this.ждёт)) {
            this.записать(who, this.дом, предложено, сейчас);
            if (this.дом != null && предложено != null && !this.дом.тамЖе(предложено)) {
                this.ночей = 0;
            }
            this.дом = предложено;
            this.ждёт = null;
            return;
        }
        this.ждёт = предложено;
    }

    private Дом предложить(class_3222 игрок, List<HomeGuess.Оценка> рядом, long сейчас) {
        HomeGuess.Оценка лучший;
        class_2338 кровать;
        if (this.дом != null && this.ночей >= 2 && this.неБыл(игрок, сейчас)) {
            Iterator<HomeGuess.Оценка> новый;
            Iterator<HomeGuess.Оценка> iterator = новый = рядом.isEmpty() ? null : рядом.get(0);
            if (новый != null && ((HomeGuess.Оценка)((Object)новый)).ступень().ordinal() >= HomeGuess.Ступень.ПОЧТИ_ДОМ.ordinal() && !this.тот(this.дом, (HomeGuess.Оценка)((Object)новый))) {
                return this.какДом((HomeGuess.Оценка)((Object)новый), игрок, сейчас);
            }
        }
        if (this.дом == null) {
            for (HomeGuess.Оценка о : рядом) {
                if (!о.есть(HomeGuess.Улика.НОЧУЕТ)) continue;
                return this.какДом(о, игрок, сейчас);
            }
        }
        boolean видно = this.дом != null && this.видно(this.дом, игрок);
        class_2338 class_23382 = кровать = игрок.method_26281() == игрок.method_51469().method_27983() ? игрок.method_26280() : null;
        if (this.дом != null && !видно && кровать != null && Math.hypot((double)кровать.method_10263() + 0.5 - this.дом.x(), (double)кровать.method_10260() + 0.5 - this.дом.z()) <= 9.0) {
            return this.дом;
        }
        Дом нынешний = this.дом;
        if (видно) {
            HomeGuess.Оценка найден = null;
            for (HomeGuess.Оценка о : рядом) {
                if (!this.тот(this.дом, о)) continue;
                найден = о;
                break;
            }
            нынешний = найден != null ? this.какДом(найден, игрок, сейчас) : new Дом(this.дом.x(), this.дом.z(), this.дом.низ(), this.дом.верх(), this.дом.углыX(), this.дом.углыZ(), HomeGuess.Ступень.ПОСТРОЙКА, 0.0, false, this.дом.с(), this.дом.чей());
        }
        HomeGuess.Оценка оценка = лучший = рядом.isEmpty() ? null : рядом.get(0);
        if (лучший != null && лучший.ступень().ordinal() >= HomeGuess.Ступень.ПОЧТИ_ДОМ.ordinal() && (нынешний == null || !this.тот(нынешний, лучший) && лучший.вероятность() * 0.5 > нынешний.вероятность() + 0.05)) {
            return this.какДом(лучший, игрок, сейчас);
        }
        return нынешний;
    }

    private void ночи(class_3222 игрок, List<HomeGuess.Оценка> рядом) {
        long день = игрок.method_51469().method_8532() / 24000L;
        if (this.день < 0L || день < this.день) {
            this.день = день;
            return;
        }
        if (день == this.день) {
            return;
        }
        HomeGuess.Оценка там = null;
        if (this.дом != null && день - this.день == 1L) {
            for (HomeGuess.Оценка о : рядом) {
                if (!о.есть(HomeGuess.Улика.НОЧУЕТ) || о.ступень().ordinal() < HomeGuess.Ступень.ПОЧТИ_ДОМ.ordinal() || this.тот(this.дом, о)) continue;
                там = о;
                break;
            }
        }
        if (там == null) {
            this.ночей = 0;
        } else {
            double cx = 0.0;
            double cz = 0.0;
            int n = там.зона().x().length;
            for (int i = 0; i < n; ++i) {
                cx += там.зона().x()[i] / (double)n;
                cz += там.зона().z()[i] / (double)n;
            }
            this.ночей = this.ночей > 0 && Math.hypot(cx - this.другойX, cz - this.другойZ) <= 9.0 ? this.ночей + 1 : 1;
            this.другойX = cx;
            this.другойZ = cz;
        }
        this.день = день;
    }

    private boolean неБыл(class_3222 игрок, long сейчас) {
        long был = Presence.of(игрок.method_51469()).последний(игрок.method_5667(), this.дом.x(), this.дом.z(), this.дом.низ(), this.дом.верх(), 16.0);
        return был == Long.MIN_VALUE || сейчас - был >= 72000L;
    }

    private Дом какДом(HomeGuess.Оценка о, class_3222 игрок, long сейчас) {
        Zones.Зона з = о.зона();
        double cx = 0.0;
        double cz = 0.0;
        float[] ux = new float[з.x().length];
        float[] uz = new float[з.z().length];
        for (int i = 0; i < ux.length; ++i) {
            cx += з.x()[i] / (double)ux.length;
            cz += з.z()[i] / (double)uz.length;
            ux[i] = (float)з.x()[i];
            uz[i] = (float)з.z()[i];
        }
        boolean тотЖе = this.дом != null && this.тот(this.дом, о);
        HomeGuess.Ступень ступень = тотЖе ? HomeGuess.ступень(о.вероятность(), this.дом.ступень()) : о.ступень();
        return new Дом(тотЖе ? this.дом.x() : cx, тотЖе ? this.дом.z() : cz, з.низ(), з.верх(), ux, uz, ступень, о.вероятность(), о.есть(HomeGuess.Улика.НОЧУЕТ), тотЖе ? this.дом.с() : сейчас, игрок.method_5667());
    }

    private boolean тот(Дом дом, HomeGuess.Оценка о) {
        if (дом == null) {
            return false;
        }
        if (HomeGuess.внутри(о.зона(), дом.x(), дом.z())) {
            return true;
        }
        double cx = 0.0;
        double cz = 0.0;
        int n = о.зона().x().length;
        for (int i = 0; i < n; ++i) {
            cx += о.зона().x()[i] / (double)n;
            cz += о.зона().z()[i] / (double)n;
        }
        return Math.hypot(cx - дом.x(), cz - дом.z()) <= 3.0;
    }

    private boolean видно(Дом дом, class_3222 игрок) {
        return Math.abs(дом.x() - игрок.method_23317()) <= 44.0 && Math.abs(дом.z() - игрок.method_23321()) <= 44.0 && Math.abs((double)дом.низ() - игрок.method_23318()) <= 44.0 && игрок.method_51469().method_14178().method_21730((int)Math.floor(дом.x()) >> 4, (int)Math.floor(дом.z()) >> 4) != null;
    }

    private static boolean одно(Дом а, Дом б) {
        if (а == null || б == null) {
            return а == б;
        }
        return а.тамЖе(б) && а.ступень() == б.ступень();
    }

    private void записать(BoryaEntity who, Дом было, Дом стало, long сейчас) {
        if (стало == null) {
            return;
        }
        String где = String.format(Locale.ROOT, "%.0f %.0f", стало.x(), стало.z());
        if (было == null) {
            who.diary().write(сейчас, НАШЁЛ, стало.ступень().слово, "", 1, "", String.format(Locale.ROOT, "%.0f%%%s, у %s", стало.вероятность() * 100.0, стало.ночует() ? ", ты тут ночуешь" : "", где));
        } else if (!было.тамЖе(стало)) {
            who.diary().write(сейчас, ПЕРЕЕЗД, стало.ступень().слово, "", 1, "", String.format(Locale.ROOT, "%.0f%%%s, у %s", стало.вероятность() * 100.0, стало.ночует() ? ", ты тут ночуешь" : "", где));
        } else {
            who.diary().write(сейчас, СТУПЕНЬ, было.ступень().слово + " → " + стало.ступень().слово, "", 1, "", String.format(Locale.ROOT, "%.0f%%, у %s", стало.вероятность() * 100.0, где));
        }
    }

    public void save(class_2487 tag) {
        tag.method_10569("ДомНочей", this.ночей);
        tag.method_10549("ДомДругойX", this.другойX);
        tag.method_10549("ДомДругойZ", this.другойZ);
        tag.method_10544("ДомДень", this.день);
        if (this.дом == null) {
            return;
        }
        class_2487 д = new class_2487();
        д.method_10549("x", this.дом.x());
        д.method_10549("z", this.дом.z());
        д.method_10569("низ", this.дом.низ());
        д.method_10569("верх", this.дом.верх());
        д.method_10566("углыX", (class_2520)new class_2495(HomeMemory.биты(this.дом.углыX())));
        д.method_10566("углыZ", (class_2520)new class_2495(HomeMemory.биты(this.дом.углыZ())));
        д.method_10582("ступень", this.дом.ступень().name());
        д.method_10549("вероятность", this.дом.вероятность());
        д.method_10556("ночует", this.дом.ночует());
        д.method_10544("с", this.дом.с());
        if (this.дом.чей() != null) {
            д.method_25927("чей", this.дом.чей());
        }
        tag.method_10566("Дом", (class_2520)д);
    }

    public void load(class_2487 tag) {
        HomeGuess.Ступень ступень;
        this.дом = null;
        this.ждёт = null;
        this.ночей = tag.method_10550("ДомНочей");
        this.другойX = tag.method_10574("ДомДругойX");
        this.другойZ = tag.method_10574("ДомДругойZ");
        long l = this.день = tag.method_10545("ДомДень") ? tag.method_10537("ДомДень") : -1L;
        if (!tag.method_10545("Дом")) {
            return;
        }
        class_2487 д = tag.method_10562("Дом");
        try {
            ступень = HomeGuess.Ступень.valueOf(д.method_10558("ступень"));
        }
        catch (IllegalArgumentException беда) {
            ступень = HomeGuess.Ступень.ПОСТРОЙКА;
        }
        this.дом = new Дом(д.method_10574("x"), д.method_10574("z"), д.method_10550("низ"), д.method_10550("верх"), HomeMemory.числа(д.method_10561("углыX")), HomeMemory.числа(д.method_10561("углыZ")), ступень, д.method_10574("вероятность"), д.method_10577("ночует"), д.method_10537("с"), д.method_25928("чей") ? д.method_25926("чей") : null);
    }

    private static int[] биты(float[] a) {
        int[] b = new int[a.length];
        for (int i = 0; i < a.length; ++i) {
            b[i] = Float.floatToIntBits(a[i]);
        }
        return b;
    }

    private static float[] числа(int[] b) {
        float[] a = new float[b.length];
        for (int i = 0; i < b.length; ++i) {
            a[i] = Float.intBitsToFloat(b[i]);
        }
        return a;
    }

    static {
        Diary.класс(НАШЁЛ, Diary.Класс.ВПЕЧАТЛЕНИЯ);
        Diary.класс(ПЕРЕЕЗД, Diary.Класс.ВПЕЧАТЛЕНИЯ);
        Diary.класс(СТУПЕНЬ, Diary.Класс.ВПЕЧАТЛЕНИЯ);
    }

    public record Дом(double x, double z, int низ, int верх, float[] углыX, float[] углыZ, HomeGuess.Ступень ступень, double вероятность, boolean ночует, long с, UUID чей) {
        boolean тамЖе(Дом другой) {
            return другой != null && Math.hypot(this.x - другой.x, this.z - другой.z) <= 3.0;
        }
    }
}

