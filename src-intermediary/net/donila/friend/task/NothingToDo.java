/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.task;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Predicate;
import net.donila.friend.McFriend;
import net.donila.friend.entity.BoryaEntity;
import net.donila.friend.entity.Появление;
import net.donila.friend.home.HomeMemory;
import net.donila.friend.mind.Settings;
import net.donila.friend.perception.Ears;
import net.donila.friend.talk.Hears;
import net.donila.friend.talk.Lines;
import net.donila.friend.task.Idle;
import net.donila.friend.task.Shelter;
import net.donila.friend.task.Sights;
import net.donila.friend.task.Spots;
import net.donila.friend.task.Survey;
import net.donila.friend.task.Task;
import net.donila.friend.task.Threat;
import net.donila.friend.task.Watched;
import net.donila.friend.task.ПодЗемлёй;
import net.donila.friend.task.Следит;
import net.donila.friend.task.Теснота;
import net.minecraft.class_1297;
import net.minecraft.class_1301;
import net.minecraft.class_1657;
import net.minecraft.class_1675;
import net.minecraft.class_1922;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2374;
import net.minecraft.class_238;
import net.minecraft.class_2382;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_2960;
import net.minecraft.class_3218;
import net.minecraft.class_3532;
import net.minecraft.class_3966;
import net.minecraft.class_5712;
import net.minecraft.class_6880;

