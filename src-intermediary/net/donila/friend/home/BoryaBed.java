/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.home;

import java.util.HashSet;
import java.util.Set;
import net.donila.friend.McFriend;
import net.donila.friend.diary.Diary;
import net.donila.friend.entity.BoryaEntity;
import net.donila.friend.home.HomeMemory;
import net.donila.friend.home.Placed;
import net.donila.friend.perception.Weather;
import net.donila.friend.talk.Lines;
import net.donila.friend.talk.Remark;
import net.donila.friend.task.NothingToDo;
import net.donila.friend.task.Sights;
import net.donila.friend.task.Sleep;
import net.donila.friend.task.Task;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1304;
import net.minecraft.class_1309;
import net.minecraft.class_1748;
import net.minecraft.class_1799;
import net.minecraft.class_1922;
import net.minecraft.class_1935;
import net.minecraft.class_1937;
import net.minecraft.class_1959;
import net.minecraft.class_2244;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2374;
import net.minecraft.class_238;
import net.minecraft.class_2382;
import net.minecraft.class_243;
import net.minecraft.class_2487;
import net.minecraft.class_2498;
import net.minecraft.class_2520;
import net.minecraft.class_2680;
import net.minecraft.class_2742;
import net.minecraft.class_2769;
import net.minecraft.class_2960;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3419;
import net.minecraft.class_4153;
import net.minecraft.class_5712;
import net.minecraft.class_6880;
import net.minecraft.class_7477;
import net.minecraft.class_7923;

public final class BoryaBed {
    public static final String МОЯ = "моя кровать";
    public static final String ЗАНЯЛ = "ты лёг в мою кровать";
    public static final String СЛОМАЛИ = "сломали мою кровать";
    private static final Object ГДЕ_БЫЛА = new Object();
    private static final Object НОВАЯ = new Object();
    public static final String ПЕРЕНЁС = "перенёс кровать";
    public static final String МОКНУ = "сплю под дождём";
    public static final int ПЕРЕНОСОВ = 2;
    private static final int РЯДОМ = 4;
    private static final int ИСКАТЬ = 48;
    private class_2338 где;
    private boolean назначена;
    private class_2338 недоступна;
    private long ночьНедоступна = -1L;
    private class_2248 несу;
    private class_2338 взялОтсюда;
    private class_2338 несуВ;
    private class_2350 несуСмотрит;
    private double мимоСнял = -1.0;
    private double мимоПоставил = -1.0;
    private class_2338 уступил;
    private long уступилДо = -1L;
    private double мимоВорча = -1.0;
    private int трещины = -1;
    private int переносов;
    private long ночьПереносов = -1L;
    static final double ВИДИТ_МЕСТО = 16.0;
    private long целаВидел = -1L;
    static final int НА_ГЛАЗАХ = 40;
    static final double ВПЛОТНУЮ = 2.5;
    private boolean новуюСказать;
    private long новуюС;
    private static final long НОВУЮ_ПОМНИТ = 6000L;
    private static final double НОВУЮ_БЛИЖЕ = 6.0;
    private static final double НОВУЮ_ТЫ_БЛИЖЕ = 16.0;
    private class_2338 замена;
    private long ночьЗамены = -1L;
    private long ночьВорчал = -1L;

    public class_2338 где() {
        return this.где;
    }

    public void уступил(class_2338 где, long до) {
        this.уступил = где == null ? null : где.method_10062();
        this.уступилДо = до;
    }

    public boolean уступлена(class_2338 где, long сейчас) {
        return this.уступил != null && this.уступил.equals((Object)где) && сейчас < this.уступилДо;
    }

    public double мимоСнял() {
        return this.мимоСнял;
    }

    public double мимоПоставил() {
        return this.мимоПоставил;
    }

    public void мимоСнял(double градусов) {
        this.мимоСнял = градусов;
    }

    public void мимоПоставил(double градусов) {
        this.мимоПоставил = градусов;
    }

