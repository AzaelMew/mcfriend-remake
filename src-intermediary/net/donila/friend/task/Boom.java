/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.task;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import net.donila.friend.McFriend;
import net.donila.friend.diary.Where;
import net.donila.friend.entity.BoryaEntity;
import net.donila.friend.perception.Ears;
import net.donila.friend.perception.Weather;
import net.donila.friend.talk.Lines;
import net.donila.friend.talk.Sounds;
import net.donila.friend.task.Enemies;
import net.donila.friend.task.Fight;
import net.donila.friend.task.Sights;
import net.donila.friend.task.Spots;
import net.donila.friend.task.Task;
import net.minecraft.class_1297;
import net.minecraft.class_1301;
import net.minecraft.class_1541;
import net.minecraft.class_1548;
import net.minecraft.class_1657;
import net.minecraft.class_1922;
import net.minecraft.class_1937;
import net.minecraft.class_1959;
import net.minecraft.class_2244;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2374;
import net.minecraft.class_238;
import net.minecraft.class_2382;
import net.minecraft.class_243;
import net.minecraft.class_2902;
import net.minecraft.class_2960;
import net.minecraft.class_3218;
import net.minecraft.class_3486;
import net.minecraft.class_3532;
import net.minecraft.class_5712;
import net.minecraft.class_5819;
import net.minecraft.class_6880;
import net.minecraft.class_6908;

