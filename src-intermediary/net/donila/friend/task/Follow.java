/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.task;

import it.unimi.dsi.fastutil.longs.LongArrayList;
import java.util.List;
import java.util.Locale;
import java.util.function.Predicate;
import net.donila.friend.McFriend;
import net.donila.friend.entity.BoryaEntity;
import net.donila.friend.entity.Появление;
import net.donila.friend.meter.Tiredness;
import net.donila.friend.move.Terrain;
import net.donila.friend.perception.Ears;
import net.donila.friend.skills.OpenSkills;
import net.donila.friend.talk.Lines;
import net.donila.friend.talk.Remark;
import net.donila.friend.task.Foe;
import net.donila.friend.task.Gaze;
import net.donila.friend.task.Hide;
import net.donila.friend.task.NothingToDo;
import net.donila.friend.task.Sights;
import net.donila.friend.task.Sleep;
import net.donila.friend.task.Spots;
import net.donila.friend.task.Survey;
import net.donila.friend.task.Task;
import net.donila.friend.task.Watched;
import net.donila.friend.task.Wood;
import net.donila.friend.task.Блоки;
import net.donila.friend.task.ДелаетВещи;
import net.donila.friend.task.Дорога;
import net.donila.friend.task.КопаетКамень;
import net.donila.friend.task.ПоТоннелю;
import net.donila.friend.task.Постройки;
import net.donila.friend.task.Теснота;
import net.donila.friend.wood.Request;
import net.minecraft.class_1297;
import net.minecraft.class_1301;
import net.minecraft.class_1657;
import net.minecraft.class_1922;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2382;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_5712;
import net.minecraft.class_6880;