    public double мимоВорча() {
        return this.мимоВорча;
    }

    public void мимоВорча(double градусов) {
        this.мимоВорча = градусов;
    }

    public int трещины() {
        return this.трещины;
    }

    public void трещины(int стадия) {
        this.трещины = стадия;
    }

    public void недоступна(class_2338 кровать, class_3218 мир) {
        this.недоступна = кровать.method_10062();
        this.ночьНедоступна = мир.method_8532() / 24000L;
    }

    public boolean доступна(class_2338 кровать, class_3218 мир) {
        return !кровать.equals((Object)this.недоступна) || мир.method_8532() / 24000L != this.ночьНедоступна;
    }

    public boolean назначена() {
        return this.назначена;
    }

    public void назначить(BoryaEntity who, class_2338 изголовье) {
        this.где = изголовье.method_10062();
        this.назначена = true;
        this.новуюСказать = false;
        McFriend.LOGGER.info("Боря: моя кровать — {} (назначили)", (Object)this.где.method_23854());
        BoryaBed.записать(who, МОЯ, "назначили");
    }

    public void проверить(BoryaEntity who) {
        class_2338 новая;
        class_3218 мир;
        block13: {
            block12: {
                class_1937 class_19372 = who.method_37908();
                if (!(class_19372 instanceof class_3218)) break block12;
                мир = (class_3218)class_19372;
                if (this.несу == null) break block13;
            }
            return;
        }
        Set<class_2338> игроков = BoryaBed.кроватиИгроков(мир);
        HomeMemory.Дом дом = who.дом().дом();
        if (this.где != null) {
            if (!BoryaBed.изголовье(мир, this.где)) {
                if (BoryaBed.заметилПропажу(who, this.где, this.целаВидел)) {
                    this.потерял(who, СЛОМАЛИ, "сломали");
                }
            } else if (!(this.назначена || дом != null && BoryaBed.вДоме(дом, this.где))) {
                this.потерял(who, null, "она не в главном доме");
            } else if (!this.назначена && BoryaBed.кроватейВДоме(мир, дом) < 2) {
                this.потерял(who, null, "кровать в доме одна — твоя");
            }
        }
        if (this.где == null && дом != null && (новая = BoryaBed.выбрать(мир, дом, игроков)) != null) {
            this.где = новая;
            this.назначена = false;
            this.новуюСказать = true;
            this.новуюС = мир.method_8510();
            McFriend.LOGGER.info("Боря: моя кровать — {} (твоя вторая в доме)", (Object)новая.method_23854());
            BoryaBed.записать(who, МОЯ, "вторая в доме");
        }
    }

    public static boolean заметилПропажу(BoryaEntity who, class_2338 где, long целаВидел) {
        double даль = who.method_33571().method_1022(class_243.method_24953((class_2382)где));
        if (даль <= 2.5) {
            return true;
        }
        return целаВидел >= 0L && who.method_37908().method_8510() - целаВидел <= 40L && BoryaBed.видитМесто(who, где);
    }

    public void глядеть(BoryaEntity who) {
        class_3218 мир;
        block7: {
            block6: {
                class_1937 class_19372 = who.method_37908();
                if (!(class_19372 instanceof class_3218)) break block6;
                мир = (class_3218)class_19372;
                if (this.где != null && this.несу == null) break block7;
            }
            return;
        }
        if (BoryaBed.изголовье(мир, this.где)) {
            if (BoryaBed.видитМесто(who, this.где)) {
                this.целаВидел = мир.method_8510();
            }
            return;
        }
        if (BoryaBed.заметилПропажу(who, this.где, this.целаВидел)) {
            this.потерял(who, СЛОМАЛИ, "сломали");
        }
    }