public class NothingToDo
implements Task {
    private final boolean дома;
    private Object хозяин = this;
    static final double LEASH = 32.0;
    static final double WANDER_MIN = 4.0;
    static final double WANDER_MAX = 28.0;
    static final double FAR = 64.0;
    static final double SHORT_MAX = 10.0;
    static final int CHECK_EVERY = 20;
    static final int ВОДА_ЖДАТЬ = 20;
    static final double ROOM = 24.0;
    static final double ROOM_ПОД_ЗЕМЛЁЙ = 6.0;
    private boolean тыПодЗемлёй;
    static final int WANDER_TRIES = 16;
    static final int WANDER_SPAN = 6;
    static final double NEAR = 2.5;
    static final int PAUSE_FIRST = 40;
    static final int PAUSE_MOST = 600;
    static final int WANDER_LIMIT = 900;
    static final int LOOK_LIMIT = 600;
    static final float INSPECT_CHANCE = 0.35f;
    static final int INSPECT_GAP = 600;
    static final int SEEN_FOR = 6000;
    static final int SIGHT_RADIUS = 12;
    static final int SIGHT_HEIGHT = 4;
    static final int SIGHT_TRIES = 4;
    static final double LOOK_REACH = 3.5;
    static final double СКВОЗЬ_СТЕКЛО = 6.0;
    static final int LOOK_MIN = 30;
    static final int LOOK_MAX = 50;
    static final int GLANCE_MIN = 40;
    static final int GLANCE_MAX = 60;
    static final int GLANCE_GAP = 400;
    static final float ПОГЛАЗЕТЬ = 0.5f;
    static final double ПОГЛЯДЫВАТЬ = 10.0;
    static final int ВЗГЛЯД_ОТ = 40;
    static final int ВЗГЛЯД_ДО = 80;
    static final int СМОТРИТ_ОТ = 30;
    static final int СМОТРИТ_ДО = 60;
    static final double ПЕРЕСТРОИТЬ = 2.5;
    static final int ПРОВЕРЯТЬ = 10;
    static final int ПОСМОТРЕЛ = 10;
    static final int ЖДАТЬ_ПРИЦЕЛ = 100;
    static final double ПРОСЬБА = 24.0;
    static final int НЕБО_ОТ = 1200;
    static final int НЕБО_ДО = 6000;
    static final int НА_НЕБО_ОТ = 60;
    static final int НА_НЕБО_ДО = 100;
    static final int НЕБО_СНОВА = 100;
    static final double НЕБО_НИЖЕ = 0.1;
    static final double ДО_НЕБА = 100.0;
    static final int НОВОЛУНИЕ = 4;
    static final float ПОВЕРНУЛСЯ = 15.0f;
    static final int ПОВОРОТ_ДОЛЬШЕ = 40;
    static final int ОГЛЯДЕТЬСЯ = 10;
    static final int УСТАВИЛСЯ_ОТ = 40;
    static final int УСТАВИЛСЯ_ДО = 60;
    static final int УСТАВИЛСЯ_ГОВОРИТ = 120;
    static final int ГЛЯНУЛ_И_ГОВОРИТ = 20;
    static final int ОТВЁЛ_ВЗГЛЯД = 20;
    static final int ГЛЯДЕТЬ_ДОЛЬШЕ = 200;
    static final int НЕ_ОТВЕЧАТЬ = 400;
    static final int НЕ_ОТВЕЧАТЬ_СРАЗУ = 40;
    static final int LOOK_INNER = 1;
    static final int LOOK_OUTER = 2;
    static final int LOOK_DOWN = 2;
    static final int LOOK_UP = 1;
    public static final long МЫСЛЬ_МОЛЧАТЬ = 3600L;
    static final double МЫСЛЬ_ТЫ_БЛИЖЕ = 16.0;
    static final double МЫСЛЬ_ВДАЛЬ = 24.0;
    private int мысльНеРаньше;
    private Phase phase = Phase.REST;
    private boolean хочуСказать;
    private boolean сказал;
    private int прицел;
    private int ждёмПрицел;
    private boolean удивился;
    private int взгляд = 0;
    private int кусок = -1;
    private class_1297 глядитНа;
    private int глядеть;
    private int доВзгляда;
    private class_243 зверьБыл;
    private int догоняем;
    private Lines.Фраза реплика;
    private int left;
    private final Idle idle = new Idle(false);
    private final Survey осмотр = new Survey();
    private final Следит следит = new Следит();
    private int trip = -1;
    private class_2338 target;
    private int walked;
    private int fails;
    private boolean company;
    private int nextCheck;
    private class_1657 player;
    private Sights.Thing sight;
    private boolean велели;
    private int nextInspect;
    private int nextGlance;
    private int nextSky;
    private class_2960 небо;
    private class_2338 кудаИдти;
    private Phase зачемИдти;
    private int поворотТиков;
    private int огляделся;
    private int заметитЗа = 60;
    private int отвёл;
    private int вОтветТиков;
    private int неОтвечатьДо;
    private int неОглядыватьсяДо;
    private class_243 тыСмотришь;
    private int тыСмотришьТиков;
    private int неТудаЖеДо;
    static final double СЛЫШИТ = 12.0;
    static final int ОГЛЯНУТЬСЯ = 30;
    static final int НЕ_ОГЛЯДЫВАТЬСЯ = 160;
    static final int ТЫ_УСТАВИЛСЯ = 40;
    static final int ТУДА_ЖЕ = 40;
    static final int НЕ_ТУДА_ЖЕ = 400;
    static final double ТА_ЖЕ = 1.5;
    static final int ТУДА_ЖЕ_КАЖДЫЕ = 5;
    static final double ТЫ_ДАЛЬ = 24.0;
    static final double ПРИМЕТНОЕ_ОТ = 3.0;
    static final double ПРИМЕТНОЕ_ДО = 12.0;
    static final double К_ПРИМЕТНОМУ = 0.4;
    static final int РАЗГЛЯДЫВАТЬ = 40;
    private Sights.Приметное кПримете;
    private final Map<Object, Integer> seen = new HashMap<Object, Integer>();
    private boolean ждётНочи;
    static final int ПОДАЛЬШЕ_ОТ = 3;
    static final int ПОДАЛЬШЕ_ДО = 4;
    static final int ПОДАЛЬШЕ_ВВЕРХ = 3;
    static final double ПОД_ДОЖДЁМ_ДАЛЬ = 4.0;
    static final int ПОД_ДОЖДЁМ_ПОПЫТОК = 6;

    public NothingToDo() {
        this(false);
    }

    NothingToDo(boolean дома) {
        this.дома = дома;
    }

    void хозяин(Object чей) {
        this.хозяин = чей;
    }

    private class_243 якорь(BoryaEntity who) {
        if (this.дома) {
            HomeMemory.Дом дом = who.дом().дом();
            return дом == null ? null : new class_243(дом.x(), (double)дом.низ(), дом.z());
        }
        return this.player == null ? null : this.player.method_19538();
    }

    boolean слышат(BoryaEntity who) {
        return !this.дома || !who.молчитБезТебя();
    }

    private double room() {
        return this.тыПодЗемлёй ? 6.0 : 24.0;
    }

    @Override
    public String name() {
        return "nothing to do";
    }

    @Override
    public int rank() {
        return 0;
    }

    @Override
    public boolean claims(BoryaEntity who) {
        this.notice(who);
        return this.company;
    }

    @Override
    public void begin(BoryaEntity who) {
        this.trip = -1;
        this.target = null;
        this.sight = null;
        this.fails = 0;
        who.hurry(false);
        this.rest(who);
    }

    @Override
    public void tick(BoryaEntity who) {
        this.ждётНочи = who.ждётНочиУ() != null;
        this.notice(who);
        if (!this.company) {
            return;
        }
        class_2960 велено = who.велено();
        if (велено != null) {
            this.поПросьбе(who, велено);
        }
        boolean глазаМои = this.phase == Phase.REST && this.глядитНа == null || this.phase == Phase.PAUSE || this.phase == Phase.GLANCE || this.phase == Phase.WANDER || this.phase == Phase.TURN || this.phase == Phase.LOOK_GO;
        this.следит.tick(who, this.player, глазаМои && this.phase != Phase.TURN && this.можноОтвлечься(who), глазаМои);
        if (this.следит.сел()) {
            if (this.walking(who)) {
                who.stop();
            }
            this.idle.halt();
            this.rest(who);
        }
        Watched взгляд = who.watched();
        boolean смотрит = взгляд.смотрит();
        if (взгляд.началось()) {
            this.заметитЗа = this.between(who, 40, 60);
        }
        if (this.phase != Phase.EYE && смотрит && this.player != null && взгляд.копилка() >= this.заметитЗа && who.field_6012 >= this.неОтвечатьДо && this.можноОтвлечься(who)) {
            this.вОтвет(who);
        }
        this.уши(who);
        this.тудаЖе(who, смотрит);
        this.мелочь(who);
        switch (this.phase.ordinal()) {
            case 0: {
                class_2960 небо;
                boolean взглядЗанят;
                if (!this.следит.присел()) {
                    this.idle.tick(who, true);
                }
                if (!(взглядЗанят = who.оДожде().держитВзгляд())) {
                    this.поглядывать(who);
                }
                if (this.глядитНа == null && !взглядЗанят && !this.следит.занят()) {
                    this.осмотр.tick(who);
                }
                boolean вода = who.вода().занят(who);
                class_2960 class_29602 = небо = this.idle.stepping() || вода || who.враги().настороже() ? null : this.пораНаНебо(who);
                if (!this.idle.stepping() && !вода && !взглядЗанят && this.пораДумать(who)) {
                    this.думать(who);
                    break;
                }
                if (небо != null) {
                    this.наНебо(who, небо);
                    break;
                }
                if (--this.left > 0 || this.idle.stepping()) break;
                if (вода) {
                    this.left = 20;
                    break;
                }
                this.afterRest(who);
                break;
            }
            case 1: {
                if (this.сталУгрозой(who)) {
                    return;
                }
                if (this.догнать(who)) {
                    return;
                }
                Walk walk = this.walk(who, 600);
                if (walk == Walk.ARRIVED) {
                    this.lookAt(who);
                    break;
                }
                if (walk != Walk.FAILED) break;
                this.pause(who, "не подошёл к " + this.sight.what());
                this.sight = null;
                who.eyes().отпустить();
                break;
            }
            case 2: {
                this.inspecting(who);
                break;
            }
            case 3: {
                this.glancing(who);
                break;
            }
            case 4: 
            case 5: {
                this.смотритНаНебо(who);
                break;
            }
            case 6: {
                this.думает(who);
                break;
            }
            case 7: {
                this.поворачивается(who);
                break;
            }
            case 8: {
                this.глядитВОтвет(who);
                break;
            }
            case 9: {
                if (!who.вода().занят(who) && !who.оДожде().держитВзгляд() && this.пораДумать(who)) {
                    this.думать(who);
                    break;
                }
                this.arrive(who, this.walk(who, 900));
                break;
            }
            case 10: {
                this.idle.tick(who, false);
                if (!who.оДожде().держитВзгляд() && !this.следит.занят()) {
                    this.осмотр.tick(who);
                }
                if (!who.вода().занят(who) && !who.оДожде().держитВзгляд() && this.пораДумать(who)) {
                    this.думать(who);
                    break;
                }
                if (--this.left > 0) break;
                this.roam(who);
            }
        }
        if (this.phase != Phase.REST && this.phase != Phase.PAUSE) {
            this.idle.halt();
            this.осмотр.сброс(who);
        }
    }

    @Override
    public void end(BoryaEntity who) {
        who.diary().сводка();
        if (this.walking(who)) {
            who.stop();
        }
        who.hurry(false);
        who.безЛопаты(false);
        if (!this.company) {
            McFriend.LOGGER.info("Боря: игрока нет ближе {} блоков — стою, жду", (Object)String.format("%.0f", 64.0));
        }
        this.idle.halt();
        this.осмотр.сброс(who);
        this.следит.кончил();
        who.eyes().отпустить();
        who.присесть(false);
        if (this.phase == Phase.LOOK_AT && this.удивился) {
            who.eyes().погасить(this.взгляд);
        }
        if (this.phase == Phase.SKY || this.phase == Phase.MOON || this.phase == Phase.EYE) {
            who.eyes().погасить(this.взгляд);
        }
        this.trip = -1;
        this.target = null;
        this.sight = null;
    }

    @Override
    public boolean done(BoryaEntity who) {
        return !this.company;
    }

    @Override
    public String doing() {
        String занят = this.занят();
        return this.ждётНочи ? "ждёт ночи у кровати · " + занят : занят;
    }

    private String занят() {
        if (this.следит.занят()) {
            return this.следит.присел() ? "смотрит, как ты строишь" : "следит за тобой";
        }
        String что = this.осмотр.что();
        if (this.phase == Phase.REST && this.idle.stepping()) {
            return что.isEmpty() ? "переступает" : "переступает · " + что;
        }
        if (!(this.phase != Phase.REST && this.phase != Phase.PAUSE || что.isEmpty())) {
            return this.phase.label + " · " + что;
        }
        return this.phase.label;
    }

    private void rest(BoryaEntity who) {
        Settings settings = Settings.get();
        this.phase = Phase.REST;
        this.left = this.between(who, settings.idleStandMinTicks(), settings.idleStandMaxTicks());
        this.глядитНа = null;
        this.глядеть = 0;
        this.доВзгляда = this.between(who, 20, 40);
        this.idle.reset(who, this.columns(who));
    }

    private void afterRest(BoryaEntity who) {
        Visit молча;
        Visit зверь;
        this.неГлядеть(who);
        class_243 якорь = this.якорь(who);
        Visit visit = зверь = якорь == null ? null : this.зверьРядом(who, якорь);
        if (зверь != null) {
            this.nextInspect = who.field_6012 + 600;
            this.inspect(who, зверь);
            return;
        }
        if (якорь != null && who.method_59922().method_43057() < 0.5f && (молча = this.зверьПоглазеть(who, якорь)) != null) {
            this.inspect(who, молча);
            return;
        }
        if (who.field_6012 >= this.nextInspect && who.method_59922().method_43057() < 0.35f) {
            Visit visit2;
            this.nextInspect = who.field_6012 + 600;
            Visit visit3 = visit2 = якорь == null ? null : this.visit(who, якорь);
            if (visit2 != null) {
                this.inspect(who, visit2);
                return;
            }
        }
        this.afterLook(who);
    }

    private void inspect(BoryaEntity who, Visit visit) {
        this.неГлядеть(who);
        this.sight = visit.thing();
        this.велели = false;
        this.seen.put(this.sight.key(), who.field_6012 + 6000);
        if (visit.spot() == null) {
            this.lookAt(who);
            return;
        }
        McFriend.LOGGER.info("Боря: пойду посмотрю — {} в {}", (Object)this.sight.what(), (Object)this.sight.where().method_23854());
        if (this.sight.animal() != null) {
            who.eyes().смотреть(this.sight.animal());
            this.зверьБыл = this.sight.animal().method_19538();
            this.догоняем = 0;
        }
        this.go(who, visit.spot(), Phase.LOOK_GO);
    }

    private void lookAt(BoryaEntity who) {
        if (this.sight != null && this.sight.animal() != null && !this.visible(who, this.sight.animal())) {
            this.бросить(who, this.sight.what() + " — отсюда не видно");
            return;
        }
        this.phase = Phase.LOOK_AT;
        this.left = this.between(who, 30, 50);
        this.прицел = 0;
        this.ждёмПрицел = 0;
        this.сказал = false;
        this.удивился = false;
        this.кусок = -1;
        this.хочуСказать = this.сказатьМожно(who);
        if (this.sight.animal() != null) {
            who.eyes().смотреть(this.sight.animal());
            who.присесть(true);
        }
    }

    private void inspecting(BoryaEntity who) {
        if (this.сталУгрозой(who)) {
            return;
        }
        if (this.sight == null || !this.sight.still((class_1297)who, 24.0)) {
            this.sight = null;
            who.eyes().отпустить();
            who.присесть(false);
            this.afterLook(who);
            return;
        }
        if (this.хочуСказать && !this.сказал) {
            this.выждатьИСказать(who);
            return;
        }
        if (who.bubble().говорит()) {
            this.лицоПоКуску(who);
            this.слушает(who);
            return;
        }
        if (--this.left <= 0) {
            this.sight = null;
            who.eyes().отпустить();
            who.присесть(false);
            this.afterLook(who);
        }
    }

    private void поглядывать(BoryaEntity who) {
        if (this.глядитНа != null) {
            boolean пропал;
            boolean bl = пропал = !this.глядитНа.method_5805() || (double)this.глядитНа.method_5739((class_1297)who) > 15.0 || Threat.угроза(this.глядитНа);
            if (--this.глядеть <= 0 || пропал) {
                this.неГлядеть(who);
            }
            return;
        }
        if (--this.доВзгляда > 0) {
            return;
        }
        this.доВзгляда = this.between(who, 40, 80);
        class_1297 зверь = this.ближайшийЗверь(who);
        if (зверь == null) {
            return;
        }
        this.глядитНа = зверь;
        this.глядеть = this.between(who, 30, 60);
        who.eyes().смотреть(зверь);
    }

    private void неГлядеть(BoryaEntity who) {
        if (this.глядитНа != null) {
            who.eyes().отпустить();
        }
        this.глядитНа = null;
        this.глядеть = 0;
    }

    private class_1297 ближайшийЗверь(BoryaEntity who) {
        ArrayList<class_1297> видно = new ArrayList<class_1297>();
        for (class_1297 рядом : who.method_37908().method_8333((class_1297)who, who.method_5829().method_1014(10.0), Sights::живое)) {
            if (!this.visible(who, рядом)) continue;
            видно.add(рядом);
        }
        return видно.isEmpty() ? null : (class_1297)видно.get(who.method_59922().method_43048(видно.size()));
    }

    private Visit зверьПоглазеть(BoryaEntity who, class_243 якорь) {
        this.seen.values().removeIf(until -> until <= who.field_6012);
        ArrayList<Sights.Thing> звери = new ArrayList<Sights.Thing>();
        for (Sights.Thing вещь : this.things(who)) {
            if (вещь.animal() == null || this.seen.containsKey(вещь.key()) || ПодЗемлёй.первуюОставить(who, вещь.animal()) || !(вещь.where().method_19770((class_2374)якорь) <= this.room() * this.room())) continue;
            звери.add(вещь);
        }
        while (!звери.isEmpty()) {
            Sights.Thing вещь = (Sights.Thing)звери.remove(who.method_59922().method_43048(звери.size()));
            if (this.отсюда(who, вещь)) {
                return new Visit(вещь, null);
            }
            class_2338 где = this.гдеВстать(who, вещь.where(), вещь.animal());
            if (где == null) continue;
            return new Visit(вещь, где);
        }
        return null;
    }

    private boolean догнать(BoryaEntity who) {
        if (this.sight == null || this.sight.animal() == null || this.зверьБыл == null) {
            return false;
        }
        if (++this.догоняем % 10 != 0) {
            return false;
        }
        class_1297 зверь = this.sight.animal();
        if (this.догоняем > 600) {
            this.бросить(who, "догонял " + this.sight.what() + " и не догнал");
            return true;
        }
        if (this.отсюда(who, this.sight)) {
            who.stop();
            this.trip = -1;
            this.lookAt(who);
            return true;
        }
        if (зверь.method_19538().method_1022(this.зверьБыл) <= 2.5) {
            return false;
        }
        class_2338 где = this.гдеВстать(who, зверь.method_24515(), зверь);
        if (где == null) {
            this.бросить(who, this.sight.what() + " ушла туда, где не встать рядом");
            return true;
        }
        McFriend.LOGGER.info("Боря: {} ушла — перестраиваю дорогу к {}", (Object)this.sight.what(), (Object)где.method_23854());
        this.зверьБыл = зверь.method_19538();
        int сколько = this.догоняем;
        this.go(who, где, Phase.LOOK_GO);
        this.догоняем = сколько;
        return true;
    }

    private boolean отсюда(BoryaEntity who, Sights.Thing вещь) {
        double даль = вещь.point().method_1022(who.method_33571());
        class_1297 зверь = вещь.animal();
        if (даль <= 3.5) {
            return зверь == null || this.visible(who, зверь);
        }
        return зверь != null && даль <= 6.0 && this.throughGlass(who, зверь);
    }

    private class_2338 гдеВстать(BoryaEntity who, class_2338 где, class_1297 зверь) {
        class_2338 вплотную;
        class_1937 class_19372;
        Predicate<class_2338> видно;
        Predicate<class_2338> predicate = видно = зверь == null ? клетка -> true : клетка -> this.visibleFrom(who, (class_2338)клетка, зверь);
        if (who.погода().вСухомУДождя() && (class_19372 = who.method_37908()) instanceof class_3218) {
            class_3218 мир = (class_3218)class_19372;
            Predicate<class_2338> откуда = видно;
            видно = клетка -> Shelter.сухо(мир, клетка) && откуда.test((class_2338)клетка);
        }
        if ((вплотную = Spots.near((class_1922)who.method_37908(), this.columns(who), где, 1, 2, 2, 1, who.method_24515(), who.method_17682(), видно)) != null || зверь == null) {
            return вплотную;
        }
        return Spots.near((class_1922)who.method_37908(), this.columns(who), где, 3, 4, 2, 3, who.method_24515(), who.method_17682(), видно);
    }

    private boolean сталУгрозой(BoryaEntity who) {
        if (this.sight == null || this.sight.animal() == null || !Threat.угроза(this.sight.animal())) {
            return false;
        }
        who.bubble().оборвать(this.хозяин);
        if (this.phase == Phase.LOOK_AT && this.удивился) {
            who.eyes().погасить(this.взгляд);
        }
        who.присесть(false);
        String кто = this.зовут(this.sight.animal());
        who.diary().write(who.method_37908().method_8510(), "бросил разговор", "", "", 1, this.name(), кто + " злится на нас", кто);
        this.бросить(who, this.sight.what() + " злится на нас — разговор кончен");
        return true;
    }

    private void бросить(BoryaEntity who, String почему) {
        if (this.walking(who)) {
            who.stop();
        }
        this.trip = -1;
        this.pause(who, почему);
        this.sight = null;
        this.зверьБыл = null;
        who.eyes().отпустить();
    }

    private void выждатьИСказать(BoryaEntity who) {
        if (who.eyes().наЦели()) {
            if (!this.удивился) {
                this.реплика = Lines.про(this.sight.animal(), who.met(), who.method_59922());
                this.взгляд = this.реплика.взглядНачала();
                float держать = 0.5f + this.реплика.прогон(0);
                who.eyes().выходка(this.взгляд, держать);
                this.удивился = true;
            }
            if (++this.прицел >= 10) {
                this.сказатьПро(who, this.sight.animal(), this.реплика);
                this.сказал = true;
            }
            return;
        }
        this.прицел = 0;
        if (++this.ждёмПрицел > 100) {
            this.хочуСказать = false;
        }
    }

    private boolean сказатьМожно(BoryaEntity who) {
        class_1297 зверь = this.sight.animal();
        return зверь != null && this.слышат(who) && Lines.знаем(зверь) && who.said().можно(Lines.имя(зверь), who.method_37908().method_8510());
    }

    private void сказатьПро(BoryaEntity who, class_1297 зверь, Lines.Фраза реплика) {
        if (реплика == null || реплика.пусто()) {
            return;
        }
        boolean впервые = who.met().встреч(Lines.имя(зверь)) == 0;
        who.said().сказал(Lines.имя(зверь), who.method_37908().method_8510());
        who.met().встретил(Lines.имя(зверь));
        who.bubble().сказать(реплика, this.хозяин);
        this.началоФразы(who, реплика);
        this.вЖурнал(who, зверь, реплика, впервые);
        this.кусок = 0;
        this.слушает(who);
        McFriend.LOGGER.info("Боря: заметил {} — «{}»", (Object)Lines.имя(зверь), (Object)реплика.текст());
    }

    private void мелочь(BoryaEntity who) {
        String что;
        if (who.bubble().говорит()) {
            return;
        }
        String про = "";
        switch (this.phase.ordinal()) {
            case 0: 
            case 10: {
                if (this.глядитНа != null) {
                    что = "поглядывал на зверей";
                    про = this.зовут(this.глядитНа);
                    break;
                }
                что = "осматривался";
                String куда = this.осмотр.что();
                if (куда.startsWith("через плечо ")) {
                    куда = куда.substring("через плечо ".length());
                }
                про = куда.startsWith("на ") ? куда : "";
                break;
            }
            case 9: {
                что = "гулял";
                break;
            }
            case 7: {
                if (this.зачемИдти == Phase.LOOK_GO && this.sight != null) {
                    что = this.sight.animal() != null ? "подошёл к зверю" : "подошёл к вещи";
                    про = this.чтоЭто();
                    break;
                }
                что = "гулял";
                break;
            }
            case 1: {
                что = this.sight != null && this.sight.animal() != null ? "подошёл к зверю" : "подошёл к вещи";
                про = this.чтоЭто();
                break;
            }
            case 2: {
                что = this.sight != null && this.sight.animal() != null ? "разглядывал зверя" : "разглядывал вещь";
                про = this.чтоЭто();
                break;
            }
            case 3: {
                что = "поглядывал на тебя";
                break;
            }
            case 8: {
                что = "смотрел на тебя";
                break;
            }
            case 4: {
                что = "смотрел на солнце";
                break;
            }
            case 5: {
                что = "смотрел на луну";
                break;
            }
            default: {
                что = null;
            }
        }
        if (что != null) {
            who.diary().мелочь(who.method_37908().method_8510(), что, про, this.name());
        }
    }

    private String чтоЭто() {
        if (this.sight == null) {
            return "";
        }
        return this.sight.animal() != null ? this.зовут(this.sight.animal()) : this.sight.what().toLowerCase(Locale.ROOT);
    }

    private String зовут(class_1297 зверь) {
        return (Lines.знаем(зверь) ? Lines.зовут(Lines.имя(зверь)) : зверь.method_5864().method_5897().getString()).toLowerCase(Locale.ROOT);
    }

    private void вЖурнал(BoryaEntity who, class_1297 зверь, Lines.Фраза реплика, boolean впервые) {
        String почему;
        boolean ручной = Lines.ручной(зверь);
        String кто = this.зовут(зверь) + (ручной ? " игрока" : "");
        String string = this.велели ? "велели посмотреть из окна" : (почему = (впервые ? "первая встреча: " : "рядом ") + кто);
        String что = реплика.тебе() ? "сказал игроку" : (ручной ? "сказал зверю игрока" : "сказал зверю");
        who.diary().write(who.method_37908().method_8510(), что, "«" + реплика.текст() + "»", "", 1, this.name(), почему, (String)(реплика.тебе() ? "" : кто));
    }

    private void слушает(BoryaEntity who) {
        class_1297 class_12972;
        if (this.sight != null && (class_12972 = this.sight.animal()) instanceof Hears) {
            Hears зверь = (Hears)class_12972;
            зверь.mcfriend$слушать(who, who.method_37908().method_8510() + 2L);
        }
    }

    private void лицоПоКуску(BoryaEntity who) {
        int надо;
        int сейчас;
        int n = сейчас = who.bubble().чья() == this.хозяин ? who.bubble().кусок() : -1;
        if (this.реплика == null || сейчас < 0 || сейчас == this.кусок) {
            return;
        }
        this.кусок = сейчас;
        if (сейчас < this.реплика.куски().size() && this.реплика.куски().get(сейчас).моргнуть()) {
            who.eyes().моргнутьСейчас();
        }
        if ((надо = this.реплика.взглядКуска(сейчас)) == this.взгляд) {
            return;
        }
        this.взгляд = надо;
        who.eyes().выходка(надо, this.реплика.прогон(сейчас));
    }

    private void afterLook(BoryaEntity who) {
        if (who.field_6012 >= this.nextGlance && this.player != null && this.visible(who, (class_1297)this.player)) {
            this.nextGlance = who.field_6012 + 400;
            this.phase = Phase.GLANCE;
            this.left = this.between(who, 40, 60);
            return;
        }
        this.decide(who);
    }

    private void glancing(BoryaEntity who) {
        if (this.player == null || this.player.method_31481()) {
            this.decide(who);
            return;
        }
        if (--this.left <= 0) {
            this.decide(who);
        }
    }

    private boolean можноОтвлечься(BoryaEntity who) {
        if (who.bubble().говорит()) {
            return false;
        }
        if (who.вода().занят(who)) {
            return false;
        }
        if (who.оДожде().держитВзгляд()) {
            return false;
        }
        return switch (this.phase.ordinal()) {
            case 0 -> {
                if (this.глядитНа == null) {
                    yield true;
                }
                yield false;
            }
            case 3, 9, 10 -> true;
            case 7 -> {
                if (this.зачемИдти == Phase.WANDER) {
                    yield true;
                }
                yield false;
            }
            default -> false;
        };
    }

    private void уши(BoryaEntity who) {
        long сейчас = who.method_37908().method_8510();
        Ears.Звук звук = who.уши().взять(сейчас, з -> NothingToDo.послышалось(who, з));
        if (звук == null || who.field_6012 < this.неОглядыватьсяДо || who.eyes().оглядывается() || this.phase == Phase.EYE || !this.можноОтвлечься(who)) {
            return;
        }
        who.eyes().оглянуться(звук.где(), 30);
        this.неОглядыватьсяДо = who.field_6012 + 160;
        McFriend.LOGGER.info("Боря: послышалось — {}, оглянулся", (Object)Ears.словами(звук.что()));
    }

    private static boolean послышалось(BoryaEntity who, Ears.Звук з) {
        if (з.кто() == who || з.где().method_1022(who.method_33571()) > 12.0) {
            return false;
        }
        return з.это((class_6880.class_6883<class_5712>)class_5712.field_28165) || з.это((class_6880.class_6883<class_5712>)class_5712.field_28164) || з.это((class_6880.class_6883<class_5712>)class_5712.field_28176) || з.это((class_6880.class_6883<class_5712>)class_5712.field_28168) || з.это((class_6880.class_6883<class_5712>)class_5712.field_28735);
    }

    private void тудаЖе(BoryaEntity who, boolean наМеня) {
        class_243 куда;
        if (who.field_6012 % 5 != 0) {
            return;
        }
        class_243 class_2432 = куда = наМеня || this.player == null ? null : this.кудаСмотришь(who);
        if (куда == null) {
            this.тыСмотришь = null;
            this.тыСмотришьТиков = 0;
            return;
        }
        if (this.тыСмотришь == null || this.тыСмотришь.method_1022(куда) > 1.5) {
            this.тыСмотришь = куда;
            this.тыСмотришьТиков = 0;
            return;
        }
        this.тыСмотришьТиков += 5;
        if (this.тыСмотришьТиков < 40 || who.field_6012 < this.неТудаЖеДо || who.eyes().оглядывается() || this.phase == Phase.EYE || !this.можноОтвлечься(who)) {
            return;
        }
        who.eyes().оглянуться(this.тыСмотришь, 40);
        this.неТудаЖеДо = who.field_6012 + 400;
        this.тыСмотришьТиков = 0;
        McFriend.LOGGER.info("Боря: ты куда-то смотришь — глянул туда же");
    }

    private class_243 кудаСмотришь(BoryaEntity who) {
        class_243 глаза = this.player.method_33571();
        class_243 туда = this.player.method_5828(1.0f).method_1021(24.0);
        class_239 блок = this.player.method_5745(24.0, 1.0f, false);
        double доБлока = блок.method_17783() == class_239.class_240.field_1333 ? 576.0 : блок.method_17784().method_1025(глаза);
        class_3966 кто = class_1675.method_18075((class_1297)this.player, (class_243)глаза, (class_243)глаза.method_1019(туда), (class_238)this.player.method_5829().method_18804(туда).method_1014(1.0), e -> e != who && e != this.player && e.method_5863(), (double)доБлока);
        if (кто != null) {
            return кто.method_17782().method_5829().method_1005();
        }
        return блок.method_17783() == class_239.class_240.field_1333 ? null : блок.method_17784();
    }

    private void вОтвет(BoryaEntity who) {
        this.неГлядеть(who);
        if (this.walking(who)) {
            who.stop();
        }
        this.trip = -1;
        who.hurry(false);
        who.присесть(false);
        this.phase = Phase.EYE;
        this.отвёл = 0;
        this.вОтветТиков = 0;
        this.сказал = false;
        this.кусок = -1;
        this.реплика = null;
        this.взгляд = 0;
        who.eyes().смотреть((class_1297)this.player);
        McFriend.LOGGER.info("Боря: на меня смотрят — смотрю в ответ");
    }

    private void глядитВОтвет(BoryaEntity who) {
        ++this.вОтветТиков;
        if (who.bubble().говорит()) {
            this.лицоПоКуску(who);
            return;
        }
        if (who.watched().смотрит()) {
            this.отвёл = 0;
            if (this.вОтветТиков >= 200) {
                this.отвестиГлаза(who, 400);
                return;
            }
            if (!this.сказал && who.watched().копилка() >= 120 && this.вОтветТиков >= 20) {
                this.сказал = true;
                this.сказатьНаВзгляд(who);
            }
            return;
        }
        if (++this.отвёл >= 20) {
            this.отвестиГлаза(who, 40);
        }
    }

    private void отвестиГлаза(BoryaEntity who, int неОтвечать) {
        who.eyes().отпустить();
        if (this.взгляд != 0) {
            who.eyes().погасить(this.взгляд);
        }
        this.неОтвечатьДо = who.field_6012 + неОтвечать;
        this.rest(who);
    }

    private void сказатьНаВзгляд(BoryaEntity who) {
        long сейчас = who.method_37908().method_8510();
        if (!Lines.знаем(Lines.УСТАВИЛСЯ) || !who.said().можно(Lines.УСТАВИЛСЯ, сейчас)) {
            return;
        }
        Lines.Фраза фраза = Lines.про(Lines.УСТАВИЛСЯ, (class_1297)who, who.met(), who.method_59922());
        if (фраза.пусто()) {
            return;
        }
        this.реплика = фраза;
        this.взгляд = фраза.взглядНачала();
        who.said().сказал(Lines.УСТАВИЛСЯ, сейчас);
        who.met().встретил(Lines.УСТАВИЛСЯ);
        who.eyes().выходка(this.взгляд, фраза.прогон(0));
        who.bubble().сказать(фраза, this.хозяин);
        who.рыба().сказал(who, фраза);
        who.diary().write(сейчас, "сказал игроку", "«" + фраза.текст() + "»", "", 1, this.name(), "игрок смотрел на меня долго не отрываясь");
        this.началоФразы(who, фраза);
        this.кусок = 0;
        McFriend.LOGGER.info("Боря: на меня уставились — «{}»", (Object)фраза.текст());
    }

    private void началоФразы(BoryaEntity who, Lines.Фраза фраза) {
        if (фраза.неМоргает()) {
            who.eyes().неМоргать(Math.round(фраза.длится() * 20.0f) + 10);
        }
        if (!фраза.куски().isEmpty() && фраза.куски().get(0).моргнуть()) {
            who.eyes().моргнутьСейчас();
        }
    }

    private boolean пораДумать(BoryaEntity who) {
        if (this.player == null || this.player.method_7325() || !Lines.знаем(Lines.МЫСЛЬ) || who.method_6113() || who.злится() || who.враги().настороже() || who.bubble().говорит()) {
            return false;
        }
        return who.field_6012 >= this.мысльНеРаньше && who.bubble().молчит() >= 3600L && (double)who.method_5739((class_1297)this.player) <= 16.0 && Sights.видитТебя((class_1297)who, (class_1297)this.player);
    }

    private void думать(BoryaEntity who) {
        class_243 вдаль;
        this.мысльНеРаньше = who.field_6012 + 3600;
        Lines.Фраза фраза = Lines.про(Lines.МЫСЛЬ, (class_1297)who, who.met(), who.method_59922());
        if (фраза == null || фраза.пусто()) {
            return;
        }
        this.неГлядеть(who);
        if (this.walking(who)) {
            who.stop();
        }
        who.присесть(false);
        this.phase = Phase.THINK;
        this.sight = null;
        class_243 кТебе = this.player.method_19538().method_1020(who.method_19538()).method_18805(1.0, 0.0, 1.0);
        if (кТебе.method_1027() < 0.25) {
            float яв = who.field_6283 * ((float)Math.PI / 180);
            вдаль = new class_243(-Math.sin(яв), 0.0, Math.cos(яв));
        } else {
            double угол = Math.toRadians(100.0 + who.method_59922().method_43058() * 40.0) * (who.method_59922().method_43056() ? 1.0 : -1.0);
            вдаль = кТебе.method_1029().method_1024((float)угол);
        }
        who.eyes().смотреть(who.method_33571().method_1019(вдаль.method_1021(24.0)), false);
        who.bubble().сказатьСЛицом(фраза, this.хозяин, Lines.МЫСЛЬ.method_12832());
        this.началоФразы(who, фраза);
        who.said().сказал(Lines.МЫСЛЬ, who.method_37908().method_8510());
        who.met().встретил(Lines.МЫСЛЬ);
        this.left = Math.round(фраза.длится() * 20.0f) + 60;
        McFriend.LOGGER.info("Боря: мысль вслух — «{}»", (Object)фраза.текст());
    }

    private void думает(BoryaEntity who) {
        if (who.bubble().моя(this.хозяин) && --this.left > 0) {
            return;
        }
        who.eyes().отпустить();
        this.afterLook(who);
    }

    private class_2960 пораНаНебо(BoryaEntity who) {
        if (this.nextSky == 0) {
            this.nextSky = who.field_6012 + this.between(who, 1200, 6000);
        }
        if (who.field_6012 < this.nextSky) {
            return null;
        }
        class_2960 что = NothingToDo.видноНебо(who);
        if (что == null) {
            this.nextSky = who.field_6012 + 100;
        }
        return что;
    }

    private void наНебо(BoryaEntity who, class_2960 что) {
        this.неГлядеть(who);
        if (this.walking(who)) {
            who.stop();
        }
        who.присесть(false);
        boolean луна = Lines.ЛУНА.equals((Object)что);
        this.phase = луна ? Phase.MOON : Phase.SKY;
        this.небо = что;
        this.sight = null;
        this.left = this.between(who, 60, 100);
        this.nextSky = who.field_6012 + this.between(who, 1200, 6000);
        this.прицел = 0;
        this.сказал = false;
        this.кусок = -1;
        long сейчас = who.method_37908().method_8510();
        this.реплика = this.слышат(who) && Lines.знаем(что) && who.said().можно(что, сейчас) ? Lines.про(что, (class_1297)who, who.met(), who.method_59922()) : null;
        this.хочуСказать = this.реплика != null && !this.реплика.пусто();
        class_243 туда = луна ? NothingToDo.кЛуне(who.method_37908()) : NothingToDo.кСолнцу(who.method_37908());
        who.eyes().смотреть(who.method_33571().method_1019(туда.method_1021(100.0)), false);
        float держать = (float)this.left / 20.0f;
        if (this.хочуСказать) {
            держать = Math.max(держать, 0.5f + this.реплика.длится());
        }
        this.взгляд = Lines.взгляд(что);
        if (this.хочуСказать) {
            who.eyes().выходка(this.взгляд, держать);
        } else {
            who.eyes().мимоходом(this.взгляд, держать);
        }
        McFriend.LOGGER.info("Боря: смотрит на {}{}", (Object)(луна ? "луну" : "солнце"), (Object)(this.хочуСказать ? " и скажет" : ""));
    }

    private void смотритНаНебо(BoryaEntity who) {
        --this.left;
        if (this.хочуСказать && !this.сказал) {
            if (++this.прицел >= 10 && who.eyes().стережёт() == null && !who.eyes().оглядывается()) {
                this.сказатьПроНебо(who);
            } else if (this.прицел >= 10 && this.left <= 0) {
                this.хочуСказать = false;
            }
            return;
        }
        if (who.bubble().говорит()) {
            this.лицоПоКуску(who);
            return;
        }
        if (this.left <= 0) {
            who.eyes().отпустить();
            who.eyes().погасить(this.взгляд);
            this.afterLook(who);
        }
    }

    private void сказатьПроНебо(BoryaEntity who) {
        who.said().сказал(this.небо, who.method_37908().method_8510());
        who.met().встретил(this.небо);
        who.bubble().сказать(this.реплика, this.хозяин);
        this.началоФразы(who, this.реплика);
        who.diary().write(who.method_37908().method_8510(), "сказал про небо", "«" + this.реплика.текст() + "»", "", 1, this.name(), Lines.ЛУНА.equals((Object)this.небо) ? "посмотрел на луну" : "посмотрел на солнце");
        this.сказал = true;
        this.кусок = 0;
        McFriend.LOGGER.info("Боря: про {} — «{}»", (Object)this.небо.method_12832(), (Object)this.реплика.текст());
    }

    static class_243 кСолнцу(class_1937 мир) {
        double угол = мир.method_8442(1.0f);
        return new class_243(-Math.sin(угол), Math.cos(угол), 0.0);
    }

    static class_243 кЛуне(class_1937 мир) {
        return NothingToDo.кСолнцу(мир).method_1021(-1.0);
    }

    private static boolean небоОткрыто(class_1937 мир) {
        return мир.method_8597().comp_642() && !мир.method_8597().comp_643() && !мир.method_8419();
    }

    static boolean солнцеВидно(BoryaEntity who) {
        class_1937 мир = who.method_37908();
        if (!NothingToDo.небоОткрыто(мир)) {
            return false;
        }
        class_243 туда = NothingToDo.кСолнцу(мир);
        return туда.field_1351 >= 0.1 && Sights.небоВидно((class_1297)who, туда);
    }

    static boolean лунаВидна(BoryaEntity who) {
        class_1937 мир = who.method_37908();
        if (!NothingToDo.небоОткрыто(мир) || мир.method_30273() == 4) {
            return false;
        }
        class_243 туда = NothingToDo.кЛуне(мир);
        return туда.field_1351 >= 0.1 && Sights.небоВидно((class_1297)who, туда);
    }

    static class_2960 видноНебо(BoryaEntity who) {
        if (NothingToDo.солнцеВидно(who)) {
            return Lines.СОЛНЦЕ;
        }
        return NothingToDo.лунаВидна(who) ? Lines.ЛУНА : null;
    }

    private void decide(BoryaEntity who) {
        if (who.method_59922().method_43058() < Settings.get().idleStandAgainChance()) {
            this.rest(who);
            return;
        }
        this.roam(who);
    }

    private void roam(BoryaEntity who) {
        class_243 якорь = this.якорь(who);
        if (якорь == null || this.следит.занят()) {
            this.rest(who);
            return;
        }
        this.кПримете = null;
        if (who.method_59922().method_43058() < 0.4 && this.кПриметному(who)) {
            return;
        }
        boolean small = Появление.первыеДни(who.method_37908()) || who.шахта().сам().тренировочнаяНочь(who) || who.method_59922().method_43058() < Settings.get().idleShortWalkChance();
        class_2338 spot = this.wanderSpot(who, якорь, small ? 4.0 : 10.0, small ? 10.0 : 28.0);
        if (spot == null) {
            spot = this.wanderSpot(who, якорь, 4.0, 28.0);
        }
        if (spot != null && !who.шахта().можноТуда(who, spot)) {
            spot = null;
        }
        if (spot == null) {
            this.pause(who, "некуда пойти");
            return;
        }
        McFriend.LOGGER.info("Боря: брожу — к {} ({} бл)", (Object)spot.method_23854(), (Object)String.format("%.0f", Math.sqrt(spot.method_19770((class_2374)who.method_19538()))));
        this.go(who, spot, Phase.WANDER);
    }

    private boolean кПриметному(BoryaEntity who) {
        ArrayList<Sights.Приметное> рядом = new ArrayList<Sights.Приметное>();
        class_243 уДома = this.дома ? this.якорь(who) : null;
        for (Sights.Приметное п : Sights.приметное(who.method_37908(), (class_1297)who, 12, 3, who.method_59922())) {
            if (п.вид() != Sights.Примета.ЦВЕТОК && п.вид() != Sights.Примета.СВЕТ && п.вид() != Sights.Примета.РУДА || !who.шахта().можноТуда(who, п.где()) || уДома != null && п.где().method_19770((class_2374)уДома) > this.room() * this.room() || this.тыПодЗемлёй && this.player != null && п.где().method_19770((class_2374)this.player.method_19538()) > 36.0) continue;
            double даль = Math.hypot((double)п.где().method_10263() + 0.5 - who.method_23317(), (double)п.где().method_10260() + 0.5 - who.method_23321());
            Integer до = this.seen.get(п.где());
            if (даль < 3.0 || даль > 12.0 || до != null && who.field_6012 < до || !Sights.видноКлетку((class_1297)who, п.где())) continue;
            рядом.add(п);
        }
        while (!рядом.isEmpty()) {
            Sights.Приметное п = (Sights.Приметное)рядом.remove(who.method_59922().method_43048(рядом.size()));
            class_2338 встать = this.стоятьУ(who, п.где());
            if (встать == null) continue;
            this.кПримете = п;
            this.seen.put(п.где(), who.field_6012 + 6000);
            McFriend.LOGGER.info("Боря: брожу — к приметному, {} у {}", (Object)п.вид().словами, (Object)п.где().method_23854());
            this.go(who, встать, Phase.WANDER);
            return true;
        }
        return false;
    }

    private class_2338 стоятьУ(BoryaEntity who, class_2338 где) {
        class_2338 лучшая = null;
        double ближе = Double.MAX_VALUE;
        for (class_2350 сторона : class_2350.class_2353.field_11062) {
            double даль;
            class_2338 клетка = Spots.ground((class_1922)who.method_37908(), где.method_10263() + сторона.method_10148(), где.method_10260() + сторона.method_10165(), где.method_10264(), 2, 2, who.method_17682());
            if (клетка == null || !((даль = клетка.method_19770((class_2374)who.method_19538())) < ближе)) continue;
            ближе = даль;
            лучшая = клетка;
        }
        return лучшая;
    }

    private void arrive(BoryaEntity who, Walk walk) {
        switch (walk.ordinal()) {
            case 1: {
                this.fails = 0;
                if (this.кПримете != null) {
                    who.eyes().оглянуться(class_243.method_24953((class_2382)this.кПримете.где()), 40);
                    this.кПримете = null;
                }
                this.rest(who);
                break;
            }
            case 2: {
                this.pause(who, "не дошёл до " + this.target.method_23854());
                break;
            }
        }
    }

    private void pause(BoryaEntity who, String why) {
        ++this.fails;
        this.phase = Phase.PAUSE;
        this.left = Math.min(600, 40 << Math.min(this.fails - 1, 10));
        this.idle.reset(who, this.columns(who));
        McFriend.LOGGER.info("Боря: {} — передышка {} с", (Object)why, (Object)(this.left / 20));
    }

    private void поПросьбе(BoryaEntity who, class_2960 вид) {
        if (who.вода().занят(who)) {
            McFriend.LOGGER.info("Боря: просили посмотреть на {}, а он занят водой", (Object)вид.method_12832());
            return;
        }
        if (Lines.СОЛНЦЕ.equals((Object)вид) || Lines.ЛУНА.equals((Object)вид)) {
            boolean видно;
            boolean bl = видно = Lines.ЛУНА.equals((Object)вид) ? NothingToDo.лунаВидна(who) : NothingToDo.солнцеВидно(who);
            if (who.bubble().говорит()) {
                McFriend.LOGGER.info("Боря: просили посмотреть на {}, а он договаривает", (Object)вид.method_12832());
            } else if (видно) {
                this.наНебо(who, вид);
            } else {
                McFriend.LOGGER.info("Боря: просили посмотреть на {}, а не видно", (Object)вид.method_12832());
            }
            return;
        }
        class_1297 ближний = null;
        double ближе = 576.0;
        for (class_1297 рядом : who.method_37908().method_8335((class_1297)who, who.method_5829().method_1014(24.0))) {
            double даль;
            if (!вид.equals((Object)Lines.имя(рядом)) || !((даль = who.method_5858(рядом)) < ближе)) continue;
            ближе = даль;
            ближний = рядом;
        }
        if (ближний == null) {
            McFriend.LOGGER.info("Боря: просили посмотреть на «{}», а рядом таких нет", (Object)вид);
            return;
        }
        Sights.Thing вещь = new Sights.Thing(ближний.method_5864().method_5897().getString(), null, ближний);
        if (this.отсюда(who, вещь)) {
            this.inspect(who, new Visit(вещь, null));
            this.велели = true;
            return;
        }
        class_2338 где = this.гдеВстать(who, вещь.where(), вещь.animal());
        if (где == null) {
            McFriend.LOGGER.info("Боря: к «{}» не подойти — встать негде", (Object)вид);
            return;
        }
        this.inspect(who, new Visit(вещь, где));
        this.велели = true;
    }

    private void go(BoryaEntity who, class_2338 spot, Phase then) {
        class_2338 кровать = who.ждётНочиУ();
        if (кровать != null && spot.method_10262((class_2382)кровать) > 256.0) {
            this.pause(who, "жду ночи — от кровати дальше 16 блоков не иду");
            return;
        }
        if (!(then != Phase.WANDER && then != Phase.LOOK_GO || this.walking(who))) {
            this.повернуться(who, spot, then);
            return;
        }
        this.пойти(who, spot, then);
    }

    private void повернуться(BoryaEntity who, class_2338 spot, Phase then) {
        this.phase = Phase.TURN;
        this.кудаИдти = spot;
        this.зачемИдти = then;
        this.поворотТиков = 0;
        this.огляделся = -1;
        if (!this.идётКЗверю()) {
            who.eyes().смотреть(new class_243((double)spot.method_10263() + 0.5, who.method_23320(), (double)spot.method_10260() + 0.5), false);
        }
    }

    private boolean идётКЗверю() {
        return this.зачемИдти == Phase.LOOK_GO && this.sight != null && this.sight.animal() != null;
    }

    private void поворачивается(BoryaEntity who) {
        if (this.идётКЗверю() && this.сталУгрозой(who)) {
            return;
        }
        ++this.поворотТиков;
        if (this.огляделся < 0) {
            boolean повернулся;
            double dx = (double)this.кудаИдти.method_10263() + 0.5 - who.method_23317();
            double dz = (double)this.кудаИдти.method_10260() + 0.5 - who.method_23321();
            float туда = (float)Math.toDegrees(Math.atan2(dz, dx)) - 90.0f;
            boolean bl = повернулся = Math.abs(class_3532.method_15393((float)(туда - who.field_6283))) <= 15.0f;
            if (!повернулся && this.поворотТиков < 40) {
                return;
            }
            this.огляделся = 10;
            if (!this.идётКЗверю()) {
                who.eyes().глянуть(new class_243((double)this.кудаИдти.method_10263() + 0.5, (double)this.кудаИдти.method_10264() + 0.1, (double)this.кудаИдти.method_10260() + 0.5));
            }
            return;
        }
        if (--this.огляделся > 0) {
            return;
        }
        if (!this.идётКЗверю()) {
            who.eyes().отпустить();
        }
        this.пойти(who, this.кудаИдти, this.зачемИдти);
    }

    private void пойти(BoryaEntity who, class_2338 spot, Phase then) {
        this.phase = then;
        this.target = spot;
        this.walked = 0;
        who.hurry(false);
        who.безЛопаты(then == Phase.LOOK_GO);
        this.walkTo(who, spot);
        this.trip = who.trip();
    }

    private boolean walking(BoryaEntity who) {
        return this.trip >= 0 && who.trip() == this.trip;
    }

    private Walk walk(BoryaEntity who, int limit) {
        if (this.walking(who)) {
            if (!who.hurrying() && who.method_5624()) {
                McFriend.LOGGER.info("Боря: шагом до {} не дойти, а бегом незачем — бросаю", (Object)this.target.method_23854());
                return this.quit(who);
            }
            if (++this.walked <= limit) {
                return Walk.GOING;
            }
            McFriend.LOGGER.info("Боря: шёл {} с и не дошёл до {} — бросаю", (Object)(limit / 20), (Object)this.target.method_23854());
            return this.quit(who);
        }
        this.trip = -1;
        who.hurry(false);
        return this.reached(who, this.target) ? Walk.ARRIVED : Walk.FAILED;
    }

    private Walk quit(BoryaEntity who) {
        who.stop();
        who.hurry(false);
        this.trip = -1;
        return Walk.FAILED;
    }

    private boolean reached(BoryaEntity who, class_2338 spot) {
        double dz;
        double dx = who.method_23317() - ((double)spot.method_10263() + 0.5);
        return dx * dx + (dz = who.method_23321() - ((double)spot.method_10260() + 0.5)) * dz <= 6.25 && Math.abs(who.method_23318() - (double)spot.method_10264()) <= 2.0;
    }

    private void notice(BoryaEntity who) {
        if (who.field_6012 < this.nextCheck) {
            return;
        }
        this.nextCheck = who.field_6012 + 20;
        this.player = this.дома ? null : this.player(who);
        boolean bl = this.company = this.дома || this.player != null && !who.шахта().нельзяЗаТобой();
        if (!this.дома && who.уДома()) {
            this.company = false;
        }
        this.тыПодЗемлёй = this.player != null && Теснота.подЗемлёй(who.method_37908(), this.player.method_24515());
    }

    private int between(BoryaEntity who, int least, int most) {
        return least + who.method_59922().method_43048(most - least + 1);
    }

    private class_2338 wanderSpot(BoryaEntity who, class_243 якорь, double least, double most) {
        class_1937 вокруг2;
        class_2338 кровать = who.ждётНочиУ();
        if (кровать != null) {
            boolean сухо = who.погода().вУкрытии() || who.погода().вСухомУДождя();
            for (int попытка = 0; попытка < 6; ++попытка) {
                class_3218 мир;
                class_1937 class_19372;
                class_2338 spot = Spots.wander((class_1922)who.method_37908(), this.columns(who), (class_1297)who, class_243.method_24955((class_2382)кровать), 1.0, Math.min(most, 16.0), 16.0, 16, 6);
                if (spot == null || сухо && (class_19372 = who.method_37908()) instanceof class_3218 && !Shelter.сухо(мир = (class_3218)class_19372, spot)) continue;
                return spot;
            }
            return null;
        }
        if (who.погода().вУкрытии()) {
            class_2338 место = who.укрытие().спрятался();
            class_243 вокруг2 = место == null ? who.method_19538() : class_243.method_24955((class_2382)место);
            for (int попытка = 0; попытка < 6; ++попытка) {
                class_3218 мир;
                class_1937 class_19373;
                class_2338 spot = Spots.wander((class_1922)who.method_37908(), this.columns(who), (class_1297)who, вокруг2, 1.0, 4.0, 4.0, 16, 6);
                if (spot == null || !((class_19373 = who.method_37908()) instanceof class_3218) || !Shelter.сухо(мир = (class_3218)class_19373, spot)) continue;
                return spot;
            }
            return null;
        }
        if (who.погода().вСухомУДождя() && (вокруг2 = who.method_37908()) instanceof class_3218) {
            class_3218 мир = (class_3218)вокруг2;
            for (int попытка = 0; попытка < 6; ++попытка) {
                class_2338 spot = Spots.wander((class_1922)who.method_37908(), this.columns(who), (class_1297)who, якорь, least, most, this.room(), 16, 6);
                if (spot == null || !Shelter.сухо(мир, spot)) continue;
                return spot;
            }
            return null;
        }
        return Spots.wander((class_1922)who.method_37908(), this.columns(who), (class_1297)who, якорь, least, most, this.room(), 16, 6);
    }

    private Visit зверьРядом(BoryaEntity who, class_243 якорь) {
        long сейчас = who.method_37908().method_8510();
        Sights.Thing лучший = null;
        int важность = Integer.MIN_VALUE;
        double ближе = Double.MAX_VALUE;
        for (Sights.Thing вещь : this.things(who)) {
            class_1297 зверь = вещь.animal();
            if (зверь == null || !Lines.знаем(зверь) || ПодЗемлёй.первуюОставить(who, зверь) || !who.said().можно(Lines.имя(зверь), сейчас) || вещь.where().method_19770((class_2374)якорь) > this.room() * this.room()) continue;
            int его = Lines.приоритет(зверь);
            double даль = who.method_5858(зверь);
            if (его <= важность && (его != важность || !(даль < ближе))) continue;
            лучший = вещь;
            важность = его;
            ближе = даль;
        }
        if (лучший == null) {
            return null;
        }
        if (this.отсюда(who, лучший)) {
            return new Visit(лучший, null);
        }
        class_2338 где = this.гдеВстать(who, лучший.where(), лучший.animal());
        return где == null ? null : new Visit(лучший, где);
    }

    private Visit visit(BoryaEntity who, class_243 якорь) {
        this.seen.values().removeIf(until -> until <= who.field_6012);
        List<Sights.Thing> found = this.things(who);
        found.removeIf(thing -> this.seen.containsKey(thing.key()) || thing.where().method_19770((class_2374)якорь) > this.room() * this.room() || ПодЗемлёй.первуюОставить(who, thing.animal()));
        Spots.Columns columns = this.columns(who);
        for (int tries = 0; tries < 4 && !found.isEmpty(); ++tries) {
            Sights.Thing thing2 = found.remove(who.method_59922().method_43048(found.size()));
            if (this.отсюда(who, thing2)) {
                return new Visit(thing2, null);
            }
            class_2338 spot = this.гдеВстать(who, thing2.where(), thing2.animal());
            if (spot == null) continue;
            return new Visit(thing2, spot);
        }
        return null;
    }

    class_1657 player(BoryaEntity who) {
        return who.method_37908().method_8604(who.method_23317(), who.method_23318(), who.method_23321(), 64.0, entity -> class_1301.field_6155.test(entity) && entity.method_5805());
    }

    boolean visible(BoryaEntity who, class_1297 what) {
        return Sights.видно((class_1297)who, what);
    }

    boolean throughGlass(BoryaEntity who, class_1297 what) {
        return Sights.видно((class_1297)who, what) && !who.method_6057(what);
    }

    boolean visibleFrom(BoryaEntity who, class_2338 where, class_1297 what) {
        return Sights.видноОттуда((class_1297)who, where, what);
    }

    Spots.Columns columns(BoryaEntity who) {
        return Spots.of(who.method_37908());
    }

    List<Sights.Thing> things(BoryaEntity who) {
        return Sights.around(who.method_37908(), (class_1297)who, 12, 4);
    }

    void walkTo(BoryaEntity who, class_2338 spot) {
        who.sendTo(spot);
    }

    static enum Phase {
        REST("осматривается"),
        LOOK_GO("идёт осмотреть"),
        LOOK_AT("осматривает"),
        GLANCE("смотрит на игрока"),
        SKY("смотрит на солнце"),
        MOON("смотрит на луну"),
        THINK("думает вслух"),
        TURN("поворачивается"),
        EYE("смотрит в ответ"),
        WANDER("бродит"),
        PAUSE("передышка");

        final String label;

        private Phase(String label) {
            this.label = label;
        }
    }

    private static enum Walk {
        GOING,
        ARRIVED,
        FAILED;

    }

    record Visit(Sights.Thing thing, class_2338 spot) {
    }
}

