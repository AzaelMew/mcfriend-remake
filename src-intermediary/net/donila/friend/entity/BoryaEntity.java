/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.entity;

import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.function.BiConsumer;
import java.util.function.Predicate;
import net.donila.friend.McFriend;
import net.donila.friend.debug.ActionLog;
import net.donila.friend.debug.Panel;
import net.donila.friend.debug.WeatherPanel;
import net.donila.friend.debug.Откуда;
import net.donila.friend.diary.Diary;
import net.donila.friend.diary.When;
import net.donila.friend.diary.Where;
import net.donila.friend.drop.Drops;
import net.donila.friend.entity.OwnLoading;
import net.donila.friend.entity.WalkerEntity;
import net.donila.friend.entity.МешокБори;
import net.donila.friend.entity.Появление;
import net.donila.friend.face.Eyes;
import net.donila.friend.face.Faced;
import net.donila.friend.home.BoryaBed;
import net.donila.friend.home.HomeEvents;
import net.donila.friend.home.HomeMemory;
import net.donila.friend.home.Placed;
import net.donila.friend.item.КиркаХозяйки;
import net.donila.friend.meter.Meter;
import net.donila.friend.meter.Meters;
import net.donila.friend.meter.Tiredness;
import net.donila.friend.mind.Settings;
import net.donila.friend.move.Danger;
import net.donila.friend.move.Move;
import net.donila.friend.move.Moves;
import net.donila.friend.move.Terrain;
import net.donila.friend.note.Notes;
import net.donila.friend.perception.Ears;
import net.donila.friend.perception.Weather;
import net.donila.friend.skills.BoryaProgress;
import net.donila.friend.skills.FightProgress;
import net.donila.friend.talk.Bubble;
import net.donila.friend.talk.Lines;
import net.donila.friend.talk.Met;
import net.donila.friend.talk.Remark;
import net.donila.friend.talk.Said;
import net.donila.friend.talk.Speaks;
import net.donila.friend.talk.Talk;
import net.donila.friend.talk.TalkPanel;
import net.donila.friend.task.Ashore;
import net.donila.friend.task.Boom;
import net.donila.friend.task.Enemies;
import net.donila.friend.task.Faint;
import net.donila.friend.task.Fear;
import net.donila.friend.task.Fight;
import net.donila.friend.task.Foe;
import net.donila.friend.task.Gaze;
import net.donila.friend.task.HomeIdle;
import net.donila.friend.task.NothingToDo;
import net.donila.friend.task.RainTalk;
import net.donila.friend.task.Shelter;
import net.donila.friend.task.Sights;
import net.donila.friend.task.Sleep;
import net.donila.friend.task.Spots;
import net.donila.friend.task.Task;
import net.donila.friend.task.Tasks;
import net.donila.friend.task.Teleport;
import net.donila.friend.task.TiredTalk;
import net.donila.friend.task.Watched;
import net.donila.friend.task.Water;
import net.donila.friend.task.Wood;
import net.donila.friend.task.Броски;
import net.donila.friend.task.Голод;
import net.donila.friend.task.ДержитРыбу;
import net.donila.friend.task.ДолгийБег;
import net.donila.friend.task.ДругойМир;
import net.donila.friend.task.Замурован;
import net.donila.friend.task.ЗапасБлоков;
import net.donila.friend.task.ЗапасДерева;
import net.donila.friend.task.ЗапасЖелеза;
import net.donila.friend.task.Инвентарь;
import net.donila.friend.task.Кирка;
import net.donila.friend.task.ПодЗемлёй;
import net.donila.friend.task.Поесть;
import net.donila.friend.task.ПоказываетРуду;
import net.donila.friend.task.Получил;
import net.donila.friend.task.Постройка;
import net.donila.friend.task.Постройки;
import net.donila.friend.task.Разглядывает;
import net.donila.friend.task.Разлука;
import net.donila.friend.task.Роща;
import net.donila.friend.task.Рыба;
import net.donila.friend.task.СвояШахта;
import net.donila.friend.task.Снаряжение;
import net.donila.friend.task.Теснота;
import net.donila.friend.task.УВхода;
import net.donila.friend.task.Цветок;
import net.donila.friend.task.Цветы;
import net.donila.friend.task.Ценности;
import net.donila.friend.task.Шахта;
import net.donila.friend.wheel.Wheel;
import net.donila.friend.wood.Request;
import net.minecraft.class_124;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1282;
import net.minecraft.class_1291;
import net.minecraft.class_1293;
import net.minecraft.class_1295;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1301;
import net.minecraft.class_1304;
import net.minecraft.class_1308;
import net.minecraft.class_1309;
import net.minecraft.class_1322;
import net.minecraft.class_1324;
import net.minecraft.class_1330;
import net.minecraft.class_1542;
import net.minecraft.class_1548;
import net.minecraft.class_1569;
import net.minecraft.class_1657;
import net.minecraft.class_1665;
import net.minecraft.class_1686;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1810;
import net.minecraft.class_1922;
import net.minecraft.class_1923;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_2382;
import net.minecraft.class_2394;
import net.minecraft.class_2398;
import net.minecraft.class_243;
import net.minecraft.class_2487;
import net.minecraft.class_2520;
import net.minecraft.class_2561;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2709;
import net.minecraft.class_2902;
import net.minecraft.class_2940;
import net.minecraft.class_2941;
import net.minecraft.class_2943;
import net.minecraft.class_2945;
import net.minecraft.class_2960;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_3468;
import net.minecraft.class_3532;
import net.minecraft.class_4050;
import net.minecraft.class_4081;
import net.minecraft.class_5134;
import net.minecraft.class_5321;
import net.minecraft.class_5454;
import net.minecraft.class_5714;
import net.minecraft.class_5715;
import net.minecraft.class_6880;
import net.minecraft.class_7923;
import net.minecraft.class_7924;
import net.minecraft.class_8103;
import net.minecraft.class_8110;
import net.minecraft.class_8111;