    public static boolean видитМесто(BoryaEntity who, class_2338 где) {
        class_243 середина = class_243.method_24953((class_2382)где);
        double даль = who.method_33571().method_1022(середина);
        if (даль <= 2.5) {
            return true;
        }
        return даль <= 16.0 && Sights.передГлазами((class_1297)who, середина) && Sights.видноВКлетке((class_1297)who, где);
    }

    public void нетНаМесте(BoryaEntity who) {
        class_3218 мир;
        class_1937 class_19372;
        if (this.где != null && (class_19372 = who.method_37908()) instanceof class_3218 && !BoryaBed.изголовье(мир = (class_3218)class_19372, this.где)) {
            this.потерял(who, СЛОМАЛИ, "сломали — пришёл, а её нет");
        }
    }

    private void потерял(BoryaEntity who, String событие, String почему) {
        McFriend.LOGGER.info("Боря: кровать {} больше не моя — {}", (Object)this.где.method_23854(), (Object)почему);
        if (событие != null) {
            BoryaBed.записать(who, событие, почему);
        }
        if (СЛОМАЛИ.equals(событие) && !who.method_6113() && Remark.сказать(who, Lines.КРОВАТЬ_СЛОМАЛИ, ГДЕ_БЫЛА)) {
            who.смотретьПокаГоворит(new class_243((double)this.где.method_10263() + 0.5, (double)this.где.method_10264() + 0.3, (double)this.где.method_10260() + 0.5), ГДЕ_БЫЛА);
        }
        this.где = null;
        this.назначена = false;
        this.новуюСказать = false;
    }

    public void сказатьПроНовую(BoryaEntity who) {
        if (!this.новуюСказать || this.где == null) {
            return;
        }
        if (this.где.equals(who.method_18398().orElse(null)) || who.method_37908().method_8510() - this.новуюС > 6000L) {
            this.новуюСказать = false;
            return;
        }
        if (who.method_6113() || who.вОбмороке() || who.bubble().говорит()) {
            return;
        }
        Task дело = who.tasks().current();
        if (who.злится() || who.fleeing() || дело != null && !(дело instanceof NothingToDo) && !(дело instanceof Sleep) && !"ходить за мной".equals(дело.name())) {
            return;
        }
        if (this.где.method_19770((class_2374)who.method_19538()) > 36.0 || who.method_37908().method_18460((class_1297)who, 16.0) == null) {
            return;
        }
        if (Remark.сказать(who, Lines.НОВАЯ_КРОВАТЬ, НОВАЯ, Set.of("сам"))) {
            this.новуюСказать = false;
            who.смотретьПокаГоворит(new class_243((double)this.где.method_10263() + 0.5, (double)this.где.method_10264() + 0.3, (double)this.где.method_10260() + 0.5), НОВАЯ);
        }
    }

    private static void записать(BoryaEntity who, String событие, String как) {
        who.diary().write(who.method_37908().method_8510(), событие, как, "кровать", 1, "кровать");
    }

    static int кроватейВДоме(class_3218 мир, HomeMemory.Дом дом) {
        Placed поставил = Placed.of(мир);
        return (int)мир.method_19494().method_30957(тип -> тип.method_40225(class_7477.field_39291), где -> поставил.есть((class_2338)где) && BoryaBed.изголовье(мир, где) && BoryaBed.вДоме(дом, где), class_2338.method_49637((double)дом.x(), (double)дом.низ(), (double)дом.z()), 48, class_4153.class_4155.field_18489).count();
    }

    public static Set<class_2338> кроватиТвои(class_3218 мир, BoryaEntity who) {
        HashSet<class_2338> твои = new HashSet<class_2338>(BoryaBed.кроватиИгроков(мир));
        HomeMemory.Дом дом = who.дом().дом();
        if (дом == null) {
            return твои;
        }
        class_2338 своя = who.кровать().где();
        Placed поставил = Placed.of(мир);
        мир.method_19494().method_30957(тип -> тип.method_40225(class_7477.field_39291), где -> поставил.есть((class_2338)где) && BoryaBed.изголовье(мир, где) && BoryaBed.вДоме(дом, где) && !где.equals((Object)своя), class_2338.method_49637((double)дом.x(), (double)дом.низ(), (double)дом.z()), 48, class_4153.class_4155.field_18489).forEach(пара -> твои.add((class_2338)пара.getSecond()));
        return твои;
    }

