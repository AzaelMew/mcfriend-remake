/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.task;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import net.donila.friend.McFriend;
import net.donila.friend.entity.BoryaEntity;
import net.donila.friend.entity.МешокБори;
import net.donila.friend.home.HomeGuess;
import net.donila.friend.home.HomeMemory;
import net.donila.friend.home.Zones;
import net.donila.friend.move.Breaking;
import net.donila.friend.move.Moves;
import net.donila.friend.task.Bunker;
import net.donila.friend.task.Enemies;
import net.donila.friend.task.Gaze;
import net.minecraft.class_1263;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1308;
import net.minecraft.class_1309;
import net.minecraft.class_1747;
import net.minecraft.class_1799;
import net.minecraft.class_1922;
import net.minecraft.class_1935;
import net.minecraft.class_2323;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2374;
import net.minecraft.class_238;
import net.minecraft.class_2382;
import net.minecraft.class_2388;
import net.minecraft.class_2394;
import net.minecraft.class_2398;
import net.minecraft.class_243;
import net.minecraft.class_2498;
import net.minecraft.class_2680;
import net.minecraft.class_3218;
import net.minecraft.class_3419;
import net.minecraft.class_5712;
import net.minecraft.class_6880;

public final class Burrow {
    static final double ДОМ_БЛИЖЕ = 16.0;
    static final int СТЕНА_БЛИЖЕ = 4;
    static final int ВНИЗ_БЛИЖЕ = 2;
    static final double КОПАТЬ_ДОЛЬШЕ = 60.0;
    static final int ИДТИ_ДОЛЬШЕ = 400;
    static final int СТАВИТЬ = 5;
    static final int ВЗМАХ = 6;
    final Вид вид;
    final class_2338 стоять;
    final List<class_2338> копать;
    final class_2338 лечь;
    final class_2350 вдоль;
    final List<class_2338> закрыть;
    final List<class_2338> открыть;
    Шаг шаг = Шаг.ИДЁТ;
    private int trip = -1;
    private int шёл;
    private int номер;
    private int пауза;
    static final double ЗЛОЙ_РЯДОМ = 5.0;
    private int толкнул;
    private long толкнутьВ;
    boolean лёг;
    private static final double ДОМ_НЕ_КОПАТЬ = 48.0;
    private static final Map<Object, Ход> ХОДЫ = new WeakHashMap<Object, Ход>();

    private Burrow(Вид вид, class_2338 стоять, List<class_2338> копать, class_2338 лечь, class_2350 вдоль, List<class_2338> закрыть, List<class_2338> открыть) {
        this.вид = вид;
        this.стоять = стоять;
        this.копать = копать;
        this.лечь = лечь;
        this.вдоль = вдоль;
        this.закрыть = закрыть;
        this.открыть = открыть;
    }

    public String toString() {
        return switch (this.вид.ordinal()) {
            default -> throw new MatchException(null, null);
            case 0 -> "в дом, " + this.лечь.method_23854();
            case 1 -> "ниша в стене у " + this.стоять.method_23854();
            case 2 -> "канава у " + this.стоять.method_23854();
        };
    }

    static Burrow найти(BoryaEntity who, class_3218 мир) {
        Burrow дом = Burrow.вДом(who, мир);
        if (дом != null) {
            return дом;
        }
        return Burrow.найтиБезДома(who, мир);
    }

    static Burrow найтиБезДома(BoryaEntity who, class_3218 мир) {
        Burrow стена = Burrow.вСтену(who, мир);
        Burrow нора = стена != null ? стена : Burrow.вниз(who, мир);
        return нора != null && нора.копаетДом(Burrow.местаДома(who, мир, 48.0)) ? null : нора;
    }