public class BoryaEntity
extends WalkerEntity
implements Faced,
Speaks {
    private static final class_2940<class_2487> FACE = class_2945.method_12791(BoryaEntity.class, (class_2941)class_2943.field_13318);
    private final Eyes eyes = new Eyes((class_1308)this, FACE).головаСвоя(false);
    private static final class_2940<class_2487> SAYS = class_2945.method_12791(BoryaEntity.class, (class_2941)class_2943.field_13318);
    private static final class_2940<Integer> VEIN = class_2945.method_12791(BoryaEntity.class, (class_2941)class_2943.field_13327);
    private static final class_2940<Float> VEIN_HOLD = class_2945.method_12791(BoryaEntity.class, (class_2941)class_2943.field_13320);
    private static final class_2940<Integer> LIE = class_2945.method_12791(BoryaEntity.class, (class_2941)class_2943.field_13327);
    private static final class_2940<Boolean> SHOWS = class_2945.method_12791(BoryaEntity.class, (class_2941)class_2943.field_13323);
    private static final class_2940<Boolean> LOOKS = class_2945.method_12791(BoryaEntity.class, (class_2941)class_2943.field_13323);
    private static final class_2940<Boolean> TIGHT = class_2945.method_12791(BoryaEntity.class, (class_2941)class_2943.field_13323);
    private int теснотаДо;
    private int осматриваетсяДо;
    private static final class_2940<Float> HUNT = class_2945.method_12791(BoryaEntity.class, (class_2941)class_2943.field_13320);
    private final Bubble bubble = new Bubble((class_1308)this, SAYS);
    private final Said said = new Said();
    private final Met met = new Met();
    private class_2960 велено;
    private long веленоКогда;
    private boolean присел;
    private static final double СДВИНУЛИ = 0.5;
    private class_243 гдеПрисел;
    private boolean крадётся;
    class_1923 билетГде;
    int билетРадиус;
    private boolean вЩитСейчас;
    private static final double ПЫЛЬ_ОТ = 0.1;
    private long щитНельзяДо;
    private String щитГде;
    private long отпустилВ = -4611686018427387904L;
    private static final class_2960 ЩИТ_МЕДЛЕННО = McFriend.id("shield_slow");
    private final ArrayDeque<UUID> стрелыВНего = new ArrayDeque();
    private long взрывомВ = -1000L;
    public static final float ЗЕЛЬЯ_СЛАБЕЕ = 2.5f;
    private long больноВ = -4611686018427387904L;
    private boolean горел;
    public static final int НЕ_ДО_РАЗГОВОРОВ = 60;
    private final Meters meters = Meters.forBorya(Settings.get().satietyPerMinute(), Settings.get().attentionPerMinute(), Settings.get().energyPerMinute());
    private final Tiredness усталость = new Tiredness();
    private final TiredTalk обУсталости = new TiredTalk();
    private boolean обморокСохранён;
    private List<class_2338> нораОткрыть = List.of();
    private List<class_2338> нораВход = List.of();
    private boolean нораСтоя;
    private class_2338 ждётНочиУ;
    private long разбудилиВ = -1L;
    private boolean разбудилиДоУтра;
    private boolean разбудилиБезСил;
    private final Object ворчание = new Object();
    private class_1657 ворчитНа;
    private static final double ВОРЧАТЬ_ДАЛЬ = 16.0;
    private int ударовВоСне;
    private long ударыВоСнеС = -1L;
    private long обиделсяДо = -1L;
    public static final long УДАРЫ_ОКНО = 2400L;
    private UUID дуетсяНа;
    private long дуетсяДо = -1L;
    private long обидаЗаСтенуДо = -1L;
    private long обидаЗаДобычуДо = -1L;
    private long обидаЗаВодуДо = -1L;
    private long обидаЗаПечкуДо = -1L;
    private UUID толкнулКто;
    private long толкнулВ = -4611686018427387904L;
    private class_1657 сдачиКому;
    private long сдачиВ = -1L;
    private static final double СДАЧИ_ДОСТАТЬ = 3.5;
    private static final int СДАЧИ_ВСТАТЬ = 6;
    private static final int СДАЧИ_ЖДАТЬ = 160;
    private static final double СДАЧИ_ДОГОНЯТЬ = 16.0;
    private static final int СДАЧИ_ДОГОНЯТЬ_ТИКОВ = 200;
    private long сдачиДогоняетС = -1L;
    private class_2960 подойдёшьВид;
    private class_1657 подойдёшьКому;
    private long подойдёшьДо = -1L;
    public static final double ПОДОЙДЁШЬ_БЛИЖЕ = 5.0;
    private static final long НЕ_ДОГНАЛ_ПОМНИТ = 2400L;
    private class_243 смотрюНа;
    private Object смотрюЧья;
    private long смотрюЖдатьДо;
    private boolean смотрюНачал;
    private Object ответ = new Object();
    private class_1657 отвечаю;
    private long отвечаюС = -1L;
    private long отвечаюДоехал = -1L;
    private long отвечаюВ = -1L;
    static final int ОТВЕТ_ЖДЁТ = 200;
    static final int ГЛЯНУТЬ_ОТВЕЧАЯ = 20;
    static final int ГЛЯНУТЬ_НЕ_ДОЛЬШЕ = 40;
    private static final double ПРЫЖОК_БЕЗ_ПОЛЁТА = 16.0;
    private Lines.Фраза тебеФраза;
    private class_1657 тебеКто;
    private long тебеС = -1L;
    private long тебеДоехал = -1L;
    static final double ТЕБЕ_РЯДОМ = 12.0;
    static final int ПОСЛЕ_ДРАКИ_ГЛЯДИТ = 30;
    static final int ПОСЛЕ_ДРАКИ_НЕ_ДОЛЬШЕ = 60;
    private class_1657 послеДракиКто;
    private long послеДракиС;
    private long послеДракиДоехал = -1L;
    private boolean послеДракиСказать;
    private boolean пронеслоСказать;
    private final Броски броски = new Броски();
    private static final class_5321<class_8110> СДАЧИ_ВИД = class_5321.method_29179((class_5321)class_7924.field_42534, (class_2960)McFriend.id("borya_hit"));
    private static final float СДАЧИ_УРОН = 1.0f;
    private class_2338 замуровал;
    private UUID замуровалКто;
    private static final float ВЕНА_ПУЛЬС = 0.4f;
    private static final float ВЕНА_ГАСНЕТ = 0.2f;
    private static final int ВЕНА_ЗЛОЙ = 100;
    private int венаЗнал = -1;
    private long венаС;
    private float венаДержит;
    private static final double ЛЁЖА_ДЛИНА = 2.0;
    private static final double ЛЁЖА_ВБОК = 0.35;
    private static final double ЛЁЖА_УШИ = 0.1;
    private boolean вКровать;
    private long злойОтказалДо = -1L;
    private boolean погиб;
    private long пострадалВ = -4611686018427387904L;
    static final int ЛЕЧИТСЯ_ПОСЛЕ = 200;
    static final int ЛЕЧИТСЯ_КАЖДЫЕ = 80;
    private Проводить проводить = Проводить.НЕТ;
    private String ответПроводить = "";
    private boolean отказалиПроводить;
    private final Снаряжение снаряжение = new Снаряжение();
    private final ПодЗемлёй подЗемлёй = new ПодЗемлёй();
    private final Кирка кирка = new Кирка();
    private final Постройки постройки = new Постройки();
    private final ДругойМир другойМир = new ДругойМир();
    private boolean изЗаписи;
    private final Инвентарь инвентарь = new Инвентарь();
    private final ЗапасБлоков запасБлоков = new ЗапасБлоков();
    private final ЗапасДерева запасДерева = new ЗапасДерева();
    private final ЗапасЖелеза запасЖелеза = new ЗапасЖелеза();
    private final Роща роща = new Роща();
    private boolean дерётся;
    private boolean бросили;
    private int уровеньПоказанДо;
    private final Notes notes = new Notes();
    public static final String ДАЛ = "игрок дал";
    public static final String СКАЗАЛ = "сказал игроку";
    public static final String СКАЗАЛ_ЗВЕРЮ_ИГРОКА = "сказал зверю игрока";
    public static final String СКАЗАЛ_ЗВЕРЮ = "сказал зверю";
    public static final String СКАЗАЛ_ПРО_НЕБО = "сказал про небо";
    public static final String БРОСИЛ_РАЗГОВОР = "бросил разговор";
    public static final String СКАЗАЛ_ПРО_ГРОХОТ = "сказал про грохот";
    public static final String ВЗДРОГНУЛ = "вздрогнул";
    public static final String ОБМОРОК = "обморок";
    public static final String ПОГИБ = "без сознания";
    public static final String ДИНАМИТ_ИГРОКА = "игрок поджёг динамит";
    private final class_5715<Ears> уши = new class_5715((class_5714)new Ears((class_1297)this));
    private final Enemies враги = new Enemies();
    private final Watched watched = new Watched();
    private final HomeMemory дом = new HomeMemory();
    private final BoryaBed кровать = new BoryaBed();
    private final HomeEvents событияДома = new HomeEvents();
    private final Water вода = new Water();
    private final Weather погода = new Weather();
    private final Шахта шахта = new Шахта();
    private final Разлука разлука = new Разлука();
    private final ДолгийБег долгийБег = new ДолгийБег();
    private final Цветы цветы = new Цветы();
    private final Ценности ценности = new Ценности();
    private final Голод голод = new Голод();
    private final Рыба рыба = new Рыба();
    private final СвояШахта свояШахта = new СвояШахта();
    private final ArrayDeque<class_243> тыБыл = new ArrayDeque();
    private UUID тыБылКто;
    private boolean заМнойДалеко;
    public static final double ДАЛЕКО_ОТ_ДОМА = 100.0;
    public static final double ДОМА_РЯДОМ = 32.0;
    private final Shelter укрытие = new Shelter();
    private final RainTalk оДожде = new RainTalk();
    private final Diary diary = new Diary();
    private static final int GATHER_EVERY = 10;
    private int sinceGathered;
    private final Map<String, Хочет> хочет;
    private Request дрова;
    private UUID найдиЕды;
    private long найдиЕдыС;
    private boolean найдиЕдыЗаМной;
    private boolean найдиЕдыПозвал;
    private boolean уДома;
    private boolean домойПоКнопке;
    private boolean домойРазошлись;
    private boolean поздороваться;
    private boolean домДошёл;
    private long помощьНеНадо;
    private boolean былЗанят;
    public static final double СЛЫШНО = 24.0;
    public static volatile boolean УДАР_НЕ_СБИВАЕТ_ДОМОЙ;
    static final double КОРОТКИЙ_ДАЛЬШЕ = 64.0;
    static final double КОРОТКИЙ_ОТ_ДОМА = 32.0;
    private String дроваОтказ;
    public static final String ОТКАЗ_ДОЖДЬ = "дождь";
    public static final String ОТКАЗ_УСТАЛ = "устал";
    private String едаОтказ;
    private static final double ДОМОЙ_ВЕРНУТЬСЯ_БЛИЖЕ = 20.0;
    private boolean былРядом;
    private boolean пешкомПослеСмерти;
    private int твоихСмертей;
    private Подобрал подобрал;
    private final ArrayDeque<Подобрал> подобрано;
    static final int ПОМНИТ_ПОДОБРАННОГО = 32;
    private static final int EVERY = 5;
    private int sinceShown;
    public static final String ЗА_МНОЙ = "ходить за мной";
    public static final String ИЗ_СУНДУКОВ = "брать из моих сундуков";
    public static final String ЛЛМ = "говорить через ЛЛМ";
    private final Map<String, Boolean> switches;
    private class_2338 заМнойМесто;
    private long заМнойС;
    private final Tasks tasks;
    private boolean ordered;
    private int trip;
    private boolean hurry;
    private boolean догоняет;
    private boolean удирает;
    private boolean бежитОтЗлого;
    private class_2338 целишьсяВ;
    private long целишьсяКогда;
    private class_2338 сломалГде;
    private long сломалКогда;
    private int стоитНаЗвукДо;
    static final double ЗЛЫЕ_ДАЛЬ = 48.0;
    private boolean вплавь;
    private boolean строить;
    private boolean строитьЕслиНет;
    private boolean копатьЗаБлоками;
    private final Постройка постройка;
    private long вплавьДо;
    private boolean digging;
    private boolean безЛопаты;
    private boolean подСебя;
    private boolean подЗемлёйКопает;
    private boolean пешком;
    private static final double ПОД_ЗЕМЛЁЙ_К_ТЕБЕ = 8.0;
    private long наверхЖдуС;
    private static final long НАВЕРХ_ЖДАТЬ = 600L;
    private int круговБезТолку;
    private long кругБлижеТик;
    private static final int ПРОСТОР = 64;

    public BoryaEntity(class_1299<? extends BoryaEntity> type, class_1937 level) {
        super(type, level);
        this.diary.обстановка(() -> {
            Diary.Обстановка обстановка;
            class_1937 patt0$temp = this.method_37908();
            if (patt0$temp instanceof class_3218) {
                class_3218 мир = (class_3218)patt0$temp;
                обстановка = new Diary.Обстановка(Where.словами(мир, this.method_24515()), When.словами((class_1937)мир, this.method_24515()));
            } else {
                обстановка = Diary.Обстановка.НЕ_ЗНАЕМ;
            }
            return обстановка;
        });
        this.хочет = new HashMap<String, Хочет>();
        this.помощьНеНадо = -2L;
        this.дроваОтказ = "";
        this.едаОтказ = "";
        this.твоихСмертей = -1;
        this.подобрано = new ArrayDeque();
        this.switches = new LinkedHashMap<String, Boolean>();
        this.switches.put(ЗА_МНОЙ, false);
        this.switches.put(ИЗ_СУНДУКОВ, false);
        this.switches.put(ЛЛМ, false);
        this.tasks = Tasks.forBorya();
        this.целишьсяКогда = -1L;
        this.сломалКогда = -1L;
        this.стоитНаЗвукДо = -1073741824;
        this.постройка = new Постройка();
        this.вплавьДо = Long.MIN_VALUE;
        this.наверхЖдуС = -1L;
        this.кругБлижеТик = Long.MIN_VALUE;
    }

    @Override
    public Eyes eyes() {
        return this.eyes;
    }

    public int method_20240() {
        return this.eyes != null && this.eyes.ставитГолову() ? this.eyes.getHeadRotSpeed() : super.method_20240();
    }

    @Override
    protected boolean глядетьГлазами(class_243 куда, boolean работа) {
        this.eyes.ноги(куда, работа);
        return true;
    }

    public boolean показывает() {
        return (Boolean)this.field_6011.method_12789(SHOWS);
    }

    public void показывать(boolean да) {
        this.field_6011.method_12778(SHOWS, (Object)да);
    }

    public boolean тесно() {
        return (Boolean)this.field_6011.method_12789(TIGHT);
    }

    public boolean method_5810() {
        return !this.тесно() && super.method_5810();
    }

    public boolean method_5863() {
        return !this.тесно() && super.method_5863();
    }

    protected void method_6087(class_1297 кого) {
        if (!this.тесно()) {
            super.method_6087(кого);
        }
    }

    public boolean осматривается() {
        return (Boolean)this.field_6011.method_12789(LOOKS);
    }

    public void осматриваться() {
        this.осматриваетсяДо = this.field_6012 + 2;
        if (!((Boolean)this.field_6011.method_12789(LOOKS)).booleanValue()) {
            this.field_6011.method_12778(LOOKS, (Object)true);
        }
    }

    protected class_1330 method_5963() {
        return new class_1330((class_1308)this){
            private int головаСтоит;
            private float головаГде;

            public void method_6224() {
                BoryaEntity я = BoryaEntity.this;
                double dx = я.method_23317() - я.field_6014;
                double dz = я.method_23321() - я.field_5969;
                float предел = я.method_5986();
                if (dx * dx + dz * dz > 2.500000277905201E-7) {
                    я.field_6283 = я.method_36454();
                    this.головаГде = я.field_6241 = class_3532.method_20306((float)я.field_6241, (float)я.field_6283, (float)предел);
                    this.головаСтоит = 0;
                    return;
                }
                if (я.method_31483() instanceof class_1308) {
                    return;
                }
                if (я.осматривается()) {
                    я.field_6283 = class_3532.method_20306((float)я.field_6283, (float)я.field_6241, (float)(предел - 10.0f));
                    this.головаГде = я.field_6241;
                    this.головаСтоит = 0;
                    return;
                }
                if (Math.abs(я.field_6241 - this.головаГде) > 15.0f) {
                    this.головаСтоит = 0;
                    this.головаГде = я.field_6241;
                    я.field_6283 = class_3532.method_20306((float)я.field_6283, (float)я.field_6241, (float)предел);
                } else if (++this.головаСтоит > 10) {
                    float доля = class_3532.method_15363((float)((float)(this.головаСтоит - 10) / 10.0f), (float)0.0f, (float)1.0f);
                    я.field_6283 = class_3532.method_20306((float)я.field_6283, (float)я.field_6241, (float)(предел * (1.0f - доля)));
                }
            }
        };
    }

    public float охотаСила() {
        return ((Float)this.field_6011.method_12789(HUNT)).floatValue();
    }

    public void охотаСила(float сила) {
        if (Math.abs(((Float)this.field_6011.method_12789(HUNT)).floatValue() - сила) >= 0.02f) {
            this.field_6011.method_12778(HUNT, (Object)Float.valueOf(сила));
        }
    }

    @Override
    public Bubble bubble() {
        return this.bubble;
    }

    public Said said() {
        return this.said;
    }

    public Met met() {
        return this.met;
    }

    public void присесть(boolean надо) {
        if (надо && !this.присел) {
            this.гдеПрисел = this.method_19538();
        }
        this.присел = надо;
    }

    public void крадётся(boolean надо) {
        this.крадётся = надо;
    }

    @Override
    protected boolean присесть() {
        if (this.крадётся || this.постройки.присев()) {
            return true;
        }
        if (this.присел && this.гдеПрисел != null && this.method_19538().method_1025(this.гдеПрисел) > 0.25) {
            this.присел = false;
        }
        return this.присел;
    }

    public void велеть(class_2960 вид) {
        this.велено = вид;
        this.веленоКогда = this.method_37908().method_8510();
    }

    public class_2960 велено() {
        class_2960 вид = this.велено;
        this.велено = null;
        if (вид != null && this.method_37908().method_8510() - this.веленоКогда > 100L) {
            return null;
        }
        return вид;
    }

    protected void method_5693(class_2945.class_9222 builder) {
        super.method_5693(builder);
        builder.method_56912(FACE, (Object)Eyes.начало());
        builder.method_56912(SAYS, (Object)Bubble.начало());
        builder.method_56912(VEIN, (Object)0);
        builder.method_56912(VEIN_HOLD, (Object)Float.valueOf(0.0f));
        builder.method_56912(LIE, (Object)-1);
        builder.method_56912(SHOWS, (Object)false);
        builder.method_56912(HUNT, (Object)Float.valueOf(0.0f));
        builder.method_56912(LOOKS, (Object)false);
        builder.method_56912(TIGHT, (Object)false);
    }

    @Override
    public void method_5773() {
        super.method_5773();
        if (this.неВСвоёмМире()) {
            return;
        }
        if (!this.method_37908().field_9236 && this.field_6012 > this.осматриваетсяДо && ((Boolean)this.field_6011.method_12789(LOOKS)).booleanValue()) {
            this.field_6011.method_12778(LOOKS, (Object)false);
        }
        if (!this.method_37908().field_9236 && this.field_6012 % 5 == 0 && Теснота.узко(this.method_37908(), this.method_24515()) && Теснота.подЗемлёй(this.method_37908(), this.method_24515()) && this.method_37908().method_8604(this.method_23317(), this.method_23318(), this.method_23321(), 8.0, кто -> class_1301.field_6155.test(кто)) != null) {
            this.теснотаДо = this.field_6012 + 40;
        }
        if (!this.method_37908().field_9236 && this.field_6012 < this.теснотаДо != (Boolean)this.field_6011.method_12789(TIGHT)) {
            this.field_6011.method_12778(TIGHT, (Object)(this.field_6012 < this.теснотаДо ? 1 : 0));
        }
        this.eyes.tick();
        this.bubble.tick();
        if (!this.method_37908().field_9236 && this.злится() && this.field_6012 % 100 == 0 && !this.bubble.говорит() && !this.method_6113()) {
            this.вена(1.2f);
        }
        if (!this.method_37908().field_9236) {
            long сейчас = this.method_37908().method_8510();
            boolean злится = сейчас < this.обиделсяДо && this.method_5805() && !this.method_6113() && !this.вОбмороке();
            Task дело = this.tasks.current();
            boolean важное = this.bubble.говорит() || дело instanceof Boom || дело instanceof Fear;
            this.eyes.злиться(злится ? (float)(this.обиделсяДо - сейчас) / 20.0f : 0.0f, важное);
        }
        if (!this.method_37908().field_9236 && this.method_5805()) {
            OwnLoading.держать(this);
        }
        if (!this.method_37908().field_9236 && this.method_60953()) {
            this.method_5932(true, true);
        }
        if (!this.method_37908().field_9236 && this.method_41328(class_4050.field_18078)) {
            this.method_5847(this.field_6283);
            this.field_6259 = this.field_6241;
            this.method_36457(0.0f);
            this.field_6004 = 0.0f;
        }
        if (!this.method_37908().field_9236) {
            boolean горит;
            boolean bl = горит = this.method_5809() && this.method_5805();
            if (горит && !this.горел) {
                this.загорелся();
            }
            this.горел = горит;
        }
        if (!this.method_37908().field_9236) {
            ActionLog.тик(this);
        } else {
            ActionLog.тикКлиента(this);
        }
    }

    protected class_3414 method_6011(class_1282 откуда) {
        return class_3417.field_14867;
    }

    public void method_6005(double сила, double x, double z) {
        if (this.вЩитСейчас) {
            return;
        }
        super.method_6005(сила, x, z);
    }

    protected void method_6013(class_1282 откуда) {
        if (this.вЩитСейчас) {
            return;
        }
        super.method_6013(откуда);
    }

    public boolean method_27298() {
        return super.method_27298() && this.method_18798().method_37267() > 0.1;
    }

    public boolean method_5931() {
        return false;
    }

    public boolean щитМожно() {
        return this.method_37908().method_8510() >= this.щитНельзяДо;
    }

    public boolean щитПоднят() {
        return this.method_6115() && this.method_6030().method_31574(class_1802.field_8255);
    }

    public void поднятьЩит() {
        if (this.щитПоднят() || !this.method_6079().method_31574(class_1802.field_8255) || !this.щитМожно() || this.снаряжение.щитТолькоВзял(this)) {
            return;
        }
        if (this.method_6115()) {
            this.method_6021();
        }
        this.method_6019(class_1268.field_5810);
    }

    public void опуститьЩит() {
        if (this.щитПоднят()) {
            this.method_6021();
        }
    }

    public String щитГде() {
        return this.щитГде;
    }

    public void method_6019(class_1268 рука) {
        if (!this.method_37908().field_9236 && this.method_37908().method_8510() == this.отпустилВ) {
            return;
        }
        super.method_6019(рука);
        if (!this.method_37908().field_9236 && this.щитПоднят()) {
            this.щитГде = Откуда.где(BoryaEntity.class);
        }
    }

    public void method_6021() {
        if (!this.method_37908().field_9236 && this.method_6115()) {
            this.отпустилВ = this.method_37908().method_8510();
        }
        if (!this.method_37908().field_9236 && this.щитПоднят()) {
            this.щитГде = Откуда.где(BoryaEntity.class);
        }
        super.method_6021();
    }

    @Override
    protected void дорогиНет(class_2338 куда) {
        ActionLog.дорогиНет(this, куда);
    }

    public void method_6056(float урон) {
        if (!this.field_6277.method_31574(class_1802.field_8255) || урон < 3.0f) {
            return;
        }
        class_1268 рука = this.method_6058();
        this.field_6277.method_7970(1 + class_3532.method_15375((float)урон), (class_1309)this, BoryaEntity.method_56079((class_1268)рука));
        if (this.field_6277.method_7960()) {
            this.щитГде = "щит сломался";
            this.method_5673(рука == class_1268.field_5808 ? class_1304.field_6173 : class_1304.field_6171, class_1799.field_8037);
            this.field_6277 = class_1799.field_8037;
            this.method_5783(class_3417.field_15239, 0.8f, 0.8f + this.method_37908().field_9229.method_43057() * 0.4f);
            Remark.сказать(this, Lines.БОЙ_СЛОМАЛОСЬ, null, Set.of("щит"));
        }
    }

    protected void method_6090(class_1309 кто) {
        super.method_6090(кто);
        if (кто.method_42149()) {
            this.щитНельзяДо = this.method_37908().method_8510() + 100L;
            this.method_6021();
            this.method_37908().method_8421((class_1297)this, (byte)30);
        }
    }

    private void щитЗамедляет() {
        class_1324 скорость = this.method_5996(class_5134.field_23719);
        if (скорость == null || this.щитПоднят() == скорость.method_6196(ЩИТ_МЕДЛЕННО)) {
            return;
        }
        if (this.щитПоднят()) {
            скорость.method_26835(new class_1322(ЩИТ_МЕДЛЕННО, -0.8, class_1322.class_1323.field_6331));
        } else {
            скорость.method_6200(ЩИТ_МЕДЛЕННО);
        }
    }

    public boolean стрелаПопала(UUID стрела) {
        return this.стрелыВНего.contains(стрела);
    }

    public long взрывомВ() {
        return this.взрывомВ;
    }

    public boolean method_37222(class_1293 эффект, class_1297 откуда) {
        return super.method_37222(BoryaEntity.слабее(эффект), откуда);
    }

    private static class_1293 слабее(class_1293 эффект) {
        class_6880 что = эффект.method_5579();
        if (((class_1291)что.comp_349()).method_18792() != class_4081.field_18272 || ((class_1291)что.comp_349()).method_5561() || эффект.method_48559()) {
            return эффект;
        }
        return new class_1293(что, Math.max(1, Math.round((float)эффект.method_5584() / 2.5f)), эффект.method_5578(), эффект.method_5591(), эффект.method_5581(), эффект.method_5592());
    }

    public boolean неДоРазговоров() {
        return this.method_5809() || this.method_37908().method_8510() - this.больноВ < 60L;
    }

    private void загорелся() {
        boolean сказал = !this.method_6113() && !this.вОбмороке() && Remark.сказать(this, Lines.ГОРИТ, null);
        McFriend.LOGGER.info("Боря: загорелся — {}", (Object)(сказал ? "фраза про огонь" : "молча"));
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public boolean method_5643(class_1282 откуда, float сколько) {
        class_1548 крипер;
        class_1657 игрок;
        class_1297 class_12972;
        boolean больно;
        boolean щит;
        class_1297 class_12973;
        if (откуда.method_49708(class_8111.field_42349) && откуда.method_5529() == null && сколько > 1.0f || откуда.method_49708(class_8111.field_42329) && (откуда.method_5526() instanceof class_1686 || откуда.method_5526() instanceof class_1295)) {
            сколько /= 2.5f;
        }
        if (!this.method_37908().field_9236 && (class_12973 = откуда.method_5526()) instanceof class_1665) {
            class_1665 стрела = (class_1665)class_12973;
            this.стрелыВНего.addLast(стрела.method_5667());
            while (this.стрелыВНего.size() > 8) {
                this.стрелыВНего.removeFirst();
            }
        }
        int щитТиков = (щит = this.щитПоднят()) ? this.method_6048() : -1;
        boolean держит = this.method_6039();
        boolean вЩит = !this.method_37908().field_9236 && this.method_6061(откуда);
        float было = this.method_6032();
        class_243 ходДо = this.method_18798();
        this.вЩитСейчас = вЩит && сколько > 0.0f;
        try {
            больно = super.method_5643(откуда, сколько);
        }
        finally {
            this.вЩитСейчас = false;
        }
        if (!this.method_37908().field_9236 && (class_12972 = откуда.method_5529()) instanceof class_1657 && !(игрок = (class_1657)class_12972).method_7325()) {
            this.толкнули(игрок);
        }
        if (вЩит && сколько > 0.0f) {
            this.method_5783(class_3417.field_15150, 1.0f, 0.8f + this.method_37908().field_9229.method_43057() * 0.4f);
        }
        if (больно && !this.method_37908().field_9236 && откуда.method_48789(class_8103.field_42249)) {
            this.взрывомВ = this.method_37908().method_8510();
        }
        if (вЩит && откуда.method_5526() instanceof class_1665 && this.method_59922().method_43048(3) == 0) {
            Remark.сказать(this, Lines.БОЙ_В_ЩИТ, this.tasks.current());
        }
        if (!(this.method_37908().field_9236 || !больно && !вЩит || откуда.method_5529() == null && откуда.method_5526() == null)) {
            ActionLog.поНему(this, откуда, было, щит, щитТиков, держит, вЩит, this.method_18798().method_1020(ходДо).method_37267());
        }
        if (больно && !this.method_37908().field_9236) {
            this.eyes.ударили(откуда);
            this.больноВ = this.method_37908().method_8510();
            this.присел = false;
            if (откуда.method_5529() != null || откуда.method_5526() != null) {
                this.bubble.замолчать();
                if (!Foe.ударНеСбивает(this) && !this.ударНеСбиваетДорогуДомой(откуда)) {
                    this.tasks.прервать(this, "ударили");
                }
            }
        }
        if (больно && !this.method_37908().field_9236 && откуда.method_48789(class_8103.field_42249) && (class_12972 = откуда.method_5529()) instanceof class_1548 && Fight.ждалВзрыва((class_1297)(крипер = (class_1548)class_12972), this.method_37908().method_8510())) {
            Fight.рванулЗадело(this);
        }
        return больно;
    }

    public void method_5674(class_2940<?> ключ) {
        super.method_5674(ключ);
        if (this.eyes == null) {
            return;
        }
        this.eyes.число(ключ);
        this.bubble.число(ключ);
    }

    public void method_48850(List<class_2945.class_7834<?>> список) {
        super.method_48850(список);
        if (this.eyes == null) {
            return;
        }
        this.eyes.числа(список);
        this.bubble.числа(список);
    }

    public Meters meters() {
        return this.meters;
    }

    public Tiredness усталость() {
        return this.усталость;
    }

    public TiredTalk обУсталости() {
        return this.обУсталости;
    }

    public boolean вОбмороке() {
        return this.tasks.current() instanceof Faint;
    }

    public boolean обморокСохранён() {
        return this.обморокСохранён;
    }

    public void обморокСохранён(boolean было) {
        this.обморокСохранён = было;
    }

    public List<class_2338> нораОткрыть() {
        return this.нораОткрыть;
    }

    public void нораОткрыть(List<class_2338> что) {
        this.нораОткрыть = List.copyOf(что);
        if (что.isEmpty()) {
            this.нораСтоя = false;
            this.нораВход = List.of();
        }
    }

    public List<class_2338> нораВход() {
        return this.нораВход;
    }

    public void нораВход(List<class_2338> что) {
        this.нораВход = List.copyOf(что);
    }

    public boolean нораСтоя() {
        return this.нораСтоя;
    }

    public void нораСтоя(boolean стоя) {
        this.нораСтоя = стоя;
    }

    public class_2338 ждётНочиУ() {
        return this.ждётНочиУ;
    }

    public void ждётНочиУ(class_2338 кровать) {
        this.ждётНочиУ = кровать;
    }

    public long разбудилиВ() {
        return this.разбудилиВ;
    }

    public boolean разбудилиДоУтра() {
        return this.разбудилиДоУтра;
    }

    public boolean разбудилиБезСил() {
        return this.разбудилиБезСил;
    }

    public void разбудили(long когда, boolean доУтра, boolean безСил) {
        this.разбудилиВ = когда;
        this.разбудилиДоУтра = доУтра;
        this.разбудилиБезСил = безСил;
    }

    public void разбудилиЗабыть() {
        this.разбудилиВ = -1L;
        this.разбудилиДоУтра = false;
        this.разбудилиБезСил = false;
    }

    public boolean ворчать(class_2960 вид, Set<String> есть, class_1657 кому) {
        if (!Remark.сказать(this, вид, this.ворчание, есть)) {
            return false;
        }
        this.ворчитНа = кому;
        return true;
    }

    public boolean ворчатьНеГлядя(class_2960 вид) {
        this.ворчитНа = null;
        return Remark.сказать(this, вид, this.ворчание, Set.of());
    }

    public class_1657 ворчитНа() {
        return this.ворчитНа;
    }

    private void ворчит() {
        if (!(this.ворчитНа == null || this.bubble.моя(this.ворчание) && this.ворчитНа.method_5805() && this.ворчитНа.method_37908() == this.method_37908() && !((double)this.ворчитНа.method_5739((class_1297)this) > 16.0))) {
            this.ворчитНа = null;
        }
    }

    public int ударВоСне(long сейчас) {
        if (this.ударыВоСнеС < 0L || сейчас - this.ударыВоСнеС > 2400L) {
            this.ударовВоСне = 0;
            this.ударыВоСнеС = сейчас;
        }
        return ++this.ударовВоСне;
    }

    public void ударыВоСнеЗабыть() {
        this.ударовВоСне = 0;
        this.ударыВоСнеС = -1L;
    }

    public long обиделсяДо() {
        return this.обиделсяДо;
    }

    public void обиделсяДо(long когда) {
        this.обиделсяДо = когда;
    }

    public void дуться(class_1657 на, long до) {
        this.дуетсяНа = на.method_5667();
        this.дуетсяДо = до;
    }

    public boolean дуетсяНа(class_1297 кто) {
        return кто != null && this.дуетсяНа != null && this.дуетсяНа.equals(кто.method_5667()) && this.method_37908().method_8510() < this.дуетсяДо;
    }

    public class_1657 дуетсяНаКого() {
        return this.дуетсяНа == null || this.method_37908().method_8510() >= this.дуетсяДо ? null : this.method_37908().method_18470(this.дуетсяНа);
    }

    public void обиделсяЗаСтену(long когда) {
        this.обиделсяДо = когда;
        this.обидаЗаСтенуДо = когда;
    }

    public boolean злитсяЗаСтену() {
        return this.злится() && this.обиделсяДо == this.обидаЗаСтенуДо;
    }

    public void обиделсяЗаДобычу(long когда) {
        this.обиделсяДо = когда;
        this.обидаЗаДобычуДо = когда;
    }

    public boolean злитсяЗаДобычу() {
        return this.злится() && this.обиделсяДо == this.обидаЗаДобычуДо;
    }

    public void обиделсяЗаВоду(long когда) {
        this.обиделсяДо = когда;
        this.обидаЗаВодуДо = когда;
    }

    public boolean злитсяЗаВоду() {
        return this.злится() && this.обиделсяДо == this.обидаЗаВодуДо;
    }

    public void обиделсяЗаПечку(long когда) {
        this.обиделсяДо = когда;
        this.обидаЗаПечкуДо = когда;
    }

    public boolean злитсяЗаПечку() {
        return this.злится() && this.обиделсяДо == this.обидаЗаПечкуДо;
    }

    public class_1657 толкнул(long тиков) {
        if (this.толкнулКто == null || this.method_37908().method_8510() - this.толкнулВ > тиков) {
            return null;
        }
        return this.method_37908().method_18470(this.толкнулКто);
    }

    private void толкнули(class_1657 кто) {
        this.толкнулКто = кто.method_5667();
        this.толкнулВ = this.method_37908().method_8510();
    }

    public void method_5697(class_1297 кто) {
        class_1657 игрок;
        if (!this.method_37908().field_9236 && кто instanceof class_1657 && !(игрок = (class_1657)кто).method_7325()) {
            this.толкнули(игрок);
        }
        super.method_5697(кто);
    }

    public void скажуКогдаПодойдёшь(class_2960 вид, class_1657 кому, long помнитТиков) {
        this.подойдёшьВид = вид;
        this.подойдёшьКому = кому;
        this.подойдёшьДо = this.method_37908().method_8510() + помнитТиков;
    }

    public class_2960 скажуКогдаПодойдёшь() {
        return this.подойдёшьВид;
    }

    private void когдаПодойдёшь() {
        if (this.подойдёшьВид == null) {
            return;
        }
        class_1657 ты = this.подойдёшьКому;
        if (this.method_37908().method_8510() > this.подойдёшьДо || ты == null || !ты.method_5805() || ты.method_37908() != this.method_37908()) {
            this.подойдёшьВид = null;
            this.подойдёшьКому = null;
            return;
        }
        if ((double)ты.method_5739((class_1297)this) > 5.0 || this.method_6113() || this.вОбмороке() || this.bubble.говорит()) {
            return;
        }
        class_2960 вид = this.подойдёшьВид;
        this.подойдёшьВид = null;
        this.подойдёшьКому = null;
        this.ворчать(вид, Set.of(), ты);
        McFriend.LOGGER.info("Боря: ты подошёл — «{}»", (Object)вид.method_12832());
    }

    private void ворчаГлядит() {
        if (this.ворчитНа != null && this.bubble.чья() == this.ворчание && !this.method_6113() && !this.вОбмороке() && this.eyes().кто() != this.ворчитНа) {
            this.eyes().оглянуться(this.ворчитНа.method_33571(), 2);
        }
    }

    public void смотретьПокаГоворит(class_243 куда, Object чья) {
        this.смотрюНа = куда;
        this.смотрюЧья = чья;
        this.смотрюЖдатьДо = this.method_37908().method_8510() + 600L;
        this.смотрюНачал = false;
    }

    public class_243 смотритПодРеплику() {
        return this.смотрюНа != null && this.bubble.чья() == this.смотрюЧья ? this.смотрюНа : null;
    }

    private void смотритПокаГоворит() {
        if (this.смотрюНа == null) {
            return;
        }
        if (this.bubble.чья() == this.смотрюЧья) {
            this.смотрюНачал = true;
            if (!this.method_6113() && !this.вОбмороке()) {
                this.eyes().оглянуться(this.смотрюНа, 2);
            }
            return;
        }
        if (this.смотрюНачал || !this.bubble.моя(this.смотрюЧья) || this.method_37908().method_8510() > this.смотрюЖдатьДо) {
            this.смотрюНа = null;
            this.смотрюЧья = null;
        }
    }

    public boolean ответить(class_2960 вид, class_1657 кому) {
        return this.ответить(вид, кому, Set.of());
    }

    public boolean ответить(class_2960 вид, class_1657 кому, Set<String> есть) {
        Object знак = new Object();
        if (!Remark.сказать(this, вид, знак, есть)) {
            return false;
        }
        this.ответ = знак;
        this.отвечаю = кому;
        this.отвечаюС = -1L;
        this.отвечаюДоехал = -1L;
        this.отвечаюВ = this.method_37908().method_8510();
        return true;
    }

    public void method_5759(double x, double y, double z, float поворот, float наклон, int шагов) {
        if (this.method_37908().method_8608() && this.method_5649(x, y, z) > 256.0) {
            this.method_5814(x, y, z);
            this.field_6014 = this.field_6038 = x;
            this.field_6036 = this.field_5971 = y;
            this.field_5969 = this.field_5989 = z;
        }
        super.method_5759(x, y, z, поворот, наклон, шагов);
    }

    public boolean отвечает() {
        return this.отвечаю != null || this.тебеФраза != null && !this.опасно();
    }

    private boolean безДела() {
        Task дело = this.tasks.current();
        return дело == null || дело instanceof NothingToDo || дело instanceof HomeIdle || дело instanceof УВхода || this.tasks.стоитЗаТобой(this);
    }

    public void тебеЗазвучала(Lines.Фраза фраза, Object чья) {
        if (this.method_37908().method_8608() || фраза == null || this.method_6113() || this.вОбмороке()) {
            return;
        }
        if (this.свойВзгляд(чья)) {
            return;
        }
        if (фраза.наВещи() || фраза.прячется() || фраза.храбрится() || фраза.подКровать() || фраза.пятится()) {
            return;
        }
        class_1657 ты = this.method_37908().method_18460((class_1297)this, 12.0);
        if (ты == null || ты.method_7325()) {
            return;
        }
        this.тебеФраза = фраза;
        this.тебеКто = ты;
        this.тебеС = this.method_37908().method_8510();
        this.тебеДоехал = -1L;
    }

    public boolean фразаТебе() {
        Object чья = this.bubble.чья();
        if (чья == null) {
            return false;
        }
        if (чья == this.ответ || чья == this.ворчание) {
            return true;
        }
        Lines.Фраза ф = this.bubble.фразаСейчас();
        return ф != null && ф.тебе();
    }

    public boolean тебяНеВидит(Object чья) {
        if (this.method_37908().method_8608() || this.method_6113() || this.вОбмороке() || this.дерётся || this.опасно() || this.tasks.current() instanceof Foe || чья instanceof Foe || чья instanceof Fight) {
            return false;
        }
        if (this.tasks.current() instanceof Замурован) {
            return false;
        }
        class_1657 ты = this.method_37908().method_18460((class_1297)this, 64.0);
        return ты != null && !ты.method_7325() && !Sights.видитТебя((class_1297)this, (class_1297)ты);
    }

    private void тебеГлядит() {
        boolean хватит;
        if (this.тебеФраза == null) {
            return;
        }
        long сейчас = this.method_37908().method_8510();
        class_1657 ты = this.тебеКто;
        if (this.bubble.фразаСейчас() != this.тебеФраза || ты == null || !ты.method_5805() || ты.method_37908() != this.method_37908() || this.method_6113() || this.вОбмороке() || this.смотрюЧья != null && this.bubble.чья() == this.смотрюЧья) {
            this.тебеФраза = null;
            this.тебеКто = null;
            return;
        }
        if (this.дерётся || Foe.смотритНаЗлого(this)) {
            return;
        }
        double вбок = Gaze.вбокДо((class_1308)this, ты.method_33571());
        if (this.тебеДоехал < 0L && вбок <= (double)this.eyes().ходЗрачков()) {
            this.тебеДоехал = сейчас;
        }
        boolean bl = !this.безДела() && (this.тебеДоехал >= 0L ? сейчас - this.тебеДоехал >= 20L : сейчас - this.тебеС >= 40L) ? true : (хватит = false);
        if (хватит) {
            this.тебеФраза = null;
            this.тебеКто = null;
            return;
        }
        if (this.опасно()) {
            if (вбок <= (double)this.eyes().ходЗрачков()) {
                this.eyes().оглянуться(ты.method_33571(), 2);
            }
            return;
        }
        this.eyes().глядетьГоловой(ты.method_33571(), 2);
    }

    public void послеДраки(class_1657 ты) {
        if (this.method_37908().method_8608() || ты == null || this.method_6113() || this.вОбмороке()) {
            return;
        }
        McFriend.LOGGER.info("Боря: после драки — гляжу на тебя");
        this.послеДракиКто = ты;
        this.послеДракиС = this.method_37908().method_8510();
        this.послеДракиДоехал = -1L;
        this.послеДракиСказать = true;
    }

    public void пронесло() {
        this.пронеслоСказать = true;
    }

    private void послеДракиГлядит() {
        boolean хватит;
        class_1657 ты;
        if (this.пронеслоСказать && !Boom.смотритНаВзрыв(this)) {
            this.пронеслоСказать = false;
            if (!(this.method_6113() || this.вОбмороке() || Remark.сказать(this, Lines.БОЙ_СПАССЯ, null))) {
                this.eyes().выходка(9, 1.0f);
            }
        }
        if ((ты = this.послеДракиКто) == null) {
            return;
        }
        long сейчас = this.method_37908().method_8510();
        if (Boom.смотритНаВзрыв(this)) {
            this.послеДракиС = сейчас;
            this.послеДракиДоехал = -1L;
            return;
        }
        if (!ты.method_5805() || ты.method_37908() != this.method_37908() || this.method_6113() || this.вОбмороке() || (double)ты.method_5739((class_1297)this) > 24.0) {
            McFriend.LOGGER.info("Боря: после драки глядеть не вышло — {}", (Object)(!ты.method_5805() ? "тебя нет" : (this.method_6113() ? "спит" : (this.вОбмороке() ? "в обмороке" : "ты далеко"))));
            this.послеДракиКто = null;
            return;
        }
        double вбок = Gaze.вбокДо((class_1308)this, ты.method_33571());
        if (this.послеДракиДоехал < 0L && вбок <= (double)this.eyes().ходЗрачков()) {
            this.послеДракиДоехал = сейчас;
            if (this.послеДракиСказать) {
                this.послеДракиСказать = false;
                Remark.сказать(this, Lines.БОЙ_СПАССЯ, null);
            }
        }
        boolean bl = this.послеДракиДоехал >= 0L ? сейчас - this.послеДракиДоехал >= 30L : (хватит = сейчас - this.послеДракиС >= 60L);
        if (хватит) {
            this.послеДракиКто = null;
            return;
        }
        this.eyes().оглянуться(ты.method_33571(), 2);
    }

    private boolean свойВзгляд(Object чья) {
        return чья != null && (чья == this.ответ || чья == this.ворчание || чья == this.смотрюЧья);
    }

    public boolean стеречьМожно() {
        return !(this.method_6113() || this.вОбмороке() || this.опасно() || this.тебеФраза != null || this.отвечаю != null && this.отвечаюС >= 0L || this.смотрюЧья != null && this.bubble.чья() == this.смотрюЧья);
    }

    public String почемуНеСтеречь() {
        if (this.method_6113()) {
            return "спит";
        }
        if (this.вОбмороке()) {
            return "в обмороке";
        }
        if (this.опасно()) {
            return this.удирает ? "удирает" : "опасно";
        }
        if (this.тебеФраза != null) {
            return "фраза тебе";
        }
        if (this.отвечаю != null && this.отвечаюС >= 0L) {
            return "отвечает тебе";
        }
        return this.смотрюЧья != null && this.bubble.чья() == this.смотрюЧья ? "смотрит, пока говорит" : "";
    }

    private boolean опасно() {
        Task дело = this.tasks.current();
        return дело instanceof Fear || дело instanceof Ashore || дело instanceof Boom || дело instanceof Faint || this.удирает || this.method_5809() || this.method_5771();
    }

    private boolean стоитГлядя() {
        if (this.tasks.ведётВТоннеле(this)) {
            return false;
        }
        boolean глядит = this.тебеФраза != null || this.отвечаю != null && this.отвечаюС >= 0L || this.послеДракиКто != null;
        return глядит && !this.дерётся && !this.опасно() && this.method_24828() && !this.method_5799() && !this.method_6101();
    }

    private void отвечаетГлядя() {
        boolean хватит;
        boolean ждёт;
        boolean звучит;
        if (this.отвечаю == null) {
            return;
        }
        long сейчас = this.method_37908().method_8510();
        boolean bl = звучит = this.bubble.чья() == this.ответ;
        if (звучит && this.отвечаюС < 0L) {
            this.отвечаюС = сейчас;
        }
        if (звучит && this.отвечаюДоехал < 0L && Gaze.вбокДо((class_1308)this, this.отвечаю.method_33571()) <= (double)this.eyes().ходЗрачков()) {
            this.отвечаюДоехал = сейчас;
        }
        boolean bl2 = ждёт = this.отвечаюС < 0L && this.bubble.моя(this.ответ) && сейчас - this.отвечаюВ <= 200L;
        boolean bl3 = !this.безДела() && (this.отвечаюДоехал >= 0L ? сейчас - this.отвечаюДоехал >= 20L : сейчас - this.отвечаюС >= 40L) ? true : (хватит = false);
        if (!ждёт && (!звучит || хватит) || !this.отвечаю.method_5805() || this.отвечаю.method_37908() != this.method_37908() || this.method_6113() || this.вОбмороке()) {
            this.отвечаю = null;
            return;
        }
        if (звучит && !this.дерётся && !Foe.смотритНаЗлого(this)) {
            this.eyes().глядетьГоловой(this.отвечаю.method_33571(), 2);
        }
    }

    public Броски броски() {
        return this.броски;
    }

    public boolean цветокМусор(class_1542 e) {
        return this.броски.мусор(e);
    }

    public Boolean судилПодарок(class_1542 e) {
        return this.броски.судил(e);
    }

    public class_1542 брошеноМне() {
        return this.броски.ближнийПодарок(this, s -> true);
    }

    public class_1542 брошеноМне(Predicate<class_1799> какой) {
        return this.броски.ближнийПодарок(this, какой);
    }

    private void глядетьНаБросок() {
        class_1542 e = this.броски.глядеть(this.method_37908().method_8510());
        if (!(e == null || this.method_6113() || this.вОбмороке() || this.дерётся)) {
            this.eyes().оглянуться(e.method_19538().method_1031(0.0, 0.2, 0.0), 2);
        }
    }

    public void датьСдачи(class_1657 кому) {
        this.сдачиКому = кому;
        this.сдачиВ = this.method_37908().method_8510();
    }

    public boolean сдачиЖдут() {
        return this.сдачиКому != null;
    }

    public class_1657 сдачиКому() {
        return this.сдачиКому;
    }

    public boolean сдачиДогоняет() {
        return this.сдачиКому != null && this.сдачиДогоняетС >= 0L;
    }

    public boolean злится() {
        return this.method_37908().method_8510() < this.обиделсяДо;
    }

    public class_2338 замуровал() {
        return this.замуровал;
    }

    public UUID замуровалКто() {
        return this.замуровалКто;
    }

    public void замуровал(class_2338 блок, UUID кто) {
        this.замуровал = блок;
        this.замуровалКто = кто;
    }

    public boolean злитсяМолчит(Object чья) {
        return this.злится() && чья != this.ворчание;
    }

    public void вена(float секунд) {
        if (this.method_37908().field_9236) {
            return;
        }
        this.field_6011.method_12778(VEIN_HOLD, (Object)Float.valueOf(Math.max(1.2f, секунд)));
        this.field_6011.method_12778(VEIN, (Object)((Integer)this.field_6011.method_12789(VEIN) + 1));
    }

    public int венаНомер() {
        return (Integer)this.field_6011.method_12789(VEIN);
    }

    public float венаМасштаб() {
        int номер = (Integer)this.field_6011.method_12789(VEIN);
        if (this.венаЗнал < 0) {
            this.венаЗнал = номер;
            return 0.0f;
        }
        if (номер != this.венаЗнал) {
            this.венаЗнал = номер;
            this.венаС = System.nanoTime();
            this.венаДержит = ((Float)this.field_6011.method_12789(VEIN_HOLD)).floatValue();
        }
        if (this.венаС == 0L) {
            return 0.0f;
        }
        double прошло = (double)(System.nanoTime() - this.венаС) / 1.0E9;
        if (прошло >= (double)(this.венаДержит + 0.2f)) {
            return 0.0f;
        }
        float масштаб = 1.0f;
        if (прошло < (double)1.2f) {
            double доля = прошло % (double)0.4f / (double)0.4f;
            масштаб += 0.25f * (float)Math.sin(доля * Math.PI);
        }
        if (прошло > (double)this.венаДержит) {
            масштаб *= (float)(1.0 - (прошло - (double)this.венаДержит) / (double)0.2f);
        }
        return масштаб;
    }

    public void method_18403(class_2338 где) {
        this.вКровать = true;
        try {
            super.method_18403(где);
        }
        finally {
            this.вКровать = false;
        }
    }

    public void method_18380(class_4050 поза) {
        super.method_18380(поза);
        if (this.method_37908().field_9236) {
            return;
        }
        if (поза != class_4050.field_18078) {
            this.field_6011.method_12778(LIE, (Object)-1);
        } else if (!this.вКровать && this.method_18398().isEmpty() && (Integer)this.field_6011.method_12789(LIE) < 0) {
            this.field_6011.method_12778(LIE, (Object)this.лечьКуда().method_10161());
        }
    }

    public class_2350 method_18401() {
        class_2350 кровать = super.method_18401();
        if (кровать != null || !this.method_41328(class_4050.field_18078) || this.method_18398().isPresent()) {
            return кровать;
        }
        int куда = (Integer)this.field_6011.method_12789(LIE);
        return куда >= 0 ? class_2350.method_10139((int)куда) : null;
    }

    private class_2350 лечьКуда() {
        class_2350 лицом = class_2350.method_10150((double)this.field_6283);
        class_2350[] порядок = new class_2350[]{лицом, лицом.method_10153(), лицом.method_10170(), лицом.method_10160()};
        class_243 тут = this.method_19538();
        class_243 середина = new class_243(Math.floor(тут.field_1352) + 0.5, тут.field_1351, Math.floor(тут.field_1350) + 0.5);
        for (double уши : new double[]{0.0, 0.1}) {
            for (class_243 где : new class_243[]{тут, середина}) {
                for (class_2350 куда : порядок) {
                    if (!this.method_37908().method_8587((class_1297)this, this.лёжаТело(где, куда, уши))) continue;
                    if (где != тут) {
                        this.method_5814(где.field_1352, где.field_1351, где.field_1350);
                        McFriend.LOGGER.info("Боря: лёг — сдвинулся на середину клетки");
                    }
                    return куда;
                }
            }
        }
        class_2350 лучше = лицом;
        int меньше = Integer.MAX_VALUE;
        for (class_2350 куда : порядок) {
            int упёрся = 0;
            for (class_265 форма : this.method_37908().method_20812((class_1297)this, this.лёжаТело(тут, куда, 0.1))) {
                if (форма.method_1110()) continue;
                ++упёрся;
            }
            if (упёрся >= меньше) continue;
            меньше = упёрся;
            лучше = куда;
        }
        McFriend.LOGGER.info("Боря: лёг — тесно со всех сторон, головой на {} (упёрся в {})", (Object)лучше.method_10151(), (Object)меньше);
        return лучше;
    }

    private class_238 лёжаТело(class_243 где, class_2350 куда, double уши) {
        double назад = (double)this.method_18381(class_4050.field_18076) - 0.1;
        double от = -назад + 0.05;
        double до = 2.0 - назад - уши;
        double x1 = где.field_1352 + (double)куда.method_10148() * от;
        double x2 = где.field_1352 + (double)куда.method_10148() * до;
        double z1 = где.field_1350 + (double)куда.method_10165() * от;
        double z2 = где.field_1350 + (double)куда.method_10165() * до;
        if (куда.method_10166() == class_2350.class_2351.field_11048) {
            z1 = где.field_1350 - 0.35;
            z2 = где.field_1350 + 0.35;
        } else {
            x1 = где.field_1352 - 0.35;
            x2 = где.field_1352 + 0.35;
        }
        return new class_238(Math.min(x1, x2), где.field_1351 + 0.1, Math.min(z1, z2), Math.max(x1, x2), где.field_1351 + 0.25, Math.max(z1, z2));
    }

    public Object ворчание() {
        return this.ворчание;
    }

    public boolean злойОтказал() {
        return this.method_37908().method_8510() < this.злойОтказалДо;
    }

    public void злойОтказал(long до) {
        this.злойОтказалДо = до;
    }

    private void сдачи() {
        boolean ранил;
        if (this.сдачиКому == null) {
            return;
        }
        long прошло = this.method_37908().method_8510() - this.сдачиВ;
        if (прошло < 6L || this.bubble.моя(this.ворчание) && прошло < 160L) {
            return;
        }
        Object чья = this.bubble.чья();
        if (чья != null && чья != this.ворчание || this.вОбмороке() || this.method_6113()) {
            this.сдачиКому = null;
            this.сдачиДогоняетС = -1L;
            McFriend.LOGGER.info("Боря: сдачи — не стал: «Ах так?!» оборвали или упал");
            return;
        }
        class_1657 кому = this.сдачиКому;
        if (!кому.method_5805() || кому.method_37908() != this.method_37908()) {
            this.сдачиКому = null;
            this.сдачиДогоняетС = -1L;
            return;
        }
        double даль = кому.method_5739((class_1297)this);
        if (даль > 3.5) {
            long сейчас = this.method_37908().method_8510();
            if (this.сдачиДогоняетС < 0L) {
                this.сдачиДогоняетС = сейчас;
            }
            if (даль > 16.0 || сейчас - this.сдачиДогоняетС > 200L) {
                this.сдачиКому = null;
                this.сдачиДогоняетС = -1L;
                this.скажуКогдаПодойдёшь(Lines.НЕ_ДОГНАЛ, кому, 2400L);
                McFriend.LOGGER.info("Боря: сдачи — не догнал ({} бл)", (Object)String.format(Locale.ROOT, "%.1f", даль));
            }
            return;
        }
        this.сдачиКому = null;
        this.сдачиДогоняетС = -1L;
        Gaze.глазами(this, (class_1297)кому);
        this.method_6104(class_1268.field_5808);
        boolean bl = ранил = кому.method_6032() > 2.0f && кому.method_5643(this.сдачиУдар(), 1.0f);
        if (!ранил) {
            кому.method_6005(0.4, this.method_23317() - кому.method_23317(), this.method_23321() - кому.method_23321());
            кому.field_6037 = true;
        }
        McFriend.LOGGER.info("Боря: третий удар во сне — дал сдачи{}", (Object)(ранил ? "" : " (толчком, без урона)"));
    }

    private class_1282 сдачиУдар() {
        return this.method_37908().method_30349().method_30530(class_7924.field_42534).method_40264(СДАЧИ_ВИД).map(вид -> new class_1282((class_6880)вид, (class_1297)this)).orElseGet(() -> this.method_48923().method_48812((class_1309)this));
    }

    @Override
    protected boolean безСознания() {
        return Faint.лежит(this) || this.погиб || Foe.лежит(this);
    }

    public boolean погиб() {
        return this.погиб;
    }

    public Проводить проводить() {
        return this.проводить;
    }

    public void проводить(Проводить как) {
        this.проводить = как;
        this.ответПроводить = "";
    }

    public String ответПроводить() {
        return this.ответПроводить;
    }

    public void ответПроводить(String ответ) {
        this.ответПроводить = ответ;
    }

    public boolean отказалиПроводить() {
        return this.отказалиПроводить;
    }

    public void отказалиПроводить(boolean было) {
        this.отказалиПроводить = было;
    }

    public Снаряжение снаряжение() {
        return this.снаряжение;
    }

    public ПодЗемлёй подЗемлёй() {
        return this.подЗемлёй;
    }

    public Кирка кирка() {
        return this.кирка;
    }

    public Постройки постройки() {
        return this.постройки;
    }

    public ДругойМир другойМир() {
        return this.другойМир;
    }

    public void смотретьДальше(class_243 куда, Object чья) {
        if (this.смотрюЧья == чья && this.смотрюНа != null) {
            this.смотрюНа = куда;
        }
    }

    public boolean method_33189() {
        return true;
    }

    public boolean method_5822(boolean сПассажирами) {
        return false;
    }

    public boolean method_61113(class_1937 откуда, class_1937 куда) {
        return ДругойМир.верхний(куда);
    }

    public class_1297 method_5731(class_5454 переход) {
        if (!ДругойМир.верхний((class_1937)переход.comp_2820())) {
            McFriend.LOGGER.info("Боря: в {} меня не перенести — порталы и переносы в другой мир на меня не работают", (Object)переход.comp_2820().method_27983().method_29177().method_12832());
            return null;
        }
        return super.method_5731(переход);
    }

    private boolean неВСвоёмМире() {
        class_3218 мир;
        class_1937 class_19372 = this.method_37908();
        if (!(class_19372 instanceof class_3218) || ДругойМир.верхний((class_1937)(мир = (class_3218)class_19372))) {
            return false;
        }
        if (!this.изЗаписи) {
            McFriend.LOGGER.info("Боря: появиться в {} не могу — только в обычном мире", (Object)мир.method_27983().method_29177().method_12832());
            this.method_31472();
            return true;
        }
        class_3218 верх = мир.method_8503().method_30002();
        HomeMemory.Дом дом = this.дом().дом();
        class_2338 куда = дом != null ? class_2338.method_49637((double)дом.x(), (double)дом.низ(), (double)дом.z()) : верх.method_43126();
        верх.method_22350(куда);
        int y = верх.method_8624(class_2902.class_2903.field_13203, куда.method_10263(), куда.method_10260());
        McFriend.LOGGER.info("Боря: я в {} — назад в обычный мир, {}", (Object)мир.method_27983().method_29177().method_12832(), (Object)куда.method_23854());
        this.method_5731(new class_5454(верх, new class_243((double)куда.method_10263() + 0.5, дом != null ? (double)куда.method_10264() : (double)y, (double)куда.method_10260() + 0.5), class_243.field_1353, this.method_36454(), this.method_36455(), class_5454.field_52245));
        return true;
    }

    @Override
    protected boolean тихоИдёт() {
        return this.постройки.тьма();
    }

    public Инвентарь инвентарь() {
        return this.инвентарь;
    }

    public ЗапасБлоков запасБлоков() {
        return this.запасБлоков;
    }

    public ЗапасДерева запасДерева() {
        return this.запасДерева;
    }

    public ЗапасЖелеза запасЖелеза() {
        return this.запасЖелеза;
    }

    public Роща роща() {
        return this.роща;
    }

    public void method_6105(class_1282 откуда, float сколько) {
        this.method_57292(откуда, сколько, new class_1304[]{class_1304.field_6166, class_1304.field_6172, class_1304.field_6174, class_1304.field_6169});
    }

    public void method_20235(class_1792 что, class_1304 место) {
        super.method_20235(что, место);
        if (!this.method_37908().field_9236 && место.method_5925() == class_1304.class_1305.field_6178) {
            McFriend.LOGGER.info("Боря: сломалась броня — {}", (Object)что);
            Remark.сказать(this, Lines.БОЙ_СЛОМАЛОСЬ, null, Set.of("броня"));
            Снаряжение.надеть(this);
        }
        if (!this.method_37908().field_9236 && место == class_1304.field_6173) {
            this.кирка.сломалась(this, что);
        }
    }

    public boolean дерётсяСейчас() {
        return this.дерётся;
    }

    public void дерётся(boolean да) {
        this.дерётся = да;
    }

    public boolean бросили() {
        return this.бросили;
    }

    public void бросили(boolean было) {
        this.бросили = было;
    }

    private void ждётОтвета() {
        if (this.field_6012 % 40 != 0) {
            return;
        }
        boolean ждёт = Wheel.ждётОтвета(this);
        if (!(ждёт || (FightProgress.естьНаЧтоПотратить() || BoryaProgress.естьНаЧтоПотратить()) && this.field_6012 >= this.уровеньПоказанДо)) {
            return;
        }
        class_1657 ты = this.method_37908().method_8604(this.method_23317(), this.method_23318(), this.method_23321(), 32.0, кто -> class_1301.field_6155.test(кто) && кто.method_5805());
        if (ты instanceof class_3222) {
            class_3222 игрок = (class_3222)ты;
            игрок.method_7353((class_2561)(ждёт ? class_2561.method_43469((String)"mcfriend.wheel.waiting", (Object[])new Object[]{class_2561.method_43472((String)"key.mcfriend.wheel")}) : class_2561.method_43471((String)"mcfriend.fight.points")), true);
        }
    }

    private void очкоБори() {
        class_1937 class_19372 = this.method_37908();
        if (!(class_19372 instanceof class_3218)) {
            return;
        }
        class_3218 мир = (class_3218)class_19372;
        BoryaProgress.боряЕсть(мир);
        if (this.field_6012 % 20 != 0 || мир.method_18456().stream().noneMatch(игрок -> (double)игрок.method_5739((class_1297)this) <= 32.0)) {
            return;
        }
        int очко = BoryaProgress.новоеОчко();
        if (очко <= 0) {
            return;
        }
        if (!BoryaProgress.естьНаЧтоПотратить()) {
            McFriend.LOGGER.info("Боря: новое очко ветки Бори, заработано {}, неистрачено {} — потратить не на что, молчу", (Object)очко, (Object)BoryaProgress.очки());
            return;
        }
        McFriend.LOGGER.info("Боря: новое очко ветки Бори, заработано {}, неистрачено {}", (Object)очко, (Object)BoryaProgress.очки());
        мир.method_14199((class_2394)class_2398.field_11211, this.method_23317(), this.method_23318() + 1.0, this.method_23321(), 40, 0.5, 0.9, 0.5, 0.05);
        this.показалУровень();
        for (class_1657 игрок2 : мир.method_18456()) {
            if (!((double)игрок2.method_5739((class_1297)this) <= 32.0)) continue;
            игрок2.method_7353((class_2561)class_2561.method_43471((String)"mcfriend.borya.point"), true);
            игрок2.method_17356(class_3417.field_26980, class_3419.field_15248, 1.0f, 1.0f);
            игрок2.method_17356((class_3414)class_3417.field_14793.comp_349(), class_3419.field_15248, 0.8f, 1.0f);
            игрок2.method_7353((class_2561)class_2561.method_43469((String)"mcfriend.borya.point_chat", (Object[])new Object[]{class_2561.method_43472((String)"key.mcfriend.skills")}).method_27692(class_124.field_1060), false);
        }
    }

    public void показалУровень() {
        this.уровеньПоказанДо = this.field_6012 + 60;
    }

    public boolean ранен() {
        return this.method_6032() < this.method_6063() / 2.0f;
    }

    private void лечиться() {
        if (this.погиб || !this.method_5805() || this.method_6113() || this.вОбмороке() || this.method_6032() >= this.method_6063() || this.meters.value("сытость") < 5.0) {
            return;
        }
        if (this.method_37908().method_8510() - this.пострадалВ >= 200L && this.field_6012 % 80 == 0) {
            this.method_6025(1.0f);
        }
    }

    protected void method_6074(class_1282 откуда, float сколько) {
        if (откуда.method_5529() instanceof class_1657) {
            return;
        }
        float было = this.method_6032();
        super.method_6074(откуда, сколько);
        if (this.method_6032() < было) {
            this.пострадалВ = this.method_37908().method_8510();
        }
    }

    public void method_6078(class_1282 откуда) {
        if (this.method_37908().field_9236 || откуда.method_48789(class_8103.field_42242)) {
            super.method_6078(откуда);
            return;
        }
        this.method_6033(1.0f);
        if (!this.погиб) {
            this.погибнуть();
        }
    }

    private void погибнуть() {
        this.погиб = true;
        class_2561 причина = this.method_6066().method_5548();
        class_2338 где = this.method_24515();
        this.bubble.замолчать();
        this.tasks.прервать(this, "здоровье кончилось");
        this.stop();
        this.diary.write(this.method_37908().method_8510(), ПОГИБ, "упал без сознания", "", 1, ПОГИБ, причина.getString());
        class_1937 class_19372 = this.method_37908();
        if (class_19372 instanceof class_3218) {
            class_3218 мир = (class_3218)class_19372;
            мир.method_8503().method_3760().method_43514((class_2561)class_2561.method_43469((String)"mcfriend.fell", (Object[])new Object[]{причина, где.method_10263(), где.method_10264(), где.method_10260()}), false);
        }
        McFriend.LOGGER.info("Боря: ЗДОРОВЬЕ КОНЧИЛОСЬ — без сознания, {} ({})", (Object)где.method_23854(), (Object)причина.getString());
    }

    public void очнуться() {
        if (!this.погиб) {
            return;
        }
        this.погиб = false;
        this.method_6033(this.method_6063());
        this.пострадалВ = -4611686018427387904L;
        McFriend.LOGGER.info("Боря: очнулся (/боря очнись)");
    }

    public boolean method_5679(class_1282 откуда) {
        return this.погиб && !откуда.method_48789(class_8103.field_42242) || super.method_5679(откуда);
    }

    public boolean method_33190() {
        return !this.погиб && super.method_33190();
    }

    public Notes notes() {
        return this.notes;
    }

    public Enemies враги() {
        return this.враги;
    }

    public Ears уши() {
        return (Ears)this.уши.method_43152();
    }

    public Watched watched() {
        return this.watched;
    }

    public HomeMemory дом() {
        return this.дом;
    }

    public BoryaBed кровать() {
        return this.кровать;
    }

    public HomeEvents событияДома() {
        return this.событияДома;
    }

    public Water вода() {
        return this.вода;
    }

    public Разлука разлука() {
        return this.разлука;
    }

    public ДолгийБег долгийБег() {
        return this.долгийБег;
    }

    public Ценности ценности() {
        return this.ценности;
    }

    public Голод голод() {
        return this.голод;
    }

    public Цветы цветы() {
        return this.цветы;
    }

    public Рыба рыба() {
        return this.рыба;
    }

    public boolean method_5961() {
        return false;
    }

    public Шахта шахта() {
        return this.шахта;
    }

    public СвояШахта свояШахта() {
        return this.свояШахта;
    }

    public boolean заМнойДалеко() {
        return this.заМнойДалеко;
    }

    public void заМнойДалекоСразу() {
        this.заМнойДалекоПроверить();
    }

    private void тыБылЗаписать() {
        class_1657 ты = this.method_37908().method_8604(this.method_23317(), this.method_23318(), this.method_23321(), -1.0, кто -> class_1301.field_6155.test(кто) && кто.method_5805());
        if (ты == null) {
            this.тыБыл.clear();
            this.тыБылКто = null;
            return;
        }
        if (!ты.method_5667().equals(this.тыБылКто)) {
            this.тыБыл.clear();
            this.тыБылКто = ты.method_5667();
        }
        this.тыБыл.addLast(ты.method_19538());
        while (this.тыБыл.size() > 6) {
            this.тыБыл.removeFirst();
        }
    }

    public boolean тыОстановился() {
        if (this.тыБыл.size() < 6) {
            return false;
        }
        class_243 было = this.тыБыл.peekFirst();
        class_243 стало = this.тыБыл.peekLast();
        return Math.hypot(стало.field_1352 - было.field_1352, стало.field_1350 - было.field_1350) < 10.0;
    }

    private void заМнойДалекоПроверить() {
        class_1937 class_19372 = this.method_37908();
        if (!(class_19372 instanceof class_3218)) {
            return;
        }
        class_3218 мир = (class_3218)class_19372;
        HomeMemory.Дом дом = this.дом.дом();
        boolean кнопка = this.switched(ЗА_МНОЙ) || this.дрова != null && this.дрова.заМной || this.найдиЕды != null && this.найдиЕдыЗаМной;
        class_1657 ты = мир.method_8604(this.method_23317(), this.method_23318(), this.method_23321(), -1.0, кто -> class_1301.field_6155.test(кто) && кто.method_5805());
        if (дом == null || !кнопка || ты == null) {
            if (this.заМнойДалеко) {
                this.заМнойДалеко = false;
                McFriend.LOGGER.info("Боря: кнопка «Иди за мной» далеко от дома больше не заперта — {}", (Object)(дом == null ? "дома нет" : (!кнопка ? "кнопка выключена" : "тебя в этом мире нет")));
            }
            return;
        }
        double ты_ = Math.hypot(ты.method_23317() - дом.x(), ты.method_23321() - дом.z());
        double он = Math.hypot(this.method_23317() - дом.x(), this.method_23321() - дом.z());
        if (!this.заМнойДалеко && ты_ > 100.0 && он > 100.0) {
            this.заМнойДалеко = true;
            McFriend.LOGGER.info("Боря: мы с кнопкой далеко от дома (ты в {} бл, я в {} бл) — «Иди за мной» заперта, пока оба не вернёмся к дому", (Object)String.format(Locale.ROOT, "%.0f", ты_), (Object)String.format(Locale.ROOT, "%.0f", он));
        } else if (this.заМнойДалеко && ты_ <= 32.0 && он <= 32.0) {
            this.заМнойДалеко = false;
            McFriend.LOGGER.info("Боря: мы оба у дома — «Иди за мной» снова можно выключить");
        }
    }

    public Weather погода() {
        return this.погода;
    }

    public Shelter укрытие() {
        return this.укрытие;
    }

    public RainTalk оДожде() {
        return this.оДожде;
    }

    public void method_42147(BiConsumer<class_5715<?>, class_3218> вешать) {
        class_1937 class_19372 = this.method_37908();
        if (class_19372 instanceof class_3218) {
            class_3218 мир = (class_3218)class_19372;
            вешать.accept(this.уши, мир);
        }
    }

    public Diary diary() {
        return this.diary;
    }

    @Override
    protected void given(class_1657 who, class_1799 what) {
        super.given(who, what);
        this.noteGift(what, who);
    }

    @Override
    protected class_1269 method_5992(class_1657 player, class_1268 hand) {
        return class_1269.field_5811;
    }

    private void gather() {
        if (this.method_41328(class_4050.field_18078)) {
            return;
        }
        if (++this.sinceGathered < 10) {
            return;
        }
        this.sinceGathered = 0;
        double reach = Settings.get().pickupReach();
        class_238 коробка = this.method_5829().method_1009(reach, 0.5, reach);
        Predicate<class_1542> берёт = Drops.ОТЛЕЖАВШЕЕСЯ.and(лежит -> this.проситДело((class_1542)лежит) || Drops.notFrom((class_1297)this).test((class_1542)лежит) && (BoryaEntity.брошеноТобой(лежит) && !this.цветокМусор((class_1542)лежит) && !this.броски.ждётСуда((class_1542)лежит) && !ПодЗемлёй.лишнийКамень(this, лежит) || this.хочетПоднять((class_1542)лежит)));
        for (Drops.Taken taken : Drops.gather((class_1309)this, коробка, this::stow, берёт)) {
            this.взял(taken);
        }
        this.инвентарь.подбор(this, коробка, берёт);
    }

    private void взял(Drops.Taken taken) {
        long когда = this.method_37908().method_8510();
        this.noteGift(taken.what(), taken.from());
        this.подобрал = new Подобрал(taken.what().method_7972(), taken.from(), когда, когда - (long)taken.возраст());
        this.подобрано.addLast(this.подобрал);
        if (this.подобрано.size() > 32) {
            this.подобрано.removeFirst();
        }
        this.цветы.подобрал(this, taken);
        this.подЗемлёй.подобрал(this, taken);
        this.рыба.подобрал(this, taken);
        this.снаряжение.инструменты().подобрал(this, taken);
        this.ценности.подобрал(this, taken);
    }

    public boolean притянуть(class_1542 лежит) {
        boolean взял = false;
        for (Drops.Taken taken : Drops.gather((class_1309)this, лежит.method_5829(), this::stow, Drops.ОТЛЕЖАВШЕЕСЯ.and(e -> e == лежит))) {
            this.взял(taken);
            взял = true;
        }
        return взял;
    }

    private boolean хочетПоднять(class_1542 лежит) {
        long сейчас = this.method_37908().method_8510();
        this.хочет.values().removeIf(х -> х.до() < сейчас);
        for (Хочет х2 : this.хочет.values()) {
            if (!х2.что().test(лежит)) continue;
            return true;
        }
        return false;
    }

    private static boolean брошеноТобой(class_1542 лежит) {
        return лежит.method_24921() instanceof class_1657;
    }

    private boolean проситДело(class_1542 лежит) {
        return this.хочет.containsKey("обратно") && this.хочет.get("обратно").что().test(лежит) && this.хочет.get("обратно").до() >= this.method_37908().method_8510();
    }

    public void хочу(String зачем, Predicate<class_1542> что, long до) {
        this.хочет.put(зачем, new Хочет(что, до));
    }

    public void неХочу(String зачем) {
        this.хочет.remove(зачем);
    }

    public UUID найдиЕды() {
        return this.найдиЕды;
    }

    public long найдиЕдыС() {
        return this.найдиЕдыС;
    }

    public boolean найдиЕдыЗаМной() {
        return this.найдиЕдыЗаМной;
    }

    public void найдиЕды(UUID кому, long с, boolean заМной) {
        this.найдиЕды = кому;
        this.найдиЕдыС = с;
        this.найдиЕдыЗаМной = заМной;
        this.найдиЕдыПозвал = false;
    }

    public boolean найдиЕдыПозвал() {
        return this.найдиЕдыПозвал;
    }

    public void найдиЕдыПозвать() {
        this.найдиЕдыПозвал = true;
        this.найдиЕдыЗаМной = true;
    }

    public Request дрова() {
        return this.дрова;
    }

    public void дрова(Request просьба) {
        this.дрова = просьба;
    }

    public long помощьНеНадо() {
        return this.помощьНеНадо;
    }

    public void помощьНеНадо(long серия) {
        this.помощьНеНадо = серия;
    }

    public boolean уДома() {
        return this.уДома;
    }

    public boolean домойПоКнопке() {
        return this.домойПоКнопке;
    }

    public void домой() {
        this.домойПоКнопке = true;
        this.домойРазошлись = false;
        this.домДошёл = false;
        this.уДома = true;
        McFriend.LOGGER.info("Боря: «Иди домой» — иду домой сам");
    }

    public boolean молчитБезТебя() {
        return this.уДома && this.method_37908().method_18460((class_1297)this, 24.0) == null;
    }

    private boolean ударНеСбиваетДорогуДомой(class_1282 откуда) {
        return УДАР_НЕ_СБИВАЕТ_ДОМОЙ && !(откуда.method_5529() instanceof class_1657) && this.tasks.current() instanceof HomeIdle && this.вПутиДомой();
    }

    public boolean вПутиДомой() {
        HomeMemory.Дом д = this.дом.дом();
        return this.уДома && д != null && (!this.домДошёл || Math.hypot(this.method_23317() - д.x(), this.method_23321() - д.z()) > 32.0);
    }

    public void домДошёл(boolean да) {
        this.домДошёл = да;
    }

    public boolean поздороваться() {
        return this.поздороваться;
    }

    public void поздороваться(boolean да) {
        this.поздороваться = да;
    }

    @Override
    protected boolean короткийПервый(class_2338 from, class_2338 where) {
        boolean приЗлых;
        boolean bl = приЗлых = СПОСОБ_ЗЛЫЕ == 2 && this.вПутиДомой() && this.злыеРядом().есть();
        if (!this.tasks().заТобой() && !приЗлых || from.method_10262((class_2382)where) <= 4096.0 || BoryaEntity.подЗемлёй(this.method_37908(), from)) {
            return false;
        }
        HomeMemory.Дом дом = this.дом().дом();
        return дом == null || Math.hypot((double)from.method_10263() + 0.5 - дом.x(), (double)from.method_10260() + 0.5 - дом.z()) > 32.0;
    }

    public void освободился() {
        this.уДомаПроверить();
    }

    public String дроваОтказ() {
        return this.дроваОтказ;
    }

    public void дроваОтказ(String почему) {
        this.дроваОтказ = почему;
    }

    public String едаОтказ() {
        return this.едаОтказ;
    }

    public void едаОтказ(String почему) {
        this.едаОтказ = почему;
    }

    private void дроваОтказПроверить() {
        boolean прошло;
        class_1937 class_19372;
        if (this.field_6012 % 20 != 0 || !((class_19372 = this.method_37908()) instanceof class_3218)) {
            return;
        }
        class_3218 мир = (class_3218)class_19372;
        if (!this.едаОтказ.isEmpty() && (ОТКАЗ_УСТАЛ.equals(this.едаОтказ) ? !Tiredness.устал(this) : !Wood.дождь(мир, this))) {
            this.едаОтказ = "";
        }
        if (this.дроваОтказ.isEmpty()) {
            return;
        }
        boolean bl = ОТКАЗ_ДОЖДЬ.equals(this.дроваОтказ) ? !Wood.дождь(мир, this) : (прошло = !Tiredness.устал(this));
        if (прошло) {
            this.дроваОтказ = "";
        }
    }

    /*
     * Unable to fully structure code
     */
    private void уДомаПроверить() {
        block5: {
            block6: {
                сейчас = this.tasks.current();
                занят = сейчас != null && сейчас instanceof NothingToDo == false && "ходить за мной".equals(сейчас.name()) == false && сейчас instanceof HomeIdle == false && сейчас instanceof УВхода == false;
                ты = this.method_37908().method_8604(this.method_23317(), this.method_23318(), this.method_23321(), -1.0, (Predicate<class_1297>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$уДомаПроверить$12(net.minecraft.class_1297 ), (Lnet/minecraft/class_1297;)Z)());
                вШахте = this.шахта.нельзяЗаТобой();
                рядом = ты != null && (double)this.method_5739((class_1297)ты) <= 60.0 && вШахте == false;
                домЕсть = this.дом.дом() != null;
                наблюдаешь = ты == null && this.method_37908().method_18456().stream().anyMatch((Predicate<class_1657>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, method_7325(), (Lnet/minecraft/class_1657;)Z)()) != false;
                v0 = умер = ты == null && this.method_37908().method_18456().stream().anyMatch((Predicate<class_1657>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$уДомаПроверить$13(net.minecraft.class_1657 ), (Lnet/minecraft/class_1657;)Z)()) != false;
                if (!this.домойПоКнопке) break block5;
                v1 = до = ты == null ? 1.7976931348623157E308 : (double)this.method_5739((class_1297)ты);
                if (до > 60.0) {
                    this.домойРазошлись = true;
                }
                if (!домЕсть || this.switched("ходить за мной")) break block6;
                if (!this.домойРазошлись) ** GOTO lbl-1000
                if (!(до <= (this.домДошёл != false ? 60.0 : 20.0))) lbl-1000:
                // 2 sources

                {
                    this.уДома = true;
                    this.былЗанят = занят;
                    return;
                }
            }
            this.домойПоКнопке = false;
            this.домойРазошлись = false;
            McFriend.LOGGER.info("Боря: «Иди домой» — всё, {}", (Object)(домЕсть == false ? "дома нет" : (this.switched("ходить за мной") != false ? "«Иди за мной»" : "ты пришёл")));
        }
        if (!(!this.былЗанят && !наблюдаешь && !this.шахта.пораДомой(this) || занят || рядом || !домЕсть || this.switched("ходить за мной") || this.уДома || умер || this.пешкомПослеСмерти || this.свояШахта.вПоходе())) {
            this.уДома = true;
            McFriend.LOGGER.info("Боря: освободился без тебя — буду у дома");
        }
        if (this.уДома && (рядом || this.switched("ходить за мной") || !домЕсть)) {
            this.уДома = false;
            McFriend.LOGGER.info("Боря: у дома — всё, {}", (Object)(рядом != false ? "ты пришёл" : (this.switched("ходить за мной") != false ? "«Иди за мной»" : "дома нет")));
        }
        this.былЗанят = занят;
    }

    public boolean былРядом() {
        return this.былРядом;
    }

    public void пешкомКТебе() {
        this.пешкомПослеСмерти = true;
        this.былРядом = false;
        if (!this.method_37908().field_9236) {
            OwnLoading.держать(this);
        }
    }

    public boolean пешкомПослеСмерти() {
        return this.пешкомПослеСмерти || this.другойМир.домойПешком();
    }

    private void послеСмертиПроверить() {
        class_1937 class_19372 = this.method_37908();
        if (!(class_19372 instanceof class_3218)) {
            return;
        }
        class_3218 мир = (class_3218)class_19372;
        class_1657 ты = мир.method_8604(this.method_23317(), this.method_23318(), this.method_23321(), -1.0, кто -> class_1301.field_6155.test(кто) && кто.method_5805());
        if (!(ты instanceof class_3222)) {
            return;
        }
        class_3222 игрок = (class_3222)ты;
        int смертей = игрок.method_14248().method_15025(class_3468.field_15419.method_14956((Object)class_3468.field_15421));
        double даль = this.method_5739((class_1297)игрок);
        if (this.твоихСмертей < 0 || смертей < this.твоихСмертей) {
            this.твоихСмертей = смертей;
        } else if (смертей > this.твоихСмертей) {
            this.твоихСмертей = смертей;
            if (даль > 60.0) {
                this.пешкомПослеСмерти = true;
                this.былРядом = false;
                McFriend.LOGGER.info("Боря: ты умер — иду к тебе пешком, без телепорта, пока не подойду ближе {} (ты в {} бл)", (Object)String.format("%.0f", 60.0), (Object)String.format("%.0f", даль));
            }
        }
        if (this.пешкомПослеСмерти && даль <= 60.0) {
            this.пешкомПослеСмерти = false;
            McFriend.LOGGER.info("Боря: дошёл до тебя после твоей смерти (в {} бл) — телепорт снова можно", (Object)String.format("%.0f", даль));
        }
    }

    private void рядомПроверить() {
        class_1657 ты;
        boolean свободен;
        Task сейчас = this.tasks.current();
        boolean bl = свободен = !this.ordered() && (сейчас == null || сейчас instanceof NothingToDo || сейчас instanceof УВхода || ЗА_МНОЙ.equals(сейчас.name()));
        if (!свободен) {
            boolean поручениеСКнопкой;
            boolean bl2 = поручениеСКнопкой = this.дрова != null && this.дрова.заМной || this.найдиЕды != null && this.найдиЕдыЗаМной;
            if (!(!this.былРядом || this.switched(ЗА_МНОЙ) || поручениеСКнопкой || сейчас instanceof Поесть && this.switched(ЗА_МНОЙ) || сейчас instanceof Fight || сейчас instanceof Foe)) {
                this.былРядом = false;
            }
            return;
        }
        if (!this.былРядом && (ты = this.method_37908().method_8604(this.method_23317(), this.method_23318(), this.method_23321(), -1.0, кто -> class_1301.field_6155.test(кто) && кто.method_5805())) != null && (double)this.method_5739((class_1297)ты) <= 60.0) {
            this.былРядом = true;
            McFriend.LOGGER.info("Боря: рядом с тобой — отстану, догоню телепортом");
        }
    }

    public Подобрал подобрал() {
        return this.подобрал;
    }

    public Collection<Подобрал> подобрано() {
        return Collections.unmodifiableCollection(this.подобрано);
    }

    private void noteGift(class_1799 what, class_1657 from) {
        if (from == null || what.method_7960()) {
            return;
        }
        Task now = this.tasks.current();
        this.diary.write(this.method_37908().method_8510(), ДАЛ, what.method_7964().getString(), class_7923.field_41178.method_10221((Object)what.method_7909()).toString(), what.method_7947(), now == null ? "" : now.name());
        Talk.gift(this, from, what);
    }

    @Override
    protected void method_5958() {
        super.method_5958();
        this.notes.tidy(this.method_37908().method_8510());
        this.gather();
        for (Panel.Flip flip : Panel.flips(this.method_5628())) {
            this.flip(flip.name(), flip.on());
        }
        TalkPanel.take(this);
        for (Panel.Edit edit : Panel.take(this.method_5628())) {
            this.meters.set(edit.meter(), edit.value());
        }
        for (Panel.Forget forget : Panel.forgets(this.method_5628())) {
            this.diary.drop(forget.entry());
        }
        this.усталость.tick(this);
        if (this.ordered && Tiredness.безСил(this)) {
            McFriend.LOGGER.info("Боря: сил нет — приказ бросаю");
            this.stop();
            Remark.сказать(this, Lines.БЕЗ_СИЛ, null);
        }
        this.ворчит();
        this.сдачи();
        this.когдаПодойдёшь();
        this.броски.тик(this);
        this.глядетьНаБросок();
        this.ворчаГлядит();
        this.смотритПокаГоворит();
        this.отвечаетГлядя();
        this.тебеГлядит();
        this.послеДракиГлядит();
        if (Tiredness.шагом(this) && !this.удирает) {
            this.наШаг(ОТКАЗ_УСТАЛ);
        }
        for (Meters.Change change : this.meters.tick()) {
            McFriend.LOGGER.info("Боря: {} {} — пояс {} из {}", new Object[]{change.meter().name(), change.down() ? "упало до" : "поднялось до", change.to(), change.meter().levels() - 1});
        }
        this.уши().небо((class_1297)this);
        this.уши().взрывы((class_1297)this);
        this.watched.tick(this);
        this.погода.tick(this);
        this.укрытие.tick(this);
        WeatherPanel.боря(this);
        if (this.дом.tick(this)) {
            this.событияДома.проверить(this, this.дом.игрок(), this.дом.последние());
            this.кровать.проверить(this);
        }
        if (this.field_6012 % 20 == 0) {
            this.кровать.глядеть(this);
        }
        if (this.field_6012 % 20 == 0) {
            this.кровать.сказатьПроНовую(this);
        }
        this.шахта.tick(this);
        this.свояШахта.tick(this);
        this.разлука.tick(this);
        this.голод.tick(this);
        this.послеСмертиПроверить();
        this.уДомаПроверить();
        boolean тихо = this.молчитБезТебя();
        this.met.молчит(тихо);
        this.said.молчит(тихо);
        if (this.поздороваться && this.field_6012 % 5 == 0) {
            Появление.поздороваться(this);
        }
        this.дроваОтказПроверить();
        this.рядомПроверить();
        if (this.field_6012 % 20 == 0) {
            this.заМнойДалекоПроверить();
            this.тыБылЗаписать();
        }
        this.враги.tick(this);
        this.лечиться();
        if (this.отказалиПроводить && this.method_37908().method_8530()) {
            this.отказалиПроводить = false;
        }
        if (this.switched(ЗА_МНОЙ) && Появление.первыеДни(this.method_37908())) {
            this.flip(ЗА_МНОЙ, false);
        }
        if (this.бросили && this.method_37908().method_8530()) {
            this.бросили = false;
        }
        this.очкоБори();
        this.ждётОтвета();
        Teleport.tick(this);
        this.долгийБег.tick(this);
        this.tasks.tick(this);
        this.снаряжение.тик(this);
        this.запасБлоков.тик(this);
        this.запасДерева.тик(this);
        this.запасЖелеза.тик(this);
        this.роща.тик(this);
        this.постройки.tick(this);
        this.подЗемлёй.tick(this);
        this.кирка.tick(this);
        this.другойМир.tick(this);
        this.щитЗамедляет();
        if (this.method_6113() && !(this.tasks.current() instanceof Sleep)) {
            this.method_18400();
            this.bubble.спит(false);
        } else if (this.method_6113()) {
            this.method_18398().ifPresent(к -> {
                this.method_5814((double)к.method_10263() + 0.5, (double)к.method_10264() + 0.6875, (double)к.method_10260() + 0.5);
                this.method_18799(class_243.field_1353);
            });
        }
        this.вода.tick(this);
        this.оДожде.tick(this);
        this.обУсталости.tick(this);
        if (Panel.running() && ++this.sinceShown >= 5) {
            this.sinceShown = 0;
            Panel.publish(this.method_5628(), this.snapshot());
        }
    }

    private String snapshot() {
        StringBuilder json = new StringBuilder();
        json.append("{\"кто\":").append(this.method_5628()).append(",\"имя\":").append(Panel.quote(this.method_5477().getString())).append(",\"где\":").append(Panel.quote(String.format("%d, %d, %d", this.method_24515().method_10263(), this.method_24515().method_10264(), this.method_24515().method_10260()))).append(",\"дело\":").append(Panel.quote(this.ordered ? "приказ человека" : this.tasks.now())).append(",\"здоровье\":").append(Panel.quote(String.format(Locale.ROOT, "%.1f из %.0f", Float.valueOf(this.method_6032()), Float.valueOf(this.method_6063())))).append(",\"погода\":").append(Panel.quote(this.погода.сейчас().словами())).append(",\"мокрый\":").append(this.вода.мокрый() ? this.вода.уровень() : 0).append(",\"вВоде\":").append(this.вода.вВоде()).append(",\"укрытие\":").append(Panel.quote(this.укрытие.словами())).append(",\"показатели\":[");
        boolean first = true;
        for (Meter meter : this.meters.all()) {
            if (!first) {
                json.append(',');
            }
            first = false;
            json.append("{\"имя\":").append(Panel.quote(meter.name())).append(",\"число\":").append(BoryaEntity.round(meter.value())).append(",\"низ\":").append(BoryaEntity.round(meter.min())).append(",\"верх\":").append(BoryaEntity.round(meter.max())).append(",\"пояс\":").append(meter.level()).append(",\"поясов\":").append(meter.levels()).append(",\"заминуту\":").append(BoryaEntity.round(meter.perMinute())).append(",\"границы\":[");
            double[] dArray = meter.edges();
            for (int i = 0; i < dArray.length; ++i) {
                if (i > 0) {
                    json.append(',');
                }
                json.append(BoryaEntity.round(dArray[i]));
            }
            json.append("]}");
        }
        json.append("],\"выключатели\":[");
        boolean firstSwitch = true;
        for (Map.Entry<String, Boolean> entry : this.switches.entrySet()) {
            if (!firstSwitch) {
                json.append(',');
            }
            firstSwitch = false;
            json.append("{\"имя\":").append(Panel.quote(entry.getKey())).append(",\"включён\":").append(entry.getValue()).append('}');
        }
        json.append("],\"журнал\":[");
        long l = this.method_37908().method_8510();
        boolean firstEntry = true;
        for (Diary.Entry entry : this.diary.all(l)) {
            if (!firstEntry) {
                json.append(',');
            }
            firstEntry = false;
            json.append("{\"номер\":").append(entry.id()).append(",\"назад\":").append((l - entry.when()) / 20L).append(",\"что\":").append(Panel.quote(entry.what())).append(",\"с\":").append(Panel.quote(entry.detail())).append(",\"вещь\":").append(Panel.quote(entry.thing())).append(",\"сколько\":").append(entry.count()).append(",\"дело\":").append(Panel.quote(entry.chapter())).append(",\"почему\":").append(Panel.quote(entry.why())).append(",\"кому\":").append(Panel.quote(entry.whom())).append(",\"где\":").append(Panel.quote(entry.place())).append(",\"когда\":").append(Panel.quote(entry.daytime())).append(",\"класс\":").append(Panel.quote(Diary.классСобытия((String)entry.what()).имя)).append('}');
        }
        return json.append("]}").toString();
    }

    public boolean switched(String name) {
        return Boolean.TRUE.equals(this.switches.get(name));
    }

    public void flip(String name, boolean on) {
        if (this.switches.containsKey(name)) {
            this.switches.put(name, on);
        }
        if (ЗА_МНОЙ.equals(name)) {
            this.заМнойМесто = null;
        }
    }

    public class_2338 заМнойМесто() {
        return this.заМнойМесто;
    }

    public long заМнойС() {
        return this.заМнойС;
    }

    public void заМнойОтсюда(class_2338 место, long с) {
        this.заМнойМесто = место;
        this.заМнойС = с;
    }

    private static String round(double raw) {
        return String.format(Locale.ROOT, "%.2f", raw);
    }

    public boolean ordered() {
        return this.ordered;
    }

    public int trip() {
        return this.trip;
    }

    public Tasks tasks() {
        return this.tasks;
    }

    public boolean hurrying() {
        return this.hurry;
    }

    public void hurry(boolean hurry) {
        this.hurry = hurry;
    }

    @Override
    protected boolean runsNow() {
        if (Tiredness.шагом(this) && !this.удирает) {
            return false;
        }
        if (this.ordered) {
            return super.runsNow();
        }
        if (this.удирает || this.догоняет) {
            return true;
        }
        return this.hurry && super.runsNow();
    }

    public void догоняет(boolean надо) {
        this.догоняет = надо;
    }

    public boolean удираетСейчас() {
        return this.удирает;
    }

    public void удирает(boolean надо) {
        this.удирает = надо;
    }

    public boolean бежитОтЗлого() {
        return this.бежитОтЗлого;
    }

    public void бежитОтЗлого(boolean надо) {
        if (надо && !this.бежитОтЗлого) {
            this.eyes().наБегу();
        }
        this.бежитОтЗлого = надо;
    }

    @Override
    protected boolean mayRunInstead() {
        if (Tiredness.шагом(this) && !this.удирает) {
            return false;
        }
        return this.ordered || this.hurry;
    }

    @Override
    public boolean sendTo(class_2338 destination, class_1657 owner) {
        if (owner != null && this.погиб) {
            return false;
        }
        if (owner != null && (Tiredness.безСил(this) || this.вОбмороке())) {
            McFriend.LOGGER.info("Боря: приказ не беру — сил нет");
            Remark.сказать(this, Lines.НЕ_ПОЙДУ, null);
            return false;
        }
        this.ordered = owner != null;
        this.digging = false;
        this.подСебя = false;
        this.подЗемлёйКопает = false;
        this.наверхЖдуС = -1L;
        ++this.trip;
        this.присел = false;
        return super.sendTo(destination, owner);
    }

    @Override
    public void stop() {
        super.stop();
        this.ordered = false;
        this.digging = false;
        this.подСебя = false;
        this.подЗемлёйКопает = false;
        this.наверхЖдуС = -1L;
        ++this.trip;
    }

    @Override
    protected void fled() {
        ++this.trip;
        this.присел = false;
    }

    public void method_5859(double x, double y, double z) {
        super.method_5859(x, y, z);
        this.держатьПослеПереноса();
    }

    public boolean method_48105(class_3218 мир, double x, double y, double z, Set<class_2709> как, float поворот, float наклон) {
        boolean вышло = super.method_48105(мир, x, y, z, как, поворот, наклон);
        this.держатьПослеПереноса();
        return вышло;
    }

    private void держатьПослеПереноса() {
        class_1937 class_19372 = this.method_37908();
        if (class_19372 instanceof class_3218) {
            class_3218 мир = (class_3218)class_19372;
            if (this.method_5805() && !this.method_31481()) {
                мир.method_8497(this.method_31476().field_9181, this.method_31476().field_9180);
                OwnLoading.держать(this);
            }
        }
    }

    public void целишьсяВ(class_2338 клетка) {
        this.целишьсяВ = клетка.method_10062();
        this.целишьсяКогда = this.method_37908().method_8510();
    }

    public class_2338 целишьсяВ() {
        return this.целишьсяВ;
    }

    public long целишьсяКогда() {
        return this.целишьсяКогда;
    }

    public void сломалРядом(class_2338 блок) {
        this.сломалГде = блок.method_10062();
        this.сломалКогда = this.method_37908().method_8510();
    }

    public class_2338 сломалГде() {
        return this.сломалГде;
    }

    public long сломалКогда() {
        return this.сломалКогда;
    }

    @Override
    protected boolean постоять(Move move) {
        return super.постоять(move) || this.вода.постоять(this, move) || this.стоитГлядя() || this.стоитНаЗвук();
    }

    public void стоятьНаЗвук(int тиков) {
        this.стоитНаЗвукДо = this.field_6012 + тиков;
    }

    private boolean стоитНаЗвук() {
        return this.field_6012 < this.стоитНаЗвукДо && this.method_24828() && !this.method_5799() && !this.method_6101();
    }

    @Override
    protected boolean hasWaterDoor() {
        return true;
    }

    @Override
    protected Danger злыеРядом() {
        if (!this.вПутиДомой()) {
            return Danger.NONE;
        }
        ArrayList<class_243> где = new ArrayList<class_243>();
        for (class_1308 м2 : this.method_37908().method_8390(class_1308.class, this.method_5829().method_1014(48.0), м -> м instanceof class_1569 && м.method_5805())) {
            boolean ударил;
            boolean bl = ударил = м2 == this.method_6065() && this.field_6012 - this.method_6117() <= 40;
            if (!this.враги.знает(м2) && м2.method_5968() != this && !ударил) continue;
            где.add(м2.method_19538());
        }
        return где.isEmpty() ? Danger.NONE : new Danger(List.copyOf(где));
    }

    @Override
    protected boolean объезжатьЗлых() {
        return this.tasks.current() instanceof HomeIdle;
    }

    @Override
    public Moves.Body body() {
        Moves.Digging копать;
        Moves.Body body = super.body();
        body = body.digging(body.digging().withShaft());
        if (this.подСебя) {
            Moves.Digging копать2;
            Moves.Digging digging = копать2 = this.ordered ? body.digging() : body.digging().only(Moves.Only.NATURE).own(this.постройка.блоки());
            if (this.копатьЗаБлоками && !this.ordered) {
                копать2 = копать2.чужое(this.твоёРядом());
            }
            Moves.Body последняя = body.digging(копать2.lastResort()).laying(Moves.Laying.NO);
            return this.ordered || this.вплавь ? последняя : последняя.afraidOfWater();
        }
        if (this.ordered) {
            return body;
        }
        Moves.Laying стелет = this.строить || this.подЗемлёйКопает ? body.laying().cautious() : Moves.Laying.NO;
        boolean вШахте = this.вШахтеКопает();
        Moves.Digging digging = this.подЗемлёйКопает || вШахте ? body.digging().only(this.естьКирка() ? Moves.Only.ANY : Moves.Only.МЯГКОЕ).own(this.постройка.блоки()).чужое(this.твоёРядом()) : (копать = body.digging().only(Moves.Only.NATURE).own(this.постройка.блоки()));
        if (this.копатьЗаБлоками) {
            копать = копать.чужое(this.твоёРядом());
        }
        Moves.Body сам = body.digging(this.digging || вШахте || this.выбираетсяНаружу() ? копать : копать.underfootOnly()).laying(стелет);
        Moves.Body итог = this.вплавь ? сам : сам.afraidOfWater();
        return итог.danger(this.злыеРядом());
    }

    public void вплавь(boolean можно) {
        this.вплавь = можно;
    }

    public void строить(boolean можно) {
        this.строить = можно;
    }

    public void строитьЕслиНет(boolean можно) {
        this.строитьЕслиНет = можно;
    }

    public void копатьЗаБлоками(boolean можно) {
        this.копатьЗаБлоками = можно;
    }

    private Set<class_2338> твоёРядом() {
        class_1937 class_19372 = this.method_37908();
        if (!(class_19372 instanceof class_3218)) {
            return Set.of();
        }
        class_3218 мир = (class_3218)class_19372;
        HashSet<class_2338> твоё = new HashSet<class_2338>();
        for (long к : Placed.of(мир).рядом(this.method_24515(), 72)) {
            твоё.add(class_2338.method_10092((long)к));
        }
        твоё.addAll(this.свояШахта().неКопать());
        return твоё;
    }

    public boolean естьЧемСтроить() {
        return this.howMany(class_1802.field_20412) + this.howMany(class_1802.field_8831) > 0;
    }

    @Override
    protected boolean стелитьВообще() {
        return !this.ordered || super.стелитьВообще();
    }

    @Override
    protected boolean кирпич(class_1799 stack) {
        return super.кирпич(stack) && (this.ordered || stack.method_31574(class_1802.field_20412) || stack.method_31574(class_1802.field_8831));
    }

    @Override
    protected int кирпичей(class_1799 found) {
        return this.ordered ? super.кирпичей(found) : this.howMany(class_1802.field_20412) + this.howMany(class_1802.field_8831);
    }

    @Override
    protected void положил(class_2338 cell) {
        if (!this.ordered) {
            this.постройка.положил(cell);
        }
    }

    public Постройка постройка() {
        return this.постройка;
    }

    public void вплавьДо(long до) {
        this.вплавьДо = до;
    }

    @Override
    protected boolean плывётПоДелу() {
        return this.method_37908().method_8510() < this.вплавьДо;
    }

    public void безЛопаты(boolean нельзя) {
        this.безЛопаты = нельзя;
    }

    public boolean подЗемлёйКопает() {
        return this.подЗемлёйКопает;
    }

    private boolean вШахтеКопает() {
        class_3218 мир;
        class_1937 class_19372;
        return !this.пешком && (class_19372 = this.method_37908()) instanceof class_3218 && Where.подЗемлёй(мир = (class_3218)class_19372, this.method_24515());
    }

    public void пешком(boolean только) {
        this.пешком = только;
    }

    private boolean подЗемлёйКопатьЕсть() {
        if (this.выбираетсяНаружу()) {
            return true;
        }
        Task дело = this.tasks().current();
        if (дело == null || дело instanceof ПоказываетРуду || дело instanceof Разглядывает || дело instanceof NothingToDo) {
            return false;
        }
        class_2338 цель = this.цельХода();
        return цель != null && this.method_37908().method_8604((double)цель.method_10263() + 0.5, (double)цель.method_10264(), (double)цель.method_10260() + 0.5, 8.0, кто -> !кто.method_7325() && кто.method_5805()) != null;
    }

    @Override
    protected boolean наверхБезКирки(class_2338 from) {
        class_1937 class_19372;
        if (this.естьКирка() || !((class_19372 = this.method_37908()) instanceof class_3218)) {
            return false;
        }
        class_3218 мир = (class_3218)class_19372;
        long сейчас = мир.method_8510();
        if (this.наверхЖдуС >= 0L && сейчас - this.наверхЖдуС > 600L) {
            return false;
        }
        int x = from.method_10263();
        int z = from.method_10260();
        мир.method_8497(x >> 4, z >> 4);
        class_2338 над = new class_2338(x, мир.method_8624(class_2902.class_2903.field_13203, x, z), z);
        if (Teleport.наверх(this, над)) {
            this.наверхЖдуС = -1L;
            McFriend.LOGGER.info("Боря: выбираюсь наверх, а кирки нет — камень рукой не ломаю: наверх над собой, в {}, дальше пешком", (Object)this.method_24515().method_23854());
            return true;
        }
        if (this.наверхЖдуС < 0L) {
            this.наверхЖдуС = сейчас;
            McFriend.LOGGER.info("Боря: выбираюсь наверх, а кирки нет — наверх перенестись не вышло (ты видишь или места нет): жду");
        }
        return true;
    }

    public boolean естьКирка() {
        if (BoryaEntity.кирка(this.method_6047()) || BoryaEntity.кирка(this.method_6079())) {
            return true;
        }
        for (int i = 0; i < this.bag().method_5439(); ++i) {
            if (!BoryaEntity.кирка(this.bag().method_5438(i))) continue;
            return true;
        }
        return false;
    }

    private static boolean кирка(class_1799 s) {
        return s.method_7909() instanceof class_1810 && !КиркаХозяйки.спрятана(s) && МешокБори.поСилам(s);
    }

    @Override
    protected boolean mustReach() {
        return this.подСебя;
    }

    @Override
    protected boolean послеПоследней() {
        if (!this.подСебя) {
            return false;
        }
        this.подСебя = false;
        if (this.обычныйПусто() || this.давноНеБлиже()) {
            return false;
        }
        if (this.обычныйИсчерпан()) {
            this.круговБезТолку = this.ближеТик() == this.кругБлижеТик ? this.круговБезТолку + 1 : 1;
            this.кругБлижеТик = this.ближеТик();
            if (this.круговБезТолку >= 2) {
                this.круговБезТолку = 0;
                McFriend.LOGGER.info("Боря: поиск обшарил всё, дороги нет и с копанием, второй круг подряд — сдаюсь сразу");
                return false;
            }
        } else {
            this.круговБезТолку = 0;
        }
        McFriend.LOGGER.info("Боря: последняя попытка пути до цели не дала — снова обычный поиск");
        return true;
    }

    @Override
    protected boolean tryHarder(String why) {
        class_3218 мирПодЗемлёй;
        class_1937 class_19372;
        if (this.пешком) {
            return false;
        }
        if (this.строитьЕслиНет && !this.строить && !this.подСебя) {
            this.строить = true;
            McFriend.LOGGER.info("Боря: {} — пешком к тебе не пройти, строю дорогу", (Object)why);
            return true;
        }
        if (!this.подЗемлёйКопает && !this.подСебя && (class_19372 = this.method_37908()) instanceof class_3218 && Where.подЗемлёй(мирПодЗемлёй = (class_3218)class_19372, this.method_24515()) && this.подЗемлёйКопатьЕсть()) {
            this.подЗемлёйКопает = true;
            this.digging = true;
            McFriend.LOGGER.info("Боря: {} — под землёй дороги нет: копаю {}, строю тем, что есть, твоё не трогаю", (Object)why, (Object)(this.естьКирка() ? "всё, кроме твоего" : "рукой (земля, песок, гравий)"));
            return true;
        }
        if (this.безЛопаты || this.подСебя) {
            return false;
        }
        if (this.ordered || this.digging) {
            this.подСебя = true;
            McFriend.LOGGER.info("Боря: {} — последняя попытка: копать под себя, без стройки", (Object)why);
            return true;
        }
        if (this.копатьЗаБлоками) {
            this.digging = true;
            McFriend.LOGGER.info("Боря: {} — иду за блоками: прокапываю природное, твоё не трогаю", (Object)why);
            return true;
        }
        if (!this.застрял()) {
            McFriend.LOGGER.info("Боря: {} — но я не застрял, копать не стану", (Object)why);
            return false;
        }
        this.digging = true;
        McFriend.LOGGER.info("Боря: {} — застрял, пробую ещё раз, с лопатой (только природное)", (Object)why);
        return true;
    }

    private boolean застрял() {
        class_1937 мир = this.method_37908();
        Spots.Columns колонны = Spots.of(мир);
        double рост = this.method_17682();
        ArrayDeque<class_2338> очередь = new ArrayDeque<class_2338>();
        HashSet<class_2338> были = new HashSet<class_2338>();
        очередь.add(this.method_24515());
        были.add(this.method_24515());
        int[][] стороны = new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        int[] высоты = new int[]{0, 1, -1, -2, -3};
        while (!очередь.isEmpty()) {
            class_2338 здесь = (class_2338)очередь.poll();
            block1: for (int[] с : стороны) {
                int z;
                int x = здесь.method_10263() + с[0];
                if (!колонны.loaded(x, z = здесь.method_10260() + с[1])) {
                    return false;
                }
                for (int dy : высоты) {
                    class_2338 туда = new class_2338(x, здесь.method_10264() + dy, z);
                    class_2680 там = мир.method_8320(туда);
                    if (Terrain.wet(там) || !Terrain.standable((class_1922)мир, туда, рост, там)) continue;
                    if (!были.add(туда)) continue block1;
                    if (были.size() >= 64) {
                        return false;
                    }
                    очередь.add(туда);
                    continue block1;
                }
            }
        }
        return true;
    }

    public void method_5650(class_1297.class_5529 reason) {
        if (!this.method_37908().field_9236) {
            OwnLoading.отпустить(this, reason);
            if (reason.method_31486()) {
                this.другойМир.отпустить(this);
            }
        }
        super.method_5650(reason);
        Panel.forget(this.method_5628());
    }

    @Override
    public void method_5749(class_2487 tag) {
        super.method_5749(tag);
        this.найдиЕды = tag.method_25928("НайдиЕды") ? tag.method_25926("НайдиЕды") : null;
        this.найдиЕдыС = tag.method_10537("НайдиЕдыС");
        this.найдиЕдыЗаМной = tag.method_10577("НайдиЕдыЗаМной");
        Цветок.убратьИзРуки(this);
        ДержитРыбу.убратьИзРуки(this);
        Получил.убратьИзРуки(this);
        this.цветы.load(tag);
        this.рыба.load(tag);
        this.meters.load(tag);
        this.усталость.load(tag);
        this.обморокСохранён = tag.method_10577("Обморок");
        this.погиб = tag.method_10577("Погиб");
        int проводы = tag.method_10550("Проводы");
        this.проводить = проводы >= 0 && проводы < Проводить.values().length ? Проводить.values()[проводы] : Проводить.НЕТ;
        this.отказалиПроводить = tag.method_10577("ПроводыОтказ");
        this.бросили = tag.method_10577("ПроводыБросили");
        this.замуровал = tag.method_10545("Замуровал") ? class_2338.method_10092((long)tag.method_10537("Замуровал")) : null;
        this.замуровалКто = tag.method_25928("ЗамуровалКто") ? tag.method_25926("ЗамуровалКто") : null;
        this.снаряжение.прочитать(tag);
        this.запасБлоков.прочитать(tag);
        this.запасДерева.прочитать(tag, this.method_37908().method_8510());
        this.запасЖелеза.прочитать(tag);
        this.роща.прочитать(tag, this.method_37908().method_8510());
        this.заМнойМесто = tag.method_10545("ЗаМнойМесто") ? class_2338.method_10092((long)tag.method_10537("ЗаМнойМесто")) : null;
        this.заМнойС = tag.method_10537("ЗаМнойС");
        this.разбудилиВ = tag.method_10545("РазбудилиВ") ? Math.min(tag.method_10537("РазбудилиВ"), this.method_37908().method_8510()) : -1L;
        this.разбудилиДоУтра = tag.method_10577("РазбудилиДоУтра");
        this.разбудилиБезСил = tag.method_10577("РазбудилиБезСил");
        this.обиделсяДо = tag.method_10545("ОбиделсяДо") ? Math.min(tag.method_10537("ОбиделсяДо"), this.method_37908().method_8510() + 1200L) : -1L;
        this.обидаЗаСтенуДо = tag.method_10577("ОбидаЗаСтену") ? this.обиделсяДо : -1L;
        this.ударовВоСне = tag.method_10550("УдаровВоСне");
        this.ударыВоСнеС = tag.method_10545("УдарыВоСнеС") ? Math.min(tag.method_10537("УдарыВоСнеС"), this.method_37908().method_8510()) : -1L;
        ArrayList<class_2338> нора = new ArrayList<class_2338>();
        for (long где : tag.method_10565("НораОткрыть")) {
            нора.add(class_2338.method_10092((long)где));
        }
        this.нораОткрыть = List.copyOf(нора);
        this.нораСтоя = tag.method_10577("НораСтоя") && !нора.isEmpty();
        ArrayList<class_2338> вход = new ArrayList<class_2338>();
        for (long где : tag.method_10565("НораВход")) {
            вход.add(class_2338.method_10092((long)где));
        }
        this.нораВход = нора.isEmpty() ? List.of() : List.copyOf(вход);
        this.notes.load(tag);
        this.diary.load(tag);
        this.дом.load(tag);
        this.кровать.load(tag);
        this.событияДома.load(tag, this.method_37908().method_8510());
        this.met.load(tag);
        this.said.load(tag, this.method_37908().method_8510());
        this.дрова = tag.method_10545("Дрова") ? Request.load(tag.method_10562("Дрова")) : null;
        this.инвентарь.load(tag.method_10562("Инвентарь"));
        this.уДома = tag.method_10577("УДома");
        this.домойПоКнопке = tag.method_10577("ДомойПоКнопке");
        this.домойРазошлись = tag.method_10577("ДомойРазошлись");
        this.поздороваться = tag.method_10577("Поздороваться");
        this.былРядом = tag.method_10577("БылРядом");
        this.заМнойДалеко = tag.method_10577("ЗаМнойДалеко");
        this.пешкомПослеСмерти = tag.method_10577("ПешкомПослеСмерти");
        this.твоихСмертей = tag.method_10545("ТвоихСмертей") ? tag.method_10550("ТвоихСмертей") : -1;
        this.шахта.load(tag);
        this.свояШахта.load(tag, this.method_37908().method_8510());
        this.разлука.load(tag);
        this.долгийБег.load(tag);
        this.подЗемлёй.load(tag);
        this.кирка.load(tag);
        this.постройки.load(tag);
        this.другойМир.load(tag);
        this.изЗаписи = true;
        this.голод.load(tag, this.method_37908().method_8510());
        this.постройка.load(tag);
        this.дуетсяНа = tag.method_25928("ДуетсяНа") ? tag.method_25926("ДуетсяНа") : null;
        this.дуетсяДо = tag.method_10545("ДуетсяДо") ? Math.min(tag.method_10537("ДуетсяДо"), this.method_37908().method_8510() + 1200L) : -1L;
        this.дроваОтказ = tag.method_10558("ДроваОтказ");
        if (tag.method_10545("Выключатели")) {
            class_2487 mine = tag.method_10562("Выключатели");
            for (String name : this.switches.keySet()) {
                if (!mine.method_10545(name)) continue;
                this.switches.put(name, mine.method_10577(name));
            }
        }
    }

    @Override
    public void method_5652(class_2487 tag) {
        super.method_5652(tag);
        this.цветы.save(tag);
        this.рыба.save(tag);
        this.meters.save(tag);
        this.усталость.save(tag);
        tag.method_10556("Обморок", this.вОбмороке() || this.обморокСохранён);
        tag.method_10556("Погиб", this.погиб);
        if (this.найдиЕды != null) {
            tag.method_25927("НайдиЕды", this.найдиЕды);
            tag.method_10544("НайдиЕдыС", this.найдиЕдыС);
            tag.method_10556("НайдиЕдыЗаМной", this.найдиЕдыЗаМной);
        }
        tag.method_10569("Проводы", this.проводить.ordinal());
        tag.method_10556("ПроводыОтказ", this.отказалиПроводить);
        tag.method_10556("ПроводыБросили", this.бросили);
        if (this.замуровал != null) {
            tag.method_10544("Замуровал", this.замуровал.method_10063());
        }
        if (this.замуровалКто != null) {
            tag.method_25927("ЗамуровалКто", this.замуровалКто);
        }
        this.снаряжение.сохранить(tag);
        this.запасБлоков.сохранить(tag);
        this.запасДерева.сохранить(tag);
        this.запасЖелеза.сохранить(tag);
        this.роща.сохранить(tag);
        if (this.заМнойМесто != null) {
            tag.method_10544("ЗаМнойМесто", this.заМнойМесто.method_10063());
        }
        tag.method_10544("ЗаМнойС", this.заМнойС);
        tag.method_10544("РазбудилиВ", this.разбудилиВ);
        tag.method_10556("РазбудилиДоУтра", this.разбудилиДоУтра);
        tag.method_10556("РазбудилиБезСил", this.разбудилиБезСил);
        tag.method_10544("ОбиделсяДо", this.обиделсяДо);
        tag.method_10556("ОбидаЗаСтену", this.обиделсяДо == this.обидаЗаСтенуДо);
        tag.method_10569("УдаровВоСне", this.ударовВоСне);
        tag.method_10544("УдарыВоСнеС", this.ударыВоСнеС);
        tag.method_10564("НораОткрыть", this.нораОткрыть.stream().mapToLong(class_2338::method_10063).toArray());
        tag.method_10556("НораСтоя", this.нораСтоя);
        tag.method_10564("НораВход", this.нораВход.stream().mapToLong(class_2338::method_10063).toArray());
        this.notes.save(tag);
        this.diary.save(tag);
        this.дом.save(tag);
        this.кровать.save(tag);
        this.событияДома.save(tag);
        this.met.save(tag);
        this.said.save(tag);
        if (this.дрова != null) {
            tag.method_10566("Дрова", (class_2520)this.дрова.save());
        }
        tag.method_10566("Инвентарь", (class_2520)this.инвентарь.save());
        tag.method_10556("УДома", this.уДома);
        tag.method_10556("ДомойПоКнопке", this.домойПоКнопке);
        tag.method_10556("ДомойРазошлись", this.домойРазошлись);
        tag.method_10556("Поздороваться", this.поздороваться);
        tag.method_10556("БылРядом", this.былРядом);
        tag.method_10556("ЗаМнойДалеко", this.заМнойДалеко);
        tag.method_10556("ПешкомПослеСмерти", this.пешкомПослеСмерти);
        tag.method_10569("ТвоихСмертей", this.твоихСмертей);
        this.шахта.save(tag);
        this.свояШахта.save(tag);
        this.разлука.save(tag);
        this.долгийБег.save(tag);
        this.подЗемлёй.save(tag);
        this.кирка.save(tag);
        this.постройки.save(tag);
        this.другойМир.save(tag);
        this.голод.save(tag);
        this.постройка.save(tag);
        if (this.дуетсяНа != null) {
            tag.method_25927("ДуетсяНа", this.дуетсяНа);
            tag.method_10544("ДуетсяДо", this.дуетсяДо);
        }
        tag.method_10582("ДроваОтказ", this.дроваОтказ);
        class_2487 mine = new class_2487();
        for (Map.Entry<String, Boolean> one : this.switches.entrySet()) {
            mine.method_10556(one.getKey(), one.getValue().booleanValue());
        }
        tag.method_10566("Выключатели", (class_2520)mine);
    }

    private static /* synthetic */ boolean lambda$уДомаПроверить$13(class_1657 п) {
        return !п.method_5805() && !п.method_7325();
    }

    private static /* synthetic */ boolean lambda$уДомаПроверить$12(class_1297 кто) {
        return class_1301.field_6155.test(кто) && кто.method_5805();
    }

    static {
        Diary.класс(СКАЗАЛ, Diary.Класс.ТЫ_И_ОН);
        Diary.класс(СКАЗАЛ_ЗВЕРЮ_ИГРОКА, Diary.Класс.ТЫ_И_ОН);
        Diary.класс(СКАЗАЛ_ЗВЕРЮ, Diary.Класс.ВПЕЧАТЛЕНИЯ);
        Diary.класс(СКАЗАЛ_ПРО_НЕБО, Diary.Класс.ВПЕЧАТЛЕНИЯ);
        Diary.класс(БРОСИЛ_РАЗГОВОР, Diary.Класс.ОПАСНОСТЬ);
        Diary.класс(СКАЗАЛ_ПРО_ГРОХОТ, Diary.Класс.ОПАСНОСТЬ);
        Diary.класс(ВЗДРОГНУЛ, Diary.Класс.ОПАСНОСТЬ);
        Diary.класс(ДИНАМИТ_ИГРОКА, Diary.Класс.ТЫ_И_ОН);
        Diary.класс(ПОГИБ, Diary.Класс.ОПАСНОСТЬ);
        УДАР_НЕ_СБИВАЕТ_ДОМОЙ = true;
    }

    public static enum Проводить {
        НЕТ,
        ПРОСИТ,
        ПРОВОЖАЮТ;

    }

    public record Подобрал(class_1799 что, class_1657 от, long когда, long брошено) {
    }

    public record Хочет(Predicate<class_1542> что, long до) {
    }
}