    static class_2338 выбрать(class_3218 мир, HomeMemory.Дом дом, Set<class_2338> игроков) {
        if (BoryaBed.кроватейВДоме(мир, дом) < 2) {
            return null;
        }
        class_2338 от = null;
        for (class_2338 к : игроков) {
            if (!BoryaBed.вДоме(дом, к)) continue;
            от = к;
            break;
        }
        if (от == null) {
            от = class_2338.method_49637((double)дом.x(), (double)дом.низ(), (double)дом.z());
        }
        Placed поставил = Placed.of(мир);
        return мир.method_19494().method_30957(тип -> тип.method_40225(class_7477.field_39291), где -> !игроков.contains(где) && поставил.есть((class_2338)где) && BoryaBed.изголовье(мир, где) && BoryaBed.вДоме(дом, где), от, 48, class_4153.class_4155.field_18489).map(пара -> (class_2338)пара.getSecond()).findFirst().orElse(null);
    }

    public class_2338 замена(class_3218 мир) {
        return мир.method_8532() / 24000L == this.ночьЗамены ? this.замена : null;
    }

    public void замена(class_3218 мир, class_2338 где) {
        this.замена = где.method_10062();
        this.ночьЗамены = мир.method_8532() / 24000L;
    }

    public void ворчит(BoryaEntity who, class_3218 мир, String кто) {
        long ночь = мир.method_8532() / 24000L;
        if (ночь == this.ночьВорчал) {
            return;
        }
        this.ночьВорчал = ночь;
        McFriend.LOGGER.info("Боря: в моей кровати {} — ворчу, лягу в другую", (Object)кто);
        BoryaBed.записать(who, ЗАНЯЛ, кто);
    }

    public static String ктоВней(class_3218 мир, class_2338 где) {
        for (class_3222 игрок : мир.method_18456()) {
            if (!игрок.method_6113() || !где.equals(игрок.method_18398().orElse(null))) continue;
            return "ты";
        }
        return мир.method_8390(class_1309.class, new class_238(где).method_1014(1.0), е -> е.method_6113() && где.equals(е.method_18398().orElse(null))).stream().map(е -> е.method_5477().getString()).findFirst().orElse(null);
    }

    public static Set<class_2338> кроватиИгроков(class_3218 мир) {
        HashSet<class_2338> все = new HashSet<class_2338>();
        for (class_3222 игрок : мир.method_8503().method_3760().method_14571()) {
            if (игрок.method_26280() == null || игрок.method_26281() != мир.method_27983()) continue;
            все.add(игрок.method_26280());
        }
        return все;
    }

    public static boolean изголовье(class_3218 мир, class_2338 где) {
        class_2680 s = мир.method_8320(где);
        return s.method_26204() instanceof class_2244 && s.method_11654((class_2769)class_2244.field_9967) == class_2742.field_12560;
    }

    public static boolean вДоме(HomeMemory.Дом дом, class_2338 p) {
        if (p.method_10264() < дом.низ() - 1 || p.method_10264() > дом.верх()) {
            return false;
        }
        float[] x = дом.углыX();
        float[] z = дом.углыZ();
        int n = x.length;
        double px = (double)p.method_10263() + 0.5;
        double pz = (double)p.method_10260() + 0.5;
        if (n < 3) {
            return false;
        }
        for (int i = 0; i < n; ++i) {
            int j = (i + 1) % n;
            if (!((double)(x[j] - x[i]) * (pz - (double)z[i]) - (double)(z[j] - z[i]) * (px - (double)x[i]) < -1.0E-9)) continue;
            return false;
        }
        return true;
    }