    private boolean копаетДом(Set<class_2338> дом) {
        if (дом.isEmpty()) {
            return false;
        }
        if (дом.contains(this.стоять)) {
            return true;
        }
        for (class_2338 к : this.копать) {
            if (дом.contains(к)) {
                return true;
            }
            for (class_2350 сторона : class_2350.values()) {
                if (!дом.contains(к.method_10093(сторона))) continue;
                return true;
            }
        }
        return false;
    }

    public static Set<class_2338> местаДома(BoryaEntity who, class_3218 мир, double радиус) {
        HomeMemory.Дом дом = who.дом().дом();
        if (дом == null || дом.углыX().length < 3 || Math.hypot(who.method_23317() - дом.x(), who.method_23321() - дом.z()) > радиус) {
            return Set.of();
        }
        double[] x = new double[дом.углыX().length];
        double[] z = new double[дом.углыZ().length];
        for (int i = 0; i < x.length; ++i) {
            x[i] = дом.углыX()[i];
            z[i] = дом.углыZ()[i];
        }
        LinkedHashSet<class_2338> места = new LinkedHashSet<class_2338>();
        for (class_2338 p : HomeGuess.места(мир, new Zones.Зона(x, z, дом.низ(), дом.верх(), 0), who.method_17682())) {
            if (мир.method_8320(p).method_26204() instanceof class_2323 || мир.method_8320(p.method_10084()).method_26204() instanceof class_2323) continue;
            места.add(p.method_10062());
        }
        return места;
    }

    static class_2338 серединаДома(Set<class_2338> места) {
        if (места.isEmpty()) {
            return null;
        }
        double сx = 0.0;
        double сz = 0.0;
        for (class_2338 p : места) {
            сx += (double)p.method_10263() + 0.5;
            сz += (double)p.method_10260() + 0.5;
        }
        сx /= (double)места.size();
        сz /= (double)места.size();
        class_2338 лучше = null;
        double ближе = Double.MAX_VALUE;
        for (class_2338 p : места) {
            double даль = Math.pow((double)p.method_10263() + 0.5 - сx, 2.0) + Math.pow((double)p.method_10260() + 0.5 - сz, 2.0);
            if (!(даль < ближе)) continue;
            ближе = даль;
            лучше = p;
        }
        return лучше;
    }

    private static Burrow вДом(BoryaEntity who, class_3218 мир) {
        HomeMemory.Дом дом = who.дом().дом();
        if (дом == null || дом.углыX().length < 3 || Math.hypot(who.method_23317() - дом.x(), who.method_23321() - дом.z()) > 32.0) {
            return null;
        }
        double[] x = new double[дом.углыX().length];
        double[] z = new double[дом.углыZ().length];
        for (int i = 0; i < x.length; ++i) {
            x[i] = дом.углыX()[i];
            z[i] = дом.углыZ()[i];
        }
        List<class_2338> места = HomeGuess.места(мир, new Zones.Зона(x, z, дом.низ(), дом.верх(), 0), who.method_17682());
        class_2338 лучше = null;
        double ближе = 256.0;
        for (class_2338 p : места) {
            double даль = p.method_19770((class_2374)who.method_19538());
            if (!(даль < ближе)) continue;
            ближе = даль;
            лучше = p;
        }
        if (лучше == null) {
            return null;
        }
        class_2350 вдоль = class_2350.field_11043;
        for (class_2350 d : class_2350.class_2353.field_11062) {
            if (!места.contains(лучше.method_10093(d))) continue;
            вдоль = d;
            break;
        }
        return new Burrow(Вид.ДОМ, лучше.method_10062(), List.of(), лучше.method_10062(), вдоль, List.of(), List.of());
    }