public final class Boom
implements Task {
    static final int RANK = 50;
    static final double РЯДОМ = 6.0;
    static final int МОЛНИЯ_ЗАДЕРЖКА = 3;
    static final double ПРЫЖОК_ПРОЧЬ = 0.28;
    static final double ПРЫЖОК_ВВЕРХ = 0.32;
    static final double ПРЫЖОК_ДАЛЬ = 1.6;
    static final double ФИТИЛЬ_ДАЛЬ = 8.0;
    static final double ПОДАЛЬШЕ = 15.0;
    static final double БЕЖАТЬ_ДО = 20.0;
    static final double ХОТЬ_ПОДАЛЬШЕ = 9.0;
    static final double ХОТЬ_ДО = 13.0;
    static final int ЗАМЕТИЛ = 2;
    static final int ЩУРИТСЯ = 40;
    static final int ВЗДРОГНУТЬ = 12;
    static final int ПОВЕРНУТЬСЯ = 24;
    static final int ХРАБРИТСЯ_СМОТРИТ = 60;
    static final int ХРАБРИТСЯ_МОЛЧИТ = 20;
    static final int ПРЯЧЕТСЯ_СИДИТ = 600;
    static final double ПОДОШЁЛ = 3.5;
    static final int ПОСМОТРЕЛ = 15;
    static final int НА_ТЕБЯ_НЕ_ПОЗЖЕ = 40;
    static final int КРОВАТЬ_ДАЛЬ = 12;
    static final int РЕКА_ДАЛЬ = 16;
    static final int ПОСЛЕ_СМОТРИТ = 30;
    static final int КРИПЕР_СМОТРИТ = 60;
    static final int ДОВЕРНУТЬСЯ = 30;
    static final int БЕЖАТЬ_ТИКОВ = 120;
    static final int ДОСТОЯТЬ = 30;
    private static final int ПОПЫТОК = 24;
    private Ход ход = Ход.ГОТОВО;
    private class_2960 вид;
    private class_243 где;
    private Lines.Фраза фраза;
    private String почему = "";
    private int кусок = -1;
    private int взгляд = 0;
    private int ждать;
    private int говорит;
    private boolean наТебя;
    private int trip = -1;
    private class_2338 кровать;
    private class_2338 укрытие;
    private class_1541 динамит;
    private long заметилВ;
    private class_1657 поджёг;

    @Override
    public String name() {
        return "грохот";
    }

    @Override
    public int rank() {
        return 50;
    }

    @Override
    public String doing() {
        return this.ход.словами;
    }

    @Override
    public boolean claims(BoryaEntity who) {
        long сейчас = who.method_37908().method_8510();
        return who.уши().есть(сейчас, з -> Boom.грохнуло(з, сейчас) || Boom.нашФитиль(who, з) != null);
    }

    @Override
    public void begin(BoryaEntity who) {
        class_1541 динамит;
        this.сброс();
        long сейчас = who.method_37908().method_8510();
        Ears.Звук шипит = who.уши().взять(сейчас, з -> Boom.нашФитиль(who, з) != null);
        if (шипит != null && (динамит = Boom.нашФитиль(who, шипит)) != null) {
            this.фитиль(who, динамит, (class_1657)шипит.кто());
            return;
        }
        Ears.Звук грохот = who.уши().взять(сейчас, з -> Boom.грохнуло(з, сейчас));
        if (грохот == null) {
            this.ход = Ход.ГОТОВО;
            return;
        }
        this.грохнуло(who, грохот.это((class_6880.class_6883<class_5712>)class_5712.field_28178) ? Lines.ВЗРЫВ : Lines.МОЛНИЯ, грохот.где(), грохот.кто());
    }

    @Override
    public void tick(BoryaEntity who) {
        long сейчас = who.method_37908().method_8510();
        if (this.динамит != null && this.динамит.method_5805()) {
            this.где = this.динамит.method_19538();
        }
        switch (this.ход.ordinal()) {
            case 8: 
            case 9: 
            case 10: 
            case 11: 
            case 12: {
                if (!this.бах(who, сейчас)) break;
                return;
            }
            default: {
                this.ещёГрохнуло(who, сейчас);
            }
        }
        switch (this.ход.ordinal()) {
            case 0: {
                this.говорит(who);
                break;
            }
            case 1: {
                if (--this.ждать > 0) break;
                class_1657 ты = Boom.игрок(who);
                if (ты != null) {
                    who.eyes().смотреть((class_1297)ты);
                }
                this.ход = Ход.ХРАБРИТСЯ_К_ТЕБЕ;
                this.ждать = 50;
                break;
            }
            case 2: {
                if (this.ждать > 20 && (who.eyes().наЦели() || this.ждать == 21)) {
                    this.ждать = 21;
                    who.eyes().выходка(10, 1.0f + this.фраза.прогон(0));
                    this.взгляд = 10;
                }
                if (--this.ждать > 0) break;
                this.сказать(who, this.фраза, this.почему);
                break;
            }
            case 3: {
                if (this.идёт(who) && --this.ждать > 0) break;
                this.стать(who);
                who.крадётся(true);
                this.ход = Ход.ПРЯЧЕТСЯ_СИДИТ;
                this.ждать = 600;
                break;
            }
            case 4: {
                class_1657 ты = Boom.игрок(who);
                if (ты != null && (double)ты.method_5739((class_1297)who) <= 3.5) {
                    who.eyes().смотреть((class_1297)ты);
                    this.ход = Ход.ПРЯЧЕТСЯ_НАШЁЛ;
                    this.ждать = 45;
                    return;
                }
                if (--this.ждать > 0) break;
                who.крадётся(false);
                this.ход = Ход.ГОТОВО;
                break;
            }
            case 5: {
                if (this.ждать > 15 && (who.eyes().наЦели() || this.ждать == 16)) {
                    this.ждать = 16;
                }
                if (--this.ждать > 0) break;
                who.крадётся(false);
                this.досказать(who, Lines.СПРЯТАЛСЯ, "спрятался от молнии, а ты подошёл");
                break;
            }
            case 6: {
                if (this.идёт(who) && --this.ждать > 0) break;
                this.стать(who);
                who.eyes().смотреть(class_243.method_24953((class_2382)this.кровать), false);
                who.eyes().выходка(3, 3.0f);
                this.взгляд = 3;
                this.ход = Ход.У_КРОВАТИ;
                this.ждать = 30;
                break;
            }
            case 7: {
                if (!who.eyes().наЦели() && --this.ждать > 0) break;
                this.досказать(who, Lines.КРОВАТЬ, "хотел спрятаться под кровать от молнии");
                break;
            }
            case 8: {
                if (!who.eyes().наЦели() && --this.ждать > 0) break;
                if (this.видит(who)) {
                    this.заметил(who);
                    break;
                }
                this.ход = Ход.ФИТИЛЬ_ЗА_СТЕНОЙ;
                break;
            }
            case 9: {
                who.eyes().смотреть(this.где, false);
                if (who.field_6012 % 40 == 0) {
                    who.eyes().выходка(8, 2.5f);
                }
                if (!this.видит(who)) break;
                this.заметил(who);
                break;
            }
            case 10: {
                who.eyes().смотреть(this.где, false);
                if (сейчас - this.заметилВ < 2L) break;
                this.увидел(who);
                break;
            }
            case 11: {
                if (this.идёт(who) && --this.ждать > 0) break;
                this.стать(who);
                this.ход = Ход.ФИТИЛЬ_ЖДЁТ;
                break;
            }
            case 12: {
                who.eyes().смотреть(this.где, false);
                if (this.динамит != null && !this.динамит.method_31481()) break;
                this.ход = Ход.ДОСТОЯТЬ;
                this.ждать = 30;
                break;
            }
            case 13: {
                if (--this.ждать > 0) break;
                if (this.поджёг != null && this.поджёг.method_5805()) {
                    who.eyes().смотреть((class_1297)this.поджёг);
                }
                this.ход = Ход.ПОСЛЕ_К_ТЕБЕ;
                this.ждать = 30;
                break;
            }
            case 14: {
                if (!who.eyes().наЦели() && --this.ждать > 0) break;
                this.после(who, сейчас);
                break;
            }
            case 16: {
                if (--this.ждать > 0) break;
                this.ход = Ход.ГОТОВО;
                break;
            }
            case 15: {
                if (--this.ждать > 0 && !Boom.опасноРядом(who)) break;
                this.ход = Ход.ГОТОВО;
                break;
            }
        }
    }

    static boolean опасноРядом(BoryaEntity who) {
        Enemies враги = who.враги();
        class_1657 ты = who.method_37908().method_8604(who.method_23317(), who.method_23318(), who.method_23321(), 16.0, кто -> class_1301.field_6155.test(кто) && кто.method_5805());
        return враги.нацелился(who) != null || ты != null && враги.злыеУ(ты);
    }

    public static boolean смотритНаВзрыв(BoryaEntity who) {
        Task task = who.tasks().current();
        if (task instanceof Boom) {
            Boom дело = (Boom)task;
            if (дело.ход == Ход.КРИПЕР_РВАНУЛ) {
                return true;
            }
        }
        return who.уши().есть(who.method_37908().method_8510(), з -> з.это((class_6880.class_6883<class_5712>)class_5712.field_28178));
    }

    @Override
    public void end(BoryaEntity who) {
        if (this.идёт(who)) {
            who.stop();
        }
        who.удирает(false);
        who.безЛопаты(false);
        who.крадётся(false);
        who.eyes().отпустить();
        if (this.взгляд != 0) {
            who.eyes().погасить(this.взгляд);
        }
        this.сброс();
    }

    @Override
    public boolean done(BoryaEntity who) {
        return this.ход == Ход.ГОТОВО;
    }

    private void сброс() {
        this.ход = Ход.ГОТОВО;
        this.вид = null;
        this.где = null;
        this.фраза = null;
        this.почему = "";
        this.кусок = -1;
        this.взгляд = 0;
        this.ждать = 0;
        this.говорит = 0;
        this.наТебя = false;
        this.trip = -1;
        this.кровать = null;
        this.укрытие = null;
        this.динамит = null;
        this.поджёг = null;
    }

    private static boolean грохнуло(Ears.Звук з, long сейчас) {
        return з.это((class_6880.class_6883<class_5712>)class_5712.field_28178) && !Fight.ждалВзрыва(з.кто(), з.когда()) || з.это((class_6880.class_6883<class_5712>)class_5712.field_28152) && сейчас - з.когда() >= 3L;
    }

    private void грохнуло(BoryaEntity who, class_2960 вид, class_243 где, class_1297 кто) {
        long сейчас = who.method_37908().method_8510();
        this.вид = вид;
        this.где = где;
        Set<String> есть = this.обстановка(who, вид, где);
        boolean ждал = кто instanceof class_1548 && who.враги().помнит(кто.method_5667());
        this.почему = (Lines.ВЗРЫВ.equals((Object)вид) ? "рядом взорвалось" : "рядом ударила молния") + (ждал ? ", крипер, которого видел" : "") + (есть.contains("рядом") ? ", совсем близко" : "") + (есть.contains("видел") ? ", прямо перед глазами" : "");
        Lines.Фраза фраза = null;
        if (!ждал && who.said().можно(вид, сейчас) && (фраза = Lines.про(вид, (class_1297)who, who.met(), who.method_59922(), есть)).пусто()) {
            фраза = null;
        }
        this.вздрогнуть(who, где, фраза);
        if (Lines.МОЛНИЯ.equals((Object)вид) && Boom.близко(who, где)) {
            this.отпрыгнуть(who, где);
        }
        if (фраза == null) {
            who.diary().write(сейчас, "вздрогнул", Lines.ВЗРЫВ.equals((Object)вид) ? "от взрыва" : "от молнии", "", 1, this.name(), this.почему);
            who.eyes().смотреть(где, false);
            this.ход = ждал ? Ход.КРИПЕР_РВАНУЛ : Ход.ДОСТОЯТЬ;
            this.ждать = ждал ? 60 : 30;
            McFriend.LOGGER.info("Боря: грохот — {} — вздрогнул молча{}", (Object)вид.method_12832(), (Object)(ждал ? ", смотрю, где рванул крипер" : ""));
            return;
        }
        who.said().сказал(вид, сейчас);
        who.met().встретил(вид);
        who.eyes().смотреть(где, false);
        if (фраза.храбрится()) {
            this.фраза = фраза;
            who.eyes().выходка(5, 3.0f);
            this.взгляд = 5;
            this.ход = Ход.ХРАБРИТСЯ_СМОТРИТ;
            this.ждать = 60;
            return;
        }
        this.сказать(who, фраза, this.почему);
    }

    private void вздрогнуть(BoryaEntity who, class_243 где, Lines.Фраза фраза) {
        boolean айВРеплике;
        who.eyes().вздрогнуть(где, 12);
        who.eyes().выходка(5, 1.0f);
        this.взгляд = 5;
        boolean bl = айВРеплике = фраза != null && !фраза.куски().isEmpty() && фраза.куски().get(0).пауза() == 0 && "урон".equals(фраза.куски().get(0).голос());
        if (!айВРеплике) {
            Sounds.ай((class_1297)who);
        }
    }

    static void вздрогнутьВБою(BoryaEntity who, class_243 где) {
        who.eyes().вздрогнуть(где, 12);
        who.eyes().выходка(5, 1.0f);
        Sounds.ай((class_1297)who);
        who.diary().write(who.method_37908().method_8510(), "вздрогнул", "от взрыва", "", 1, "враг атакует", "рядом взорвалось, в бою");
    }

    private void отпрыгнуть(BoryaEntity who, class_243 от) {
        double прочьZ;
        if (!who.method_24828() || who.method_5799() || who.method_5771()) {
            return;
        }
        double прочьX = who.method_23317() - от.field_1352;
        double длина = Math.hypot(прочьX, прочьZ = who.method_23321() - от.field_1350);
        if (длина < 0.01) {
            class_243 взгляд = who.method_5828(1.0f);
            прочьX = -взгляд.field_1352;
            прочьZ = -взгляд.field_1350;
            длина = Math.max(0.01, Math.hypot(прочьX, прочьZ));
        }
        int x = class_3532.method_15357((double)(who.method_23317() + (прочьX /= длина) * 1.6));
        int z = class_3532.method_15357((double)(who.method_23321() + (прочьZ /= длина) * 1.6));
        if (Spots.ground((class_1922)who.method_37908(), x, z, who.method_31478(), 1, 1, who.method_17682()) == null) {
            McFriend.LOGGER.info("Боря: грохот — отпрыгнуть некуда");
            return;
        }
        who.method_18800(прочьX * 0.28, 0.32, прочьZ * 0.28);
        who.field_6007 = true;
    }

    private void ещёГрохнуло(BoryaEntity who, long сейчас) {
        Ears.Звук ещё = who.уши().взять(сейчас, з -> Boom.грохнуло(з, сейчас));
        if (ещё == null) {
            return;
        }
        who.eyes().вздрогнуть(ещё.где(), 12);
        Sounds.ай((class_1297)who);
        if (!who.bubble().говорит()) {
            who.eyes().выходка(5, 1.0f);
            this.взгляд = 5;
        }
        if (ещё.это((class_6880.class_6883<class_5712>)class_5712.field_28152) && Boom.близко(who, ещё.где()) && this.стоит()) {
            this.отпрыгнуть(who, ещё.где());
        }
    }

    private static boolean близко(BoryaEntity who, class_243 где) {
        return who.method_19538().method_1022(где) <= 16.0;
    }

    private boolean стоит() {
        return switch (this.ход.ordinal()) {
            case 0, 1, 2, 7, 13, 14, 15, 16 -> true;
            default -> false;
        };
    }

    private Set<String> обстановка(BoryaEntity who, class_2960 вид, class_243 где) {
        HashSet<String> есть = new HashSet<String>();
        if (who.method_19538().method_1022(где) <= 16.0) {
            есть.add("близко");
        }
        if (Lines.МОЛНИЯ.equals((Object)вид)) {
            if (who.method_19538().method_1022(где) <= 6.0) {
                есть.add("рядом");
            }
            if (Sights.видитТочку((class_1297)who, где)) {
                есть.add("видел");
            }
        }
        if (Boom.уРеки(who)) {
            есть.add("у реки");
        }
        this.кровать = Boom.кровать(who);
        есть.add(this.кровать != null ? "есть кровать" : "нет кровати");
        class_1937 class_19372 = who.method_37908();
        if (class_19372 instanceof class_3218) {
            class_3218 мир = (class_3218)class_19372;
            есть.add(Where.подКрышей(мир, who.method_24515()) ? "под крышей" : "не под крышей");
        }
        if (Lines.МОЛНИЯ.equals((Object)вид)) {
            this.укрытие = this.найтиУкрытие(who);
            if (this.укрытие != null) {
                есть.add("есть укрытие");
            }
        }
        return есть;
    }

    private static boolean уРеки(BoryaEntity who) {
        class_1937 мир = who.method_37908();
        class_2338.class_2339 клетка = new class_2338.class_2339();
        for (int dx = -16; dx <= 16; dx += 2) {
            for (int dz = -16; dz <= 16; dz += 2) {
                int z;
                int x = who.method_31477() + dx;
                if (!мир.method_8393(x >> 4, (z = who.method_31479() + dz) >> 4)) continue;
                клетка.method_10103(x, мир.method_8624(class_2902.class_2903.field_13202, x, z) - 1, z);
                if (!мир.method_8316((class_2338)клетка).method_15767(class_3486.field_15517) || !мир.method_23753((class_2338)клетка).method_40220(class_6908.field_36511)) continue;
                return true;
            }
        }
        return false;
    }

    private static class_2338 кровать(BoryaEntity who) {
        class_2338 где = who.method_24515();
        class_2338 ближняя = null;
        double ближе = Double.MAX_VALUE;
        for (class_2338 клетка : class_2338.method_10097((class_2338)где.method_10069(-12, -3, -12), (class_2338)где.method_10069(12, 3, 12))) {
            double даль;
            if (!(who.method_37908().method_8320(клетка).method_26204() instanceof class_2244) || !((даль = клетка.method_10262((class_2382)где)) < ближе)) continue;
            ближе = даль;
            ближняя = клетка.method_10062();
        }
        return ближняя;
    }

    private void сказать(BoryaEntity who, Lines.Фраза фраза, String почему) {
        long сейчас = who.method_37908().method_8510();
        this.фраза = фраза;
        this.кусок = -1;
        this.говорит = 0;
        this.наТебя = false;
        this.ход = Ход.ГОВОРИТ;
        who.bubble().сказать(фраза, this);
        this.лицоНаВсю(who, фраза, 0);
        who.diary().write(сейчас, фраза.тебе() ? "сказал игроку" : "сказал про грохот", "«" + фраза.текст() + "»", "", 1, this.name(), почему);
        McFriend.LOGGER.info("Боря: грохот — «{}» ({})", (Object)фраза.текст(), (Object)почему);
    }

    private void досказать(BoryaEntity who, class_2960 что, String почему) {
        long сейчас = who.method_37908().method_8510();
        Lines.Фраза фраза = Lines.про(что, (class_1297)who, who.met(), who.method_59922());
        if (фраза.пусто()) {
            this.ход = Ход.ДОСТОЯТЬ;
            this.ждать = 30;
            return;
        }
        who.said().сказал(что, сейчас);
        who.met().встретил(что);
        this.сказать(who, фраза, почему);
        this.фраза = new Lines.Фраза(фраза.куски(), фраза.взгляд(), фраза.голос());
    }

    private void говорит(BoryaEntity who) {
        ++this.говорит;
        this.лицоПоКуску(who);
        if (!this.наТебя && this.фраза.тебе() && this.поджёг == null && this.говорит >= 12 && (who.eyes().наЦели() || this.говорит >= 40)) {
            class_1657 ты = Boom.игрок(who);
            if (ты != null) {
                who.eyes().смотреть((class_1297)ты);
            }
            this.наТебя = true;
        }
        if (who.bubble().говорит()) {
            return;
        }
        if (this.фраза.прячется()) {
            this.прятаться(who);
        } else if (this.фраза.подКровать() && this.кровать != null) {
            this.кКровати(who);
        } else {
            this.ход = Ход.ДОСТОЯТЬ;
            this.ждать = 30;
        }
    }

    private void лицоПоКуску(BoryaEntity who) {
        int сейчас;
        int n = сейчас = who.bubble().чья() == this ? who.bubble().кусок() : -1;
        if (this.фраза == null || сейчас < 0 || сейчас == this.кусок) {
            return;
        }
        this.кусок = сейчас;
        if (сейчас < this.фраза.куски().size() && this.фраза.куски().get(сейчас).моргнуть()) {
            who.eyes().моргнутьСейчас();
        }
        if (this.фраза.взглядКуска(сейчас) == this.взгляд) {
            return;
        }
        this.лицоНаВсю(who, this.фраза, сейчас);
    }

    private void лицоНаВсю(BoryaEntity who, Lines.Фраза фраза, int с) {
        int лицо = фраза.взглядКуска(с);
        if (лицо == 0) {
            this.взгляд = лицо;
            return;
        }
        if (who.eyes().выходкаСейчас() == лицо) {
            who.eyes().продлить(лицо, фраза.держать(с));
        } else {
            who.eyes().выходка(лицо, фраза.держать(с));
        }
        this.взгляд = лицо;
    }

    private void прятаться(BoryaEntity who) {
        class_2338 куда = this.найтиУкрытие(who);
        if (куда == null) {
            куда = this.укрытие;
        }
        this.ход = Ход.ПРЯЧЕТСЯ_БЕЖИТ;
        this.ждать = 120;
        if (куда == null) {
            this.trip = -1;
            return;
        }
        who.безЛопаты(true);
        who.удирает(true);
        who.eyes().отпустить();
        who.sendTo(куда);
        this.trip = who.trip();
    }

    private class_2338 найтиУкрытие(BoryaEntity who) {
        Spots.Columns колонны = Spots.of(who.method_37908());
        class_1657 ты = Boom.игрок(who);
        if (ты == null) {
            return null;
        }
        double отТебя = Math.atan2(who.method_23321() - ты.method_23321(), who.method_23317() - ты.method_23317());
        for (int даль = 2; даль <= 10; ++даль) {
            for (int шаг = 0; шаг < 24; ++шаг) {
                class_2338 клетка;
                int z;
                double угол = отТебя + Math.toRadians(15.0 * (double)((шаг + 1) / 2) * (double)(шаг % 2 == 0 ? 1 : -1));
                int x = class_3532.method_15357((double)(who.method_23317() + Math.cos(угол) * (double)даль));
                if (!колонны.loaded(x, z = class_3532.method_15357((double)(who.method_23321() + Math.sin(угол) * (double)даль))) || (клетка = Spots.ground((class_1922)who.method_37908(), x, z, who.method_31478(), 3, 3, who.method_17682())) == null || Sights.видноОттуда((class_1297)who, клетка, (class_1297)ты) || Boom.подДождём(who, клетка)) continue;
                return клетка;
            }
        }
        return null;
    }

    private static boolean подДождём(BoryaEntity who, class_2338 клетка) {
        class_1937 мир = who.method_37908();
        return Weather.падает(мир, клетка) == class_1959.class_1963.field_9382 || Weather.падает(мир, клетка.method_10084()) == class_1959.class_1963.field_9382;
    }

    private void кКровати(BoryaEntity who) {
        this.ход = Ход.К_КРОВАТИ;
        this.ждать = 120;
        class_2338 рядом = null;
        for (class_2350 сторона : class_2350.class_2353.field_11062) {
            class_2338 клетка = Spots.ground((class_1922)who.method_37908(), this.кровать.method_10263() + сторона.method_10148(), this.кровать.method_10260() + сторона.method_10165(), this.кровать.method_10264(), 2, 2, who.method_17682());
            if (клетка == null) continue;
            рядом = клетка;
            break;
        }
        if (рядом == null) {
            this.trip = -1;
            return;
        }
        who.удирает(true);
        who.sendTo(рядом);
        this.trip = who.trip();
    }

    private static class_1541 нашФитиль(BoryaEntity who, Ears.Звук з) {
        class_1297 class_12972;
        if (!з.это((class_6880.class_6883<class_5712>)class_5712.field_28727) || !((class_12972 = з.кто()) instanceof class_1657)) {
            return null;
        }
        class_1657 игрок = (class_1657)class_12972;
        List рядом = who.method_37908().method_8390(class_1541.class, new class_238(class_2338.method_49638((class_2374)з.где())).method_1014(1.5), динамит -> динамит.method_5805() && динамит.method_6970() == игрок);
        for (class_1541 динамит2 : рядом) {
            if (!((double)динамит2.method_5739((class_1297)who) <= 8.0)) continue;
            return динамит2;
        }
        return null;
    }

    private void фитиль(BoryaEntity who, class_1541 динамит, class_1657 поджёг) {
        this.динамит = динамит;
        this.поджёг = поджёг;
        this.где = динамит.method_19538();
        this.вид = Lines.ФИТИЛЬ;
        if (this.видит(who)) {
            this.заметил(who);
            return;
        }
        who.eyes().вздрогнуть(this.где, 24);
        who.eyes().смотреть(this.где, false);
        who.eyes().выходка(8, 2.5f);
        this.взгляд = 8;
        this.ход = Ход.ФИТИЛЬ_СЛЫШИТ;
        this.ждать = 24;
        McFriend.LOGGER.info("Боря: грохот — шипит за спиной, поворачиваюсь");
    }

    private boolean видит(BoryaEntity who) {
        return this.динамит != null && this.динамит.method_5805() && Sights.видитЧасть((class_1297)who, (class_1297)this.динамит);
    }

    private void заметил(BoryaEntity who) {
        who.eyes().смотреть(this.где, false);
        this.ход = Ход.ФИТИЛЬ_ЗАМЕТИЛ;
        this.заметилВ = who.method_37908().method_8510();
    }

    private void увидел(BoryaEntity who) {
        Lines.Фраза крик;
        long сейчас = who.method_37908().method_8510();
        this.почему = "игрок поджёг динамит рядом со мной";
        Sounds.ай((class_1297)who);
        who.eyes().вздрогнуть(this.где, 6);
        who.eyes().выходка(5, 2.0f);
        this.взгляд = 5;
        who.diary().write(сейчас, "игрок поджёг динамит", "увидел горящий динамит и убежал", "", 1, this.name(), this.почему);
        if (who.said().можно(Lines.ФИТИЛЬ, сейчас) && !(крик = Lines.про(Lines.ФИТИЛЬ, (class_1297)who, who.met(), who.method_59922())).пусто()) {
            who.said().сказал(Lines.ФИТИЛЬ, сейчас);
            who.met().встретил(Lines.ФИТИЛЬ);
            who.bubble().сказать(крик, this);
            this.лицоНаВсю(who, крик, 0);
            who.diary().write(сейчас, крик.тебе() ? "сказал игроку" : "сказал про грохот", "«" + крик.текст() + "»", "", 1, this.name(), this.почему);
            McFriend.LOGGER.info("Боря: грохот — динамит! «{}»", (Object)крик.текст());
        }
        class_2338 куда = this.прочь(who);
        this.ждать = 120;
        if (куда == null) {
            McFriend.LOGGER.info("Боря: грохот — бежать от динамита некуда");
            this.ход = Ход.ФИТИЛЬ_ЖДЁТ;
            return;
        }
        who.безЛопаты(true);
        who.удирает(true);
        who.eyes().отпустить();
        who.sendTo(куда);
        this.trip = who.trip();
        this.ход = Ход.ФИТИЛЬ_БЕЖИТ;
    }

    private class_2338 прочь(BoryaEntity who) {
        class_2338 куда = this.прочь(who, 15.0, 20.0);
        return куда != null ? куда : this.прочь(who, 9.0, 13.0);
    }

    private class_2338 прочь(BoryaEntity who, double отДинамита, double доДинамита) {
        double прочьZ;
        class_5819 жребий = who.method_59922();
        Spots.Columns колонны = Spots.of(who.method_37908());
        double прочьX = who.method_23317() - this.где.field_1352;
        double прочь = Math.hypot(прочьX, прочьZ = who.method_23321() - this.где.field_1350) < 0.01 ? жребий.method_43058() * Math.PI * 2.0 : Math.atan2(прочьZ, прочьX);
        class_2338 лучшая = null;
        double лучше = 0.0;
        for (int попытка = 0; попытка < 24; ++попытка) {
            double оттуда;
            class_2338 клетка;
            int z;
            double угол = прочь + (жребий.method_43058() - 0.5) * Math.PI;
            double даль = отДинамита + жребий.method_43058() * (доДинамита - отДинамита);
            int x = class_3532.method_15357((double)(this.где.field_1352 + Math.cos(угол) * даль));
            if (!колонны.loaded(x, z = class_3532.method_15357((double)(this.где.field_1350 + Math.sin(угол) * даль))) || (клетка = Spots.ground((class_1922)who.method_37908(), x, z, who.method_31478(), 3, 3, who.method_17682())) == null || !((оттуда = class_243.method_24955((class_2382)клетка).method_1022(this.где)) >= отДинамита)) continue;
            double путь = клетка.method_19770((class_2374)who.method_19538());
            if (лучшая != null && !(путь < лучше)) continue;
            лучшая = клетка;
            лучше = путь;
        }
        return лучшая;
    }

    private boolean бах(BoryaEntity who, long сейчас) {
        Ears.Звук бах = who.уши().взять(сейчас, з -> з.это((class_6880.class_6883<class_5712>)class_5712.field_28178) && з.где().method_1022(this.где) < 3.0);
        if (бах == null) {
            return false;
        }
        if (this.ход == Ход.ФИТИЛЬ_СЛЫШИТ || this.ход == Ход.ФИТИЛЬ_ЗА_СТЕНОЙ || this.ход == Ход.ФИТИЛЬ_ЗАМЕТИЛ) {
            this.динамит = null;
            this.поджёг = null;
            this.грохнуло(who, Lines.ВЗРЫВ, бах.где(), null);
            return true;
        }
        if (this.идёт(who)) {
            who.stop();
        }
        this.стать(who);
        Sounds.ай((class_1297)who);
        who.eyes().вздрогнуть(бах.где(), 12);
        who.eyes().выходка(5, 1.0f);
        who.eyes().смотреть(бах.где(), false);
        this.взгляд = 5;
        this.где = бах.где();
        this.ход = Ход.ПОСЛЕ_ВЗРЫВА;
        this.ждать = 30;
        return true;
    }

    private void после(BoryaEntity who, long сейчас) {
        if (!who.said().можно(Lines.ПОСЛЕ_ФИТИЛЯ, сейчас)) {
            this.прищуриться(who);
            return;
        }
        Lines.Фраза фраза = Lines.про(Lines.ПОСЛЕ_ФИТИЛЯ, (class_1297)who, who.met(), who.method_59922());
        if (фраза.пусто()) {
            this.прищуриться(who);
            return;
        }
        who.said().сказал(Lines.ПОСЛЕ_ФИТИЛЯ, сейчас);
        who.met().встретил(Lines.ПОСЛЕ_ФИТИЛЯ);
        this.сказать(who, фраза, "игрок поджёг динамит рядом со мной");
    }

    private void прищуриться(BoryaEntity who) {
        who.eyes().выходка(3, 2.0f);
        this.взгляд = 3;
        Sounds.голосом((class_1297)who, "злой");
        this.ход = Ход.ДОСТОЯТЬ;
        this.ждать = 40;
        McFriend.LOGGER.info("Боря: грохот — молча щурится на тебя");
    }

    private boolean идёт(BoryaEntity who) {
        return this.trip >= 0 && who.trip() == this.trip;
    }

    private void стать(BoryaEntity who) {
        this.trip = -1;
        who.удирает(false);
        who.безЛопаты(false);
    }

    static class_1657 игрок(BoryaEntity who) {
        return who.method_37908().method_8604(who.method_23317(), who.method_23318(), who.method_23321(), 64.0, кто -> class_1301.field_6155.test(кто) && кто.method_5805());
    }

    public String ход() {
        return this.ход.name();
    }

    public Lines.Фраза фраза() {
        return this.фраза;
    }

    public class_2960 вид() {
        return this.вид;
    }

    static boolean горит(class_1297 кто) {
        class_1541 динамит;
        return кто instanceof class_1541 && (динамит = (class_1541)кто).method_5805();
    }

    private static enum Ход {
        ГОВОРИТ("говорит"),
        ХРАБРИТСЯ_СМОТРИТ("смотрит на место взрыва"),
        ХРАБРИТСЯ_К_ТЕБЕ("храбрится"),
        ПРЯЧЕТСЯ_БЕЖИТ("бежит прятаться"),
        ПРЯЧЕТСЯ_СИДИТ("прячется"),
        ПРЯЧЕТСЯ_НАШЁЛ("его нашли — смотрит на тебя"),
        К_КРОВАТИ("бежит к кровати"),
        У_КРОВАТИ("смотрит на кровать"),
        ФИТИЛЬ_СЛЫШИТ("слышит шипение"),
        ФИТИЛЬ_ЗА_СТЕНОЙ("смотрит, что шипит"),
        ФИТИЛЬ_ЗАМЕТИЛ("заметил динамит"),
        ФИТИЛЬ_БЕЖИТ("бежит от динамита"),
        ФИТИЛЬ_ЖДЁТ("ждёт взрыва"),
        ПОСЛЕ_ВЗРЫВА("смотрит на место взрыва"),
        ПОСЛЕ_К_ТЕБЕ("поворачивается к тебе"),
        КРИПЕР_РВАНУЛ("смотрит, где рванул крипер"),
        ДОСТОЯТЬ("стоит"),
        ГОТОВО("");

        final String словами;

        private Ход(String словами) {
            this.словами = словами;
        }
    }
}