    public static boolean подДождём(class_3218 мир, class_2338 голова) {
        class_2680 s = мир.method_8320(голова);
        if (!(s.method_26204() instanceof class_2244)) {
            return false;
        }
        class_2338 ноги = голова.method_10093(((class_2350)s.method_11654((class_2769)class_2244.field_11177)).method_10153());
        return Weather.падает((class_1937)мир, голова.method_10084()) == class_1959.class_1963.field_9382 || Weather.падает((class_1937)мир, ноги.method_10084()) == class_1959.class_1963.field_9382;
    }

    public boolean несёт() {
        return this.несу != null;
    }

    public class_2248 несу() {
        return this.несу;
    }

    public class_2338 взялОтсюда() {
        return this.взялОтсюда;
    }

    public class_2338 несуВ() {
        return this.несуВ;
    }

    public class_2350 несуСмотрит() {
        return this.несуСмотрит;
    }

    public void несуВ(class_2338 голова, class_2350 смотрит) {
        this.несуВ = голова.method_10062();
        this.несуСмотрит = смотрит;
    }

    public boolean можноПеренести(class_3218 мир) {
        return мир.method_8532() / 24000L != this.ночьПереносов || this.переносов < 2;
    }

    public void взял(BoryaEntity who, class_3218 мир, class_2338 куда, class_2350 смотрит) {
        if (this.где == null || !BoryaBed.изголовье(мир, this.где)) {
            return;
        }
        class_2338 голова = this.где;
        class_2680 s = мир.method_8320(голова);
        class_2338 ноги = голова.method_10093(((class_2350)s.method_11654((class_2769)class_2244.field_11177)).method_10153());
        class_2680 н = мир.method_8320(ноги);
        long ночь = мир.method_8532() / 24000L;
        if (ночь != this.ночьПереносов) {
            this.ночьПереносов = ночь;
            this.переносов = 0;
        }
        ++this.переносов;
        this.несу = s.method_26204();
        this.взялОтсюда = голова.method_10062();
        this.несуВ(куда, смотрит);
        this.где = null;
        this.назначена = false;
        who.method_5673(class_1304.field_6171, new class_1799((class_1935)this.несу));
        who.method_5946(class_1304.field_6171, 2.0f);
        who.method_6104(class_1268.field_5808);
        мир.method_8651(голова, false, (class_1297)who);
        if (н.method_26204() instanceof class_2244) {
            мир.method_20290(2001, ноги, class_2248.method_9507((class_2680)н));
            if (мир.method_8320(ноги).method_26204() instanceof class_2244) {
                мир.method_8650(ноги, false);
            }
        }
        McFriend.LOGGER.info("Боря: снял кровать {} — несу под навес в {}", (Object)голова.method_23854(), (Object)куда.method_23854());
    }

    public void поставил(BoryaEntity who, class_2338 голова, String как) {
        this.где = голова.method_10062();
        this.назначена = true;
        this.несу = null;
        this.взялОтсюда = null;
        this.несуВ = null;
        this.несуСмотрит = null;
        BoryaBed.изРук(who);
        McFriend.LOGGER.info("Боря: поставил кровать {} — {}", (Object)голова.method_23854(), (Object)как);
        BoryaBed.записать(who, ПЕРЕНЁС, как);
    }

    public void мокну(BoryaEntity who, String почему) {
        McFriend.LOGGER.info("Боря: сплю под дождём — {}", (Object)почему);
        BoryaBed.записать(who, МОКНУ, почему);
    }