    private static Burrow вСтену(BoryaEntity who, class_3218 мир) {
        class_2338 у = who.method_24515();
        Burrow лучше = null;
        double дешевле = Double.MAX_VALUE;
        int есть = Burrow.блоков(who);
        for (int dx = -4; dx <= 4; ++dx) {
            for (int dz = -4; dz <= 4; ++dz) {
                for (int dy = -1; dy <= 1; ++dy) {
                    class_2338 ф1 = у.method_10069(dx, dy, dz);
                    if (!Burrow.стоятьМожно(мир, ф1)) continue;
                    for (class_2350 вглубь : class_2350.class_2353.field_11062) {
                        double цена;
                        List<class_2338> вокруг;
                        List<class_2338> копать;
                        double время;
                        class_2350 вбок = вглубь.method_10170();
                        class_2338 ф2 = ф1.method_10093(вбок);
                        class_2338 н1 = ф1.method_10093(вглубь);
                        class_2338 н2 = н1.method_10093(вбок);
                        if (!Burrow.стоятьМожно(мир, ф2) || !Burrow.никого(мир, who, List.of(ф1, ф2, ф1.method_10084(), ф2.method_10084())) || (время = Burrow.время(who, мир, копать = List.of(н1.method_10084(), н1, н2.method_10084(), н2))) < 0.0 || !Burrow.твёрдое(мир, вокруг = List.of(н1.method_10093(вглубь), н1.method_10084().method_10093(вглубь), н2.method_10093(вглубь), н2.method_10084().method_10093(вглубь), н1.method_10093(вбок.method_10153()), н1.method_10084().method_10093(вбок.method_10153()), н2.method_10093(вбок), н2.method_10084().method_10093(вбок), н1.method_10086(2), н2.method_10086(2), н1.method_10074(), н2.method_10074())) || !Burrow.сухо(мир, копать) || есть + Burrow.выпадет(who, мир, копать) < 4 || !((цена = время + Math.sqrt(ф1.method_10262((class_2382)у)) * 5.0) < дешевле)) continue;
                        дешевле = цена;
                        лучше = new Burrow(Вид.СТЕНА, ф1.method_10062(), копать, н1.method_10062(), вбок, List.of(ф1, ф2, ф1.method_10084(), ф2.method_10084()), List.of(ф1.method_10084(), ф1));
                    }
                }
            }
        }
        return лучше;
    }

    private static Burrow вниз(BoryaEntity who, class_3218 мир) {
        class_2338 у = who.method_24515();
        Burrow лучше = null;
        double дешевле = Double.MAX_VALUE;
        int есть = Burrow.блоков(who);
        for (int dx = -2; dx <= 2; ++dx) {
            for (int dz = -2; dz <= 2; ++dz) {
                for (int dy = -1; dy <= 1; ++dy) {
                    class_2338 р1 = у.method_10069(dx, dy, dz);
                    if (!Burrow.стоятьМожно(мир, р1)) continue;
                    for (class_2350 вдоль : class_2350.class_2353.field_11062) {
                        double цена;
                        List<class_2338> вокруг;
                        List<class_2338> копать;
                        double время;
                        class_2350 вбок = вдоль.method_10170();
                        class_2338 р2 = р1.method_10093(вдоль);
                        class_2338 т1 = р1.method_10074();
                        class_2338 т2 = р2.method_10074();
                        if (!Burrow.пусто(мир, р2) || !Burrow.пусто(мир, р2.method_10084()) || !Burrow.никого(мир, who, List.of(р1, р2)) || (время = Burrow.время(who, мир, копать = List.of(т1, т2))) < 0.0 || !Burrow.твёрдое(мир, вокруг = List.of(т1.method_10093(вдоль.method_10153()), т2.method_10093(вдоль), т1.method_10093(вбок), т1.method_10093(вбок.method_10153()), т2.method_10093(вбок), т2.method_10093(вбок.method_10153()), т1.method_10074(), т2.method_10074())) || !Burrow.сухо(мир, копать) || есть + Burrow.выпадет(who, мир, копать) < 2 || !((цена = время + Math.sqrt(р1.method_10262((class_2382)у)) * 5.0) < дешевле)) continue;
                        дешевле = цена;
                        лучше = new Burrow(Вид.ВНИЗ, р1.method_10062(), копать, т1.method_10062(), вдоль, List.of(р1, р2), List.of(р1, р2));
                    }
                }
            }
        }
        return лучше;
    }