final class Follow
implements Task {
    static final int RANK = 10;
    static final int INNER = 2;
    static final int OUTER = 4;
    static final double CLOSE = 4.5;
    static final double REAIM = 3.0;
    static final int CHECK = 10;
    static final int GIVE_UP = 1200;
    static final double МИНУТА_БЛИЖЕ = 30.0;
    static final int REST = 40;
    static final int НЕ_ДОШЁЛ = 3;
    static final int REST_ДОЛГО = 200;
    static final int DOWN = 4;
    static final int UP = 3;
    static final int ПОГЛЯДЕТЬ_ОТ = 100;
    static final int ПОГЛЯДЕТЬ_ДО = 240;
    static final int ГЛЯДИТ_ОТ = 30;
    static final int ГЛЯДИТ_ДО = 60;
    static final int ЗАМЕТИЛ = 40;
    static final double БЕГОМ_ДАЛЬШЕ = 6.0;
    static final int ДОСМОТРЕТЬ = 20;
    static final double ОТСТАЛ_ДАЛЬ = 20.0;
    static final int ОТСТАЛ_ТИКОВ = 60;
    static final long ОТСТАЛ_ПОМНИТ = 6000L;
    static final double ТЫ_ИДЁШЬ = 0.5;
    static final int ТЫ_ШЁЛ_НЕДАВНО = 20;
    static final int ГЛЯНУЛ = 20;
    static final int НЕ_ДОЙТИ_ТИКОВ = 300;
    static final double НЕ_ДОЙТИ_СДВИГ = 3.0;
    static final int НЕ_ДОЙТИ_СМОТРЕТЬ = 20;
    private long неДойтиС = -1L;
    private class_243 неДойтиГде;
    private boolean неДойтиНаверняка;
    private boolean уТвоихНог;
    private class_1657 player;
    private boolean догнать;
    private class_2338 aim;
    private class_243 aimedFrom;
    private int trip = -1;
    private int walked;
    private double минутаДаль = -1.0;
    private int rest;
    private int неДошёл;
    private int nextCheck;
    private final Survey осмотр = new Survey();
    private int поглядеть;
    private int глядитДо;
    private boolean наВзглядСказал;
    private boolean walking;
    private long отсталС = -1L;
    private class_243 тыБыл;
    private int тыШёлТик = -1000;
    private class_243 глянулКуда;
    private int глянулДо;
    static final double ПОВОДОК_ПЕРВЫЕ_ДНИ = 16.0;
    static final double ПОВОДОК_ТРЕНИРОВКА = 8.0;
    static final long ОТПУСТИТЬ_ТИКОВ = 600L;
    static final double ОТПУСТИТЬ_ДАЛЬ = 32.0;
    static final int ОТПУСТИТЬ_ВНИЗ = 5;
    private boolean просит;
    private int просилТик = -1000;
    static final double ТОННЕЛЬ_ДАЛЬ = 16.0;
    static final double ИДЁШЬ_НА_НЕГО = 2.0;
    static final int ВПЕРЁД = 3;
    static final int ТОННЕЛЬ_КОЛЬЦО = 3;
    static final double ТОННЕЛЬ_БЛИЖЕ = 3.5;
    static final int ИДЁШЬ_НА_НЕГО_ШАГОВ = 2;
    static final int ВБОК_ДАЛЬ = 4;
    static final int СБОКУ_ДОЛЬШЕ = 60;
    private class_2338 сбоку;
    private int сбокуДо;
    private class_243 тыБылВТоннеле;
    private int тыБылТик;
    private int назадДо;
    private int назадВ;
    private final LongArrayList тыЛомал = new LongArrayList();
    static final int КОПАЕШЬ_ЛОМОК = 3;
    static final int КОПАЕШЬ_ЗА = 200;
    static final double ШИРОКО_БЛИЖЕ = 7.0;
    static final int ШИРОКО_ОТ = 4;
    static final int ШИРОКО_ДО = 6;
    private boolean подЗемлёй;
    private int впередиДо;
    private boolean тыНаВоде;
    private boolean видит = true;
    private int видитПроверял = -1000;
    static final int ВИДИТ_РАЗ_В = 10;
    private long неРядомС = -1L;
    private class_2338 столбБыл;
    private int nextLook;

    Follow() {
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    static boolean наХоду(BoryaEntity who) {
        Task task = who.tasks().current();
        if (!(task instanceof Follow)) return false;
        Follow дело = (Follow)task;
        if (дело.догнать) return false;
        if (дело.walking) {
            if (дело.mine(who)) return true;
        }
        if (who.field_6012 - дело.тыШёлТик > 20) return false;
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    static boolean стоитСТобой(BoryaEntity who) {
        Task task = who.tasks().current();
        if (!(task instanceof Follow)) return false;
        Follow дело = (Follow)task;
        if (дело.догнать) return false;
        if (Follow.наХоду(who)) return false;
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    static boolean самСтоит(BoryaEntity who) {
        Task task = who.tasks().current();
        if (!(task instanceof Follow)) return false;
        Follow дело = (Follow)task;
        if (дело.догнать) return false;
        if (!дело.walking) return true;
        if (дело.mine(who)) return false;
        return true;
    }

    @Override
    public String name() {
        return "ходить за мной";
    }

    @Override
    public int rank() {
        return 10;
    }

    boolean стоитРядом(BoryaEntity who) {
        if (this.ведётВТоннеле(who)) {
            return false;
        }
        if (!this.walking && !this.догнать) {
            return true;
        }
        return !this.догнать && this.player != null && (double)who.method_5739((class_1297)this.player) <= 4.5;
    }

    @Override
    public String doing() {
        if (this.rest > 0) {
            return "пережидает";
        }
        if (this.догнать) {
            return "догоняет тебя";
        }
        return this.walking ? "идёт за тобой" : "рядом";
    }

    private boolean заТобой(BoryaEntity who) {
        if (who.switched("ходить за мной")) {
            return true;
        }
        if (who.вПутиДомой()) {
            return false;
        }
        if (this.вТоннеле(who) && !Follow.дроваПоПросьбе(who) && !(who.tasks().current() instanceof КопаетКамень)) {
            return true;
        }
        if (who.field_6012 - this.просилТик >= 20) {
            this.просилТик = who.field_6012;
            this.просит = Tiredness.отдыхает(who) && !Sleep.естьГдеЛечь(who);
        }
        return this.просит;
    }

    private static boolean дроваПоПросьбе(BoryaEntity who) {
        Request р = who.дрова();
        return р != null && (р.идёт() || Wood.отдастСейчас(who));
    }

    private boolean вТоннеле(BoryaEntity who) {
        return this.player != null && who.тесно() && (double)who.method_5739((class_1297)this.player) <= 16.0;
    }

    public boolean ведётВТоннеле(BoryaEntity who) {
        return who.field_6012 < this.впередиДо && this.walking;
    }

    private boolean вперёдВТоннеле(BoryaEntity who) {
        class_2338 цель;
        int доНего;
        boolean отНего;
        if (!this.вТоннеле(who)) {
            this.тыБылВТоннеле = null;
            this.впередиДо = 0;
            this.сбоку = null;
            return false;
        }
        boolean ведёт = who.field_6012 < this.впередиДо && this.walking && this.mine(who);
        class_243 ты = this.player.method_19538();
        if (this.тыБылВТоннеле != null && who.field_6012 - this.тыБылТик < 5) {
            return ведёт;
        }
        class_243 был = this.тыБылВТоннеле;
        this.тыБылВТоннеле = ты;
        this.тыБылТик = who.field_6012;
        if (был == null || this.walking && !ведёт) {
            return ведёт;
        }
        if (ведёт && this.сбоку != null) {
            if (who.method_19538().method_1022(class_243.method_24955((class_2382)this.сбоку)) > 0.7 && who.field_6012 < this.сбокуДо) {
                this.впередиДо = who.field_6012 + 40;
                return true;
            }
            McFriend.LOGGER.info("Боря: в тоннеле встал сбоку, {} — пропускаю тебя", (Object)this.сбоку.method_23854());
            this.сбоку = null;
            who.stop();
            this.walking = false;
            this.впередиДо = 0;
            return false;
        }
        class_243 кНему = who.method_19538().method_1020(ты).method_18805(1.0, 0.0, 1.0);
        class_243 шаг = ты.method_1020(был).method_18805(1.0, 0.0, 1.0);
        boolean идёшь = шаг.method_1033() >= 0.2;
        boolean bl = отНего = идёшь && кНему.method_1033() > 0.001 && шаг.method_1029().method_1026(кНему.method_1029()) < -0.3;
        if (ведёт && (!идёшь || отНего)) {
            McFriend.LOGGER.info("Боря: в тоннеле ты встал — встал и я");
            who.stop();
            this.walking = false;
            this.впередиДо = 0;
            return false;
        }
        if (!идёшь || шаг.method_1026(кНему) <= 0.0 || кНему.method_1033() > 4.5) {
            return ведёт;
        }
        if (ведёт && this.aim != null && who.method_19538().method_1022(class_243.method_24955((class_2382)this.aim)) > 1.5) {
            this.впередиДо = who.field_6012 + 40;
            return true;
        }
        double рост = who.method_17682();
        class_2338 твоя = ПоТоннелю.клетка(who.method_37908(), this.player.method_24515(), рост);
        class_2338 его = ПоТоннелю.клетка(who.method_37908(), who.method_24515(), рост);
        ПоТоннелю дорога = твоя == null || его == null ? null : ПоТоннелю.от(who.method_37908(), твоя, его, рост);
        int n = доНего = дорога == null ? -1 : дорога.шагов(его);
        if (доНего < 0 || доНего > (ведёт ? 3 : 2)) {
            return ведёт;
        }
        List<class_2338> путь = дорога.путьМимо(шаг);
        int он = путь.indexOf(его);
        if (он < 0 || он >= путь.size() - 1) {
            if (ведёт) {
                who.stop();
                this.walking = false;
            }
            this.впередиДо = 0;
            return false;
        }
        class_2338 сбоку = дорога.сбоку(путь, он, 4);
        class_2338 class_23382 = цель = сбоку != null ? сбоку : путь.get(Math.min(он + 3, путь.size() - 1));
        if (сбоку != null) {
            McFriend.LOGGER.info("Боря: в тоннеле ты идёшь на меня — отхожу в сторону, {}, пропущу тебя", (Object)сбоку.method_23854());
        } else if (!ведёт) {
            McFriend.LOGGER.info("Боря: в тоннеле ты идёшь на меня — иду к выходу первым, {}", (Object)цель.method_23854());
        }
        who.hurry(false);
        who.sendTo(цель);
        this.aim = цель;
        this.aimedFrom = ты;
        this.trip = who.trip();
        this.walking = true;
        this.walked = 0;
        this.минутаДаль = this.player != null ? (double)who.method_5739((class_1297)this.player) : -1.0;
        this.nextCheck = who.field_6012 + 10;
        this.впередиДо = who.field_6012 + 40;
        this.сбоку = сбоку;
        this.сбокуДо = who.field_6012 + 60;
        return true;
    }

    private boolean глазаВТоннеле(BoryaEntity who) {
        Ears.Звук звук;
        if (!this.вТоннеле(who) || this.walking) {
            return false;
        }
        long мир = who.method_37908().method_8510();
        while ((звук = who.уши().взять(мир, з -> з.кто() == this.player && з.это((class_6880.class_6883<class_5712>)class_5712.field_28165) && з.где().method_1022(who.method_33571()) <= 8.0)) != null) {
            this.тыЛомал.add(мир);
        }
        while (!this.тыЛомал.isEmpty() && мир - this.тыЛомал.getLong(0) > 200L) {
            this.тыЛомал.removeLong(0);
        }
        if (this.тыЛомал.size() >= 3) {
            who.присесть(true);
        } else if (this.тыЛомал.isEmpty()) {
            who.присесть(false);
        }
        int сейчас = who.field_6012;
        if (this.назадВ == 0) {
            this.назадВ = сейчас + this.между(who, 60, 120);
        }
        if (сейчас >= this.назадВ) {
            class_243 отТебя = who.method_19538().method_1020(this.player.method_19538()).method_18805(1.0, 0.0, 1.0);
            if (отТебя.method_1033() > 0.001) {
                who.eyes().смотреть(who.method_33571().method_1019(отТебя.method_1029().method_1021(8.0)), false);
                this.назадДо = сейчас + this.между(who, 25, 40);
            }
            this.назадВ = сейчас + this.между(who, 80, 140);
        }
        return сейчас < this.назадДо;
    }

    @Override
    public boolean claims(BoryaEntity who) {
        this.look(who);
        if (this.player == null) {
            return false;
        }
        if (who.шахта().нельзяЗаТобой()) {
            return false;
        }
        if (who.вПутиДомой()) {
            return false;
        }
        if (!who.switched("ходить за мной") && Wood.отдастСейчас(who)) {
            return false;
        }
        if (who.свояШахта().вПоходе()) {
            return false;
        }
        if (this.заТобой(who)) {
            if (Блоки.копаетРядомСТобой(who) && !Блоки.тыУшёл(who)) {
                return false;
            }
            if (КопаетКамень.копаетРядомСТобой(who) && !КопаетКамень.тыУшёл(who) || who.запасДерева().делатьРядом() || ДелаетВещи.делаетРядомСТобой(who) && !ДелаетВещи.тыУшёл(who)) {
                return false;
            }
            if (Hide.сТобойПрячется(who)) {
                return false;
            }
            return !Sleep.пораСпать(who);
        }
        if (Блоки.тыУшёл(who) || КопаетКамень.тыУшёл(who)) {
            return !Sleep.пораСпать(who);
        }
        Task сейчас = who.tasks().current();
        double поводок = who.шахта().встретить(who) ? 4.5 : (this.подЗемлёй ? 7.0 : (who.шахта().сам().тренировочнаяНочь(who) ? 8.0 : (Появление.первыеДни(who.method_37908()) ? 16.0 : 32.0)));
        return !(сейчас != null && !(сейчас instanceof NothingToDo) || who.уДома() || !((double)who.method_5739((class_1297)this.player) > поводок) || who.погода().вУкрытии() || who.погода().вСухомУДождя() && who.method_37908().method_8520(this.player.method_24515().method_10084()) || Sleep.пораСпать(who) || who.запасБлоков().держитТут(who.method_37908().method_8510()) || who.роща().держит(who.method_37908().method_8510()));
    }

    @Override
    public void begin(BoryaEntity who) {
        this.aim = null;
        this.aimedFrom = null;
        this.trip = -1;
        this.walked = 0;
        this.минутаДаль = -1.0;
        this.rest = 0;
        this.неДошёл = 0;
        this.nextCheck = 0;
        this.walking = false;
        this.неДойтиС = -1L;
        this.неДойтиНаверняка = false;
        this.неРядомС = -1L;
        this.уТвоихНог = false;
        this.догнать = !this.заТобой(who);
        this.поглядеть = 0;
        this.глядитДо = 0;
        this.отсталС = -1L;
        this.глянулКуда = null;
        if (this.догнать) {
            McFriend.LOGGER.info("Боря: догоняю тебя — ты в {} бл", (Object)String.format("%.0f", Float.valueOf(who.method_5739((class_1297)this.player))));
        } else {
            McFriend.LOGGER.info("Боря: иду за тобой");
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean done(BoryaEntity who) {
        if (this.player == null) return true;
        if (who.шахта().нельзяЗаТобой()) {
            return true;
        }
        if (this.заТобой(who)) {
            if (Sleep.пораСпать(who)) return true;
            if (who.запасБлоков().можноРядом()) return true;
            if (who.запасДерева().камняРядом()) return true;
            if (who.запасДерева().делатьРядом()) return true;
            if (!Hide.сТобойПрячется(who)) return false;
            return true;
        }
        if (this.плывётСТобой(who) && !Sleep.пораСпать(who)) {
            return false;
        }
        if (!this.догнать) return true;
        if ((double)who.method_5739((class_1297)this.player) <= (this.подЗемлёй && !this.вТоннеле(who) ? 7.0 : 4.5)) return true;
        if (!Sleep.пораСпать(who)) return false;
        return true;
    }

    private boolean плывётСТобой(BoryaEntity who) {
        return this.тыНаВоде && Follow.мокрый(who) && !Tiredness.устал(who);
    }

    private static boolean мокрый(BoryaEntity who) {
        return who.method_5799() || Terrain.wet((class_1922)who.method_37908(), who.method_24515()) || Terrain.wet((class_1922)who.method_37908(), who.method_24515().method_10074());
    }

    private class_2338 водаНадТобой(BoryaEntity who) {
        class_2338 ноги = this.player.method_24515();
        for (class_2338 вода : List.of(ноги, ноги.method_10074())) {
            if (!Terrain.wet((class_1922)who.method_37908(), вода)) continue;
            class_2338 верх = вода;
            while (Terrain.wet((class_1922)who.method_37908(), верх.method_10084())) {
                верх = верх.method_10084();
            }
            return верх;
        }
        return null;
    }

    @Override
    public void end(BoryaEntity who) {
        if (this.mine(who)) {
            who.stop();
        }
        who.hurry(false);
        who.догоняет(false);
        who.вплавь(false);
        who.строить(false);
        this.осмотр.сброс(who);
        Gaze.отпустить(who, this.player);
        Gaze.отпустить(who, this.глянулКуда);
        this.глянулКуда = null;
        this.aim = null;
        this.aimedFrom = null;
        this.trip = -1;
        this.walking = false;
    }

    @Override
    public void tick(BoryaEntity who) {
        if (this.player != null && this.player.method_37908() != who.method_37908()) {
            McFriend.LOGGER.info("Боря: ты в другом мире — к тебе не иду");
            this.player = null;
            this.nextLook = who.field_6012;
        }
        this.look(who);
        if (this.player == null) {
            return;
        }
        if (this.догнать && this.заТобой(who)) {
            this.догнать = false;
        }
        if (this.плывётСТобой(who)) {
            who.вплавьДо(who.method_37908().method_8510() + 40L);
        }
        if (this.отстал(who)) {
            return;
        }
        if (this.отпустить(who)) {
            return;
        }
        if (!this.догнать && Wood.помочьПоКнопке(who)) {
            return;
        }
        if (!this.вперёдВТоннеле(who)) {
            this.ноги(who);
        }
        this.заметить(who);
        this.глаза(who);
    }

    private void заметить(BoryaEntity who) {
        if (!Follow.наХоду(who)) {
            return;
        }
        class_243 туда = Foe.заметилНаБегу(who, this);
        if (туда != null && !this.взглядДержат(who)) {
            this.глянулКуда = Gaze.вПределахЗрачков(who, туда);
            this.глянулДо = who.field_6012 + 20;
            this.осмотр.сброс(who);
            who.eyes().глянуть(this.глянулКуда);
        }
    }

    private boolean взглядДержат(BoryaEntity who) {
        return who.оДожде().держитВзгляд() || who.вода().мнётся() || !"НЕТ".equals(who.вода().наБерегу());
    }

    private boolean отпустить(BoryaEntity who) {
        if (this.догнать || !who.switched("ходить за мной")) {
            return false;
        }
        long сейчас = who.method_37908().method_8510();
        if (who.шахта().заперта() || who.заМнойДалеко()) {
            who.заМнойОтсюда(this.player.method_24515(), сейчас);
            return false;
        }
        class_2338 где = who.заМнойМесто();
        if (где == null || Math.hypot(this.player.method_23317() - (double)где.method_10263(), this.player.method_23321() - (double)где.method_10260()) > 32.0) {
            who.заМнойОтсюда(this.player.method_24515(), сейчас);
            return false;
        }
        if (OpenSkills.шахта()) {
            if (this.player.method_31478() > где.method_10264()) {
                who.заМнойОтсюда(new class_2338(где.method_10263(), this.player.method_31478(), где.method_10260()), who.заМнойС());
                где = who.заМнойМесто();
            }
            if (где.method_10264() - this.player.method_31478() >= 5) {
                who.заМнойОтсюда(this.player.method_24515(), сейчас);
                return false;
            }
        }
        if (сейчас - who.заМнойС() < 600L) {
            return false;
        }
        who.flip("ходить за мной", false);
        Remark.сказать(who, Lines.ЗА_МНОЙ_ХВАТИТ, this);
        McFriend.LOGGER.info("Боря: ты остановился — «иди за мной» выключилась, живу рядом сам");
        return true;
    }

    private boolean отстал(BoryaEntity who) {
        if (this.догнать || !who.switched("ходить за мной") || !Tiredness.шагом(who) || (double)who.method_5739((class_1297)this.player) <= 20.0 || who.шахта().заперта() || who.заМнойДалеко()) {
            this.отсталС = -1L;
            return false;
        }
        long сейчас = who.method_37908().method_8510();
        if (this.отсталС < 0L) {
            this.отсталС = сейчас;
            return false;
        }
        if (сейчас - this.отсталС < 60L) {
            return false;
        }
        this.отсталС = -1L;
        who.flip("ходить за мной", false);
        who.скажуКогдаПодойдёшь(Lines.ОТСТАЛ, this.player, 6000L);
        this.player.method_7353((class_2561)class_2561.method_43469((String)"mcfriend.follow.tired", (Object[])new Object[]{who.method_31477(), who.method_31478(), who.method_31479()}), false);
        McFriend.LOGGER.info("Боря: ты убежал — отстал, за тобой больше не иду (ты в {} бл)", (Object)String.format(Locale.ROOT, "%.0f", Float.valueOf(who.method_5739((class_1297)this.player))));
        return true;
    }

    private void ноги(BoryaEntity who) {
        double away = who.method_5739((class_1297)this.player);
        this.сверитьДорогу(who, away);
        if (this.rest > 0) {
            --this.rest;
            return;
        }
        if (this.рядом(who, away)) {
            this.неДошёл = 0;
            this.arrived(who);
            return;
        }
        if (this.walking && !this.mine(who) && this.aim != null && who.method_19538().method_1022(class_243.method_24955((class_2382)this.aim)) > 1.5) {
            this.неДойтиОтсюда(who);
            this.pause(who);
            if (++this.неДошёл >= 3) {
                this.rest = 200;
            }
            return;
        }
        if (this.walking && this.mine(who)) {
            this.onTheWay(who);
            return;
        }
        this.aimAt(who);
    }

    private void глаза(BoryaEntity who) {
        if (this.взглядДержат(who)) {
            return;
        }
        if (this.глянулКуда != null) {
            if (who.field_6012 < this.глянулДо) {
                return;
            }
            Gaze.отпустить(who, this.глянулКуда);
            this.глянулКуда = null;
        }
        if (this.walking && this.mine(who)) {
            this.наТебя(who);
            return;
        }
        int сейчас = who.field_6012;
        Watched взгляд = who.watched();
        if (взгляд.смотрит() && взгляд.кто() == this.player && взгляд.копилка() >= 40) {
            this.глядитДо = Math.max(this.глядитДо, сейчас + 20);
            if (!this.наВзглядСказал && взгляд.копилка() >= 120) {
                this.наВзглядСказал = true;
                Remark.сказать(who, Lines.УСТАВИЛСЯ, this);
            }
        } else if (взгляд.копилка() < 40) {
            this.наВзглядСказал = false;
        }
        if (this.поглядеть == 0) {
            this.поглядеть = сейчас + this.между(who, 100, 240);
        }
        if (сейчас >= this.поглядеть) {
            this.глядитДо = Math.max(this.глядитДо, сейчас + this.между(who, 30, 60));
            this.поглядеть = сейчас + this.между(who, 100, 240);
        }
        if (сейчас < this.глядитДо) {
            this.наТебя(who);
            return;
        }
        Gaze.отпустить(who, this.player);
        if (this.глазаВТоннеле(who)) {
            return;
        }
        this.осмотр.tick(who);
    }

    private void наТебя(BoryaEntity who) {
        if (!this.видитТебя(who)) {
            Gaze.отпустить(who, this.player);
            if (!this.walking) {
                this.осмотр.tick(who);
            } else {
                this.осмотр.сброс(who);
            }
            return;
        }
        this.осмотр.сброс(who);
        Gaze.глазами(who, (class_1297)this.player);
    }

    private boolean видитТебя(BoryaEntity who) {
        if (who.field_6012 - this.видитПроверял >= 10 || who.field_6012 < this.видитПроверял) {
            this.видитПроверял = who.field_6012;
            this.видит = this.player != null && Sights.видитТебя((class_1297)who, (class_1297)this.player);
        }
        return this.видит;
    }

    private int между(BoryaEntity who, int least, int most) {
        return least + who.method_59922().method_43048(most - least + 1);
    }

    private void arrived(BoryaEntity who) {
        if (this.walking) {
            if (this.mine(who)) {
                who.stop();
            }
            who.hurry(false);
            who.догоняет(false);
            this.walking = false;
            this.aim = null;
            this.aimedFrom = null;
            this.trip = -1;
        }
    }

    private void onTheWay(BoryaEntity who) {
        if (++this.walked > 1200) {
            double даль = who.method_5739((class_1297)this.player);
            if (this.минутаДаль >= 0.0 && this.минутаДаль - даль >= 30.0) {
                McFriend.LOGGER.info("Боря: минуту иду за тобой, стал ближе на {} бл — иду дальше", (Object)((int)(this.минутаДаль - даль)));
                this.walked = 0;
                this.минутаДаль = даль;
            } else {
                McFriend.LOGGER.info("Боря: за тобой не поспеть, пережду (за минуту ближе на {} бл)", (Object)(this.минутаДаль >= 0.0 ? String.valueOf((int)(this.минутаДаль - даль)) : "?"));
                this.pause(who);
                return;
            }
        }
        if (who.field_6012 < this.nextCheck) {
            return;
        }
        this.nextCheck = who.field_6012 + 10;
        if (this.aimedFrom != null && this.player.method_19538().method_1025(this.aimedFrom) > 9.0) {
            this.aimAt(who);
        }
    }

    private class_2338 тыСтоишь(BoryaEntity who) {
        class_2338 ноги = this.player.method_24515();
        if (this.player.method_24828() || Follow.летит(this.player) || this.player.method_5799() || this.player.method_6101() || this.player.method_5765()) {
            return ноги;
        }
        return Terrain.footing((class_1922)who.method_37908(), ноги, this.player.method_17682());
    }

    private double тыВысота(BoryaEntity who) {
        class_2338 где = this.тыСтоишь(who);
        return где.equals((Object)this.player.method_24515()) ? this.player.method_23318() : Terrain.footHeight((class_1922)who.method_37908(), где);
    }

    private void aimAt(BoryaEntity who) {
        boolean наХоду;
        class_2338 тыСтоишь = this.тыСтоишь(who);
        class_243 ты = this.player.method_19538();
        class_2338 вода = Tiredness.устал(who) ? null : this.водаНадТобой(who);
        class_2338 spot = Follow.мокрый(who) ? вода : null;
        Predicate<class_2338> вровень = Теснота.подЗемлёй(who.method_37908(), who.method_24515()) ? this.вровень(who).and(место -> !Теснота.подСталактитом(who.method_37908(), место)).and(место -> !Постройки.уСпавнера(who, место)) : this.вровень(who);
        boolean столбом = false;
        if (spot == null && this.вТоннеле(who)) {
            spot = Spots.near((class_1922)who.method_37908(), Spots.of(who.method_37908()), тыСтоишь, 2, 3, 4, 3, who.method_24515(), who.method_17682(), вровень);
        }
        if (spot == null && this.подЗемлёй && !this.вТоннеле(who)) {
            spot = Spots.near((class_1922)who.method_37908(), Spots.of(who.method_37908()), тыСтоишь, 4, 6, 4, 3, who.method_24515(), who.method_17682(), место -> class_243.method_24955((class_2382)место).method_1022(ты) <= 7.0 && вровень.test((class_2338)место));
        }
        if (spot == null) {
            spot = Spots.near((class_1922)who.method_37908(), Spots.of(who.method_37908()), тыСтоишь, 2, 4, 4, 3, who.method_24515(), who.method_17682(), место -> class_243.method_24955((class_2382)место).method_1022(ты) <= 4.5 && вровень.test((class_2338)место));
        }
        if (spot == null) {
            spot = Spots.near((class_1922)who.method_37908(), Spots.of(who.method_37908()), тыСтоишь, 2, 4, 4, 3, who.method_24515(), who.method_17682(), вровень);
        }
        if (spot == null) {
            spot = Spots.near((class_1922)who.method_37908(), Spots.of(who.method_37908()), тыСтоишь, 1, 4, 4, 3, who.method_24515(), who.method_17682(), вровень);
        }
        if (spot == null && Постройки.уСпавнера(who, тыСтоишь)) {
            this.pause(who);
            return;
        }
        if (spot == null) {
            spot = вода;
        }
        if (spot == null) {
            this.неДойтиОтсюда(who);
            spot = this.столбКТебе(who);
            столбом = spot != null;
        }
        boolean bl = this.уТвоихНог = spot != null && spot.equals((Object)who.method_24515());
        if (spot == null || this.уТвоихНог) {
            this.pause(who);
            return;
        }
        who.hurry(true);
        who.догоняет((double)who.method_5739((class_1297)this.player) > 6.0 || this.player.method_5624());
        who.вплавь(true);
        who.строить(true);
        boolean bl2 = наХоду = this.walking && this.mine(who) && who.перецелиться(spot, столбом);
        if (!наХоду) {
            if (столбом) {
                who.sendToExact(spot);
            } else {
                who.sendTo(spot);
            }
        }
        this.aim = spot;
        this.aimedFrom = this.player.method_19538();
        this.trip = who.trip();
        this.walking = true;
        this.walked = 0;
        this.минутаДаль = who.method_5739((class_1297)this.player);
        this.nextCheck = who.field_6012 + 10;
    }

    private void сверитьДорогу(BoryaEntity who, double away) {
        if (this.рядом(who, away) || this.уТвоихНог) {
            this.неДойтиС = -1L;
            this.неДойтиНаверняка = false;
            this.неРядомС = -1L;
            return;
        }
        if (who.field_6012 % 20 == 0) {
            Дорога.Ответ дорога = Дорога.спросить(who, this.player);
            if (дорога == Дорога.Ответ.НЕТ) {
                this.неДойтиОтсюда(who);
                this.неДойтиНаверняка = true;
            } else if (дорога == Дорога.Ответ.ЕСТЬ && this.неДойтиНаверняка) {
                this.неДойтиС = -1L;
                this.неДойтиНаверняка = false;
            }
        }
        if (this.неДойтиС >= 0L && !this.неДойтиНаверняка && who.method_19538().method_1022(this.неДойтиГде) > 3.0) {
            this.неДойтиС = -1L;
        }
        long сейчас = who.method_37908().method_8510();
        if (away <= 8.0 || !Теснота.подЗемлёй(who.method_37908(), who.method_24515()) && !Теснота.подЗемлёй(who.method_37908(), this.player.method_24515())) {
            this.неРядомС = -1L;
        } else if (this.неРядомС < 0L) {
            this.неРядомС = сейчас;
        } else if (сейчас - this.неРядомС >= 300L) {
            if (this.неДойтиС < 0L || this.неДойтиС > this.неРядомС) {
                this.неДойтиС = this.неРядомС;
                this.неДойтиГде = who.method_19538();
                McFriend.LOGGER.info("Боря: под землёй дорога к тебе дольше {} с — как «дороги нет», телепорт", (Object)15);
            }
            this.неДойтиНаверняка = true;
        }
    }

    private class_2338 столбКТебе(BoryaEntity who) {
        if (!who.естьЧемСтроить() || Follow.летит(this.player)) {
            return null;
        }
        class_2338 ты = this.тыСтоишь(who);
        class_2338 лучшее = null;
        double ближе = Double.MAX_VALUE;
        for (class_2350 сторона : class_2350.class_2353.field_11062) {
            class_2338 к = ты.method_10093(сторона);
            boolean пусто = true;
            int y = 0;
            while ((double)y < Math.ceil(who.method_17682()) && пусто) {
                class_2338 клетка = к.method_10086(y);
                пусто = who.method_37908().method_8320(клетка).method_26220((class_1922)who.method_37908(), клетка).method_1110() && who.method_37908().method_8316(клетка).method_15769();
                ++y;
            }
            double д = к.method_10262((class_2382)who.method_24515());
            if (!пусто || !(д < ближе)) continue;
            ближе = д;
            лучшее = к;
        }
        if (лучшее != null && !лучшее.equals((Object)this.столбБыл)) {
            McFriend.LOGGER.info("Боря: места у тебя нет — строю столб к тебе, в {}", (Object)лучшее.method_23854());
        }
        this.столбБыл = лучшее;
        return лучшее;
    }

    private boolean рядом(BoryaEntity who, double away) {
        double d = this.вТоннеле(who) ? 3.5 : (this.подЗемлёй ? 7.0 : 4.5);
        if (away > d) {
            return false;
        }
        if (!who.естьЧемСтроить() || Follow.летит(this.player)) {
            return true;
        }
        return who.method_24828() && this.вровень(who).test(who.method_24515());
    }

    private Predicate<class_2338> вровень(BoryaEntity who) {
        double ты = this.тыВысота(who);
        return who.естьЧемСтроить() && !Follow.летит(this.player) ? место -> (double)место.method_10264() > ты - 1.0 : место -> true;
    }

    private static boolean летит(class_1657 ты) {
        return ты.method_31549().field_7479 || ты.method_6128();
    }

    private void неДойтиОтсюда(BoryaEntity who) {
        if (this.неДойтиС < 0L) {
            this.неДойтиС = who.method_37908().method_8510();
            this.неДойтиГде = who.method_19538();
            McFriend.LOGGER.info("Боря: дороги к тебе нет, через {} с телепорт", (Object)15);
        }
    }

    boolean неДойти(BoryaEntity who) {
        return this.неДойтиС >= 0L && who.method_37908().method_8510() - this.неДойтиС >= 300L;
    }

    private void pause(BoryaEntity who) {
        if (this.mine(who)) {
            who.stop();
        }
        who.hurry(false);
        who.догоняет(false);
        this.walking = false;
        this.aim = null;
        this.aimedFrom = null;
        this.trip = -1;
        this.rest = 40;
    }

    private boolean mine(BoryaEntity who) {
        return this.trip >= 0 && who.trip() == this.trip;
    }

    private void look(BoryaEntity who) {
        if (who.field_6012 < this.nextLook) {
            return;
        }
        this.nextLook = who.field_6012 + 10;
        this.player = who.method_37908().method_8604(who.method_23317(), who.method_23318(), who.method_23321(), 64.0, entity -> class_1301.field_6155.test(entity) && entity.method_5805());
        if (this.player == null && !who.былРядом()) {
            this.player = who.method_37908().method_8604(who.method_23317(), who.method_23318(), who.method_23321(), -1.0, entity -> class_1301.field_6155.test(entity) && entity.method_5805());
        }
        this.тыНаВоде = this.player != null && this.водаНадТобой(who) != null;
        boolean bl = this.подЗемлёй = this.player != null && Теснота.подЗемлёй(who.method_37908(), this.player.method_24515());
        if (this.player != null) {
            class_243 где = this.player.method_19538();
            if (this.тыБыл != null && где.method_1022(this.тыБыл) > 0.5) {
                this.тыШёлТик = who.field_6012;
            }
            this.тыБыл = где;
        }
    }
}