    public static void поставить(class_3218 мир, BoryaEntity who, class_2248 кровать, class_2338 голова, class_2350 смотрит) {
        class_2680 s = (class_2680)кровать.method_9564().method_11657((class_2769)class_2244.field_11177, (Comparable)смотрит);
        class_2338 ноги = голова.method_10093(смотрит.method_10153());
        мир.method_8652(ноги, (class_2680)s.method_11657((class_2769)class_2244.field_9967, (Comparable)class_2742.field_12557), 3);
        мир.method_8652(голова, (class_2680)s.method_11657((class_2769)class_2244.field_9967, (Comparable)class_2742.field_12560), 3);
        class_2498 звук = s.method_26231();
        мир.method_8396(null, голова, звук.method_10598(), class_3419.field_15245, (звук.method_10597() + 1.0f) / 2.0f, звук.method_10599() * 0.8f);
        мир.method_43276((class_6880)class_5712.field_28164, голова, class_5712.class_7397.method_43286((class_1297)who, (class_2680)s));
    }

    public static class_243 середина(class_2338 голова, class_2350 смотрит) {
        return class_243.method_24954((class_2382)голова).method_1031(0.5 - (double)смотрит.method_10148() * 0.5, 0.5625, 0.5 - (double)смотрит.method_10165() * 0.5);
    }

    public static boolean никого(class_3218 мир, BoryaEntity who, class_2338 голова, class_2338 ноги) {
        class_238 где = new class_238(голова).method_991(new class_238(ноги));
        return мир.method_8390(class_1309.class, где, е -> е != who).isEmpty();
    }

    public void положитьРядом(BoryaEntity who, class_3218 мир, String почему) {
        if (this.несу == null) {
            return;
        }
        Место место = BoryaBed.местоРядом(who, мир);
        if (место != null) {
            who.method_6104(class_1268.field_5810);
            BoryaBed.поставить(мир, who, this.несу, место.голова(), место.смотрит());
            this.поставил(who, место.голова(), "рядом с собой — " + почему);
            return;
        }
        BoryaBed.изРук(who);
        class_1799 осталось = who.stow(new class_1799((class_1935)this.несу));
        if (осталось.method_7960()) {
            McFriend.LOGGER.info("Боря: кровать поставить негде — убрал в мешок, поставлю, как найду место ({})", (Object)почему);
        } else {
            who.method_5775(осталось);
            McFriend.LOGGER.info("Боря: кровать поставить негде, мешок полон — бросил под ноги ({})", (Object)почему);
        }
        this.несу = null;
        this.взялОтсюда = null;
        this.несуВ = null;
        this.несуСмотрит = null;
    }

    public boolean изМешка(BoryaEntity who, class_3218 мир) {
        if (this.где != null || this.несу != null || мир.method_8530()) {
            return false;
        }
        int слот = -1;
        for (int i = 0; i < who.bag().method_5439(); ++i) {
            if (!(who.bag().method_5438(i).method_7909() instanceof class_1748)) continue;
            слот = i;
            break;
        }
        if (слот < 0) {
            return false;
        }
        Место место = BoryaBed.местоРядом(who, мир);
        if (место == null) {
            return false;
        }
        class_1799 кровать = who.bag().method_5438(слот);
        class_2248 какая = ((class_1748)кровать.method_7909()).method_7711();
        who.method_6104(class_1268.field_5808);
        BoryaBed.поставить(мир, who, какая, место.голова(), место.смотрит());
        кровать.method_7934(1);
        who.bag().method_5447(слот, кровать.method_7960() ? class_1799.field_8037 : кровать);
        this.поставил(who, место.голова(), "из мешка");
        return true;
    }