    boolean ниша() {
        return this.вид == Вид.СТЕНА;
    }

    static boolean вРост(BoryaEntity who) {
        class_2338 ноги = who.method_24515();
        return who.method_37908().method_8320(ноги).method_26220((class_1922)who.method_37908(), ноги).method_1110() && who.method_37908().method_8320(ноги.method_10084()).method_26220((class_1922)who.method_37908(), ноги.method_10084()).method_1110();
    }

    void лицомКВыходу(BoryaEntity who) {
        for (class_2350 к : class_2350.class_2353.field_11062) {
            if (!this.лечь.method_10093(к).equals((Object)this.стоять)) continue;
            Burrow.уложить(who, this.лечь, к);
            return;
        }
    }

    private static boolean стоятьМожно(class_3218 мир, class_2338 p) {
        return Burrow.пусто(мир, p) && Burrow.пусто(мир, p.method_10084()) && мир.method_8320(p.method_10074()).method_26206((class_1922)мир, p.method_10074(), class_2350.field_11036);
    }

    private static boolean никого(class_3218 мир, BoryaEntity who, List<class_2338> где) {
        for (class_2338 p : где) {
            if (мир.method_8390(class_1309.class, new class_238(p), е -> е != who).isEmpty()) continue;
            return false;
        }
        return true;
    }

    private static class_1308 злойВ(class_3218 мир, class_2338 где) {
        List злые = мир.method_8390(class_1308.class, new class_238(где), кто -> кто.method_5805() && Enemies.злой(кто));
        return злые.isEmpty() ? null : (class_1308)злые.get(0);
    }

    private static boolean пусто(class_3218 мир, class_2338 p) {
        class_2680 s = мир.method_8320(p);
        return s.method_26227().method_15769() && (s.method_26215() || s.method_45474());
    }

    private static boolean твёрдое(class_3218 мир, List<class_2338> где) {
        for (class_2338 p : где) {
            class_2680 s = мир.method_8320(p);
            if (s.method_26227().method_15769() && s.method_26234((class_1922)мир, p)) continue;
            return false;
        }
        return true;
    }

    private static boolean сухо(class_3218 мир, List<class_2338> где) {
        for (class_2338 p : где) {
            for (class_2350 d : class_2350.values()) {
                if (мир.method_8316(p.method_10093(d)).method_15769()) continue;
                return false;
            }
        }
        return true;
    }

    private static double время(BoryaEntity who, class_3218 мир, List<class_2338> где) {
        double всего = 0.0;
        for (class_2338 p : где) {
            class_2680 s = мир.method_8320(p);
            if (s.method_26215() || мир.method_8321(p) != null || !s.method_26234((class_1922)мир, p)) {
                return -1.0;
            }
            double тиков = Breaking.ticks((class_1922)мир, p, s, Burrow.лучшийДля(who, s));
            if (тиков > 60.0) {
                return -1.0;
            }
            всего += тиков;
        }
        return всего;
    }

    static class_1799 лучшийДля(BoryaEntity who, class_2680 s) {
        class_1799 лучше = who.method_6047();
        double дешевле = Breaking.perHardness(s, лучше, 0.0, 1.0, true);
        boolean добыча = Breaking.сДобычей(s, лучше);
        for (int i = 0; i < who.bag().method_5439(); ++i) {
            class_1799 с = who.bag().method_5438(i);
            double цена = Breaking.perHardness(s, с, 0.0, 1.0, true);
            boolean сДобычей = Breaking.сДобычей(s, с);
            if (!Breaking.лучшеДляДобычи(сДобычей, цена, добыча, дешевле)) continue;
            дешевле = цена;
            лучше = с;
            добыча = сДобычей;
        }
        return лучше;
    }

    private static int выпадет(BoryaEntity who, class_3218 мир, List<class_2338> где) {
        int всего = 0;
        for (class_2338 p : где) {
            class_2680 s = мир.method_8320(p);
            class_1799 чем = Burrow.лучшийДля(who, s);
            if (s.method_29291() && !чем.method_7951(s) || !Moves.canLayWith(new class_1799((class_1935)s.method_26204().method_8389()))) continue;
            ++всего;
        }
        return всего;
    }

    static int блоков(BoryaEntity who) {
        int всего = Moves.canLayWith(who.method_6047()) ? who.method_6047().method_7947() : 0;
        for (int i = 0; i < who.bag().method_5439(); ++i) {
            class_1799 с = who.bag().method_5438(i);
            if (!Moves.canLayWith(с)) continue;
            всего += с.method_7947();
        }
        return всего;
    }

    boolean tick(BoryaEntity who, class_3218 мир) {
        switch (this.шаг.ordinal()) {
            case 0: {
                return this.идёт(who);
            }
            case 1: {
                return this.копает(who, мир);
            }
            case 2: {
                return this.заходит(who);
            }
            case 3: {
                return this.закрывает(who, мир);
            }
        }
        return true;
    }

    private boolean идёт(BoryaEntity who) {
        if (Burrow.дошёл(who, this.стоять)) {
            if (this.trip >= 0 && who.trip() == this.trip) {
                who.stop();
            }
            this.шаг = this.вид == Вид.ДОМ ? Шаг.ЗАХОДИТ : Шаг.КОПАЕТ;
            this.номер = 0;
            return true;
        }
        if (this.trip < 0 || who.trip() != this.trip) {
            if (this.trip >= 0 || !who.sendTo(this.стоять)) {
                McFriend.LOGGER.info("Боря: прячусь — до {} не дойти", (Object)this);
                return false;
            }
            this.trip = who.trip();
        }
        if (++this.шёл > 400) {
            who.stop();
            McFriend.LOGGER.info("Боря: прячусь — до {} не дошёл за {} с", (Object)this, (Object)20);
            return false;
        }
        return true;
    }

    private boolean копает(BoryaEntity who, class_3218 мир) {
        while (this.номер < this.копать.size() && мир.method_8320(this.копать.get(this.номер)).method_26215()) {
            ++this.номер;
        }
        if (this.номер >= this.копать.size()) {
            this.шаг = this.вид == Вид.ВНИЗ ? Шаг.ЗАКРЫВАЕТ : Шаг.ЗАХОДИТ;
            this.номер = 0;
            this.trip = -1;
            this.шёл = 0;
            if (this.вид == Вид.ВНИЗ) {
                Burrow.уложить(who, this.лечь, this.вдоль);
                this.лёг = true;
            }
            return true;
        }
        class_2338 где = this.копать.get(this.номер);
        if (Burrow.выкопать(who, мир, где, this)) {
            ++this.номер;
        }
        return true;
    }

    private boolean заходит(BoryaEntity who) {
        if (Burrow.дошёл(who, this.лечь)) {
            if (this.trip >= 0 && who.trip() == this.trip) {
                who.stop();
            }
            who.method_5808((double)this.лечь.method_10263() + 0.5, this.лечь.method_10264(), (double)this.лечь.method_10260() + 0.5, who.method_36454(), who.method_36455());
            who.method_18799(class_243.field_1353);
            if (this.вид == Вид.ДОМ) {
                Burrow.уложить(who, this.лечь, this.вдоль);
                this.лёг = true;
                this.шаг = Шаг.ЛЕЖИТ;
            } else {
                this.шаг = Шаг.ЗАКРЫВАЕТ;
                this.номер = 0;
            }
            return true;
        }
        if (this.trip < 0 || who.trip() != this.trip) {
            if (this.trip >= 0 || !who.sendTo(this.лечь)) {
                McFriend.LOGGER.info("Боря: прячусь — в {} не зайти", (Object)this);
                return false;
            }
            this.trip = who.trip();
        }
        if (++this.шёл > 400) {
            who.stop();
            return false;
        }
        return true;
    }