    private static Место местоРядом(BoryaEntity who, class_3218 мир) {
        class_2338 у = who.method_24515();
        class_2338 лучшая = null;
        class_2350 лучшаяСмотрит = null;
        double лучше = Double.MAX_VALUE;
        for (int dy = -1; dy <= 1; ++dy) {
            for (int dx = -4; dx <= 4; ++dx) {
                for (int dz = -4; dz <= 4; ++dz) {
                    class_2338 голова = у.method_10069(dx, dy, dz);
                    for (class_2350 смотрит : class_2350.class_2353.field_11062) {
                        class_2338 ноги = голова.method_10093(смотрит.method_10153());
                        if (!BoryaBed.влезет(мир, голова) || !BoryaBed.влезет(мир, ноги) || !BoryaBed.никого(мир, who, голова, ноги)) continue;
                        boolean сухо = !BoryaBed.подДождёмКлетка(мир, голова) && !BoryaBed.подДождёмКлетка(мир, ноги);
                        double d = голова.method_10262((class_2382)у);
                        double d2 = сухо ? 10000.0 : 0.0;
                        double даль = d - d2;
                        if (!(даль < лучше)) continue;
                        лучше = даль;
                        лучшая = голова;
                        лучшаяСмотрит = смотрит;
                    }
                }
            }
        }
        return лучшая == null ? null : new Место(лучшая.method_10062(), лучшаяСмотрит);
    }

    private static void изРук(BoryaEntity who) {
        if (who.method_6079().method_7909() instanceof class_1748) {
            who.method_5673(class_1304.field_6171, class_1799.field_8037);
        }
    }

    private static boolean влезет(class_3218 мир, class_2338 к) {
        class_2680 s = мир.method_8320(к);
        class_2338 под = к.method_10074();
        return s.method_26227().method_15769() && (s.method_26215() || s.method_45474()) && мир.method_8320(под).method_26206((class_1922)мир, под, class_2350.field_11036);
    }

    private static boolean подДождёмКлетка(class_3218 мир, class_2338 к) {
        return Weather.падает((class_1937)мир, к) == class_1959.class_1963.field_9382;
    }

    public void save(class_2487 tag) {
        if (this.где == null && this.несу == null) {
            return;
        }
        class_2487 к = new class_2487();
        if (this.где != null) {
            к.method_10544("где", this.где.method_10063());
            к.method_10556("назначена", this.назначена);
        }
        if (this.несу != null) {
            к.method_10582("несу", class_7923.field_41175.method_10221((Object)this.несу).toString());
            if (this.взялОтсюда != null) {
                к.method_10544("откуда", this.взялОтсюда.method_10063());
            }
            if (this.несуВ != null && this.несуСмотрит != null) {
                к.method_10544("куда", this.несуВ.method_10063());
                к.method_10569("смотрит", this.несуСмотрит.method_10161());
            }
        }
        tag.method_10566("Кровать", (class_2520)к);
    }

    public void load(class_2487 tag) {
        if (!tag.method_10545("Кровать")) {
            return;
        }
        class_2487 к = tag.method_10562("Кровать");
        this.где = к.method_10545("где") ? class_2338.method_10092((long)к.method_10537("где")) : null;
        this.назначена = к.method_10577("назначена");
        if (к.method_10545("несу")) {
            class_2248 какая = (class_2248)class_7923.field_41175.method_10223(class_2960.method_60654((String)к.method_10558("несу")));
            this.несу = какая instanceof class_2244 ? какая : class_2246.field_10069;
            class_2338 class_23382 = this.взялОтсюда = к.method_10545("откуда") ? class_2338.method_10092((long)к.method_10537("откуда")) : null;
            if (к.method_10545("куда")) {
                this.несуВ = class_2338.method_10092((long)к.method_10537("куда"));
                this.несуСмотрит = class_2350.method_10139((int)к.method_10550("смотрит"));
            }
        }
    }

    static {
        Diary.класс(МОЯ, Diary.Класс.ВПЕЧАТЛЕНИЯ);
        Diary.класс(ЗАНЯЛ, Diary.Класс.ВПЕЧАТЛЕНИЯ);
        Diary.класс(СЛОМАЛИ, Diary.Класс.ВПЕЧАТЛЕНИЯ);
        Diary.класс(ПЕРЕНЁС, Diary.Класс.ВПЕЧАТЛЕНИЯ);
        Diary.класс(МОКНУ, Diary.Класс.ВПЕЧАТЛЕНИЯ);
    }

    private record Место(class_2338 голова, class_2350 смотрит) {
    }
}