    private boolean закрывает(BoryaEntity who, class_3218 мир) {
        if (this.пауза > 0) {
            --this.пауза;
            return true;
        }
        while (this.номер < this.закрыть.size() && !Burrow.пусто(мир, this.закрыть.get(this.номер))) {
            ++this.номер;
        }
        if (this.номер >= this.закрыть.size()) {
            who.нораОткрыть(this.открыть);
            who.нораВход(this.закрыть);
            if (!this.лёг) {
                Burrow.уложить(who, this.лечь, this.вдоль);
                this.лёг = true;
            }
            this.шаг = Шаг.ЛЕЖИТ;
            McFriend.LOGGER.info("Боря: спрятался — {}", (Object)this);
            return true;
        }
        class_2338 куда = null;
        for (int i = this.номер; i < this.закрыть.size() && куда == null; ++i) {
            class_2338 где = this.закрыть.get(i);
            if (!Burrow.пусто(мир, где) || Burrow.злойВ(мир, где) != null) continue;
            куда = где;
        }
        if (куда == null) {
            long сейчас = мир.method_8510();
            if (this.толкнул < 2 && сейчас >= this.толкнутьВ) {
                for (int i = this.номер; i < this.закрыть.size(); ++i) {
                    class_1308 злой = Burrow.злойВ(мир, this.закрыть.get(i));
                    if (злой == null) continue;
                    ++this.толкнул;
                    this.толкнутьВ = сейчас + 12L;
                    Bunker.оттолкнуть(who, злой);
                    break;
                }
            }
            return true;
        }
        if (who.method_5829().method_994(new class_238(куда))) {
            class_2338 своя = who.method_24515();
            who.method_5808((double)своя.method_10263() + 0.5, who.method_23318(), (double)своя.method_10260() + 0.5, who.method_36454(), who.method_36455());
            if (who.method_5829().method_994(new class_238(куда))) {
                McFriend.LOGGER.info("Боря: прячусь — блок встал бы в меня, {}", (Object)this);
                return false;
            }
        }
        if (!Burrow.поставить(who, мир, куда)) {
            McFriend.LOGGER.info("Боря: закрыться нечем — лежу как есть, {}", (Object)this);
            who.нораОткрыть(this.открыть);
            who.нораВход(this.закрыть);
            this.шаг = Шаг.ЛЕЖИТ;
            return true;
        }
        this.пауза = who.field_6235 > 0 || who.враги().рядом(who, 5.0) ? 0 : 5;
        return true;
    }

    static boolean выкопать(BoryaEntity who, class_3218 мир, class_2338 где, Object чей) {
        class_2680 s = мир.method_8320(где);
        if (s.method_26215() || s.method_26214((class_1922)мир, где) < 0.0f) {
            мир.method_8517(who.method_5628(), где, -1);
            return true;
        }
        Ход ход = Burrow.ходы(чей);
        if (!где.equals((Object)ход.где)) {
            ход.где = где;
            ход.сделано = 0.0;
            ход.взмах = 0;
            who.инструментДля(s);
        }
        class_243 середина = class_243.method_24953((class_2382)где);
        Gaze.глазами(who, середина);
        if (ход.взмах++ % 6 == 0) {
            who.method_6104(class_1268.field_5808);
            class_2498 звук = s.method_26231();
            мир.method_8396(null, где, звук.method_10596(), class_3419.field_15245, (звук.method_10597() + 1.0f) / 8.0f, звук.method_10599() * 0.5f);
            мир.method_14199((class_2394)new class_2388(class_2398.field_11217, s), середина.field_1352, середина.field_1351, середина.field_1350, 6, 0.3, 0.3, 0.3, 0.02);
        }
        double тиков = Math.max(1.0, Breaking.ticksКакНаЗемле((class_1922)мир, где, s, (class_1309)who));
        ход.сделано += 1.0 / тиков;
        мир.method_8517(who.method_5628(), где, Math.min(9, (int)(ход.сделано * 10.0)));
        if (ход.сделано < 1.0) {
            return false;
        }
        мир.method_8517(who.method_5628(), где, -1);
        мир.method_8651(где, true, (class_1297)who);
        who.подобрать(где);
        ход.где = null;
        return true;
    }

    private static Ход ходы(Object чей) {
        return ХОДЫ.computeIfAbsent(чей, к -> new Ход());
    }

    static boolean поставить(BoryaEntity who, class_3218 мир, class_2338 где) {
        class_1263 object;
        class_1799 чем;
        class_1799 class_17992 = чем = Moves.canLayWith(who.method_6047()) ? who.method_6047() : class_1799.field_8037;
        if (чем.method_7960() && (object = who.bag()) instanceof МешокБори) {
            МешокБори мешок = (МешокБори)object;
            мешок.дополнитьБлоки();
            for (int i : МешокБори.БЛОКИ) {
                if (!чем.method_7960() || !Moves.canLayWith(мешок.method_5438(i))) continue;
                чем = мешок.method_5438(i);
            }
        }
        for (int i = 0; чем.method_7960() && i < who.bag().method_5439(); ++i) {
            if (!Moves.canLayWith(who.bag().method_5438(i))) continue;
            чем = who.bag().method_5438(i);
        }
        if (чем.method_7960()) {
            return false;
        }
        class_2680 s = ((class_1747)чем.method_7909()).method_7711().method_9564();
        мир.method_8652(где, s, 3);
        мир.method_8396(null, где, s.method_26231().method_10598(), class_3419.field_15245, 1.0f, 0.8f);
        мир.method_43276((class_6880)class_5712.field_28164, где, class_5712.class_7397.method_43286((class_1297)who, (class_2680)s));
        who.method_6104(class_1268.field_5808);
        Gaze.глазами(who, class_243.method_24953((class_2382)где));
        чем.method_7934(1);
        return true;
    }

    static void уложить(BoryaEntity who, class_2338 где, class_2350 вдоль) {
        who.stop();
        who.method_18799(class_243.field_1353);
        who.method_5808((double)где.method_10263() + 0.5, где.method_10264(), (double)где.method_10260() + 0.5, вдоль.method_10144(), 0.0f);
        who.method_5636(вдоль.method_10144());
        who.method_5847(вдоль.method_10144());
    }

    private static boolean дошёл(BoryaEntity who, class_2338 где) {
        double dz;
        double dx = who.method_23317() - ((double)где.method_10263() + 0.5);
        return dx * dx + (dz = who.method_23321() - ((double)где.method_10260() + 0.5)) * dz <= 0.2025 && Math.abs(who.method_23318() - (double)где.method_10264()) < 1.0;
    }

    static boolean открыть(BoryaEntity who, class_3218 мир, Object чей) {
        ArrayList<class_2338> что = new ArrayList<class_2338>(who.нораОткрыть());
        while (!что.isEmpty() && мир.method_8320((class_2338)что.get(0)).method_26215()) {
            что.remove(0);
        }
        who.нораОткрыть(что);
        if (что.isEmpty()) {
            return true;
        }
        if (Burrow.выкопать(who, мир, (class_2338)что.get(0), чей)) {
            что.remove(0);
            who.нораОткрыть(что);
        }
        return что.isEmpty();
    }

    static enum Шаг {
        ИДЁТ,
        КОПАЕТ,
        ЗАХОДИТ,
        ЗАКРЫВАЕТ,
        ЛЕЖИТ;

    }

    static enum Вид {
        ДОМ,
        СТЕНА,
        ВНИЗ;

    }

    private static final class Ход {
        class_2338 где;
        double сделано;
        int взмах;

        private Ход() {
        }
    }
}

