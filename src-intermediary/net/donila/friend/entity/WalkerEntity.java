/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.entity;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.function.Predicate;
import net.donila.friend.McFriend;
import net.donila.friend.debug.RouteReport;
import net.donila.friend.debug.TickMeter;
import net.donila.friend.diary.Where;
import net.donila.friend.drop.Drops;
import net.donila.friend.entity.BoryaEntity;
import net.donila.friend.entity.Hop;
import net.donila.friend.entity.ModEntities;
import net.donila.friend.entity.Steering;
import net.donila.friend.entity.МешокБори;
import net.donila.friend.item.КиркаХозяйки;
import net.donila.friend.mind.Settings;
import net.donila.friend.move.Breaking;
import net.donila.friend.move.Campfires;
import net.donila.friend.move.Danger;
import net.donila.friend.move.Escape;
import net.donila.friend.move.Flood;
import net.donila.friend.move.Hazard;
import net.donila.friend.move.Heat;
import net.donila.friend.move.Move;
import net.donila.friend.move.Moves;
import net.donila.friend.move.Route;
import net.donila.friend.move.Router;
import net.donila.friend.move.Snapshot;
import net.donila.friend.move.Surface;
import net.donila.friend.move.Terrain;
import net.donila.friend.move.Thinker;
import net.donila.friend.move.Tools;
import net.donila.friend.task.Кирка;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.class_1263;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1277;
import net.minecraft.class_1282;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1304;
import net.minecraft.class_1308;
import net.minecraft.class_1309;
import net.minecraft.class_1314;
import net.minecraft.class_1324;
import net.minecraft.class_1335;
import net.minecraft.class_1540;
import net.minecraft.class_1569;
import net.minecraft.class_1657;
import net.minecraft.class_1661;
import net.minecraft.class_1703;
import net.minecraft.class_1707;
import net.minecraft.class_1747;
import net.minecraft.class_1750;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1838;
import net.minecraft.class_1922;
import net.minecraft.class_1937;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2269;
import net.minecraft.class_2323;
import net.minecraft.class_2338;
import net.minecraft.class_2349;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_2382;
import net.minecraft.class_2388;
import net.minecraft.class_2394;
import net.minecraft.class_2398;
import net.minecraft.class_2401;
import net.minecraft.class_243;
import net.minecraft.class_2487;
import net.minecraft.class_2498;
import net.minecraft.class_2499;
import net.minecraft.class_2520;
import net.minecraft.class_2560;
import net.minecraft.class_2561;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2756;
import net.minecraft.class_2769;
import net.minecraft.class_2902;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_3481;
import net.minecraft.class_3486;
import net.minecraft.class_3489;
import net.minecraft.class_3532;
import net.minecraft.class_3610;
import net.minecraft.class_3611;
import net.minecraft.class_3726;
import net.minecraft.class_3830;
import net.minecraft.class_3908;
import net.minecraft.class_3917;
import net.minecraft.class_3965;
import net.minecraft.class_4048;
import net.minecraft.class_4050;
import net.minecraft.class_5132;
import net.minecraft.class_5134;
import net.minecraft.class_5635;
import net.minecraft.class_6862;
import net.minecraft.class_7225;
import net.minecraft.class_8710;

public class WalkerEntity
extends class_1314 {
    private static final double SPEED_FACTOR = 2.158;
    public static final double SPRINT_FACTOR = 1.3;
    public static final double RUN_SPEED = 0.3606;
    public static final double DEFAULT_SPEED = 0.27738461538461534;
    public static final double WALK_SPEED = 0.3163;
    private boolean running;
    private static final double ARRIVED = 0.45;
    private static final int STUCK_TICKS = 40;
    private static final double BRAKE_FROM = 0.9;
    private static final double MIN_APPROACH = 0.5;
    private static final double ASCEND_REACH = 1.4;
    private static final double STILL_BELOW = 0.3;
    private static final int SEARCH_COOLDOWN = 10;
    private static final int MAX_FRUITLESS = 3;
    private static final int MAX_FRUITLESS_AIMED = 12;
    private class_2338 goal;
    private class_2338 выходНаверх;
    private boolean выходИщу;
    private boolean наверхПоход;
    private boolean наверхЗаказ;
    private boolean выходаНет;
    private Route route = Route.NONE;
    private int step;
    private int stuck;
    private class_2338 opened;
    private boolean закрыватьЗаСобой;
    private boolean дверьДела;
    private class_2338 toPress;
    private int turning;
    private static final int TURN_TICKS = 6;
    private double closest;
    private int fruitless;
    private int sinceSearch;
    private static final double SUNK = 0.3;
    private static final float TILT_EASE = 0.25f;
    public static boolean tracing;
    private int traced;
    private class_2338 digging;
    private double digProgress;
    private int sinceSwing;
    private final List<class_2338> breaking = new ArrayList<class_2338>(4);
    private int sinceReport;
    public static final double STEP_HEIGHT = 0.6;
    private final class_1277 bag = this instanceof BoryaEntity ? new МешокБори() : new class_1277(27);
    private static final int BAG_SLOTS = 27;
    private boolean held;
    private Mode mode = Mode.FULL;
    private boolean кЦелиЗаказ;
    private boolean наверхКЦели;
    private boolean точно;
    private int ногиВелиТик = Integer.MIN_VALUE;
    private final Счёт счёт = new Счёт();
    private int копалДеломВ = -100;
    private static final double RUN_FROM = 10.0;
    private static final double DETOUR_LIMIT = 2.0;
    private long ближеТик;
    private boolean обычныйПусто;
    protected static final long ДОЛГО_НЕ_БЛИЖЕ = 3600L;
    private boolean обычныйИсчерпан;
    private boolean стартОтНог;
    private boolean наверхПотом;
    public static volatile boolean ПОСЛЕ_ПЕРЕНОСА_ИДЁТ;
    private class_2338 standInSaid;
    private int задержкаПоиска;
    private int ответНеРаньше;
    private int rejoinAt = -1;
    private Move missed;
    private final Map<Router.Leap, Tally> failures = new HashMap<Router.Leap, Tally>();
    private static final int FAILS_TO_BAN = 3;
    private static final long BAN_TICKS = 1200L;
    private static final double REJOIN_REACH = 8.0;
    private static final int СДВИНУЛО_ХОДОВ = 8;
    private Thinker thinking;
    private boolean thinkingRun;
    private String thinkingWhy = "";
    private boolean thinkingTrial;
    private boolean thinkingKeep;
    private class_2338 thinkingFrom;
    private class_2338 thinkingGoal;
    private Route next = Route.NONE;
    private static final double AIM_MS = 300.0;
    private static final int AIM_TICKS = 2;
    private static final int REFRESH_LOG_EVERY = 20;
    private int quietRefresh;
    private static final double AHEAD_MS = 2000.0;
    private UUID orderedBy;
    private float searchMillis;
    private int searchCells;
    private int searchesTotal;
    private double searchMillisTotal;
    private int ждуЗапасС = -1;
    private static final int ЖДУ_ЗАПАС = 10;
    private int грёбТик = -1000;
    private static final int SWIM_DEPTH = 2;
    private boolean wasAfloat;
    private float swimPitch;
    private class_2338 закрытьИз;
    private int отходитТиков;
    private class_243 отходитКуда;
    private static final int ОТХОДИТЬ = 20;
    private static final double ОТОШЁЛ = 1.3;
    private static final double ДВЕРЬ_ЗАБЫТЬ = 8.0;
    private String ярлык = "";
    private int выбираюсь;
    private int полегку;
    private class_2338 выход;
    private long некудаКогда = -1000L;
    private int пережидаю = -1;
    private static final int ПЕРЕЖДАТЬ = 40;
    private static final int ПОЛЕГКУ = 30;
    private static final int ПОЛЕГКУ_ВЯЗКО = 100;
    private static final int SWING_TICKS = 6;
    private static final double REACH = 3.2;
    private boolean laying;
    private int layRest;
    private static final double ТОНКО = 0.3;
    private static final double СНЕСЛО = 1.3;
    private static final double МЕЛКО_ГАЗ = 0.57;
    private static final double DUCK_ROOM = 0.05;
    private static final double DUCK_SPEED = 0.08;
    public static final Map<UUID, Predicate<Move>> постоятьНаСтенде;
    private boolean стоитСейчас;
    private int стоялТиков;
    private static final double SLIPPERY = 0.61;
    private static final int GLIDE_LOOK = 8;
    private static final double GLIDE_REACH = 5.0;
    private static final double SHARP_TURN = 60.0;
    private static final double SOFT_TURN = 25.0;
    private static final double SHARP_SPEED = 0.03;
    private static final double SOFT_SPEED = 0.1;
    private static final int HEAT_EVERY = 4;
    private static final int HEAT_AHEAD = 6;
    private static final int HEAT_REPLAN = 20;
    private Heat heat = Heat.NONE;
    private int heatAge = 4;
    private boolean fleeing;
    private class_2338 resumeGoal;
    private UUID resumeOwner;
    private long heatReplanAt = -1000000L;
    private class_2338 heatReplanCell;
    private boolean heatSameSaid;
    private static final int HEAT_SAME = 200;
    public static int обходовОгня;
    private long nowhereAt = -1000000L;
    private Flood flood = Flood.NONE;
    private int floodAge = 4;
    private static final int БЕРЕГ_БЛОКОВ = 40;
    private static final int БЕРЕГ_КЛЕТОК = 6000;
    private long берегИскатьВ;
    private static final double ИЗ_ВОДЫ_ОТ_ЗЛЫХ = 8.0;
    public static volatile int СПОСОБ_ЗЛЫЕ;
    private static final double ТРЕВОГА = 10.0;
    private static final double ОТБЕГ_БЛИЖЕ = 10.0;
    private static final double ВПЛОТНУЮ_6 = 6.0;
    private static final int ЗАПАС_ХОДОВ = 3;
    private static final double РЕЗАТЬ_НЕ_БЛИЖЕ = 14.0;
    private double злойДо = Double.MAX_VALUE;
    private int злойДоТик = -1000000;
    private static final int УГРОЗА_КАЖДЫЕ = 5;
    private static final double КРУГ_ВЫХОД = 20.0;
    private static final double ВПЛОТНУЮ = 8.0;
    private static final int ОТБЕГ_ДО = 22;
    private static final int ОТБЕГ_БЛОКОВ = 26;
    private static final int ОТБЕГ_КЛЕТОК = 2500;
    private static final int ОБЪЕЗД_НЕ_ЧАЩЕ = 10;
    private static final int ОБЪЕЗД_У_ЦЕЛИ_НЕ_ЧАЩЕ = 60;
    private static final int ОТБЕГ_НЕ_ЧАЩЕ = 20;
    private boolean объездИдёт;
    private boolean объездДоСвоей;
    private List<Move> объездХвост = List.of();
    private boolean объездДошёлБы;
    private long объездВ = -1000000L;
    private long отбегВ = -1000000L;
    private boolean сменаНаХоду;
    private List<Move> своя = List.of();
    private boolean свояДошла;
    private boolean ждуСвою;
    public int объездов;
    public int отбегов;
    private static final double JUMP_VELOCITY = 0.42;
    private static final double STRAIGHT_ON = 0.7;
    private static final double MIN_LEAP = 0.15;
    private static final int MAX_AIR = 40;
    private static final double ALIGN = 0.15;
    private static final double CENTER_PULL = 0.5;
    private static final double CENTER_PACE = 0.2;
    private static final double FOOTHOLD = 0.1;
    private static final double LEAP_MARGIN = 0.9;
    private boolean leaping;
    private int airTicks;
    private boolean leftGround;
    private boolean crashed;
    private double launchSpeed;
    private boolean braking;
    private double leapX;
    private double leapZ;
    private class_2338 пузырь;
    private static final int ВОЗДУХ_ДОЛЯ = 3;
    private static final double ВНИЗ_ЗА_ТИК = 0.19;
    private static final double ВВЕРХ_ЗА_ТИК = 0.15;
    private static final int МАРШРУТ_ВПЕРЁД = 40;
    private static final int ХОД_ТИКОВ = 10;
    private static final int ВОЗДУХ_ЗАПАС = 30;
    private static final int ВОЗДУХ_ПОЛОСА = 20;
    private static final int ВОДА_ДАЛЬ = 64;
    private static final int НЕ_ДОПЛЫТЬ = 1000000;
    private static final int УПЁРСЯ_ТИКОВ = 20;
    private static final int УПЁРСЯ_ЖДАТЬ = 200;
    private boolean ныряю;
    private static final double ГЛАЗА_ПОД_ДВЕРЬЮ = 1.9;
    private int пузырьМокро;
    private static final int ПУЗЫРЬ_МОКРО = 20;
    private boolean доПолного;
    private double всплылY;
    private int всплылТиков;
    private long вверхЗакрыто;
    private final ArrayDeque<class_2338> своиДвери = new ArrayDeque();
    private class_2338 шахтаГде;
    private int шахтаШаг;
    private int шахтаПауза;

    public static double ticksPerBlock(double attribute) {
        return attribute < 1.0E-6 ? Double.MAX_VALUE : 1.0 / (2.158 * attribute * attribute);
    }

    public void закрыватьЗаСобой(boolean надо) {
        this.закрыватьЗаСобой = надо;
    }

    public WalkerEntity(class_1299<? extends WalkerEntity> type, class_1937 level) {
        super(type, level);
        this.field_6207 = new Steering((class_1308)this);
        this.field_6204 = new Hop((class_1308)this);
    }

    public static class_5132.class_5133 createAttributes() {
        return class_1314.method_26828().method_26868(class_5134.field_23716, 20.0).method_26868(class_5134.field_23719, 0.27738461538461534).method_26868(class_5134.field_47761, 0.6).method_26867(class_5134.field_51581).method_26867(class_5134.field_49076);
    }

    protected void method_5959() {
        this.method_5942().method_6354(true);
    }

    public void method_5749(class_2487 tag) {
        super.method_5749(tag);
        this.applyDefaultSpeed();
        this.readBag(tag);
        if (tag.method_10545("Режим")) {
            this.mode = tag.method_10577("Режим") ? Mode.DIRECTION : Mode.FULL;
        }
    }

    public void method_5652(class_2487 tag) {
        super.method_5652(tag);
        this.writeBag(tag);
        tag.method_10556("Режим", this.mode == Mode.DIRECTION);
    }

    public class_1263 bag() {
        return this.bag;
    }

    public int howMany(class_1792 what) {
        int found = this.method_6047().method_31574(what) ? this.method_6047().method_7947() : 0;
        for (int slot = 0; slot < this.bag.method_5439(); ++slot) {
            class_1799 stack = this.bag.method_5438(slot);
            if (!stack.method_31574(what)) continue;
            found += stack.method_7947();
        }
        return found;
    }

    public class_1799 stow(class_1799 stack) {
        return this.bag.method_5491(stack);
    }

    private void writeBag(class_2487 tag) {
        class_2499 list = new class_2499();
        for (int slot = 0; slot < this.bag.method_5439(); ++slot) {
            class_1799 stack = this.bag.method_5438(slot);
            if (stack.method_7960()) continue;
            class_2487 one = new class_2487();
            one.method_10567("Место", (byte)slot);
            list.add((Object)stack.method_57376((class_7225.class_7874)this.method_56673(), (class_2520)one));
        }
        tag.method_10566("Мешок", (class_2520)list);
    }

    private void readBag(class_2487 tag) {
        this.bag.method_5448();
        class_2499 list = tag.method_10554("Мешок", 10);
        for (int i = 0; i < list.size(); ++i) {
            class_2487 one = list.method_10602(i);
            int slot = one.method_10571("Место") & 0xFF;
            if (slot >= this.bag.method_5439()) continue;
            class_1799.method_57360((class_7225.class_7874)this.method_56673(), (class_2520)one).ifPresent(stack -> this.bag.method_5447(slot, stack));
        }
    }

    private void openBag(class_1657 player) {
        if (!(player instanceof class_3222)) {
            return;
        }
        player.method_17355(new class_3908(){

            public class_2561 method_5476() {
                return class_2561.method_43470((String)"Мешок Ходока");
            }

            public class_1703 createMenu(int id, class_1661 theirs, class_1657 who) {
                return new class_1707(class_3917.field_17326, id, theirs, (class_1263)WalkerEntity.this.bag, 3){

                    public void method_7595(class_1657 who) {
                        super.method_7595(who);
                        if (WalkerEntity.this.goal != null) {
                            McFriend.LOGGER.info(WalkerEntity.this.ярлык() + "Ходок: в мешке что-то поменяли — пересчитываю");
                            WalkerEntity.this.replan();
                        }
                    }
                };
            }
        });
    }

    protected boolean тихоИдёт() {
        return false;
    }

    public void applyDefaultSpeed() {
        this.applySpeed(true);
    }

    private void applySpeed(boolean loud) {
        double effective;
        boolean run = this.running && !this.held && !this.тихоИдёт();
        this.method_5728(run);
        double base = run ? 0.27738461538461534 : 0.3163;
        class_1324 attribute = this.method_5996(class_5134.field_23719);
        if (attribute == null) {
            return;
        }
        if (Math.abs(attribute.method_6201() - base) < 1.0E-6) {
            return;
        }
        double d = effective = run ? 0.3606 : 0.3163;
        if (loud) {
            McFriend.LOGGER.info(this.ярлык() + "Ходок: {} — база {}, действует {}, {} бл/тик, {} тиков на блок", new Object[]{run ? "БЕГОМ" : "ШАГОМ", String.format("%.4f", base), String.format("%.4f", effective), String.format("%.4f", 1.0 / WalkerEntity.ticksPerBlock(effective)), String.format("%.2f", WalkerEntity.ticksPerBlock(effective))});
        }
        attribute.method_6192(base);
    }

    private void hold(Move move) {
        Move next = this.step + 1 < this.route.size() ? this.route.move(this.step + 1) : null;
        boolean runUp = WalkerEntity.leaps(move) || WalkerEntity.leaps(next);
        this.hold(!runUp && (WalkerEntity.tricky(move) || WalkerEntity.tricky(next) || this.icy(move) || this.icy(next)));
    }

    private boolean icy(Move move) {
        return move != null && (this.slippery(move.from()) || this.slippery(move.to()));
    }

    private boolean slippery(class_2338 feet) {
        return Terrain.slippery((class_1922)this.method_37908(), feet);
    }

    private void hold(boolean want) {
        if (this.held == want) {
            return;
        }
        this.held = want;
        this.applySpeed(false);
    }

    private static boolean tricky(Move move) {
        if (move == null) {
            return false;
        }
        return switch (move.kind()) {
            case Move.Kind.JUMP, Move.Kind.DROP -> false;
            case Move.Kind.ASCEND, Move.Kind.DIG, Move.Kind.BRIDGE, Move.Kind.PILLAR, Move.Kind.STEP_OUT, Move.Kind.DRY_SHAFT -> true;
            default -> !move.breaks().isEmpty();
        };
    }

    private static boolean leaps(Move move) {
        return move != null && (move.kind() == Move.Kind.JUMP || move.kind() == Move.Kind.DROP);
    }

    public boolean method_5974(double distance) {
        return false;
    }

    public Mode mode() {
        return this.mode;
    }

    public Mode flipMode() {
        Mode mode = this.mode = this.mode == Mode.FULL ? Mode.DIRECTION : Mode.FULL;
        if (this.goal != null) {
            this.replan();
        }
        return this.mode;
    }

    public boolean sendTo(class_2338 destination) {
        return this.sendTo(destination, null);
    }

    public boolean sendTo(class_2338 destination, class_1657 owner) {
        if (!this.method_37908().field_9236 && !this.точно) {
            destination = Terrain.footing((class_1922)this.method_37908(), destination, this.body().height());
        }
        if (owner == null && !this.method_37908().field_9236) {
            destination = this.cooler(destination);
        }
        this.goal = destination;
        this.выходНаверх = null;
        this.выходаНет = false;
        this.наверхПоход = this.наверхЗаказ;
        this.наверхКЦели = this.кЦелиЗаказ;
        this.closest = Double.MAX_VALUE;
        this.fruitless = 0;
        this.ближеТик = this.method_37908().method_8510();
        this.обычныйПусто = false;
        this.sinceSearch = 10;
        this.orderedBy = owner == null ? null : owner.method_5667();
        return this.replan();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean выбратьсяНаверх() {
        class_2338 тут = this.method_24515();
        class_1937 level = this.method_37908();
        class_2338 верх = new class_2338(тут.method_10263(), level.method_8624(class_2902.class_2903.field_13203, тут.method_10263(), тут.method_10260()), тут.method_10260());
        this.наверхЗаказ = true;
        try {
            if (!WalkerEntity.подЗемлёй(level, тут) && !WalkerEntity.выбрался(level, тут)) {
                int край = Integer.MAX_VALUE;
                for (class_2350 d : class_2350.class_2353.field_11062) {
                    class_2338 к = тут.method_10093(d);
                    край = Math.min(край, level.method_8624(class_2902.class_2903.field_13203, к.method_10263(), к.method_10260()));
                }
                boolean bl = this.sendToExact(new class_2338(тут.method_10263(), край, тут.method_10260()));
                return bl;
            }
            boolean bl = this.sendTo(верх);
            return bl;
        }
        finally {
            this.наверхЗаказ = false;
        }
    }

    public boolean выбратьсяНаверх(class_2338 край) {
        this.наверхЗаказ = true;
        this.кЦелиЗаказ = true;
        try {
            boolean bl = this.sendTo(край);
            return bl;
        }
        finally {
            this.наверхЗаказ = false;
            this.кЦелиЗаказ = false;
        }
    }

    public boolean перецелиться(class_2338 destination, boolean точно) {
        if (this.method_37908().field_9236 || this.goal == null || this.выбираюсь > 0 || this.fleeing || this.наверхПоход) {
            return false;
        }
        class_2338 куда = точно ? destination : Terrain.footing((class_1922)this.method_37908(), destination, this.body().height());
        куда = this.cooler(куда);
        class_2338 тут = this.method_24515();
        long dx = тут.method_10263() - куда.method_10263();
        long dz = тут.method_10260() - куда.method_10260();
        if (this.выходНаверх != null && dx * dx + dz * dz > 40000L && this.подЗемлёй(тут)) {
            this.goal = куда;
            return true;
        }
        if (this.thinking != null && (this.route.isEmpty() || this.step >= this.route.size())) {
            this.goal = куда;
            this.closest = Double.MAX_VALUE;
            this.fruitless = 0;
            this.ближеТик = this.method_37908().method_8510();
            return true;
        }
        if (this.route.isEmpty() || this.step >= this.route.size()) {
            return false;
        }
        if (!this.route.reached() && !this.route.exhausted()) {
            this.goal = куда;
            this.closest = Double.MAX_VALUE;
            this.fruitless = 0;
            this.ближеТик = this.method_37908().method_8510();
            return true;
        }
        this.goal = куда;
        this.выходНаверх = null;
        this.выходаНет = false;
        this.closest = Double.MAX_VALUE;
        this.fruitless = 0;
        this.ближеТик = this.method_37908().method_8510();
        this.next = Route.NONE;
        int по = this.step + 1;
        this.route = new Route(List.copyOf(this.route.moves().subList(0, Math.min(по, this.route.size()))), false, this.route.visited(), false, this.route.clipped());
        McFriend.LOGGER.info(this.ярлык() + "Ходок: перецелился на ходу — {}, доделываю ход {} из {}, новую дорогу считаю от {}", new Object[]{куда.method_23854(), this.step + 1, this.route.size(), this.route.target(this.route.size() - 1).method_23854()});
        this.begin(this.runsNow(), "перецелился", false, true);
        return true;
    }

    public boolean sendToExact(class_2338 destination) {
        this.точно = true;
        try {
            boolean bl = this.sendTo(destination, null);
            return bl;
        }
        finally {
            this.точно = false;
        }
    }

    public void ходом(float вперёд, float вбок, double скорость) {
        class_1335 class_13352 = this.field_6207;
        if (class_13352 instanceof Steering) {
            Steering руль = (Steering)class_13352;
            руль.ходом(вперёд, вбок, скорость);
        }
    }

    public void stop() {
        this.goal = null;
        this.выходНаверх = null;
        this.наверхПоход = false;
        this.наверхКЦели = false;
        this.leaping = false;
        this.stopDigging();
        if (this.thinking != null) {
            this.thinking.drop();
            this.thinking = null;
        }
        this.rejoinAt = -1;
        this.сменуДорогиСбросить();
        this.next = Route.NONE;
        this.ждуЗапасС = -1;
        this.route = Route.NONE;
        this.step = 0;
        this.method_5942().method_6340();
        this.running = false;
        this.applyDefaultSpeed();
    }

    public Route getRoute() {
        return this.route;
    }

    public boolean ищетДорогу() {
        return this.thinking != null;
    }

    public class_2338 цельХода() {
        return this.goal;
    }

    public boolean вПрыжке() {
        return this.leaping;
    }

    public int тиковВВоздухе() {
        return this.airTicks;
    }

    public int ходМаршрута() {
        return this.step;
    }

    public boolean бегом() {
        return this.running;
    }

    public boolean ногиВедутТело() {
        return this.ногиВелиТик >= this.field_6012 - 1;
    }

    protected void дорогиНет(class_2338 куда) {
    }

    public Счёт счёт() {
        return this.счёт;
    }

    public boolean копаетСейчас() {
        return !this.breaking.isEmpty() || this.field_6012 - this.копалДеломВ <= 1;
    }

    public void копаетДелом() {
        this.копалДеломВ = this.field_6012;
    }

    public boolean кладётСейчас() {
        return this.laying;
    }

    public int getStep() {
        return this.step;
    }

    public static Moves.Body defaultBody() {
        return WalkerEntity.defaultBody(false);
    }

    public static Moves.Body defaultBody(boolean run) {
        double attribute = run ? 0.3606 : 0.3163;
        class_4048 size = ModEntities.WALKER.method_18386();
        Moves.Body тело = new Moves.Body(WalkerEntity.ticksPerBlock(attribute), 0.6, size.comp_2186(), false, size.comp_2185(), run ? 1.1385 : 0.818).honestly();
        return run ? тело.hopping() : тело;
    }

    public Moves.Body body(boolean run) {
        return this.body(run ? 0.3606 : 0.3163, run);
    }

    private Moves.Body body(double attribute, boolean run) {
        Moves.Body тело = new Moves.Body(WalkerEntity.ticksPerBlock(attribute), this.method_45325(class_5134.field_47761), this.method_17682(), true, this.method_17681(), run ? 1.1385 : 0.818).honestly().digging(this.digs()).laying(this.bricks());
        return run ? тело.hopping() : тело;
    }

    private Moves.Laying bricks() {
        if (!this.стелитьВообще()) {
            return Moves.Laying.NO;
        }
        class_1799 found = this.brick();
        if (found.method_7960()) {
            return Moves.Laying.NO;
        }
        return new Moves.Laying(true, found, ((class_1747)found.method_7909()).method_7711().method_9564(), this.кирпичей(found));
    }

    protected boolean стелитьВообще() {
        return Settings.get().lay;
    }

    protected boolean кирпич(class_1799 stack) {
        return Moves.canLayWith(stack);
    }

    protected int кирпичей(class_1799 found) {
        return this.howMany(found.method_7909());
    }

    protected void положил(class_2338 cell) {
    }

    public void инструментДля(class_2680 state) {
        this.takeBestFor(state);
    }

    public void подобрать(class_2338 cell) {
        this.pickUp(cell);
    }

    private class_1799 brick() {
        if (this.кирпич(this.method_6047())) {
            return this.method_6047();
        }
        class_1277 object = this.bag;
        if (object instanceof МешокБори) {
            BoryaEntity боря;
            МешокБори мешок = (МешокБори)object;
            WalkerEntity walkerEntity = this;
            if (!(walkerEntity instanceof BoryaEntity) || !(боря = (BoryaEntity)walkerEntity).ordered()) {
                мешок.дополнитьБлоки();
                for (int slot : МешокБори.БЛОКИ) {
                    if (!this.кирпич(this.bag.method_5438(slot))) continue;
                    return this.bag.method_5438(slot);
                }
                return class_1799.field_8037;
            }
        }
        for (int slot = 0; slot < this.bag.method_5439(); ++slot) {
            class_1799 stack = this.bag.method_5438(slot);
            if (!this.кирпич(stack)) continue;
            return stack;
        }
        return class_1799.field_8037;
    }

    private Moves.Digging digs() {
        double efficiency = Breaking.mining((class_1309)this);
        class_1799 hand = this.method_6047();
        return new Moves.Digging(true, hand, efficiency, Breaking.haste((class_1309)this), Tools.of(hand, (class_1263)this.bag, efficiency, s -> !this.неПоСилам((class_1799)s)));
    }

    private boolean неПоСилам(class_1799 s) {
        WalkerEntity walkerEntity = this;
        if (!(walkerEntity instanceof BoryaEntity)) {
            return false;
        }
        BoryaEntity боря = (BoryaEntity)walkerEntity;
        return МешокБори.лопатаНеПоСилам(s) || КиркаХозяйки.спрятана(s) || s.method_31573(class_3489.field_42614) && (!МешокБори.поСилам(s) || !КиркаХозяйки.она(s) && Кирка.хозяйкинаВДеле(боря));
    }

    private void takeBestFor(class_2680 state) {
        double efficiency = Breaking.mining((class_1309)this);
        class_1799 held = this.method_6047();
        boolean heldBanned = this.неПоСилам(held);
        double cheapest = Breaking.perHardness(state, heldBanned ? class_1799.field_8037 : held, efficiency, 1.0, true);
        boolean добыча = Breaking.сДобычей(state, heldBanned ? class_1799.field_8037 : held);
        int take = -1;
        for (int slot = 0; slot < this.bag.method_5439(); ++slot) {
            class_1799 stack = this.bag.method_5438(slot);
            if (stack.method_7960() || this.неПоСилам(stack)) continue;
            double price = Breaking.perHardness(state, stack, efficiency, 1.0, true);
            boolean сДобычей = Breaking.сДобычей(state, stack);
            if (!Breaking.лучшеДляДобычи(сДобычей, price, добыча, cheapest)) continue;
            cheapest = price;
            take = slot;
            добыча = сДобычей;
        }
        if (take < 0) {
            if (heldBanned) {
                this.method_6122(class_1268.field_5808, this.bag.method_5491(held));
            }
            return;
        }
        class_1799 tool = this.bag.method_5438(take);
        this.bag.method_5447(take, held);
        this.method_6122(class_1268.field_5808, tool);
        this.method_5946(class_1304.field_6173, 2.0f);
        McFriend.LOGGER.info(this.ярлык() + "Ходок: беру {} под {}", (Object)tool.method_7964().getString(), (Object)state.method_26204().method_9518().getString());
    }

    protected void method_6099(class_3218 level, class_1282 cause, boolean playerKill) {
        super.method_6099(level, cause, playerKill);
        for (int slot = 0; slot < this.bag.method_5439(); ++slot) {
            class_1799 stack = this.bag.method_5438(slot);
            if (stack.method_7960()) continue;
            this.method_5775(stack);
        }
        this.bag.method_5448();
    }

    private void pickUp(class_2338 cell) {
        Drops.gather((class_1309)this, new class_238(cell).method_1014(0.5), this::stow, лежит -> !(лежит.method_24921() instanceof class_1657));
    }

    protected class_1269 method_5992(class_1657 player, class_1268 hand) {
        class_1799 now;
        if (this.method_37908().field_9236) {
            return class_1269.field_5812;
        }
        if (player.method_5715()) {
            this.openBag(player);
            return class_1269.field_5812;
        }
        class_1799 offered = player.method_5998(hand);
        class_1799 held = this.method_6047();
        if (offered.method_7960() && held.method_7960()) {
            return class_1269.field_5811;
        }
        this.method_6122(class_1268.field_5808, offered.method_7960() ? class_1799.field_8037 : offered.method_7971(1));
        this.method_5946(class_1304.field_6173, 2.0f);
        if (!held.method_7960()) {
            player.method_31548().method_7398(held);
        }
        player.method_7353((class_2561)class_2561.method_43470((String)("[Ходок взял: " + ((now = this.method_6047()).method_7960() ? "ничего" : now.method_7964().getString()) + "]")), true);
        if (!now.method_7960()) {
            this.given(player, now);
        }
        if (this.goal != null) {
            this.replan();
        }
        return class_1269.field_5812;
    }

    protected void given(class_1657 who, class_1799 what) {
    }

    public Moves.Body body() {
        return this.body(this.method_45325(class_5134.field_23719), this.method_5624());
    }

    public static boolean runsFrom(double straight) {
        return straight > 10.0;
    }

    protected boolean runsNow() {
        return WalkerEntity.runsFrom(this.away());
    }

    protected boolean tryHarder(String why) {
        return false;
    }

    protected boolean послеПоследней() {
        return false;
    }

    protected boolean давноНеБлиже() {
        return this.method_37908().method_8510() - this.ближеТик > 3600L;
    }

    protected boolean обычныйПусто() {
        return this.обычныйПусто;
    }

    protected boolean обычныйИсчерпан() {
        return this.обычныйИсчерпан;
    }

    protected long ближеТик() {
        return this.ближеТик;
    }

    protected boolean mayRunInstead() {
        return true;
    }

    protected final void наШаг(String why) {
        if (!this.running || this.goal == null || this.fleeing || this.leaping || this.laying || !this.breaking.isEmpty() || !this.method_24828() || this.rejoinAt >= 0) {
            return;
        }
        McFriend.LOGGER.info(this.ярлык() + "Ходок: НА ШАГ — {}", (Object)why);
        this.begin(false, why, false);
    }

    protected boolean mustReach() {
        return false;
    }

    public static boolean walkFits(Route route, double straight, Moves.Body walking) {
        return route != null && route.reached() && route.cost() <= straight * walking.walkCost() * 2.0;
    }

    private boolean replan() {
        if (this.goal == null) {
            return false;
        }
        if (this.runsNow()) {
            this.begin(true, "далеко", false);
        } else {
            this.begin(false, "близко", true);
        }
        return true;
    }

    private void begin(boolean run, String why, boolean trial) {
        this.begin(run, why, trial, false);
    }

    private void begin(boolean run, String why, boolean trial, boolean keep) {
        this.begin(run, why, trial, keep, keep ? this.route.target(this.route.size() - 1) : this.standingCell());
    }

    private class_2338 клеткаОпоры() {
        class_238 коробка = this.method_5829();
        double рост = this.body().height();
        int y = class_3532.method_15357((double)(this.method_23318() + 0.01));
        class_2338 лучшая = null;
        double ближе = Double.MAX_VALUE;
        for (int x = class_3532.method_15357((double)(коробка.field_1323 + 0.001)); x <= class_3532.method_15357((double)(коробка.field_1320 - 0.001)); ++x) {
            for (int z = class_3532.method_15357((double)(коробка.field_1321 + 0.001)); z <= class_3532.method_15357((double)(коробка.field_1324 - 0.001)); ++z) {
                for (int dy = 0; dy >= -1; --dy) {
                    double dz;
                    double dx;
                    class_2338 клетка = new class_2338(x, y + dy, z);
                    if (!Terrain.standable((class_1922)this.method_37908(), клетка, рост) || Math.abs(Terrain.footHeight((class_1922)this.method_37908(), клетка) - this.method_23318()) > 0.05 || !((dx = (double)x + 0.5 - this.method_23317()) * dx + (dz = (double)z + 0.5 - this.method_23321()) * dz < ближе)) continue;
                    ближе = dx * dx + dz * dz;
                    лучшая = клетка;
                }
            }
        }
        return лучшая;
    }

    private class_2338 standingCell() {
        if (this.стартОтНог) {
            this.стартОтНог = false;
            return this.method_24515();
        }
        return this.гдеСтоит();
    }

    public class_2338 гдеСтоит() {
        class_2338 опора;
        class_2338 feet = this.method_24515();
        double height = this.body().height();
        if (!Terrain.standable((class_1922)this.method_37908(), feet, height) && Terrain.standable((class_1922)this.method_37908(), feet.method_10084(), height)) {
            return feet.method_10084();
        }
        if (this.method_24828() && !this.method_5799() && !Terrain.standable((class_1922)this.method_37908(), feet, height) && (опора = this.клеткаОпоры()) != null) {
            return опора;
        }
        return feet;
    }

    private void begin(boolean run, String why, boolean trial, boolean keep, class_2338 from) {
        class_2338 target = this.standIn(this.goal);
        if (!keep && target != this.goal && from.equals((Object)target)) {
            McFriend.LOGGER.info(this.ярлык() + "Ходок: в клетке цели {} не встать, стою у края в {} — дошёл", (Object)this.goal.method_23854(), (Object)target.method_23854());
            this.stop();
            return;
        }
        if (!this.сначалаНаружу(from)) {
            return;
        }
        this.begin(run, why, trial, keep, from, this.выходНаверх != null ? this.выходНаверх : target);
    }

    private boolean сначалаНаружу(class_2338 from) {
        long dz;
        class_3218 server;
        block12: {
            block11: {
                class_1937 class_19372 = this.method_37908();
                if (!(class_19372 instanceof class_3218)) break block11;
                server = (class_3218)class_19372;
                if (this.goal != null) break block12;
            }
            return true;
        }
        if (this.выходНаверх != null && !this.подЗемлёй(from)) {
            McFriend.LOGGER.info(this.ярлык() + "Ходок: уже наверху ({}) — к цели {}", (Object)from.method_23854(), (Object)this.goal.method_23854());
            this.выходНаверх = null;
            this.closest = Double.MAX_VALUE;
            this.fruitless = 0;
        }
        if (this.выходНаверх != null || this.выходаНет) {
            return true;
        }
        if (this.наверхКЦели) {
            return true;
        }
        long dx = from.method_10263() - this.goal.method_10263();
        if (dx * dx + (dz = (long)(from.method_10260() - this.goal.method_10260())) * dz <= 40000L && !this.наверхПоход || !this.подЗемлёй(from)) {
            return true;
        }
        class_2338 кудаШёл = this.goal;
        if (this.наверхБезКирки(from)) {
            if (ПОСЛЕ_ПЕРЕНОСА_ИДЁТ && this.goal == null) {
                this.goal = кудаШёл;
            }
            this.наверхПотом = true;
            return false;
        }
        if (this.выходИщу) {
            return false;
        }
        Surface.Exit близкий = Surface.near(server, from);
        if (близкий != null) {
            this.наВыход(близкий, from);
            return true;
        }
        this.выходИщу = true;
        class_2338 цель = this.goal;
        McFriend.LOGGER.info(this.ярлык() + "Ходок: под землёй, цель далеко — ищу выход наверх по карте мира");
        Surface.farLater(server, from).thenAcceptAsync(дальний -> {
            this.выходИщу = false;
            if (this.goal == null || !this.goal.equals((Object)цель)) {
                return;
            }
            if (дальний == null) {
                McFriend.LOGGER.info(this.ярлык() + "Ходок: выхода наверх нет и по карте — иду к цели как есть");
                this.выходаНет = true;
            } else {
                this.наВыход((Surface.Exit)дальний, this.method_24515());
            }
            this.replan();
        }, (Executor)server.method_8503());
        return false;
    }

    protected boolean наверхБезКирки(class_2338 from) {
        return false;
    }

    protected boolean выбираетсяНаружу() {
        return this.выходНаверх != null || this.наверхПоход;
    }

    private void наВыход(Surface.Exit выход, class_2338 from) {
        this.выходНаверх = выход.feet();
        this.closest = Double.MAX_VALUE;
        this.fruitless = 0;
        McFriend.LOGGER.info(this.ярлык() + "Ходок: под землёй ({}), цель {} далеко — сперва наружу: {}, {}", new Object[]{from.method_23854(), this.goal.method_23854(), выход.how(), выход.feet().method_23854()});
    }

    private boolean подЗемлёй(class_2338 feet) {
        return WalkerEntity.подЗемлёй(this.method_37908(), feet);
    }

    public static boolean выбрался(class_1937 level, class_2338 feet) {
        return !WalkerEntity.подЗемлёй(level, feet) && !WalkerEntity.вКолодце(level, feet);
    }

    static boolean вКолодце(class_1937 level, class_2338 feet) {
        if (level.method_8624(class_2902.class_2903.field_13203, feet.method_10263(), feet.method_10260()) > feet.method_10264() + 2) {
            return false;
        }
        for (class_2350 d : class_2350.class_2353.field_11062) {
            boolean выше;
            class_2338 к = feet.method_10093(d);
            boolean bl = выше = WalkerEntity.пусто(level, к.method_10084()) && WalkerEntity.пусто(level, к.method_10086(2));
            if ((!WalkerEntity.пусто(level, к) || !WalkerEntity.пусто(level, к.method_10084()) || WalkerEntity.подЗемлёй(level, к)) && (!выше || WalkerEntity.подЗемлёй(level, к.method_10084()))) continue;
            return false;
        }
        return true;
    }

    private static boolean пусто(class_1937 level, class_2338 клетка) {
        class_2680 блок = level.method_8320(клетка);
        return блок.method_26164(class_3481.field_15503) || !блок.method_51366() && блок.method_26227().method_15769();
    }

    public static boolean подЗемлёй(class_1937 level, class_2338 feet) {
        int верх = level.method_8624(class_2902.class_2903.field_13203, feet.method_10263(), feet.method_10260());
        for (int y = feet.method_10264() + 2; y < верх; ++y) {
            class_3218 мир;
            class_2680 над = level.method_8320(new class_2338(feet.method_10263(), y, feet.method_10260()));
            if (!Terrain.natural(над) || над.method_26164(class_3481.field_15503)) continue;
            return !(level instanceof class_3218) || y < Where.рельеф(мир = (class_3218)level, feet.method_10263(), feet.method_10260(), class_2902.class_2903.field_13195);
        }
        return false;
    }

    private class_2338 standIn(class_2338 goal) {
        boolean flooded;
        if (goal == null || !this.method_37908().method_8477(goal)) {
            return goal;
        }
        Moves.Body body = this.body();
        if (Terrain.standable((class_1922)this.method_37908(), goal, body.height())) {
            return goal;
        }
        boolean bl = flooded = !this.method_37908().method_8316(goal).method_15769() || !this.method_37908().method_8316(goal.method_10084()).method_15769();
        if (!flooded && !this.walledOff(goal, body)) {
            return goal;
        }
        class_2338 best = null;
        double bestGap = Double.MAX_VALUE;
        for (class_2338 cell : class_2338.method_10097((class_2338)goal.method_10069(-2, -3, -2), (class_2338)goal.method_10069(2, 2, 2))) {
            double gap;
            if (!Terrain.standable((class_1922)this.method_37908(), cell, body.height()) || body.fearsWater() && Terrain.wet((class_1922)this.method_37908(), cell) || !((gap = cell.method_10262((class_2382)goal)) < bestGap) && (gap != bestGap || cell.method_10264() >= best.method_10264())) continue;
            best = cell.method_10062();
            bestGap = gap;
        }
        if (best == null) {
            return goal;
        }
        if (!best.equals((Object)this.standInSaid)) {
            this.standInSaid = best;
            McFriend.LOGGER.info(this.ярлык() + "Ходок: в клетке цели {} не встать — иду к ближайшей рядом, {}", (Object)goal.method_23854(), (Object)best.method_23854());
        }
        return best;
    }

    private boolean walledOff(class_2338 goal, Moves.Body body) {
        Moves.Digging digs = body.digging();
        for (class_2338 cell : new class_2338[]{goal, goal.method_10084()}) {
            class_2680 state = this.method_37908().method_8320(cell);
            if (state.method_26220((class_1922)this.method_37908(), cell).method_1110() || digs.allowed() && Breaking.breakable((class_1922)this.method_37908(), cell, state) && digs.lets(cell, state)) continue;
            return true;
        }
        return false;
    }

    private void begin(boolean run, String why, boolean trial, boolean keep, class_2338 from, class_2338 where) {
        double cap;
        boolean aiming;
        if (this.running != run) {
            this.running = run;
            this.applyDefaultSpeed();
        }
        if (this.thinking != null) {
            this.thinking.drop();
        }
        boolean короткий = !trial && !keep && this.mode == Mode.FULL && where != null && this.короткийПервый(from, where);
        boolean bl = aiming = (this.mode == Mode.DIRECTION || короткий) && !trial;
        double d = aiming ? (keep ? 2000.0 : 300.0) : (cap = 0.0);
        if (короткий) {
            McFriend.LOGGER.info(this.ярлык() + "Ходок: цель далеко ({} бл), не у дома — первый кусок коротко, остальное на бегу", (Object)String.format("%.0f", Math.sqrt(from.method_10262((class_2382)where))));
        }
        long snapped = System.nanoTime();
        HashSet<class_2338> gone = new HashSet<class_2338>();
        HashSet<class_2338> put = new HashSet<class_2338>();
        HashSet<class_2338> dry = new HashSet<class_2338>();
        if (keep) {
            this.unfinished(gone, put, dry);
        }
        this.thinking = Thinker.start(this.method_37908(), from, where, this.body(), cap, aiming, this.stickyCells(), this.banned(), gone, put, dry);
        this.ответНеРаньше = this.field_6012 + this.задержкаПоиска;
        TickMeter.searched((double)(System.nanoTime() - snapped) / 1000000.0);
        this.thinkingRun = run;
        this.thinkingWhy = короткий ? why + ", первый кусок коротко" : why;
        this.thinkingTrial = trial;
        this.thinkingKeep = keep;
        this.thinkingFrom = from;
        this.thinkingGoal = this.goal;
        if (keep) {
            return;
        }
        this.route = Route.NONE;
        this.next = Route.NONE;
        this.ждуЗапасС = -1;
        this.step = 0;
        this.stuck = 0;
        this.sinceSearch = 0;
        this.сменуДорогиСбросить();
        this.traced = 0;
    }

    private void ponder() {
        if (this.thinking == null || !this.thinking.ready() || this.field_6012 < this.ответНеРаньше) {
            return;
        }
        this.take();
    }

    public void задержкаПоиска(int тиков) {
        this.задержкаПоиска = Math.max(0, тиков);
    }

    private boolean rejoin() {
        if (this.thinking != null || this.route.isEmpty()) {
            return false;
        }
        class_2338 here = this.method_24515();
        int best = -1;
        double closest = Double.MAX_VALUE;
        for (int i = this.step; i < this.route.size(); ++i) {
            double away = Math.sqrt(this.route.target(i).method_10262((class_2382)here));
            if (!(away < closest)) continue;
            closest = away;
            best = i;
        }
        if (best < 0 || closest > 8.0) {
            return false;
        }
        Set<Router.Leap> ban = this.banned();
        if (!ban.isEmpty()) {
            for (int i = best + 1; i < this.route.size(); ++i) {
                if (!ban.contains(new Router.Leap(this.route.move(i).from(), this.route.move(i).to()))) continue;
                return false;
            }
        }
        if (closest < 0.5) {
            int resume = best + 1;
            if (resume < this.route.size() && this.missed != null && this.route.move(resume).from().equals((Object)this.missed.from()) && this.route.move(resume).to().equals((Object)this.missed.to())) {
                McFriend.LOGGER.info(this.ярлык() + "Ходок: этот ход уже не вышел — не повторяю, считаю заново");
                return false;
            }
            this.step = resume;
            this.stuck = 0;
            McFriend.LOGGER.info(this.ярлык() + "Ходок: сорвался, но стою на своём маршруте — иду с хода {}", (Object)this.step);
            if (this.step >= this.route.size()) {
                this.arrived();
            }
            return true;
        }
        McFriend.LOGGER.info(this.ярлык() + "Ходок: сорвался — возвращаюсь на маршрут, до хода {} из {} ({} бл)", new Object[]{best, this.route.size(), String.format("%.1f", closest)});
        this.rejoinAt = best;
        this.begin(this.running, "возврат на маршрут", false, true, here, this.route.target(best));
        return true;
    }

    private void blame(Move move, String why) {
        int times;
        if (move == null) {
            return;
        }
        Router.Leap leap = new Router.Leap(move.from(), move.to());
        long now = this.method_37908().method_8510();
        Tally was = this.failures.get(leap);
        int n = times = was == null ? 1 : was.times() + 1;
        if (times < 3) {
            this.failures.put(leap, new Tally(times, 0L));
            return;
        }
        this.failures.put(leap, new Tally(times, now + 1200L));
        McFriend.LOGGER.info(this.ярлык() + "Ходок: ХОД ЗАПРЕЩЁН на минуту — {} {} -> {} ({}, попыток {})", new Object[]{move.kind(), move.from().method_23854(), move.to().method_23854(), why, times});
    }

    private Set<Router.Leap> banned() {
        if (this.failures.isEmpty()) {
            return Set.of();
        }
        long now = this.method_37908().method_8510();
        HashSet<Router.Leap> live = new HashSet<Router.Leap>();
        this.failures.entrySet().removeIf(seen -> {
            Tally tally = (Tally)seen.getValue();
            if (tally.until() > 0L && tally.until() <= now) {
                return true;
            }
            if (tally.until() > now) {
                live.add((Router.Leap)seen.getKey());
            }
            return false;
        });
        return live;
    }

    private Set<class_2338> stickyCells() {
        if (this.route.isEmpty() || this.step >= this.route.size()) {
            return Set.of();
        }
        HashSet<class_2338> cells = new HashSet<class_2338>();
        for (int i = this.step; i < this.route.size(); ++i) {
            cells.add(this.route.target(i));
        }
        return cells;
    }

    private int сКлеткиПодНогами(Route дорога) {
        Move ход;
        class_2338 ноги = this.method_24515();
        if (ноги.equals((Object)this.thinkingFrom)) {
            return 0;
        }
        int отсюда = 0;
        for (int i = 0; i < Math.min(дорога.size(), 8) && ((ход = дорога.move(i)).kind() == Move.Kind.WALK || ход.kind() == Move.Kind.DIAGONAL) && ход.breaks().isEmpty(); ++i) {
            class_2338 клетка = дорога.target(i);
            if (клетка.method_10264() != ноги.method_10264() || Math.abs(клетка.method_10263() - ноги.method_10263()) + Math.abs(клетка.method_10260() - ноги.method_10260()) > 1) continue;
            отсюда = i;
        }
        if (отсюда > 0) {
            McFriend.LOGGER.info(this.ярлык() + "Ходок: сдвинуло, пока думал — иду с хода {} из {}, а не с начала", (Object)отсюда, (Object)дорога.size());
        }
        return отсюда;
    }

    private static Route безПодСебя(Route found) {
        for (int i = 0; i < found.size(); ++i) {
            Move ход = found.move(i);
            if (ход.kind() != Move.Kind.DIG || !ход.to().equals((Object)ход.from().method_10074())) continue;
            return new Route(List.copyOf(found.moves().subList(0, i)), false, found.visited(), true, found.clipped());
        }
        return found;
    }

    private static Route безСтройки(Route found) {
        for (int i = 0; i < found.size(); ++i) {
            if (Moves.placed(found.move(i)) == null) continue;
            return new Route(List.copyOf(found.moves().subList(0, i)), false, found.visited(), true, found.clipped());
        }
        return found;
    }

    private void take() {
        Route found = this.thinking.answer();
        double spent = this.thinking.spent();
        int chunks = this.thinking.chunks();
        boolean edged = this.thinking.edged();
        boolean trial = this.thinkingTrial;
        boolean keep = this.thinkingKeep;
        this.thinking = null;
        this.searchMillis = (float)spent;
        this.searchCells = found.visited();
        ++this.searchesTotal;
        this.searchMillisTotal += spent;
        McFriend.LOGGER.info(this.ярлык() + "Ходок: {} {} ({}) — кусок {}, {} ходов, до цели {} бл, {} | клеток {}, {} мс В СТОРОНЕ, кусков мира {}{}", new Object[]{this.mode == Mode.DIRECTION ? "[направление]" : "[полный]", this.thinkingRun ? "БЕГОМ" : "ШАГОМ", this.thinkingWhy, found.isEmpty() ? "нет" : "до " + found.target(found.size() - 1).method_23854(), found.size(), String.format("%.0f", this.away()), found.why(), found.visited(), String.format("%.0f", spent), chunks, (keep ? " (в запас)" : "") + (edged ? " · упёрся в край мира" : "")});
        if (this.rejoinAt >= 0) {
            int back = this.rejoinAt;
            this.rejoinAt = -1;
            if (found.isEmpty()) {
                McFriend.LOGGER.info(this.ярлык() + "Ходок: вернуться на маршрут не вышло — считаю заново");
                this.carryOn("возврат на маршрут не нашёлся");
                return;
            }
            this.route = found.splice(this.route, back + 1);
            this.step = 0;
            this.stuck = 0;
            this.traced = 0;
            McFriend.LOGGER.info(this.ярлык() + "Ходок: вернулся на маршрут — {} ходов дорожки, всего {}", (Object)found.size(), (Object)this.route.size());
            return;
        }
        if (!keep && !this.mustReach()) {
            this.обычныйПусто = found.isEmpty();
            boolean bl = this.обычныйИсчерпан = !found.reached() && found.exhausted();
        }
        if (!found.isEmpty() && !found.reached() && this.mustReach()) {
            McFriend.LOGGER.info(this.ярлык() + "Ходок: кусок в {} ходов до цели не доводит — в последней попытке такой не беру", (Object)found.size());
            found = Route.NONE;
        }
        if (!found.reached() && found.exhausted() && this.body().laying().careful()) {
            found = WalkerEntity.безСтройки(found);
        }
        if (!found.reached() && found.exhausted()) {
            found = WalkerEntity.безПодСебя(found);
        }
        if (found.reached() && this.goal != null && this.thinkingGoal != null && !this.thinkingGoal.equals((Object)this.goal) && this.выходНаверх == null) {
            McFriend.LOGGER.info(this.ярлык() + "Ходок: досчитал к прежней цели {}, а цель уже {} — дойду и пойду дальше", (Object)this.thinkingGoal.method_23854(), (Object)this.goal.method_23854());
            found = new Route(found.moves(), false, found.visited(), found.exhausted(), found.clipped());
        }
        if (this.ждуСвою) {
            this.ждуСвою = false;
            if (!found.isEmpty() && this.goal != null) {
                this.своя = found.moves();
                this.свояДошла = found.reached();
                McFriend.LOGGER.info(this.ярлык() + "Ходок: дорога к цели досчитана, пока отбегал ({} ходов), — возвращаюсь на неё", (Object)found.size());
                if (this.вернуться()) {
                    return;
                }
                this.begin(true, "от злого", false, true);
                return;
            }
        }
        if (keep) {
            if (this.объездИдёт) {
                this.объездИдёт = false;
                if (this.объездДоСвоей && found.reached() && !found.isEmpty()) {
                    ArrayList<Move> вместе = new ArrayList<Move>(found.moves());
                    вместе.addAll(this.объездХвост);
                    found = new Route(List.copyOf(вместе), this.объездДошёлБы, found.visited(), false, found.clipped());
                } else if (this.объездДоСвоей && found.reached()) {
                    found = new Route(this.объездХвост, this.объездДошёлБы, found.visited(), false, found.clipped());
                } else if (this.объездДоСвоей) {
                    found = new Route(found.moves(), false, found.visited(), found.exhausted(), found.clipped());
                }
                this.объездХвост = List.of();
            }
            this.next = found;
            return;
        }
        this.route = found;
        this.step = this.сКлеткиПодНогами(found);
        this.stuck = 0;
        this.traced = 0;
        if (trial && this.mayRunInstead() && !WalkerEntity.walkFits(this.route, this.away(), this.body())) {
            this.begin(true, "пешком не годится", false);
            return;
        }
        if (this.route.isEmpty()) {
            if (this.tryHarder("дороги нет")) {
                this.begin(this.thinkingRun, "вторая попытка", false);
                return;
            }
            if (this.послеПоследней()) {
                this.replan();
                return;
            }
            McFriend.LOGGER.info(this.ярлык() + "Ходок: продолжения нет, стою");
            this.tell("Отсюда туда дороги нет");
            this.дорогиНет(this.goal);
            this.stop();
            return;
        }
        this.tell(this.mode == Mode.DIRECTION ? "Иду в сторону " + this.goal.method_23854() : "Иду в " + this.goal.method_23854());
    }

    private void tell(String text) {
        class_1937 class_19372;
        if (this.orderedBy == null || !((class_19372 = this.method_37908()) instanceof class_3218)) {
            return;
        }
        class_3218 server = (class_3218)class_19372;
        class_1657 player = server.method_18470(this.orderedBy);
        if (player != null) {
            player.method_7353((class_2561)class_2561.method_43470((String)("[ходок] " + text)), true);
        }
    }

    protected boolean короткийПервый(class_2338 from, class_2338 where) {
        return false;
    }

    public int searchesTotal() {
        return this.searchesTotal;
    }

    public double searchMillisTotal() {
        return this.searchMillisTotal;
    }

    public Route plan() {
        return this.route;
    }

    public int planStep() {
        return this.step;
    }

    public boolean pondering() {
        return this.thinking != null;
    }

    private double away() {
        class_2338 куда = this.выходНаверх != null ? this.выходНаверх : this.goal;
        return куда == null ? 0.0 : Math.sqrt(this.method_24515().method_10262((class_2382)куда));
    }

    private String ктоРядом() {
        List мобы = this.method_37908().method_8390(class_1308.class, this.method_5829().method_1014(3.0), м -> м != this && м.method_5805());
        if (мобы.isEmpty()) {
            return "никого";
        }
        StringBuilder с = new StringBuilder();
        for (class_1308 м2 : мобы) {
            class_1309 на = м2.method_5968();
            с.append(с.length() == 0 ? "" : "; ").append(м2.method_5864().method_5897().getString()).append(String.format(Locale.ROOT, " %.1f %.1f %.1f (%.1f бл)", м2.method_23317(), м2.method_23318(), м2.method_23321(), Float.valueOf(м2.method_5739((class_1297)this)))).append((String)(на == null ? ", ни на кого" : ", идёт на " + на.method_5477().getString()));
        }
        return с.toString();
    }

    private void carryOn(String why) {
        int patience;
        this.счёт.пересчётов.merge(why, 1, Integer::sum);
        McFriend.LOGGER.info(this.ярлык() + "Ходок: БРОСАЮ МАРШРУТ — {} | пройдено {} из {}, до цели {} бл", new Object[]{why, this.step, this.route.size(), String.format("%.0f", this.away())});
        McFriend.LOGGER.info(this.ярлык() + "Ходок: рядом — {}", (Object)this.ктоРядом());
        double now = this.away();
        if (this.next.isEmpty() && this.thinking != null) {
            McFriend.LOGGER.info(this.ярлык() + "Ходок: кусок кончился, продолжение ЕЩЁ СЧИТАЕТСЯ — стою");
        }
        int n = patience = this.mode == Mode.DIRECTION ? 12 : 3;
        if (now < this.closest - 0.5) {
            this.closest = now;
            this.fruitless = 0;
            this.ближеТик = this.method_37908().method_8510();
        } else if (++this.fruitless > patience) {
            if (this.tryHarder("ближе не подобраться")) {
                this.fruitless = 0;
                this.begin(false, "вторая попытка", false);
                return;
            }
            if (this.послеПоследней()) {
                this.fruitless = 0;
                this.replan();
                return;
            }
            McFriend.LOGGER.info(this.ярлык() + "Ходок: ближе {} блоков не подобраться, стою", (Object)String.format("%.0f", now));
            this.stop();
            return;
        }
        this.запасИлиПоиск(true);
    }

    private boolean ещёСкользит() {
        return !this.method_24828() || this.method_18798().method_37267() > 0.05;
    }

    private void запасИлиПоиск(boolean можноЖдать) {
        if (this.next.isEmpty() && this.thinking != null && (this.thinkingKeep || this.ждуСвою) && СПОСОБ_ЗЛЫЕ >= 3 && this.сменаНаХоду) {
            this.ждуЗапасС = this.field_6012;
            return;
        }
        if (!this.next.isEmpty()) {
            Route ready = this.next;
            boolean fits = ready.moves().get(0).from().equals((Object)this.method_24515());
            if (!fits && можноЖдать && this.ещёСкользит()) {
                this.ждуЗапасС = this.field_6012;
                McFriend.LOGGER.info(this.ярлык() + "Ходок: кусок кончился, запас от {}, стою в {} — ещё скольжу, жду, пока встану", (Object)ready.moves().get(0).from().method_23854(), (Object)this.method_24515().method_23854());
                return;
            }
            this.next = Route.NONE;
            McFriend.LOGGER.info(this.ярлык() + "Ходок: кусок кончился, запас {} (запас от {}, стою в {})", new Object[]{fits ? "ГОДЕН — иду дальше" : "не годится, считаю заново", ready.moves().get(0).from().method_23854(), this.method_24515().method_23854()});
            if (fits) {
                this.route = ready;
                this.step = 0;
                this.stuck = 0;
                this.traced = 0;
                return;
            }
            if (СПОСОБ_ЗЛЫЕ >= 5 && this.сменаНаХоду) {
                this.своя = ready.moves();
                this.свояДошла = ready.reached();
                if (this.вернуться()) {
                    return;
                }
            }
        }
        if (!this.replan()) {
            McFriend.LOGGER.info(this.ярлык() + "Ходок: продолжения нет, стою");
            this.stop();
        }
    }

    public void method_5773() {
        if (this.наверхПотом && !this.method_37908().method_8608()) {
            this.наверхПотом = false;
            this.replan();
        }
        super.method_5773();
        this.swimLook();
        if (this.field_6252) {
            ++this.field_6279;
            if (this.field_6279 >= 6) {
                this.field_6279 = 0;
                this.field_6252 = false;
            }
        } else {
            this.field_6279 = 0;
        }
        this.field_6251 = (float)this.field_6279 / 6.0f;
    }

    protected boolean присесть() {
        return false;
    }

    private void swimLook() {
        class_4050 want;
        boolean afloat;
        if (this.method_37908().field_9236 || this.method_6113() || this.безСознания()) {
            return;
        }
        boolean bl = afloat = this.deepWater() && this.гребёт();
        if (afloat != this.method_5681()) {
            this.method_5796(afloat);
        }
        class_4050 class_40502 = afloat ? class_4050.field_18079 : (want = this.присесть() ? class_4050.field_18081 : class_4050.field_18076);
        if (this.method_18376() != want) {
            this.method_18380(want);
        }
        this.swimTilt(afloat);
    }

    private boolean гребёт() {
        if (!this.route.isEmpty() && this.step < this.route.size() || this.thinking != null || this.method_18798().method_37268() > 9.0E-4) {
            this.грёбТик = this.field_6012;
        }
        return this.field_6012 - this.грёбТик <= 20;
    }

    private boolean deepWater() {
        int deep;
        if (!this.method_5799()) {
            return false;
        }
        class_2338 at = this.method_24515();
        if (!Terrain.wet((class_1922)this.method_37908(), at)) {
            at = at.method_10074();
        }
        for (deep = 0; deep < 2 && Terrain.wet((class_1922)this.method_37908(), at.method_10087(deep)); ++deep) {
        }
        return deep >= 2;
    }

    private void swimTilt(boolean afloat) {
        if (!afloat) {
            if (this.wasAfloat) {
                this.method_36457(0.0f);
                this.wasAfloat = false;
            }
            return;
        }
        if (!this.wasAfloat) {
            this.swimPitch = 0.0f;
        }
        this.wasAfloat = true;
        float want = 0.0f;
        if (!this.route.isEmpty() && this.step < this.route.size()) {
            want = this.swimWant(this.route.moves().get(this.step));
        }
        this.swimPitch += (want - this.swimPitch) * 0.25f;
        this.method_36457(this.swimPitch);
    }

    private float swimWant(Move move) {
        double dx = move.to().method_10263() - move.from().method_10263();
        double dy = move.to().method_10264() - move.from().method_10264();
        double dz = move.to().method_10260() - move.from().method_10260();
        double flat = Math.sqrt(dx * dx + dz * dz);
        if (flat < 0.01 && Math.abs(dy) < 0.01) {
            return this.swimPitch;
        }
        return (float)(-Math.toDegrees(Math.atan2(dy, flat)));
    }

    protected void method_5958() {
        super.method_5958();
        if (this.безСознания()) {
            this.method_5942().method_6340();
            class_243 v = this.method_18798();
            this.method_18800(0.0, v.field_1351, 0.0);
            return;
        }
        ++this.sinceSearch;
        if (this.выбраться()) {
            this.report();
            return;
        }
        if (this.отдышаться()) {
            this.report();
            return;
        }
        this.instinct();
        this.угроза();
        this.ponder();
        this.walk();
        this.report();
    }

    private void walk() {
        this.стоитСейчас = false;
        this.забытьДальнююДверь();
        if (this.rejoinAt >= 0) {
            this.наПлаву();
            return;
        }
        if (this.pressUp() || this.отходит() || this.closeUp() || this.порогЗакрыть()) {
            return;
        }
        if (this.route.isEmpty() || this.step >= this.route.size()) {
            this.hold(false);
            this.наПлаву();
            if (!(this.ждуЗапасС < 0 || this.ещёСкользит() && this.field_6012 - this.ждуЗапасС < 10)) {
                this.ждуЗапасС = -1;
                this.запасИлиПоиск(false);
            }
            return;
        }
        Move move = this.route.move(this.step);
        if (!this.leaping && this.method_24828() && !this.method_5799() && this.method_23318() < Terrain.footHeight((class_1922)this.method_37908(), move.from()) - 0.5 && this.method_23318() < Terrain.footHeight((class_1922)this.method_37908(), move.to()) - 0.5) {
            McFriend.LOGGER.info(this.ярлык() + "Ходок: ход {} начинается в {}, а я стою ниже ({}) — пересчитываю от себя", new Object[]{move.kind(), move.from().method_23854(), String.format(Locale.ROOT, "%.2f", this.method_23318())});
            this.стартОтНог = true;
            this.carryOn("план не там, где тело");
            return;
        }
        if (Moves.ВОДА_ЧИНИТЬ && !this.leaping && this.method_5799() && (move.kind() == Move.Kind.WALK || move.kind() == Move.Kind.DIAGONAL || move.kind() == Move.Kind.ASCEND || move.kind() == Move.Kind.DESCEND) && this.мимоХода(move) > 1.3) {
            McFriend.LOGGER.info(this.ярлык() + "Ходок: в воде снесло с хода {} {} -> {} на {} бл — пересчитываю от себя", new Object[]{move.kind(), move.from().method_23854(), move.to().method_23854(), String.format(Locale.ROOT, "%.1f", this.мимоХода(move))});
            this.carryOn("снесло с хода в воде");
            return;
        }
        this.hold(move);
        this.створкуСДороги(move);
        if (!this.leaping && !this.fleeing && !this.злойБлизко() && this.постоять(move)) {
            if (this.стоялТиков++ == 0) {
                McFriend.LOGGER.info(this.ярлык() + "Ходок: СТОЮ перед ходом {} {} -> {}", new Object[]{move.kind(), move.from().method_23854(), move.to().method_23854()});
            }
            this.стоять(move);
            return;
        }
        if (this.стоялТиков > 0) {
            McFriend.LOGGER.info(this.ярлык() + "Ходок: постоял {} тиков, иду дальше", (Object)this.стоялТиков);
            this.стоялТиков = 0;
        }
        if (move.kind() == Move.Kind.DRY_SHAFT && this.dryShaft(move)) {
            return;
        }
        if (!this.leaping && this.lay(move)) {
            return;
        }
        if (!this.leaping && this.mine(move)) {
            return;
        }
        if (this.leaping || move.kind() == Move.Kind.JUMP || move.kind() == Move.Kind.DROP) {
            this.leap(move);
            return;
        }
        if (this.reached(this.route.target(this.step)) && this.rungDone(move) && (!WalkerEntity.спускПешком(move) || this.method_24828() || this.method_5799() || this.method_6101() || !this.спускТормозит())) {
            ++this.step;
            this.stuck = 0;
            if (this.opened != null && this.route.move(this.step - 1).from().equals((Object)this.opened)) {
                this.закрытьИз = this.route.move(this.step - 1).to().method_10062();
            }
            if (this.порогЗакрыть()) {
                return;
            }
            if (this.step >= this.route.size()) {
                if (this.opened != null && this.закрытьИз != null) {
                    this.отойтиОтДвери();
                    return;
                }
                this.arrived();
                return;
            }
            this.lookAhead();
            if (this.route.isEmpty() || this.step >= this.route.size()) {
                return;
            }
            move = this.route.move(this.step);
            this.hold(move);
            if (this.lay(move)) {
                return;
            }
            if (this.mine(move)) {
                return;
            }
            if (move.kind() == Move.Kind.JUMP) {
                this.leap(move);
                return;
            }
        }
        this.open(move);
        this.drive(move);
    }

    private void open(Move move) {
        int dz;
        int dx = move.to().method_10263() - move.from().method_10263();
        if (dx == 0 == ((dz = move.to().method_10260() - move.from().method_10260()) == 0)) {
            return;
        }
        class_2350 side = dx != 0 ? (dx > 0 ? class_2350.field_11034 : class_2350.field_11039) : (dz > 0 ? class_2350.field_11035 : class_2350.field_11043);
        this.open(move.from(), side);
        this.open(move.to(), side);
    }

    private void open(class_2338 at, class_2350 side) {
        class_2338 mech;
        if (this.method_5707(class_243.method_24953((class_2382)at)) > 9.0) {
            return;
        }
        class_2680 state = this.method_37908().method_8320(at);
        if ((Terrain.shut(state) || Terrain.shutGate((class_1922)this.method_37908(), at)) && (mech = Terrain.mechPos((class_1922)this.method_37908(), at, this.method_24515())) != null && !Terrain.plate(this.method_37908().method_8320(mech))) {
            this.toPress = mech;
            this.turning = 6;
            return;
        }
        if (Terrain.shutGate((class_1922)this.method_37908(), at)) {
            this.method_6104(class_1268.field_5808);
            this.method_37908().method_8652(at, (class_2680)state.method_11657((class_2769)class_2349.field_11026, (Comparable)Boolean.valueOf(true)), 10);
            this.method_37908().method_8396(null, at, class_3417.field_14766, class_3419.field_15245, 1.0f, 1.0f);
            this.opened = at.method_10062();
            return;
        }
        if (this.закрыватьЗаСобой && this.opened == null && Terrain.openableDoor(state) && !Terrain.shut(state)) {
            this.opened = at.method_10062();
            return;
        }
        if (!Terrain.openableDoor(state) || !Terrain.shut(state)) {
            return;
        }
        if (!Terrain.doorBars((class_1922)this.method_37908(), at, side, true, this.method_17681()) && !Terrain.doorBars((class_1922)this.method_37908(), at, side, false, this.method_17681())) {
            return;
        }
        this.method_6104(class_1268.field_5808);
        ((class_2323)state.method_26204()).method_10033((class_1297)this, this.method_37908(), state, at, true);
        this.opened = at.method_10062();
    }

    private boolean pressUp() {
        if (this.toPress == null || this.turning <= 0) {
            return false;
        }
        if (this.turnTo(this.toPress)) {
            return true;
        }
        class_2680 state = this.method_37908().method_8320(this.toPress);
        this.method_6104(class_1268.field_5808);
        class_2248 class_22482 = state.method_26204();
        if (class_22482 instanceof class_2269) {
            class_2269 button = (class_2269)class_22482;
            button.method_21845(state, this.method_37908(), this.toPress, null);
            McFriend.LOGGER.info(this.ярлык() + "Ходок: нажал кнопку {}", (Object)this.toPress.method_23854());
        } else {
            class_22482 = state.method_26204();
            if (class_22482 instanceof class_2401) {
                class_2401 lever = (class_2401)class_22482;
                lever.method_21846(state, this.method_37908(), this.toPress, null);
                McFriend.LOGGER.info(this.ярлык() + "Ходок: дёрнул рычаг {}", (Object)this.toPress.method_23854());
            }
        }
        this.toPress = null;
        return true;
    }

    private boolean turnTo(class_2338 cell) {
        this.method_18800(0.0, this.method_18798().field_1351, 0.0);
        this.method_5962().method_6239(this.method_23317(), this.method_23318(), this.method_23321(), 1.0);
        this.stuck = 0;
        class_243 точка = class_243.method_24953((class_2382)cell);
        double dx = точка.field_1352 - this.method_23317();
        double dz = точка.field_1350 - this.method_23321();
        double flat = Math.sqrt(dx * dx + dz * dz);
        float target = (float)(class_3532.method_15349((double)dz, (double)dx) * 57.29577951308232) - 90.0f;
        float yaw = this.method_36454() + class_3532.method_15393((float)(target - this.method_36454())) / (float)this.turning;
        this.method_36456(yaw);
        this.method_5636(yaw);
        if (!this.глядетьГлазами(точка, true)) {
            this.field_6241 = yaw;
        }
        double lift = точка.field_1351 + 0.5 - this.method_23320();
        this.method_36457((float)(-(class_3532.method_15349((double)lift, (double)flat) * 57.29577951308232)));
        --this.turning;
        return this.turning > 0;
    }

    private boolean порогЗакрыть() {
        if (this.opened == null || this.закрытьИз == null || this.leaping || this.step <= 0 || this.step > this.route.size() || !this.route.move(this.step - 1).from().equals((Object)this.закрытьИз)) {
            return false;
        }
        if (this.method_24515().equals((Object)this.opened)) {
            this.закрытьИз = null;
            return false;
        }
        this.закрытьИз = null;
        this.turning = 6;
        return true;
    }

    private void забытьДальнююДверь() {
        if (this.opened != null && this.method_19538().method_1025(class_243.method_24953((class_2382)this.opened)) > 64.0) {
            this.неЗакрывать(this.opened);
        }
    }

    private void отойтиОтДвери() {
        class_243 дверь = class_243.method_24955((class_2382)this.opened);
        class_243 рядом = class_243.method_24955((class_2382)this.закрытьИз);
        this.отходитКуда = рядом.method_1019(рядом.method_1020(дверь));
        this.отходитТиков = 20;
        this.закрытьИз = null;
    }

    public void закрытьДверь(class_2338 дверь, class_2338 рядом) {
        this.opened = дверь.method_10062();
        this.закрытьИз = рядом.method_10062();
        this.дверьДела = true;
        this.отойтиОтДвери();
    }

    public boolean закроетЗаСобой() {
        return this.opened != null;
    }

    public boolean закрываетДверь() {
        return this.opened != null && (this.отходитТиков > 0 || this.turning > 0 && this.toPress == null);
    }

    public void неЗакрывать(class_2338 дверь) {
        if (дверь == null || !дверь.equals((Object)this.opened)) {
            return;
        }
        this.opened = null;
        this.закрытьИз = null;
        this.отходитТиков = 0;
        this.отходитКуда = null;
        this.дверьДела = false;
        if (this.toPress == null) {
            this.turning = 0;
        }
    }

    private boolean отходит() {
        boolean отошёл;
        if (this.отходитТиков <= 0) {
            return false;
        }
        boolean bl = отошёл = this.opened == null || this.method_19538().method_1020(class_243.method_24955((class_2382)this.opened)).method_37267() >= 1.3;
        if (!отошёл && --this.отходитТиков > 0) {
            this.method_5962().method_6239(this.отходитКуда.field_1352, this.отходитКуда.field_1351, this.отходитКуда.field_1350, 1.0);
            return true;
        }
        this.отходитТиков = 0;
        this.отходитКуда = null;
        if (this.opened != null) {
            this.turning = 6;
        } else if (!this.route.isEmpty() && this.step >= this.route.size()) {
            this.arrived();
            return true;
        }
        return false;
    }

    private boolean closeUp() {
        if (this.opened == null || this.turning <= 0) {
            return false;
        }
        if (this.turnTo(this.opened)) {
            return true;
        }
        class_2680 state = this.method_37908().method_8320(this.opened);
        if (Terrain.openableDoor(state) && !Terrain.shut(state)) {
            class_2338 вторая;
            this.method_6104(class_1268.field_5808);
            ((class_2323)state.method_26204()).method_10033((class_1297)this, this.method_37908(), state, this.opened, false);
            McFriend.LOGGER.info(this.ярлык() + "Ходок: закрыл за собой дверь {}", (Object)this.opened.method_23854());
            class_2338 class_23382 = вторая = this.закрыватьЗаСобой || this.дверьДела ? WalkerEntity.вторая(this.method_37908(), this.opened, state) : null;
            if (вторая != null) {
                McFriend.LOGGER.info(this.ярлык() + "Ходок: двойная — закрываю и вторую створку {}", (Object)вторая.method_23854());
                this.opened = вторая;
                this.turning = 6;
                return true;
            }
        } else if (Terrain.openableGate(state) && !Terrain.shutGate((class_1922)this.method_37908(), this.opened)) {
            this.method_6104(class_1268.field_5808);
            this.method_37908().method_8652(this.opened, (class_2680)state.method_11657((class_2769)class_2349.field_11026, (Comparable)Boolean.valueOf(false)), 10);
            this.method_37908().method_8396(null, this.opened, class_3417.field_14861, class_3419.field_15245, 1.0f, 1.0f);
            McFriend.LOGGER.info(this.ярлык() + "Ходок: закрыл за собой калитку {}", (Object)this.opened.method_23854());
        }
        this.opened = null;
        this.дверьДела = false;
        if (!this.route.isEmpty() && this.step >= this.route.size()) {
            this.arrived();
        }
        return true;
    }

    private static class_2338 вторая(class_1937 мир, class_2338 дверь, class_2680 эта) {
        if (!(эта.method_26204() instanceof class_2323)) {
            return null;
        }
        class_2350 лицо = (class_2350)эта.method_11654((class_2769)class_2323.field_10938);
        class_2338 низ = эта.method_11654((class_2769)class_2323.field_10946) == class_2756.field_12609 ? дверь.method_10074() : дверь;
        for (class_2350 вбок : new class_2350[]{лицо.method_10170(), лицо.method_10160()}) {
            class_238 проём;
            class_2338 там = низ.method_10093(вбок);
            class_2680 та = мир.method_8320(там);
            if (!Terrain.openableDoor(та) || Terrain.shut(та) || та.method_11654((class_2769)class_2323.field_10938) != лицо || та.method_11654((class_2769)class_2323.field_10946) != class_2756.field_12607 || !мир.method_8390(class_1308.class, проём = new class_238(там).method_1012(0.0, 1.0, 0.0), м -> м.method_5805() && м instanceof class_1569).isEmpty()) continue;
            return там.method_10062();
        }
        return null;
    }

    private boolean rungDone(Move move) {
        if (move.kind() != Move.Kind.LADDER && move.kind() != Move.Kind.SWIM) {
            return true;
        }
        int dy = move.to().method_10264() - move.from().method_10264();
        if (dy > 0) {
            return this.method_23318() >= (double)move.to().method_10264() - 0.05;
        }
        if (dy < 0) {
            return this.method_23318() <= Moves.rungFloor((class_1922)this.method_37908(), move.to()) + 0.05;
        }
        return true;
    }

    private void rungDrive(Move move) {
        double sideZ;
        int dy = move.to().method_10264() - move.from().method_10264();
        class_2338 column = dy > 0 ? move.from() : move.to();
        class_243 axis = class_243.method_24955((class_2382)column);
        double sideX = move.to().method_10263() - column.method_10263();
        double aside = Math.sqrt(sideX * sideX + (sideZ = (double)(move.to().method_10260() - column.method_10260())) * sideZ);
        if (aside > 1.0E-4) {
            axis = axis.method_1031(sideX / aside * 0.45, 0.0, sideZ / aside * 0.45);
        }
        if (dy > 0) {
            this.method_5993().method_6233();
        }
        this.method_5962().method_6239(this.method_23317(), this.method_23318(), this.method_23321(), 1.0);
        if (!this.глядетьГлазами(new class_243(axis.field_1352, this.method_23318() + (double)this.method_5751(), axis.field_1350), true)) {
            this.method_5988().method_20248(axis.field_1352, this.method_23318() + (double)this.method_5751(), axis.field_1350);
        }
        class_243 speed = this.method_18798();
        this.method_18800(class_3532.method_15350((double)(axis.field_1352 - this.method_23317()), (double)-0.1, (double)0.1), speed.field_1351, class_3532.method_15350((double)(axis.field_1350 - this.method_23321()), (double)-0.1, (double)0.1));
        if (++this.stuck > 120) {
            this.jammed(move);
            this.blame(move, "застрял на ходу");
            this.carryOn("застрял на ходу");
        }
    }

    private boolean reached(class_2338 cell) {
        double dz;
        class_243 centre = class_243.method_24955((class_2382)cell);
        double dx = this.method_23317() - centre.field_1352;
        return dx * dx + (dz = this.method_23321() - centre.field_1350) * dz < 0.2025 && Math.abs(this.method_23318() - centre.field_1351) < 1.0;
    }

    public void ярлык(String какой) {
        this.ярлык = какой == null || какой.isEmpty() ? "" : "[" + какой + "] ";
    }

    private String ярлык() {
        return this.ярлык;
    }

    private boolean выбраться() {
        int полегкуДо;
        class_2338 наНельзя;
        List<class_2338> мешают = this.вБлоках();
        boolean вязнет = this.field_17046.method_1027() > 1.0E-7;
        class_2338 class_23382 = наНельзя = мешают.isEmpty() && !вязнет ? this.стоитНаНельзя() : null;
        if (мешают.isEmpty() && !вязнет && наНельзя == null) {
            if (this.выбираюсь > 0) {
                McFriend.LOGGER.info(this.ярлык() + "Ходок: выбрался за {} тиков, стою в {}", (Object)this.выбираюсь, (Object)this.method_24515().method_23854());
                this.выбираюсь = 0;
                this.полегку = 0;
                this.выход = null;
                this.stopDigging();
                int n = this.пережидаю = this.goal != null && !this.fleeing ? 0 : -1;
            }
            if (this.пережидаю >= 0) {
                if (this.goal == null || this.fleeing || !this.route.isEmpty() || this.thinking != null) {
                    this.пережидаю = -1;
                } else if (this.пережидаю < 40 && this.неУлеглось()) {
                    ++this.пережидаю;
                } else {
                    McFriend.LOGGER.info(this.ярлык() + "Ходок: вокруг улеглось за {} тиков — считаю путь", (Object)this.пережидаю);
                    this.пережидаю = -1;
                    this.replan();
                }
            }
            return false;
        }
        if (this.выбираюсь++ == 0) {
            McFriend.LOGGER.info(this.ярлык() + "Ходок: ЗАСТРЯЛ в {} — {}", (Object)this.method_24515().method_23854(), наНельзя != null ? "стою на " + this.method_37908().method_8320(наНельзя).method_26204().method_9518().getString() + ", поиску тут стоять нельзя — схожу" : (мешают.isEmpty() ? "вязну" : "в блоке " + this.method_37908().method_8320(мешают.get(0)).method_26204().method_9518().getString() + (String)(мешают.size() > 1 ? " и ещё " + (мешают.size() - 1) : "")));
            if (this.thinking != null) {
                this.thinking.drop();
                this.thinking = null;
            }
            this.route = Route.NONE;
            this.next = Route.NONE;
            this.step = 0;
            this.stuck = 0;
            this.leaping = false;
        }
        boolean толькоВязнет = мешают.isEmpty() && наНельзя == null;
        int n = полегкуДо = толькоВязнет && !this.быстроЛомается(this.вязкие()) ? 100 : 30;
        if (this.полегку < полегкуДо) {
            ++this.полегку;
            if (this.выход == null) {
                this.выход = this.кудаВыйти();
            }
            if (this.выход != null) {
                class_243 куда = class_243.method_24955((class_2382)this.выход);
                this.method_5942().method_6340();
                this.method_5962().method_6239(куда.field_1352, куда.field_1351, куда.field_1350, 1.0);
                if (!this.глядетьГлазами(куда.method_1031(0.0, (double)this.method_5751(), 0.0), false)) {
                    this.method_5988().method_20248(куда.field_1352, куда.field_1351 + (double)this.method_5751(), куда.field_1350);
                }
                if (this.выход.method_10264() > class_3532.method_15357((double)(this.method_23318() + 0.01)) && this.method_24828()) {
                    this.method_5993().method_6233();
                }
                return true;
            }
        }
        ArrayList<class_2338> ломать = new ArrayList<class_2338>(мешают);
        ломать.addAll(this.вязкие());
        if (наНельзя != null) {
            ломать.add(наНельзя);
        }
        ломать.sort((a, b) -> Integer.compare(b.method_10264(), a.method_10264()));
        for (class_2338 клетка : ломать) {
            class_2680 state = this.method_37908().method_8320(клетка);
            double ticks = Breaking.ticks((class_1922)this.method_37908(), клетка, state, (class_1309)this);
            if (ticks >= 1000000.0) continue;
            this.выкапывать(клетка, state);
            return true;
        }
        if (this.method_37908().method_8510() - this.некудаКогда >= 100L) {
            this.некудаКогда = this.method_37908().method_8510();
            McFriend.LOGGER.info(this.ярлык() + "Ходок: ЗАСТРЯЛ в {} — и выбраться некуда: кругом неломаемое", (Object)this.method_24515().method_23854());
        }
        this.method_5942().method_6340();
        return true;
    }

    private class_2338 стоитНаНельзя() {
        if (!this.method_24828() || this.method_5799() || this.method_5771()) {
            return null;
        }
        class_2338 ноги = this.method_24515();
        double рост = this.body().height();
        if (Terrain.standable((class_1922)this.method_37908(), ноги, рост) || Terrain.standable((class_1922)this.method_37908(), ноги.method_10084(), рост)) {
            return null;
        }
        class_2338 ниже = ноги.method_10074();
        if (!this.method_37908().method_8320(ниже).method_26220((class_1922)this.method_37908(), ниже).method_1110() && this.method_37908().method_8320(ниже).method_26220((class_1922)this.method_37908(), ниже).method_1105(class_2350.class_2351.field_11052) < 1.0 && Terrain.standable((class_1922)this.method_37908(), ниже, рост)) {
            return null;
        }
        if (this.клеткаОпоры() != null) {
            return null;
        }
        class_2338 под = this.method_37908().method_8320(ноги).method_26220((class_1922)this.method_37908(), ноги).method_1110() ? ноги.method_10074() : ноги;
        return this.method_37908().method_8320(под).method_26220((class_1922)this.method_37908(), под).method_1110() ? null : под;
    }

    private void выкапывать(class_2338 клетка, class_2680 state) {
        if (!клетка.equals((Object)this.digging)) {
            this.stopDigging();
            this.digging = клетка;
            this.takeBestFor(state);
            McFriend.LOGGER.info(this.ярлык() + "Ходок: выкапываюсь — ломаю {} в {}", (Object)state.method_26204().method_9518().getString(), (Object)клетка.method_23854());
        }
        class_243 centre = class_243.method_24953((class_2382)клетка);
        this.method_5942().method_6340();
        this.method_18799(this.method_18798().method_18805(0.6, 1.0, 0.6));
        if (!this.глядетьГлазами(centre, true)) {
            this.method_5988().method_20248(centre.field_1352, centre.field_1351, centre.field_1350);
        }
        double ticks = Breaking.ticks((class_1922)this.method_37908(), клетка, state, (class_1309)this);
        if (++this.sinceSwing >= 6) {
            this.sinceSwing = 0;
            this.method_6104(class_1268.field_5808);
            class_2498 sound = state.method_26231();
            this.method_37908().method_8396(null, клетка, sound.method_10596(), class_3419.field_15245, (sound.method_10597() + 1.0f) / 8.0f, sound.method_10599() * 0.5f);
            this.chips(клетка, state);
        }
        this.digProgress += 1.0 / Math.max(ticks, 1.0);
        this.method_37908().method_8517(this.method_5628(), клетка, Math.min(9, (int)(this.digProgress * 10.0)));
        if (this.digProgress >= 1.0) {
            if (state.method_26214((class_1922)this.method_37908(), клетка) > 0.0f) {
                this.method_6047().method_7970(1, (class_1309)this, class_1304.field_6173);
            }
            this.method_37908().method_8651(клетка, true, (class_1297)this);
            this.pickUp(клетка);
            this.stopDigging();
            this.полегку = 0;
            this.выход = null;
        }
    }

    private List<class_2338> вБлоках() {
        class_238 тело = this.method_5829().method_1011(0.01);
        ArrayList<class_2338> мешают = new ArrayList<class_2338>(2);
        class_3726 кто = class_3726.method_16195((class_1297)this);
        block0: for (class_2338 клетка : class_2338.method_10094((int)class_3532.method_15357((double)тело.field_1323), (int)class_3532.method_15357((double)тело.field_1322), (int)class_3532.method_15357((double)тело.field_1321), (int)class_3532.method_15357((double)тело.field_1320), (int)class_3532.method_15357((double)тело.field_1325), (int)class_3532.method_15357((double)тело.field_1324))) {
            class_2680 state = this.method_37908().method_8320(клетка);
            class_265 форма = state.method_26194((class_1922)this.method_37908(), клетка, кто);
            if (форма.method_1110()) continue;
            for (class_238 часть : форма.method_1090()) {
                if (!часть.method_996(клетка).method_994(тело)) continue;
                мешают.add(клетка.method_10062());
                continue block0;
            }
        }
        return мешают;
    }

    private List<class_2338> вязкие() {
        class_238 тело = this.method_5829();
        ArrayList<class_2338> все = new ArrayList<class_2338>(2);
        for (class_2338 клетка : class_2338.method_10094((int)class_3532.method_15357((double)тело.field_1323), (int)class_3532.method_15357((double)тело.field_1322), (int)class_3532.method_15357((double)тело.field_1321), (int)class_3532.method_15357((double)тело.field_1320), (int)class_3532.method_15357((double)тело.field_1325), (int)class_3532.method_15357((double)тело.field_1324))) {
            class_2248 блок = this.method_37908().method_8320(клетка).method_26204();
            if (!(блок instanceof class_2560) && !(блок instanceof class_5635) && !(блок instanceof class_3830)) continue;
            все.add(клетка.method_10062());
        }
        return все;
    }

    private class_2338 кудаВыйти() {
        class_2338 ноги = this.method_24515();
        double рост = this.body().height();
        class_2338 лучшая = null;
        double ближе = Double.MAX_VALUE;
        for (int dy = 1; dy >= -1; --dy) {
            for (int dx = -1; dx <= 1; ++dx) {
                for (int dz = -1; dz <= 1; ++dz) {
                    double даль;
                    class_2338 клетка = ноги.method_10069(dx, dy, dz);
                    if (dx == 0 && dz == 0 && dy != 1 || !Terrain.standable((class_1922)this.method_37908(), клетка, рост) || Terrain.wet((class_1922)this.method_37908(), клетка) || !((даль = class_243.method_24955((class_2382)клетка).method_1025(this.method_19538())) < ближе)) continue;
                    ближе = даль;
                    лучшая = клетка;
                }
            }
        }
        return лучшая;
    }

    public boolean выбирается() {
        return this.выбираюсь > 0;
    }

    private boolean неУлеглось() {
        class_1937 class_19372 = this.method_37908();
        if (!(class_19372 instanceof class_3218)) {
            return false;
        }
        class_3218 server = (class_3218)class_19372;
        if (!server.method_18467(class_1540.class, this.method_5829().method_1009(2.0, 6.0, 2.0)).isEmpty()) {
            return true;
        }
        class_2338 feet = this.method_24515();
        for (class_2338 клетка : class_2338.method_10097((class_2338)feet.method_10069(-2, -1, -2), (class_2338)feet.method_10069(2, 3, 2))) {
            class_2680 state = server.method_8320(клетка);
            class_3610 fluid = state.method_26227();
            if (!fluid.method_15769() && server.method_14179().method_8674(клетка, (Object)fluid.method_15772())) {
                return true;
            }
            if (state.method_26215() || !server.method_14196().method_8674(клетка, (Object)state.method_26204())) continue;
            return true;
        }
        return false;
    }

    private boolean быстроЛомается(List<class_2338> клетки) {
        if (клетки.isEmpty()) {
            return false;
        }
        for (class_2338 клетка : клетки) {
            class_2680 state = this.method_37908().method_8320(клетка);
            if (state.method_26214((class_1922)this.method_37908(), клетка) <= 0.0f) continue;
            boolean есть = this.method_6047().method_7924(state) > 1.0f;
            for (int слот = 0; !есть && слот < this.bag.method_5439(); ++слот) {
                есть = this.bag.method_5438(слот).method_7924(state) > 1.0f;
            }
            if (есть) continue;
            return false;
        }
        return true;
    }

    private void trace(String what, double gap) {
        if (!tracing || this.traced >= 600) {
            return;
        }
        ++this.traced;
        class_243 v = this.method_18798();
        McFriend.LOGGER.info("след {} | ход {}/{} {} | скорость {} | до цели {} | земля={} | упёрся={} | смотрит {} | идёт {}", new Object[]{String.format("%3d", this.traced), this.step, this.route.size(), what, String.format("%.4f", Math.sqrt(v.field_1352 * v.field_1352 + v.field_1350 * v.field_1350)), String.format("%.3f", gap), this.method_24828(), this.field_5976, String.format("%+.0f", Float.valueOf(this.method_36454())), String.format("%+.0f", Math.toDegrees(Math.atan2(v.field_1350, v.field_1352)) - 90.0)});
    }

    private boolean lay(Move move) {
        class_2350 side;
        class_2338 against;
        class_1799 brick;
        class_2338 cell = Moves.placed(move);
        if (cell == null) {
            this.laying = false;
            return false;
        }
        if (move.kind() == Move.Kind.PILLAR) {
            this.lookUnderFeet(cell);
        }
        if ((brick = this.brick()).method_7960()) {
            McFriend.LOGGER.info(this.ярлык() + "Ходок: стелить нечем, пересчитываю");
            this.laying = false;
            this.carryOn("блоки кончились");
            return true;
        }
        if (!this.method_37908().method_8320(cell).method_45474()) {
            this.laying = false;
            return false;
        }
        if (this.layRest > 0) {
            --this.layRest;
            this.method_5942().method_6340();
            class_243 speed = this.method_18798();
            this.method_18800(speed.field_1352 * 0.5, speed.field_1351, speed.field_1350 * 0.5);
            this.laying = true;
            return true;
        }
        class_243 axis = class_243.method_24955((class_2382)move.from());
        double off = Math.hypot(this.method_23317() - axis.field_1352, this.method_23321() - axis.field_1350);
        if (move.kind() == Move.Kind.PILLAR && (this.method_23318() < (double)move.from().method_10264() + 1.0 || this.method_18798().field_1351 > 0.0 || off > 0.3)) {
            this.laying = true;
            if (++this.stuck > 40) {
                this.laying = false;
                this.jammed(move);
                this.blame(move, "не встать к столбу");
                this.carryOn("не встать к столбу");
                return true;
            }
            this.method_5942().method_6340();
            double drift = this.method_18798().method_37267();
            if (this.method_24828() && (off > 0.15 || drift > 0.02)) {
                this.method_5962().method_6239(this.method_23317(), this.method_23318(), this.method_23321(), 1.0);
                double vx = (axis.field_1352 - this.method_23317()) * 0.5;
                double vz = (axis.field_1350 - this.method_23321()) * 0.5;
                double pace = Math.sqrt(vx * vx + vz * vz);
                if (pace > 0.2) {
                    vx *= 0.2 / pace;
                    vz *= 0.2 / pace;
                }
                this.method_18800(vx, this.method_18798().field_1351, vz);
                return true;
            }
            this.method_5962().method_6239(this.method_23317(), this.method_23318(), this.method_23321(), 1.0);
            if (this.method_24828()) {
                this.method_5728(false);
                class_243 speed = this.method_18798();
                this.method_18800(0.0, speed.field_1351, 0.0);
                this.method_5993().method_6233();
            }
            return true;
        }
        if (move.kind() == Move.Kind.STEP_OUT) {
            against = Moves.leanOn((class_1922)this.method_37908(), cell, move.from());
            class_2350 class_23502 = side = against == null ? null : WalkerEntity.towards(against, cell);
            if (side != null && this.method_5829().method_994(new class_238(cell))) {
                class_243 home = class_243.method_24955((class_2382)move.from());
                this.laying = true;
                this.method_5962().method_6239(home.field_1352, this.method_23318(), home.field_1350, 0.5);
                if (++this.stuck > 40) {
                    this.laying = false;
                    this.blame(move, "не отплыть от места под блок");
                    this.carryOn("не отплыть от места под блок");
                }
                return true;
            }
        } else {
            against = move.from().method_10074();
            class_2350 class_23503 = side = move.kind() == Move.Kind.PILLAR ? class_2350.field_11036 : WalkerEntity.beside(move.from(), move.to());
        }
        if (side == null) {
            this.laying = false;
            return false;
        }
        class_243 centre = class_243.method_24953((class_2382)cell);
        if (this.method_33571().method_1025(centre) > 10.240000000000002) {
            this.laying = false;
            return false;
        }
        this.method_5942().method_6340();
        if (move.kind() == Move.Kind.PILLAR) {
            this.lookUnderFeet(cell);
        } else if (!this.глядетьГлазами(centre, true)) {
            this.method_5988().method_20248(centre.field_1352, centre.field_1351, centre.field_1350);
        }
        this.takeBrick(brick);
        if (!this.place(this.method_6047(), against, side)) {
            McFriend.LOGGER.info(this.ярлык() + "Ходок: не дал положить блок в {} — пересчитываю", (Object)cell.method_23854());
            this.laying = false;
            this.carryOn("блок не лёг");
            return true;
        }
        this.method_6104(class_1268.field_5808);
        McFriend.LOGGER.info(this.ярлык() + "Ходок: положил блок в {} ({})", (Object)cell.method_23854(), (Object)(move.kind() == Move.Kind.PILLAR ? "столб" : (move.kind() == Move.Kind.STEP_OUT ? "из воды" : "мост")));
        this.положил(cell.method_10062());
        this.laying = false;
        this.applySpeed(false);
        this.layRest = Settings.get().layPause();
        return true;
    }

    private void takeBrick(class_1799 want) {
        if (this.method_6047() == want) {
            return;
        }
        for (int slot = 0; slot < this.bag.method_5439(); ++slot) {
            if (this.bag.method_5438(slot) != want) continue;
            class_1799 held = this.method_6047();
            this.bag.method_5447(slot, held);
            this.method_6122(class_1268.field_5808, want);
            this.method_5946(class_1304.field_6173, 2.0f);
            return;
        }
    }

    private static class_2350 towards(class_2338 from, class_2338 to) {
        for (class_2350 side : class_2350.values()) {
            if (!from.method_10093(side).equals((Object)to)) continue;
            return side;
        }
        return null;
    }

    private static class_2350 beside(class_2338 from, class_2338 to) {
        for (class_2350 side : class_2350.class_2353.field_11062) {
            class_2338 step = from.method_10093(side);
            if (step.method_10263() != to.method_10263() || step.method_10260() != to.method_10260()) continue;
            return side;
        }
        return null;
    }

    private boolean place(class_1799 stack, class_2338 against, class_2350 side) {
        class_1792 class_17922 = stack.method_7909();
        if (!(class_17922 instanceof class_1747)) {
            return false;
        }
        class_1747 block = (class_1747)class_17922;
        class_243 spot = new class_243((double)against.method_10263() + 0.5 + (double)side.method_10148() * 0.5, (double)against.method_10264() + 0.5 + (double)side.method_10164() * 0.5, (double)against.method_10260() + 0.5 + (double)side.method_10165() * 0.5);
        class_3965 hit = new class_3965(spot, side, against, false);
        class_1838 use = new class_1838(this, this.method_37908(), null, class_1268.field_5808, stack, hit){};
        return block.method_7712(new class_1750(use)).method_23665();
    }

    private boolean mine(Move move) {
        double ticks;
        if (this.fleeing) {
            this.stopDigging();
            return false;
        }
        this.breaking.clear();
        Moves.broken((class_1922)this.method_37908(), move.from(), move.to(), this.method_17682(), this.method_17681(), move.kind(), this.breaking);
        if (this.breaking.isEmpty()) {
            this.stopDigging();
            return false;
        }
        if (move.kind() == Move.Kind.LADDER && this.method_6101()) {
            this.method_5993().method_6233();
        }
        class_2338 cell = this.breaking.get(0);
        for (class_2338 other : this.breaking) {
            if (other.method_10264() <= cell.method_10264()) continue;
            cell = other;
        }
        class_243 centre = class_243.method_24953((class_2382)cell);
        if (this.method_33571().method_1025(centre) > 10.240000000000002) {
            this.stopDigging();
            return false;
        }
        class_2680 state = this.method_37908().method_8320(cell);
        if (!cell.equals((Object)this.digging)) {
            this.stopDigging();
            this.digging = cell;
            if (move.to().equals((Object)move.from().method_10074())) {
                McFriend.LOGGER.info(this.ярлык() + "Ходок: копаю ПОД СЕБЯ — {} в {}", (Object)state.method_26204().method_9518().getString(), (Object)cell.method_23854());
            }
            this.takeBestFor(state);
        }
        this.method_5942().method_6340();
        this.method_18799(this.method_18798().method_18805(0.6, 1.0, 0.6));
        if (!this.глядетьГлазами(centre, true)) {
            this.method_5988().method_20248(centre.field_1352, centre.field_1351, centre.field_1350);
        }
        if ((ticks = Breaking.ticks((class_1922)this.method_37908(), cell, state, (class_1309)this)) >= 1000000.0) {
            McFriend.LOGGER.info(this.ярлык() + "Ходок: {} не ломается — пересчитываю", (Object)cell.method_23854());
            this.stopDigging();
            this.carryOn("блок не ломается");
            return true;
        }
        if (++this.sinceSwing >= 6) {
            this.sinceSwing = 0;
            this.method_6104(class_1268.field_5808);
            class_2498 sound = state.method_26231();
            this.method_37908().method_8396(null, cell, sound.method_10596(), class_3419.field_15245, (sound.method_10597() + 1.0f) / 8.0f, sound.method_10599() * 0.5f);
            this.chips(cell, state);
        }
        this.digProgress += 1.0 / Math.max(ticks, 1.0);
        this.method_37908().method_8517(this.method_5628(), cell, Math.min(9, (int)(this.digProgress * 10.0)));
        if (this.digProgress >= 1.0) {
            boolean armed;
            boolean bl = armed = !this.method_6047().method_7960();
            if (state.method_26214((class_1922)this.method_37908(), cell) > 0.0f) {
                this.method_6047().method_7970(1, (class_1309)this, class_1304.field_6173);
            }
            this.method_37908().method_8651(cell, true, (class_1297)this);
            this.pickUp(cell);
            this.stopDigging();
            if (armed && this.method_6047().method_7960()) {
                McFriend.LOGGER.info(this.ярлык() + "Ходок: инструмент сломался — пересчитываю");
                if (!this.replan()) {
                    McFriend.LOGGER.info(this.ярлык() + "Ходок: без инструмента дороги нет, стою");
                    this.stop();
                }
            }
        }
        return true;
    }

    private void stopDigging() {
        if (this.digging != null) {
            this.method_37908().method_8517(this.method_5628(), this.digging, -1);
            this.digging = null;
        }
        this.digProgress = 0.0;
        this.sinceSwing = 0;
    }

    private void chips(class_2338 cell, class_2680 state) {
        class_1937 class_19372 = this.method_37908();
        if (!(class_19372 instanceof class_3218)) {
            return;
        }
        class_3218 level = (class_3218)class_19372;
        class_243 centre = class_243.method_24953((class_2382)cell);
        class_243 toMe = this.method_33571().method_1020(centre);
        class_2350 face = class_2350.method_10142((double)toMe.field_1352, (double)toMe.field_1351, (double)toMe.field_1350);
        level.method_14199((class_2394)new class_2388(class_2398.field_11217, state), centre.field_1352 + (double)face.method_10148() * 0.55, centre.field_1351 + (double)face.method_10164() * 0.55, centre.field_1350 + (double)face.method_10165() * 0.55, 6, 0.12, 0.12, 0.12, 0.02);
    }

    public void method_6091(class_243 input) {
        if ((this.method_5799() || this.method_5771()) && input.field_1350 > 0.0) {
            super.method_6091(new class_243(input.field_1352, input.field_1351, this.method_5799() && this.method_5624() && !this.deepWater() ? 0.57 : 1.0));
            return;
        }
        super.method_6091(input);
    }

    public boolean method_5692(class_6862<class_3611> жидкость, double сила) {
        boolean вВоде;
        boolean тонко;
        if (жидкость != class_3486.field_15517) {
            return super.method_5692(жидкость, сила);
        }
        boolean bl = тонко = Moves.ВОДА_ЧИНИТЬ && this.водаУНог() < 0.3;
        if (тонко) {
            вВоде = super.method_5692(жидкость, 0.0);
        } else if (Moves.ТЕЧЕНИЕ_ВДОЛЬ_ХОДА) {
            class_243 вдоль;
            class_243 толчок = this.толчокТечения();
            вВоде = super.method_5692(жидкость, 0.0);
            class_243 class_2432 = вдоль = вВоде && толчок.method_1027() > 1.0E-10 ? this.вдольХода() : null;
            if (вдоль != null) {
                this.method_18799(this.method_18798().method_1019(вдоль.method_1021(толчок.method_1026(вдоль) * Moves.ДОЛЯ_ТЕЧЕНИЯ)));
            }
        } else {
            вВоде = super.method_5692(жидкость, сила * Math.min(1.0, Moves.ДОЛЯ_ТЕЧЕНИЯ));
        }
        if (вВоде && тонко) {
            this.field_5964.put((Object)class_3486.field_15517, 0.0);
            this.method_38785();
            this.method_5646();
            return false;
        }
        return вВоде;
    }

    double водаУНог() {
        int низ;
        int y;
        class_238 тело = this.method_5829();
        int x = class_3532.method_15357((double)this.method_23317());
        int z = class_3532.method_15357((double)this.method_23321());
        class_2338.class_2339 к = new class_2338.class_2339();
        double верх = Double.NEGATIVE_INFINITY;
        for (y = низ = class_3532.method_15357((double)тело.field_1322); y <= class_3532.method_15357((double)тело.field_1325); ++y) {
            к.method_10103(x, y, z);
            class_3610 вода = this.method_37908().method_8316((class_2338)к);
            if (!вода.method_15767(class_3486.field_15517)) continue;
            верх = Math.max(верх, (double)((float)y + вода.method_15763((class_1922)this.method_37908(), (class_2338)к)));
        }
        if (верх == Double.NEGATIVE_INFINITY) {
            return 0.0;
        }
        for (y = низ; y >= низ - 2; --y) {
            к.method_10103(x, y, z);
            if (this.method_37908().method_8316((class_2338)к).method_15767(class_3486.field_15517)) continue;
            return y == низ ? Math.max(0.0, верх - ((double)низ + 1.0)) : верх - ((double)y + 1.0);
        }
        return 2.0;
    }

    class_243 толчокТечения() {
        class_238 тело = this.method_5829().method_1011(0.001);
        class_243 сумма = class_243.field_1353;
        int клеток = 0;
        double глубина = 0.0;
        class_2338.class_2339 к = new class_2338.class_2339();
        for (int x = class_3532.method_15357((double)тело.field_1323); x < class_3532.method_15384((double)тело.field_1320); ++x) {
            for (int y = class_3532.method_15357((double)тело.field_1322); y < class_3532.method_15384((double)тело.field_1325); ++y) {
                for (int z = class_3532.method_15357((double)тело.field_1321); z < class_3532.method_15384((double)тело.field_1324); ++z) {
                    double верх;
                    к.method_10103(x, y, z);
                    class_3610 вода = this.method_37908().method_8316((class_2338)к);
                    if (!вода.method_15767(class_3486.field_15517) || (верх = (double)((float)y + вода.method_15763((class_1922)this.method_37908(), (class_2338)к))) < тело.field_1322) continue;
                    глубина = Math.max(верх - тело.field_1322, глубина);
                    class_243 течёт = вода.method_15758((class_1922)this.method_37908(), (class_2338)к);
                    сумма = сумма.method_1019(глубина < 0.4 ? течёт.method_1021(глубина) : течёт);
                    ++клеток;
                }
            }
        }
        if (клеток == 0 || сумма.method_1033() <= 0.0) {
            return class_243.field_1353;
        }
        return сумма.method_1021(1.0 / (double)клеток).method_1029().method_1021(0.014);
    }

    private class_243 вдольХода() {
        double z;
        if (this.route.isEmpty() || this.step >= this.route.size()) {
            return null;
        }
        Move ход = this.route.move(this.step);
        double x = ход.to().method_10263() - ход.from().method_10263();
        double по = Math.sqrt(x * x + (z = (double)(ход.to().method_10260() - ход.from().method_10260())) * z);
        if (по < 1.0E-6) {
            int y = ход.to().method_10264() - ход.from().method_10264();
            return y == 0 ? null : new class_243(0.0, (double)Math.signum(y), 0.0);
        }
        return new class_243(x / по, 0.0, z / по);
    }

    private double мимоХода(Move ход) {
        double bz;
        double dz;
        double ax = (double)ход.from().method_10263() + 0.5;
        double az = (double)ход.from().method_10260() + 0.5;
        double bx = (double)ход.to().method_10263() + 0.5;
        double dx = bx - ax;
        double длина = dx * dx + (dz = (bz = (double)ход.to().method_10260() + 0.5) - az) * dz;
        double t = длина < 1.0E-9 ? 0.0 : class_3532.method_15350((double)(((this.method_23317() - ax) * dx + (this.method_23321() - az) * dz) / длина), (double)0.0, (double)1.0);
        return Math.hypot(this.method_23317() - (ax + dx * t), this.method_23321() - (az + dz * t));
    }

    protected float method_6120() {
        return 0.825f;
    }

    private boolean ledgeAhead(Move move) {
        class_2338 to = move.to();
        if (!Terrain.wet((class_1922)this.method_37908(), to)) {
            return false;
        }
        class_2338 under = to.method_10074();
        class_265 floor = this.method_37908().method_8320(under).method_26220((class_1922)this.method_37908(), under);
        return !floor.method_1110() && this.method_23318() < (double)under.method_10264() + floor.method_1105(class_2350.class_2351.field_11052);
    }

    private boolean duck(Move move) {
        int floor = move.to().method_10264();
        double ceiling = Math.min(this.ceiling(this.method_24515(), floor), this.ceiling(move.to(), floor));
        if (this.method_23318() + (double)this.method_17682() <= ceiling - 0.05) {
            return false;
        }
        class_243 v = this.method_18798();
        this.method_18800(v.field_1352, Math.min(v.field_1351, -0.08), v.field_1350);
        return true;
    }

    private double ceiling(class_2338 column, int floor) {
        double пол = (double)this.method_17681() / 2.0;
        for (int up = 1; up <= 3; ++up) {
            class_2338 cell = new class_2338(column.method_10263(), floor + up, column.method_10260());
            class_265 shape = this.method_37908().method_8320(cell).method_26220((class_1922)this.method_37908(), cell);
            double низ = Double.MAX_VALUE;
            for (class_238 кусок : shape.method_1090()) {
                if (!(кусок.field_1320 > 0.5 - пол) || !(кусок.field_1323 < 0.5 + пол) || !(кусок.field_1324 > 0.5 - пол) || !(кусок.field_1321 < 0.5 + пол)) continue;
                низ = Math.min(низ, кусок.field_1322);
            }
            if (!(низ < Double.MAX_VALUE)) continue;
            return (double)cell.method_10264() + низ;
        }
        return Double.MAX_VALUE;
    }

    protected boolean постоять(Move move) {
        Predicate<Move> проба = постоятьНаСтенде.get(this.method_5667());
        return проба != null && проба.test(move);
    }

    public boolean стоит() {
        return this.стоитСейчас;
    }

    private void стоять(Move move) {
        this.стоитСейчас = true;
        this.method_5942().method_6340();
        this.method_5962().method_6239(this.method_23317(), this.method_23318(), this.method_23321(), 1.0);
        class_243 axis = class_243.method_24955((class_2382)move.from());
        double vx = (axis.field_1352 - this.method_23317()) * 0.5;
        double vz = (axis.field_1350 - this.method_23321()) * 0.5;
        double pace = Math.sqrt(vx * vx + vz * vz);
        if (pace > 0.2) {
            vx *= 0.2 / pace;
            vz *= 0.2 / pace;
        }
        this.method_18800(vx, this.method_18798().field_1351, vz);
    }

    protected boolean глядетьГлазами(class_243 куда, boolean работа) {
        return false;
    }

    protected boolean безСознания() {
        return false;
    }

    private void lookUnderFeet(class_2338 cell) {
        double yaw = Math.toRadians(this.field_6283);
        class_243 at = class_243.method_24953((class_2382)cell).method_1031(-Math.sin(yaw) * 0.3, 0.0, Math.cos(yaw) * 0.3);
        if (!this.глядетьГлазами(at, true)) {
            this.method_5988().method_6230(at.field_1352, at.field_1351, at.field_1350, (float)this.method_20240(), 90.0f);
        }
    }

    private boolean спускСадится(Move move) {
        int тиков;
        if (this.method_24828() || this.method_5799() || this.method_5771() || this.method_6101() || !this.спускТормозит()) {
            return false;
        }
        class_243 цель = class_243.method_24955((class_2382)move.to());
        double пол = Terrain.footHeight((class_1922)this.method_37908(), move.to());
        double высота = this.method_23318() - пол;
        if (высота <= 0.02 || this.method_23318() > Terrain.footHeight((class_1922)this.method_37908(), move.from()) + 0.01) {
            return false;
        }
        class_243 скорость = this.method_18798();
        double y = высота;
        double vy = скорость.field_1351;
        for (тиков = 0; y > 0.0 && тиков < 60; y += vy, ++тиков) {
            vy = (vy - 0.08) * 0.98;
        }
        double dx = цель.field_1352 - this.method_23317();
        double dz = цель.field_1350 - this.method_23321();
        double даль = Math.sqrt(dx * dx + dz * dz);
        double ход = скорость.method_37267();
        double нужно = Math.min(Math.max(ход, 0.05), даль / (double)Math.max(1, тиков));
        this.method_5942().method_6340();
        this.method_5962().method_6239(this.method_23317(), this.method_23318(), this.method_23321(), 1.0);
        this.method_18800(даль < 1.0E-4 ? 0.0 : dx / даль * нужно, скорость.field_1351, даль < 1.0E-4 ? 0.0 : dz / даль * нужно);
        this.trace("СПУСК держу", даль);
        return true;
    }

    private static boolean спускПешком(Move move) {
        return (move.kind() == Move.Kind.DESCEND || move.kind() == Move.Kind.DIG) && move.to().method_10264() < move.from().method_10264();
    }

    private boolean спускТормозит() {
        if (this.step + 1 >= this.route.size()) {
            return true;
        }
        Move этот = this.route.move(this.step);
        Move дальше = this.route.move(this.step + 1);
        if (дальше.kind() != Move.Kind.WALK && дальше.kind() != Move.Kind.DESCEND) {
            return true;
        }
        int ax = Integer.signum(этот.to().method_10263() - этот.from().method_10263());
        int az = Integer.signum(этот.to().method_10260() - этот.from().method_10260());
        int bx = дальше.to().method_10263() - дальше.from().method_10263();
        int bz = дальше.to().method_10260() - дальше.from().method_10260();
        return ax != bx || az != bz;
    }

    private void drive(Move move) {
        boolean ducking;
        this.ногиВелиТик = this.field_6012;
        boolean bl = ducking = this.method_5799() && this.duck(move);
        if (!ducking && this.method_5799() && (this.method_23318() < (double)move.to().method_10264() - 0.3 || this.ledgeAhead(move))) {
            this.method_5993().method_6233();
        }
        if (this.method_5799() && !ducking && move.to().method_10264() < move.from().method_10264() && this.method_23318() > (double)move.to().method_10264() + 0.05) {
            this.method_6093();
        }
        if (this.method_5771() && this.method_23318() < (double)move.to().method_10264() - 0.3) {
            this.method_5993().method_6233();
        }
        if (move.kind() == Move.Kind.SWIM && move.to().method_10264() != move.from().method_10264()) {
            if (move.to().method_10264() > move.from().method_10264() && this.method_5799()) {
                this.method_5993().method_6233();
            }
            if (!this.rungDone(move)) {
                this.rungDrive(move);
                return;
            }
        }
        if (move.kind() == Move.Kind.LADDER) {
            if (move.to().method_10264() > move.from().method_10264() && this.method_6101()) {
                this.method_5993().method_6233();
            }
            if (!this.rungDone(move)) {
                this.rungDrive(move);
                return;
            }
        }
        if (WalkerEntity.спускПешком(move) && this.спускСадится(move)) {
            return;
        }
        class_243 centre = class_243.method_24955((class_2382)this.route.target(this.step));
        double dx = this.method_23317() - centre.field_1352;
        double dz = this.method_23321() - centre.field_1350;
        this.trace(move.kind().toString(), Math.sqrt(dx * dx + dz * dz));
        this.method_5962().method_6239(centre.field_1352, centre.field_1351, centre.field_1350, this.approach(move, dx, dz));
        if (move.kind() == Move.Kind.PILLAR) {
            this.lookUnderFeet(Moves.placed(move));
        } else {
            class_2338 впереди = this.route.target(Math.min(this.step + 2, this.route.size() - 1));
            class_243 дорога = class_243.method_24955((class_2382)впереди).method_1031(0.0, (double)this.method_5751(), 0.0);
            class_243 глаза = this.method_33571();
            double неБлиже = 3.0;
            if (дорога.method_1022(глаза) < неБлиже) {
                double вбокX = дорога.field_1352 - глаза.field_1352;
                double вбокZ = дорога.field_1350 - глаза.field_1350;
                double вбок = Math.sqrt(вбокX * вбокX + вбокZ * вбокZ);
                if (вбок < 0.3) {
                    class_243 ход = class_243.method_1030((float)0.0f, (float)this.method_36454());
                    вбокX = ход.field_1352;
                    вбокZ = ход.field_1350;
                    вбок = Math.max(1.0E-6, Math.sqrt(вбокX * вбокX + вбокZ * вбокZ));
                }
                дорога = new class_243(глаза.field_1352 + вбокX / вбок * неБлиже, дорога.field_1351, глаза.field_1350 + вбокZ / вбок * неБлиже);
            }
            if (!this.глядетьГлазами(дорога, false)) {
                this.method_5988().method_20248(centre.field_1352, centre.field_1351 + (double)this.method_5751(), centre.field_1350);
            }
        }
        double lift = Terrain.footHeight((class_1922)this.method_37908(), this.route.target(this.step)) - this.method_23318();
        if (move.kind() == Move.Kind.ASCEND && this.method_24828() && lift > 0.3 && dx * dx + dz * dz < 1.9599999999999997) {
            this.method_5993().method_6233();
        }
        if (++this.stuck > 40) {
            this.jammed(move);
            this.blame(move, "застрял перед прыжком");
            this.carryOn("застрял перед прыжком");
        }
    }

    private void jammed(Move move) {
        boolean here;
        class_2338 where = this.method_24515();
        double floor = Terrain.footHeight((class_1922)this.method_37908(), where);
        double from = Terrain.footHeight((class_1922)this.method_37908(), move.from());
        double to = Terrain.footHeight((class_1922)this.method_37908(), move.to());
        double rise = to - floor;
        double dx = (double)move.to().method_10263() + 0.5 - this.method_23317();
        double dz = (double)move.to().method_10260() + 0.5 - this.method_23321();
        double gap = Math.sqrt(dx * dx + dz * dz);
        double speed = this.method_18798().method_37267();
        boolean bl = here = where.method_10263() == move.from().method_10263() && where.method_10260() == move.from().method_10260();
        Object why = !here ? "он не в клетке, из которой ход планировался — стоит в " + where.method_23854() : (rise > 1.25 ? String.format("подъём %.2f, а прыжок берёт %.2f — не допрыгнуть", rise, 1.25) : (this.field_5976 ? "упёрся в стену и продолжает толкаться" : (speed < 0.01 ? "стоит на месте, но ни во что не упёрся — его держит что-то ещё" : "идёт, но не приближается — цель хода недостижима с этого места")));
        McFriend.LOGGER.info(this.ярлык() + "Ходок: ЗАСТРЯЛ на ходу {} из {} | {} {} -> {}", new Object[]{this.step, this.route.size(), move.kind(), move.from().method_23854(), move.to().method_23854()});
        McFriend.LOGGER.info("   где он:     {} = клетка {}", (Object)String.format("%.2f, %.2f, %.2f", this.method_23317(), this.method_23318(), this.method_23321()), (Object)where.method_23854());
        McFriend.LOGGER.info("   полы:       под ним {} | у начала хода {} | у цели {}", new Object[]{String.format("%.2f", floor), String.format("%.2f", from), String.format("%.2f", to)});
        McFriend.LOGGER.info("   подъём:     {} | переступает {} | прыжок берёт {}", new Object[]{String.format("%+.2f", rise), String.format("%.2f", this.method_45325(class_5134.field_47761)), String.format("%.2f", 1.25)});
        McFriend.LOGGER.info("   ход:        до цели {} | скорость {} | земля {} | упёрся {}", new Object[]{String.format("%.2f", gap), String.format("%.3f", speed), this.method_24828(), this.field_5976});
        McFriend.LOGGER.info("   ВЫВОД:      {}", why);
    }

    private double approach(Move move, double dx, double dz) {
        if (this.glide() < 1.0) {
            return 0.0;
        }
        if (this.step < this.route.size() - 1) {
            return 1.0;
        }
        if (move.kind() == Move.Kind.JUMP) {
            return 1.0;
        }
        double gap = Math.sqrt(dx * dx + dz * dz);
        if (gap >= 0.9) {
            return 1.0;
        }
        double part = (gap - 0.45) / 0.45;
        return class_3532.method_15350((double)(0.5 + 0.5 * part), (double)0.5, (double)1.0);
    }

    private double glide() {
        if (!this.method_24828() || this.method_5799() || this.route.isEmpty()) {
            return 1.0;
        }
        double friction = this.method_37908().method_8320(this.method_23314()).method_26204().method_9499();
        if (friction <= 0.61) {
            return 1.0;
        }
        double keep = friction * 0.91;
        double[] stop = this.nextStop();
        if (stop == null) {
            return 1.0;
        }
        double allowed = stop[1] + stop[0] * (1.0 - keep) / keep;
        double speed = this.method_18798().method_37267();
        return speed > allowed ? 0.0 : 1.0;
    }

    private double[] nextStop() {
        double lastX = this.method_23317();
        double lastZ = this.method_23321();
        double along = 0.0;
        for (int i = this.step; i < this.route.size() && i < this.step + 8; ++i) {
            Move move = this.route.move(i);
            if (move.kind() == Move.Kind.JUMP || move.kind() == Move.Kind.DROP) {
                return null;
            }
            class_243 centre = class_243.method_24955((class_2382)move.to());
            along += Math.sqrt((centre.field_1352 - lastX) * (centre.field_1352 - lastX) + (centre.field_1350 - lastZ) * (centre.field_1350 - lastZ));
            lastX = centre.field_1352;
            lastZ = centre.field_1350;
            if (along > 5.0) {
                return null;
            }
            if (i == this.route.size() - 1) {
                double[] dArray;
                if (this.next.isEmpty()) {
                    double[] dArray2 = new double[2];
                    dArray2[0] = along;
                    dArray = dArray2;
                    dArray2[1] = 0.0;
                } else {
                    dArray = null;
                }
                return dArray;
            }
            double turn = WalkerEntity.turn(move, this.route.move(i + 1));
            if (turn >= 60.0) {
                return new double[]{along, 0.03};
            }
            if (!(turn >= 25.0)) continue;
            return new double[]{along, 0.1};
        }
        return null;
    }

    private static double turn(Move one, Move two) {
        double ax = one.to().method_10263() - one.from().method_10263();
        double az = one.to().method_10260() - one.from().method_10260();
        double bx = two.to().method_10263() - two.from().method_10263();
        double bz = two.to().method_10260() - two.from().method_10260();
        double a = Math.sqrt(ax * ax + az * az);
        double b = Math.sqrt(bx * bx + bz * bz);
        if (a < 1.0E-6 || b < 1.0E-6) {
            return 0.0;
        }
        double cos = class_3532.method_15350((double)((ax * bx + az * bz) / (a * b)), (double)-1.0, (double)1.0);
        return Math.toDegrees(Math.acos(cos));
    }

    private void lookAhead() {
        if (this.route.isEmpty() || this.route.reached()) {
            return;
        }
        if (this.thinking != null || !this.next.isEmpty()) {
            return;
        }
        McFriend.LOGGER.info(this.ярлык() + "Ходок: кусок кончается ({} из {}) — считаю продолжение от {}", new Object[]{this.step, this.route.size(), this.route.target(this.route.size() - 1).method_23854()});
        this.begin(this.running, "продолжение", false, true);
    }

    private void unfinished(Set<class_2338> gone, Set<class_2338> put, Set<class_2338> dry) {
        if (this.route == null || this.route.isEmpty()) {
            return;
        }
        ArrayList<class_2338> breaks = new ArrayList<class_2338>();
        boolean lays = this.body().laying().state() != null;
        for (int i = Math.max(0, this.step); i < this.route.size(); ++i) {
            Move move = this.route.move(i);
            if (move.kind() == Move.Kind.DRY_SHAFT) {
                gone.addAll(move.breaks());
                put.addAll(Moves.shaftWalls((class_1922)this.method_37908(), move.from()));
                dry.add(move.from().method_10062());
                dry.add(move.from().method_10084().method_10062());
                continue;
            }
            breaks.clear();
            Moves.broken((class_1922)this.method_37908(), move.from(), move.to(), this.method_17682(), this.method_17681(), move.kind(), breaks);
            gone.addAll(breaks);
            class_2338 block = Moves.placed(move);
            if (block == null || !lays) continue;
            put.add(block.method_10062());
        }
    }

    private void arrived() {
        if (this.fleeing) {
            McFriend.LOGGER.info(this.ярлык() + "Ходок: отошёл от опасности в {}", (Object)this.method_24515().method_23854());
            this.calm();
            return;
        }
        if (this.route.reached()) {
            if (this.выходНаверх != null && !this.наверхПоход) {
                McFriend.LOGGER.info(this.ярлык() + "Ходок: выбрался наверх в {} — теперь к цели {}", (Object)this.выходНаверх.method_23854(), (Object)this.goal.method_23854());
                this.выходНаверх = null;
                this.closest = Double.MAX_VALUE;
                this.fruitless = 0;
                this.replan();
                return;
            }
            McFriend.LOGGER.info(this.ярлык() + "Ходок: дошёл до {}", (Object)this.goal.method_23854());
            this.stop();
            return;
        }
        this.carryOn("маршрут кончился, до цели не дошёл");
    }

    protected boolean плывётПоДелу() {
        return false;
    }

    public boolean fleeing() {
        return this.fleeing;
    }

    protected Danger злыеРядом() {
        return Danger.NONE;
    }

    private boolean злойБлизко() {
        return СПОСОБ_ЗЛЫЕ >= 6 && this.field_6012 - this.злойДоТик <= 10 && this.злойДо < 16.0;
    }

    private void угроза() {
        int вход;
        long сейчас;
        Danger злые;
        block15: {
            double доМеня;
            boolean сЗемли;
            block14: {
                if (СПОСОБ_ЗЛЫЕ < 3 || this.fleeing || this.goal == null || this.выбираюсь > 0 || this.method_37908().field_9236 || this.field_6012 % 5 != 0) {
                    return;
                }
                сЗемли = !this.leaping && (this.method_24828() || this.method_5799());
                Danger danger = злые = this.объезжатьЗлых() ? this.злыеРядом() : Danger.NONE;
                if (!злые.есть()) {
                    this.сменаНаХоду = false;
                    return;
                }
                сейчас = this.method_37908().method_8510();
                class_2338 тут = this.method_24515();
                доМеня = злые.дальность(тут);
                boolean идёт = !this.route.isEmpty() && this.step < this.route.size();
                this.злойДо = доМеня;
                this.злойДоТик = this.field_6012;
                if (!идёт) {
                    if (this.rejoinAt < 0 && сЗемли) {
                        double d = СПОСОБ_ЗЛЫЕ >= 6 ? 10.0 : 16.0;
                        if (доМеня < d && сейчас - this.отбегВ >= 20L) {
                            this.отбег(злые, доМеня);
                        }
                    }
                    return;
                }
                if (this.rejoinAt >= 0) {
                    return;
                }
                вход = -1;
                double тревога = СПОСОБ_ЗЛЫЕ >= 6 ? 10.0 : 16.0;
                for (int i = this.step; i < this.route.size(); ++i) {
                    double д = злые.дальность(this.route.target(i));
                    if (!(д < тревога) || !(д < доМеня - 1.0)) continue;
                    вход = i;
                    break;
                }
                if (вход < 0 || this.объездИдёт) {
                    return;
                }
                if (СПОСОБ_ЗЛЫЕ == 3) break block14;
                if (вход != this.step) break block15;
                double d = злые.дальность(this.route.target(this.step));
                double d2 = СПОСОБ_ЗЛЫЕ >= 6 ? 6.0 : 8.0;
                if (!(d < d2)) break block15;
            }
            if (сЗемли && сейчас - this.отбегВ >= 20L) {
                this.отбег(злые, доМеня);
            }
            return;
        }
        int выход = -1;
        for (int i = вход + 1; i < this.route.size(); ++i) {
            if (!(злые.дальность(this.route.target(i)) >= 20.0)) continue;
            выход = i;
            break;
        }
        if (сейчас - this.объездВ < (long)(выход < 0 ? 60 : 10)) {
            return;
        }
        this.объезд(вход, выход, сейчас);
    }

    protected boolean объезжатьЗлых() {
        return true;
    }

    private void сменуДорогиСбросить() {
        this.объездИдёт = false;
        this.объездХвост = List.of();
        this.своя = List.of();
        this.ждуСвою = false;
    }

    private void объезд(int вход, int выход, long сейчас) {
        int резать;
        int n = резать = СПОСОБ_ЗЛЫЕ >= 6 ? Math.max(this.step, Math.min(вход - 1, this.step + 3)) : this.step;
        if (СПОСОБ_ЗЛЫЕ >= 6) {
            Danger злые = this.злыеРядом();
            while (резать > this.step && злые.дальность(this.route.target(резать)) < 14.0) {
                --резать;
            }
        }
        class_2338 от = this.route.target(резать);
        class_2338 куда = выход < 0 ? null : this.route.target(выход);
        this.объездХвост = выход < 0 ? List.of() : List.copyOf(this.route.moves().subList(выход + 1, this.route.size()));
        this.объездДошёлБы = выход >= 0 && this.route.reached();
        this.объездДоСвоей = выход >= 0;
        this.объездИдёт = true;
        this.объездВ = сейчас;
        this.сменаНаХоду = true;
        ++this.объездов;
        McFriend.LOGGER.info(this.ярлык() + "Ходок: злой у дороги (ход {} из {}) — объезд на ходу от {} {}", new Object[]{вход + 1, this.route.size(), от.method_23854(), куда == null ? "до цели: за злым своей дороги нет" : "до своей дороги в " + куда.method_23854()});
        this.next = Route.NONE;
        this.route = new Route(List.copyOf(this.route.moves().subList(0, резать + 1)), false, this.route.visited(), false, this.route.clipped());
        this.closest = Double.MAX_VALUE;
        this.fruitless = 0;
        this.ближеТик = сейчас;
        if (куда != null) {
            this.begin(this.running, "объезд", false, true, от, куда);
        } else {
            this.begin(this.running, "объезд до цели", false, true);
        }
    }

    private void отбег(Danger злые, double доМеня) {
        boolean считается;
        long сейчас;
        this.отбегВ = сейчас = this.method_37908().method_8510();
        long начал = System.nanoTime();
        Route прочь = Escape.find((class_1922)this.method_37908(), this.method_24515(), this.body(), злые, СПОСОБ_ЗЛЫЕ >= 6 ? 16 : 22, 26, 2500);
        double мс = (double)(System.nanoTime() - начал) / 1000000.0;
        TickMeter.searched(мс);
        if (прочь.moves().isEmpty()) {
            McFriend.LOGGER.info(this.ярлык() + "Ходок: злой в {} бл, а отбежать некуда", (Object)String.format(Locale.ROOT, "%.0f", доМеня));
            return;
        }
        boolean идёт = !this.route.isEmpty() && this.step < this.route.size();
        boolean bl = считается = СПОСОБ_ЗЛЫЕ >= 5 && !идёт && this.thinking != null && this.rejoinAt < 0 && !this.объездИдёт;
        if (СПОСОБ_ЗЛЫЕ >= 5 && !считается) {
            if (this.объездИдёт) {
                this.своя = this.объездХвост;
                this.свояДошла = this.объездДошёлБы;
            } else if (идёт) {
                ArrayList<Move> остаток = new ArrayList<Move>(this.route.moves().subList(Math.min(this.step + 1, this.route.size()), this.route.size()));
                boolean дошла = this.route.reached();
                if (!this.next.isEmpty()) {
                    остаток.addAll(this.next.moves());
                    дошла = this.next.reached();
                }
                this.своя = List.copyOf(остаток);
                this.свояДошла = дошла;
            }
        } else if (СПОСОБ_ЗЛЫЕ < 5) {
            this.своя = List.of();
        }
        if (!считается && this.thinking != null) {
            this.thinking.drop();
            this.thinking = null;
        }
        this.ждуСвою = считается;
        this.rejoinAt = -1;
        this.stopDigging();
        this.объездИдёт = false;
        this.объездХвост = List.of();
        this.сменаНаХоду = true;
        ++this.отбегов;
        this.route = new Route(прочь.moves(), false, прочь.visited(), false, 0);
        this.next = Route.NONE;
        this.ждуЗапасС = -1;
        this.step = 0;
        this.stuck = 0;
        this.traced = 0;
        this.closest = Double.MAX_VALUE;
        this.fruitless = 0;
        this.ближеТик = сейчас;
        this.running = true;
        this.applyDefaultSpeed();
        McFriend.LOGGER.info(this.ярлык() + "Ходок: злой в {} бл — отбегаю в {} ({} ходов; отбег сосчитан за {} мс в тике, клеток {}), {}", new Object[]{String.format(Locale.ROOT, "%.0f", доМеня), this.route.target(this.route.size() - 1).method_23854(), this.route.size(), String.format(Locale.ROOT, "%.1f", мс), прочь.visited(), считается ? "дорога к цели считается дальше — вернусь на неё" : (!this.своя.isEmpty() ? "потом на свою дорогу" : "дорогу к цели считаю оттуда")});
        if (считается) {
            return;
        }
        if (!this.своя.isEmpty() && this.вернуться()) {
            return;
        }
        this.begin(true, "от злого", false, true);
    }

    private boolean вернуться() {
        if (this.своя.isEmpty() || this.goal == null) {
            return false;
        }
        Danger злые = this.злыеРядом();
        boolean идёт = !this.route.isEmpty() && this.step < this.route.size();
        class_2338 от = идёт ? this.route.target(this.route.size() - 1) : this.standingCell();
        int куда = -1;
        double лучше = Double.MAX_VALUE;
        for (int i = 0; i < this.своя.size(); ++i) {
            double д;
            class_2338 клетка = this.своя.get(i).to();
            if (злые.есть() && злые.дальность(клетка) < 20.0 || !((д = Math.sqrt(клетка.method_10262((class_2382)от))) <= лучше)) continue;
            лучше = д;
            куда = i;
        }
        if (куда < 0) {
            McFriend.LOGGER.info(this.ярлык() + "Ходок: вся своя дорога у злых ({} ходов) — считаю новую", (Object)this.своя.size());
            this.своя = List.of();
            return false;
        }
        class_2338 клетка = this.своя.get(куда).to();
        McFriend.LOGGER.info(this.ярлык() + "Ходок: на свою дорогу — от {} до её хода {} из {} в {} ({} бл)", new Object[]{от.method_23854(), куда + 1, this.своя.size(), клетка.method_23854(), String.format(Locale.ROOT, "%.0f", лучше)});
        this.объездХвост = List.copyOf(this.своя.subList(куда + 1, this.своя.size()));
        this.объездДошёлБы = this.свояДошла;
        this.объездДоСвоей = true;
        this.объездИдёт = true;
        this.объездВ = this.method_37908().method_8510();
        this.сменаНаХоду = true;
        this.next = Route.NONE;
        if (!идёт) {
            this.ждуЗапасС = this.field_6012;
        }
        this.begin(true, "на свою дорогу", false, true, от, клетка);
        return true;
    }

    protected void fled() {
    }

    private void instinct() {
        boolean going;
        if (++this.heatAge >= 4) {
            this.heatAge = 0;
            this.heat = Heat.of((class_1922)this.method_37908());
        }
        if (this.fleeing) {
            if (!this.route.isEmpty()) {
                return;
            }
            if (this.thinking != null) {
                this.thinking.drop();
                this.thinking = null;
            }
            this.calm();
        }
        int here = this.heat.body(this.method_24515());
        boolean bl = going = !this.route.isEmpty() || this.thinking != null;
        if (this.method_5771() || here == 0) {
            this.flee(this.method_5771() ? "в лаве" : "огонь в самой клетке");
            return;
        }
        if (this.наКостре()) {
            this.flee(new Campfires((class_1922)this.method_37908()), 1, "стоит на костре");
            return;
        }
        if (!going && here < 3) {
            this.flee("огонь ближе трёх клеток");
            return;
        }
        if (!going && this.water()) {
            return;
        }
        if (going && this.flooded()) {
            return;
        }
        if (this.goal != null && !this.route.isEmpty() && this.method_37908().method_8510() - this.heatReplanAt >= 20L) {
            class_2338 hot = this.aheadHot();
            if (hot != null && this.heatReplanCell != null && hot.method_10262((class_2382)this.heatReplanCell) <= 4.0 && this.method_37908().method_8510() - this.heatReplanAt < 200L) {
                if (!this.heatSameSaid) {
                    this.heatSameSaid = true;
                    McFriend.LOGGER.info(this.ярлык() + "Ходок: у огня {} обхода нет — иду той же дорогой", (Object)hot.method_23854());
                }
            } else if (hot != null) {
                this.heatReplanAt = this.method_37908().method_8510();
                this.heatReplanCell = hot.method_10062();
                this.heatSameSaid = false;
                ++обходовОгня;
                McFriend.LOGGER.info(this.ярлык() + "Ходок: на пути огонь у {} — ищу дорогу в обход", (Object)hot.method_23854());
                this.replan();
            }
        }
    }

    private boolean наКостре() {
        class_238 тело = this.method_5829().method_1011(0.001);
        for (class_2338 клетка : class_2338.method_10097((class_2338)class_2338.method_49637((double)тело.field_1323, (double)тело.field_1322, (double)тело.field_1321), (class_2338)class_2338.method_49637((double)тело.field_1320, (double)Math.min(тело.field_1325, тело.field_1322 + 1.0), (double)тело.field_1324))) {
            if (!Terrain.litCampfire(this.method_37908().method_8320(клетка))) continue;
            return true;
        }
        return false;
    }

    private class_2338 aheadHot() {
        int last = Math.min(this.route.size(), this.step + 6);
        for (int i = this.step; i < last; ++i) {
            class_2338 cell = this.route.target(i);
            if (this.heat.body(cell) > 1) continue;
            return cell;
        }
        return null;
    }

    private boolean water() {
        if (this.method_5799()) {
            boolean отошёл;
            if (this.плывётПоДелу()) {
                return false;
            }
            long сейчас = this.method_37908().method_8510();
            if (сейчас < this.берегИскатьВ) {
                return false;
            }
            Hazard wet = Flood.wet((class_1922)this.method_37908());
            final Danger злые = this.злыеРядом();
            Hazard простоВода = wet;
            if (злые.есть()) {
                final Hazard вода = wet;
                wet = new Hazard(){

                    @Override
                    public int body(class_2338 feet) {
                        return вода.body(feet) >= 1 && злые.дальность(feet) >= 8.0 ? 1 : 0;
                    }

                    @Override
                    public double toll(class_2338 feet, double walkCost) {
                        return вода.toll(feet, walkCost) + злые.toll(feet, walkCost);
                    }
                };
            }
            Snapshot снимок = Snapshot.around(this.method_37908(), this.method_24515(), 42);
            Set<Router.Leap> нельзя = Moves.ВОДА_ЧИНИТЬ ? this.banned() : Set.of();
            Route берег = Escape.find(снимок, this.method_24515(), this.body(), wet, 1, 40, 6000, нельзя);
            if (берег.moves().isEmpty() && злые.есть()) {
                берег = Escape.find(снимок, this.method_24515(), this.body(), простоВода, 1, 40, 6000, нельзя);
            }
            if (!(отошёл = this.flee(берег, "в воде — выбираюсь на сушу"))) {
                this.берегИскатьВ = сейчас + 20L;
            }
            return отошёл;
        }
        this.refreshFlood();
        if (this.flood.flowing() && this.flood.body(this.method_24515()) <= 1) {
            return this.flee(this.flood, 3, "рядом разливается вода");
        }
        return false;
    }

    private boolean flooded() {
        this.refreshFlood();
        return this.flood.flowing() && this.flood.body(this.method_24515()) <= 1 && this.flee(this.flood, 3, "на пути разливается вода");
    }

    private void refreshFlood() {
        class_1937 class_19372;
        if (++this.floodAge >= 4 && (class_19372 = this.method_37908()) instanceof class_3218) {
            class_3218 server = (class_3218)class_19372;
            this.floodAge = 0;
            this.flood = Flood.around(server, this.method_24515());
        }
    }

    private void flee(String why) {
        this.flee(this.heat, 5, why);
    }

    private boolean flee(Hazard hazard, int enough, String why) {
        return this.flee(Escape.find((class_1922)this.method_37908(), this.method_24515(), this.body(), hazard, enough), why);
    }

    private boolean flee(Route escape, String why) {
        if (escape.moves().isEmpty()) {
            if (this.method_37908().method_8510() - this.nowhereAt >= 40L) {
                this.nowhereAt = this.method_37908().method_8510();
                McFriend.LOGGER.info(this.ярлык() + "Ходок: ОПАСНО — {}, а отойти некуда", (Object)why);
            }
            return false;
        }
        if (this.goal != null && this.orderedBy != null) {
            this.resumeGoal = this.goal;
            this.resumeOwner = this.orderedBy;
        }
        if (this.thinking != null) {
            this.thinking.drop();
            this.thinking = null;
        }
        this.leaping = false;
        this.stopDigging();
        this.rejoinAt = -1;
        this.fleeing = true;
        this.goal = escape.moves().get(escape.moves().size() - 1).to();
        this.route = escape;
        this.next = Route.NONE;
        this.step = 0;
        this.stuck = 0;
        this.running = true;
        this.applyDefaultSpeed();
        this.fled();
        McFriend.LOGGER.info(this.ярлык() + "Ходок: ОПАСНО — {}, отхожу в {} ({} ходов)", new Object[]{why, this.goal.method_23854(), escape.moves().size()});
        return true;
    }

    private class_2338 cooler(class_2338 destination) {
        Heat around = Heat.of((class_1922)this.method_37908());
        if (around.body(destination) >= 3) {
            return destination;
        }
        Route aside = Escape.find((class_1922)this.method_37908(), destination, this.body(), around);
        return aside.moves().isEmpty() ? destination : aside.moves().get(aside.moves().size() - 1).to();
    }

    private void calm() {
        this.fleeing = false;
        class_2338 goal = this.resumeGoal;
        UUID owner = this.resumeOwner;
        this.resumeGoal = null;
        this.resumeOwner = null;
        this.stop();
        if (goal != null) {
            class_1657 who = owner == null ? null : this.method_37908().method_18470(owner);
            McFriend.LOGGER.info(this.ярлык() + "Ходок: продолжаю путь к {}", (Object)goal.method_23854());
            this.sendTo(goal, who);
        }
    }

    private double maxLeap() {
        Moves.Body body = this.body();
        return Math.max(1.0 / body.walkCost(), Moves.airSpeed(body));
    }

    private boolean mustBrake(double ux, double uz) {
        double nz;
        if (this.step + 1 >= this.route.size()) {
            return true;
        }
        Move next = this.route.move(this.step + 1);
        double nx = next.to().method_10263() - next.from().method_10263();
        double len = Math.sqrt(nx * nx + (nz = (double)(next.to().method_10260() - next.from().method_10260())) * nz);
        if (len < 1.0E-4) {
            return true;
        }
        return nx / len * ux + nz / len * uz < 0.7;
    }

    private void crash(Move move) {
        double planned;
        ++this.счёт.врезался;
        class_238 box = this.method_5829().method_1009(0.02, 0.0, 0.02);
        ArrayList<class_2338> touched = new ArrayList<class_2338>(2);
        block0: for (class_2338 cell : class_2338.method_10097((class_2338)class_2338.method_49637((double)box.field_1323, (double)box.field_1322, (double)box.field_1321), (class_2338)class_2338.method_49637((double)box.field_1320, (double)box.field_1325, (double)box.field_1324))) {
            class_2680 state = this.method_37908().method_8320(cell);
            class_265 shape = state.method_26220((class_1922)this.method_37908(), cell);
            if (shape.method_1110()) continue;
            for (class_238 part : shape.method_1090()) {
                if (!part.method_996(cell).method_994(box)) continue;
                touched.add(cell.method_10062());
                continue block0;
            }
        }
        ArrayList<class_2338> paid = new ArrayList<class_2338>(6);
        Moves.broken((class_1922)this.method_37908(), move.from(), move.to(), this.method_17682(), this.method_17681(), move.kind(), paid);
        class_2338 guilty = null;
        boolean known = false;
        for (class_2338 cell : touched) {
            if (paid.contains(cell)) {
                guilty = cell;
                known = true;
                break;
            }
            if (guilty != null) continue;
            guilty = cell;
        }
        class_243 from = class_243.method_24955((class_2382)move.from());
        double offX = this.method_23317() - from.field_1352;
        double offZ = this.method_23321() - from.field_1350;
        double along = offX * this.leapX + offZ * this.leapZ;
        double side = -offX * this.leapZ + offZ * this.leapX;
        double takeoff = Terrain.footHeight((class_1922)this.method_37908(), move.from());
        double landing = Terrain.footHeight((class_1922)this.method_37908(), move.to());
        double flat = Math.sqrt(from.method_1025(class_243.method_24955((class_2382)move.to())));
        double air = move.kind() == Move.Kind.DROP ? Moves.fallTicks(takeoff - landing) : Moves.jumpTicks(landing - takeoff);
        double d = planned = air <= 0.0 ? 0.0 : flat / air;
        String why = guilty == null ? "коробка ни во что не упирается — упёрся кто-то другой, не блок" : (known ? "план ЗНАЛ про эту клетку и заплатил за снос, а руки её не сломали" : (this.method_23318() < takeoff - 0.01 ? String.format("дуга ушла ниже пола отрыва на %.2f — коридор туда не смотрит", takeoff - this.method_23318()) : (Math.abs(side) > (double)this.method_17681() / 2.0 ? String.format("снесло вбок на %.2f, а коридор щупал полосу шириной %.2f", Math.abs(side), Float.valueOf(this.method_17681())) : "ни одна из известных причин не подходит")));
        McFriend.LOGGER.info(this.ярлык() + "Ходок: УДАР на тике {} | ход {} {} -> {}", new Object[]{this.airTicks, move.kind(), move.from().method_23854(), move.to().method_23854()});
        McFriend.LOGGER.info("   задел:      {}", (Object)(touched.isEmpty() ? "ничего" : ((Object)touched).toString()));
        if (guilty != null) {
            McFriend.LOGGER.info("   это:        {} | в коридоре: {}", (Object)this.method_37908().method_8320(guilty).method_26204().method_9518().getString(), (Object)(known ? "ДА" : "нет"));
        }
        McFriend.LOGGER.info("   где он:     {} | вбок {} | прошёл {} из {}", new Object[]{String.format("%.2f, %.2f, %.2f", this.method_23317(), this.method_23318(), this.method_23321()), String.format("%+.2f", side), String.format("%.2f", along), String.format("%.2f", flat)});
        McFriend.LOGGER.info("   высота:     ноги {} | пол отрыва {} | пол посадки {}", new Object[]{String.format("%.2f", this.method_23318()), String.format("%.2f", takeoff), String.format("%.2f", landing)});
        McFriend.LOGGER.info("   скорость:   оторвался {} | план закладывал {}", (Object)String.format("%.3f", this.launchSpeed), (Object)String.format("%.3f", planned));
        McFriend.LOGGER.info("   ВЫВОД:      {}", (Object)why);
    }

    private void afloat(Move move) {
        if (this.reached(this.route.target(this.step))) {
            ++this.step;
            this.stuck = 0;
            if (this.step >= this.route.size()) {
                this.arrived();
            }
            return;
        }
        if (this.method_23318() < Terrain.footHeight((class_1922)this.method_37908(), move.from()) - 0.5) {
            McFriend.LOGGER.info(this.ярлык() + "Ходок: сорвался в воду с {} перед прыжком, пересчитываю", (Object)move.from().method_23854());
            this.blame(move, "сорвался в воду перед прыжком");
            this.carryOn("сорвался в воду перед прыжком");
            return;
        }
        if (move.kind() == Move.Kind.DROP) {
            this.drive(move);
            return;
        }
        if (++this.stuck > 40) {
            McFriend.LOGGER.info(this.ярлык() + "Ходок: из воды не прыгнуть на {}, пересчитываю", (Object)move.to().method_23854());
            this.blame(move, "прыжок из воды");
            this.carryOn("прыжок из воды");
        }
    }

    private void leap(Move move) {
        this.ногиВелиТик = this.field_6012;
        class_243 landing = class_243.method_24955((class_2382)move.to());
        double dx = landing.field_1352 - this.method_23317();
        double dz = landing.field_1350 - this.method_23321();
        double flat = Math.sqrt(dx * dx + dz * dz);
        if (!this.leaping) {
            boolean crooked;
            if (!this.method_24828()) {
                if (this.method_5799() || this.method_5771()) {
                    this.afloat(move);
                }
                return;
            }
            if (move.kind() == Move.Kind.DROP && this.reached(this.route.target(this.step))) {
                ++this.step;
                this.stuck = 0;
                if (this.step >= this.route.size()) {
                    this.arrived();
                }
                return;
            }
            class_243 from = class_243.method_24955((class_2382)move.from());
            if (this.method_23318() < Terrain.footHeight((class_1922)this.method_37908(), move.from()) - 0.5) {
                McFriend.LOGGER.info(this.ярлык() + "Ходок: сорвался с {} перед прыжком, пересчитываю", (Object)move.from().method_23854());
                this.blame(move, "сорвался с кромки перед прыжком");
                this.carryOn("сорвался с кромки перед прыжком");
                return;
            }
            double lineX = landing.field_1352 - from.field_1352;
            double lineZ = landing.field_1350 - from.field_1350;
            double lineLen = Math.sqrt(lineX * lineX + lineZ * lineZ);
            double ux = lineLen < 1.0E-4 ? 0.0 : lineX / lineLen;
            double uz = lineLen < 1.0E-4 ? 0.0 : lineZ / lineLen;
            double offX = this.method_23317() - from.field_1352;
            double offZ = this.method_23321() - from.field_1350;
            double along = offX * ux + offZ * uz;
            double side = -offX * uz + offZ * ux;
            double edge = Terrain.footingReach((class_1922)this.method_37908(), move.from(), ux, uz) + (double)this.method_17681() / 2.0 - 0.1 - this.maxLeap();
            edge = Math.max(0.0, edge);
            double rise = Terrain.footHeight((class_1922)this.method_37908(), move.to()) - this.method_23318();
            boolean sliding = move.kind() == Move.Kind.DROP;
            double air = Math.ceil(sliding ? Moves.fallTicks(-rise) : Moves.jumpTicks(rise));
            double ceiling = sliding ? 1.0 / this.body().walkCost() : this.maxLeap();
            boolean enough = flat <= air * ceiling * 0.9;
            boolean bl = crooked = Math.abs(side) > 0.15;
            if ((crooked || !enough) && along < edge) {
                double aimX = from.field_1352 + ux * edge;
                double aimZ = from.field_1350 + uz * edge;
                this.method_5962().method_6239(aimX, from.field_1351, aimZ, 1.0);
                class_243 кромка = new class_243(aimX, from.field_1351 + (double)this.method_5751(), aimZ);
                class_243 глазаСейчас = this.method_33571();
                if (кромка.method_1022(глазаСейчас) < 3.0) {
                    кромка = new class_243(глазаСейчас.field_1352 + ux * 3.0, кромка.field_1351, глазаСейчас.field_1350 + uz * 3.0);
                }
                if (!this.глядетьГлазами(кромка, false)) {
                    this.method_5988().method_20248(кромка.field_1352, кромка.field_1351, кромка.field_1350);
                }
                this.trace("К КРОМКЕ до неё " + String.format("%.2f", edge - along), flat);
                return;
            }
            double need = flat / air;
            double have = this.method_18798().method_37267();
            double landRoom = Math.max(0.0, Terrain.footingReach((class_1922)this.method_37908(), move.to(), ux, uz) + (double)this.method_17681() / 2.0 - 0.1);
            double roomy = (flat + landRoom) / air;
            double speed = flat < 1.0E-4 ? 0.0 : class_3532.method_15350((double)Math.min(Math.max(need, have), roomy), (double)0.15, (double)ceiling);
            float yaw = (float)(class_3532.method_15349((double)dz, (double)dx) * 57.29577951308232) - 90.0f;
            this.method_36456(yaw);
            this.method_5636(yaw);
            if (!this.глядетьГлазами(this.method_33571().method_1019(class_243.method_1030((float)0.0f, (float)yaw).method_1021(4.0)), false)) {
                this.field_6241 = yaw;
            }
            this.method_18800(flat < 1.0E-4 ? 0.0 : dx / flat * speed, sliding ? this.method_18798().field_1351 : 0.42, flat < 1.0E-4 ? 0.0 : dz / flat * speed);
            this.field_6007 = true;
            this.leaping = true;
            this.airTicks = 0;
            this.leftGround = false;
            this.crashed = false;
            this.launchSpeed = speed;
            if (sliding) {
                ++this.счёт.сходов;
            } else {
                ++this.счёт.прыжков;
            }
            this.braking = this.mustBrake(ux, uz);
            this.leapX = flat < 1.0E-4 ? 0.0 : dx / flat;
            this.leapZ = flat < 1.0E-4 ? 0.0 : dz / flat;
            this.trace("ОТРЫВ", flat);
            McFriend.LOGGER.info("Ходок: ОТРЫВ {} -> {} | мимо середины {} | вбок {} | лететь {} | скорость {} | полёт {} тиков (было бы 11,0) | тормоз={}", new Object[]{move.from().method_23854(), move.to().method_23854(), String.format("%+.3f", along), String.format("%+.3f", side), String.format("%.2f", flat), String.format("%.3f", speed), String.format("%.1f", air), this.braking});
            return;
        }
        ++this.airTicks;
        this.trace("полёт", flat);
        if (!this.method_24828()) {
            this.leftGround = true;
        }
        if ((this.method_24828() || this.method_5799()) && this.airTicks > 2 && this.leftGround) {
            this.leaping = false;
            this.crashed = false;
            if (flat < 0.75) {
                ++this.step;
                this.stuck = 0;
                if (this.step >= this.route.size()) {
                    this.arrived();
                }
            } else {
                ++this.счёт.промахов;
                McFriend.LOGGER.info(this.ярлык() + "Ходок: промахнулся мимо {}, не долетел {} бл", (Object)move.to().method_23854(), (Object)String.format("%.1f", flat));
                this.missed = move;
                this.blame(move, "промахнулся мимо посадки");
                if (!this.rejoin()) {
                    this.carryOn("промахнулся мимо посадки");
                }
            }
            return;
        }
        if (this.airTicks > 40) {
            ++this.счёт.завис;
            this.leaping = false;
            McFriend.LOGGER.info(this.ярлык() + "Ходок: завис в воздухе, пересчитываю");
            this.carryOn("завис в воздухе");
            return;
        }
        if (this.field_5976 && !this.crashed) {
            this.crashed = true;
            this.crash(move);
            return;
        }
        if (this.crashed) {
            return;
        }
        double ahead = dx * this.leapX + dz * this.leapZ;
        if (ahead > 1.0E-4) {
            double speed = this.braking ? Math.min(this.launchSpeed, ahead / 2.0) : this.launchSpeed;
            class_243 velocity = this.method_18798();
            this.method_18800(this.leapX * speed, velocity.field_1351, this.leapZ * speed);
        }
    }

    public boolean method_5643(class_1282 source, float amount) {
        if (!this.method_37908().field_9236) {
            McFriend.LOGGER.info(this.ярлык() + "Ходок: УРОН {} от «{}» | здоровье {} -> {} | стоял {} | ход {} из {} | в прыжке={}", new Object[]{String.format("%.1f", Float.valueOf(amount)), source.method_5525(), String.format("%.1f", Float.valueOf(this.method_6032())), String.format("%.1f", Float.valueOf(Math.max(0.0f, this.method_6032() - amount))), this.method_24515().method_23854(), this.step, this.route.size(), this.leaping});
        }
        return super.method_5643(source, amount);
    }

    protected boolean hasWaterDoor() {
        return false;
    }

    private boolean отдышаться() {
        boolean пора;
        boolean можноВверх;
        int вверх;
        boolean мало;
        class_1937 level = this.method_37908();
        if (this.пузырь != null) {
            boolean цела = level.method_8320(this.пузырь).method_26204() instanceof class_2323;
            if (!цела || this.method_5669() >= this.method_5748()) {
                McFriend.LOGGER.info(this.ярлык() + "Ходок: {} в {} — иду дальше", (Object)(цела ? "отдышался" : "пузыря нет"), (Object)this.пузырь.method_23854());
                this.пузырь = null;
                this.пузырьМокро = 0;
                this.carryOn("отдышался");
                return false;
            }
            if (this.method_5777(class_3486.field_15517)) {
                if (++this.пузырьМокро > 20) {
                    McFriend.LOGGER.info(this.ярлык() + "Ходок: в пузыре {} голова в воде (воздуха {}) — пузырь не вышел, решаю заново", (Object)this.пузырь.method_23854(), (Object)this.method_5669());
                    this.пузырь = null;
                    this.пузырьМокро = 0;
                    return false;
                }
            } else {
                this.пузырьМокро = 0;
            }
            this.держаться();
            return true;
        }
        if (!this.hasWaterDoor()) {
            return false;
        }
        if (this.доПолного) {
            if (this.method_5669() >= this.method_5748() || this.method_24828() && !this.method_5799()) {
                this.доПолного = false;
                McFriend.LOGGER.info(this.ярлык() + "Ходок: отдышался наверху ({} из {}) — снова в путь", (Object)this.method_5669(), (Object)this.method_5748());
                if (this.goal != null) {
                    this.carryOn("отдышался наверху");
                }
                return false;
            }
            if (!this.упёрсяВверх()) {
                this.наверх();
                return true;
            }
        }
        if (!this.method_5777(class_3486.field_15517)) {
            this.ныряю = false;
            return false;
        }
        int воздух = this.method_5669();
        class_2338 at = this.method_24515();
        int дно = this.доДна(at);
        boolean bl = мало = воздух < this.method_5748() / 3;
        if (!this.ныряю) {
            int поПути;
            int ходов = this.ходовДоПередышки();
            int n = поПути = ходов < 0 ? 1000000 : ходов * 10 + 30;
            if (дно == 0) {
                boolean впереди;
                boolean bl2 = впереди = this.step < this.route.size();
                if (мало || впереди && поПути > воздух && воздух < this.method_5748() - 20) {
                    return this.пузырьТут(at, воздух);
                }
                return false;
            }
            if (поПути <= воздух) {
                return false;
            }
        }
        int поверхность = level.method_8510() < this.вверхЗакрыто ? -1 : this.доПоверхности(at);
        int вниз = дно < 0 ? 1000000 : this.воздухаНа(дно, 0.19);
        int n = вверх = поверхность < 0 ? 1000000 : this.воздухаНа(поверхность, 0.15);
        boolean можноВниз = вниз < 1000000 && вниз <= воздух + (this.ныряю ? 30 : 0);
        boolean bl3 = можноВверх = вверх <= воздух;
        boolean кДну = this.маршрутГлубже(at) ? можноВниз || !можноВверх && вниз < 1000000 && вниз <= вверх : вниз < вверх && (можноВниз || !можноВверх);
        int надо = кДну ? вниз : вверх;
        boolean bl4 = пора = this.ныряю || мало || надо < 1000000 && воздух <= надо + 20;
        if (!пора) {
            return false;
        }
        if (дно == 0) {
            return this.пузырьТут(at, воздух);
        }
        if (кДну) {
            if (!this.ныряю) {
                McFriend.LOGGER.info(this.ярлык() + "Ходок: воздуха {} из {}, до дна {} бл — {}, иду ко дну за пузырём", new Object[]{воздух, this.method_5748(), дно, можноВниз ? "успею" : "не успеть никуда, ко дну ближе"});
                this.ныряю = true;
            }
            this.кСередине();
            class_243 v = this.method_18798();
            this.method_18800(v.field_1352, Math.min(v.field_1351, 0.0), v.field_1350);
            this.method_6093();
            return true;
        }
        McFriend.LOGGER.info(this.ярлык() + "Ходок: воздуха {} из {}, до дна {}, до поверхности {} — {}, наверх и дышать до полного", new Object[]{воздух, this.method_5748(), дно < 0 ? "не найти" : дно + " бл", поверхность < 0 ? "не выплыть" : поверхность + " бл", можноВверх ? "ко дну не успею" : "не успеть никуда, наверх ближе"});
        this.ныряю = false;
        this.доПолного = true;
        this.всплылY = this.method_23318();
        this.всплылТиков = 0;
        this.наверх();
        return true;
    }

    private int воздухаНа(int блоков, double заТик) {
        return (int)Math.ceil((double)блоков / заТик) + 30;
    }

    private int ходовДоПередышки() {
        int last = Math.min(this.route.size(), this.step + 40);
        for (int i = this.step; i < last; ++i) {
            if (!this.передышка(this.route.move(i))) continue;
            return i - this.step + 1;
        }
        return -1;
    }

    private boolean маршрутГлубже(class_2338 at) {
        if (this.route.isEmpty() || this.step >= this.route.size()) {
            return this.goal != null && this.goal.method_10264() < at.method_10264();
        }
        int last = Math.min(this.route.size(), this.step + 40);
        for (int i = this.step; i < last; ++i) {
            Move move = this.route.move(i);
            if (move.to().method_10264() < at.method_10264()) {
                return true;
            }
            if (!this.передышка(move)) continue;
            return false;
        }
        return false;
    }

    private boolean передышка(Move move) {
        class_1937 level = this.method_37908();
        class_2338 head = move.to().method_10084();
        boolean работа = switch (move.kind()) {
            case Move.Kind.DIG, Move.Kind.BRIDGE, Move.Kind.PILLAR, Move.Kind.DRY_SHAFT, Move.Kind.DOOR -> true;
            default -> false;
        };
        return работа || this.дверьСтанет(move.to()) || level.method_8316(head).method_15769() && level.method_8320(head).method_26220((class_1922)level, head).method_1110();
    }

    private boolean пузырьТут(class_2338 at, int воздух) {
        if (this.method_23320() > (double)at.method_10264() + 1.9) {
            this.кСередине();
            class_243 v = this.method_18798();
            this.method_18800(v.field_1352, Math.min(v.field_1351, 0.0), v.field_1350);
            this.method_6093();
            return true;
        }
        if (this.дверь(at)) {
            McFriend.LOGGER.info(this.ярлык() + "Ходок: воздуха {} из {} — дверь-пузырь в {}", new Object[]{воздух, this.method_5748(), at.method_23854()});
            this.ныряю = false;
            this.пузырь = at;
            this.держаться();
            return true;
        }
        this.кСередине();
        return true;
    }

    private boolean упёрсяВверх() {
        if (!this.method_5777(class_3486.field_15517) || this.method_23318() > this.всплылY + 0.3) {
            this.всплылY = this.method_23318();
            this.всплылТиков = 0;
            return false;
        }
        if (++this.всплылТиков <= 20) {
            return false;
        }
        McFriend.LOGGER.info(this.ярлык() + "Ходок: всплываю, а выше не поднимаюсь ({}, воздуха {}) — наверх тут не выплыть, ищу дно", (Object)this.method_24515().method_23854(), (Object)this.method_5669());
        this.вверхЗакрыто = this.method_37908().method_8510() + 200L;
        this.доПолного = false;
        this.всплылТиков = 0;
        return true;
    }

    private int доДна(class_2338 at) {
        class_1937 level = this.method_37908();
        for (int d = 0; d <= 64; ++d) {
            class_2338 cell = at.method_10087(d);
            if (this.дверьСтанет(cell)) {
                return d;
            }
            if (!level.method_8316(cell).method_15769() || level.method_8320(cell).method_45474()) continue;
            return -1;
        }
        return -1;
    }

    private int доПоверхности(class_2338 at) {
        class_1937 level = this.method_37908();
        for (int n = 0; n < 64; ++n) {
            class_2338 cell = at.method_10086(1 + n);
            if (!level.method_8316(cell).method_15769()) continue;
            return level.method_8320(cell).method_26220((class_1922)level, cell).method_1110() ? n : -1;
        }
        return -1;
    }

    private void кСередине() {
        class_2338 at = this.method_24515();
        this.method_5942().method_6340();
        this.method_5962().method_6239(this.method_23317(), this.method_23318(), this.method_23321(), 1.0);
        class_243 v = this.method_18798();
        this.method_18800(class_3532.method_15350((double)(((double)at.method_10263() + 0.5 - this.method_23317()) * 0.5), (double)-0.1, (double)0.1), v.field_1351, class_3532.method_15350((double)(((double)at.method_10260() + 0.5 - this.method_23321()) * 0.5), (double)-0.1, (double)0.1));
    }

    private void наверх() {
        this.кСередине();
        this.method_5993().method_6233();
    }

    private void наПлаву() {
        if (this.method_5799() && this.method_5861(class_3486.field_15517) > this.method_29241()) {
            this.method_5993().method_6233();
        }
    }

    private void держаться() {
        this.method_5942().method_6340();
        this.method_5962().method_6239(this.method_23317(), this.method_23318(), this.method_23321(), 1.0);
        class_243 v = this.method_18798();
        this.method_18800(0.0, Math.min(v.field_1351, 0.0), 0.0);
    }

    private boolean дверьСтанет(class_2338 at) {
        class_2338 below;
        class_1937 level = this.method_37908();
        return !(!level.method_8320(below = at.method_10074()).method_26206((class_1922)level, below, class_2350.field_11036) || !level.method_8320(at).method_45474() && level.method_8316(at).method_15769() || !level.method_8320(at.method_10084()).method_45474() && level.method_8316(at.method_10084()).method_15769());
    }

    private boolean дверь(class_2338 at) {
        class_1937 level = this.method_37908();
        List<class_238> выход = this.выходИзКлетки(at);
        for (int строго = 1; строго >= 0; --строго) {
            for (class_2350 side : class_2350.class_2353.field_11062) {
                class_2680 низ = (class_2680)((class_2680)((class_2680)class_2246.field_10149.method_9564().method_11657((class_2769)class_2323.field_10938, (Comparable)side)).method_11657((class_2769)class_2323.field_10945, (Comparable)Boolean.valueOf(true))).method_11657((class_2769)class_2323.field_10946, (Comparable)class_2756.field_12607);
                if (this.створкаЗадевает(низ, at, List.of(this.method_5829().method_1011(0.01))) || строго == 1 && this.створкаЗадевает(низ, at, выход)) continue;
                level.method_8652(at, низ, 3);
                level.method_8652(at.method_10084(), (class_2680)низ.method_11657((class_2769)class_2323.field_10946, (Comparable)class_2756.field_12609), 3);
                this.своиДвери.addLast(at.method_10062());
                while (this.своиДвери.size() > 16) {
                    this.своиДвери.removeFirst();
                }
                this.method_6104(class_1268.field_5808);
                level.method_8396(null, at, низ.method_26231().method_10598(), class_3419.field_15245, 1.0f, 1.0f);
                return true;
            }
        }
        return false;
    }

    private List<class_238> выходИзКлетки(class_2338 at) {
        int dx = 0;
        int dz = 0;
        for (int i = this.step; i < Math.min(this.route.size(), this.step + 4) && dx == 0 && dz == 0; ++i) {
            class_2338 to = this.route.move(i).to();
            dx = Integer.signum(to.method_10263() - at.method_10263());
            dz = Integer.signum(to.method_10260() - at.method_10260());
        }
        if (dx == 0 && dz == 0 && this.goal != null) {
            dx = Integer.signum(this.goal.method_10263() - at.method_10263());
            dz = Integer.signum(this.goal.method_10260() - at.method_10260());
        }
        return this.полосыВыхода(at, dx, dz);
    }

    private List<class_238> полосыВыхода(class_2338 at, int dx, int dz) {
        ArrayList<class_238> зоны = new ArrayList<class_238>();
        double x = at.method_10263();
        double y = at.method_10264();
        double z = at.method_10260();
        double пол = (double)this.method_17681() / 2.0;
        if (dx != 0) {
            зоны.add(new class_238(dx < 0 ? x : x + 1.0 - пол, y, z + 0.5 - пол, dx < 0 ? x + пол : x + 1.0, y + 2.0, z + 0.5 + пол));
        }
        if (dz != 0) {
            зоны.add(new class_238(x + 0.5 - пол, y, dz < 0 ? z : z + 1.0 - пол, x + 0.5 + пол, y + 2.0, dz < 0 ? z + пол : z + 1.0));
        }
        return зоны;
    }

    private boolean створкаЗадевает(class_2680 низ, class_2338 at, List<class_238> коробки) {
        for (class_238 створка : низ.method_26220((class_1922)this.method_37908(), at).method_1096((double)at.method_10263(), (double)at.method_10264(), (double)at.method_10260()).method_1090()) {
            class_238 верх = створка.method_989(0.0, 1.0, 0.0);
            for (class_238 к : коробки) {
                if (!створка.method_994(к) && !верх.method_994(к)) continue;
                return true;
            }
        }
        return false;
    }

    private void створкуСДороги(Move move) {
        class_2338 at;
        class_1937 level = this.method_37908();
        class_2680 тут = level.method_8320(at = this.method_24515());
        if (!тут.method_27852(class_2246.field_10149)) {
            return;
        }
        class_2338 низГде = тут.method_11654((class_2769)class_2323.field_10946) == class_2756.field_12609 ? at.method_10074() : at;
        class_2680 низ = level.method_8320(низГде);
        if (!низ.method_27852(class_2246.field_10149) || !this.своиДвери.contains(низГде)) {
            return;
        }
        int dx = Integer.signum(move.to().method_10263() - at.method_10263());
        int dz = Integer.signum(move.to().method_10260() - at.method_10260());
        if (dx == 0 && dz == 0) {
            return;
        }
        List<class_238> выход = this.полосыВыхода(низГде, dx, dz);
        if (!this.створкаЗадевает(низ, низГде, выход)) {
            return;
        }
        List<class_238> тело = List.of(this.method_5829().method_1011(0.01));
        for (class_2350 side : class_2350.class_2353.field_11062) {
            class_2680 другой = (class_2680)низ.method_11657((class_2769)class_2323.field_10938, (Comparable)side);
            if (this.створкаЗадевает(другой, низГде, выход) || this.створкаЗадевает(другой, низГде, тело)) continue;
            level.method_8652(низГде, другой, 3);
            level.method_8652(низГде.method_10084(), (class_2680)другой.method_11657((class_2769)class_2323.field_10946, (Comparable)class_2756.field_12609), 3);
            McFriend.LOGGER.info(this.ярлык() + "Ходок: створка двери в {} на дороге ({} {}) — повернул дверь", new Object[]{низГде.method_23854(), move.kind(), move.to().method_23854()});
            return;
        }
    }

    private boolean dryShaft(Move move) {
        class_2338 at = move.from();
        class_1937 level = this.method_37908();
        if (!at.equals((Object)this.шахтаГде)) {
            this.шахтаГде = at;
            this.шахтаШаг = 0;
            this.шахтаПауза = 0;
        }
        if (this.шахтаШаг == 0) {
            if (level.method_8320(at).method_26215() && level.method_8320(at.method_10084()).method_26215()) {
                this.шахтаШаг = 3;
                return false;
            }
            class_243 середина = class_243.method_24955((class_2382)at);
            if (!this.дверьСтанет(at)) {
                McFriend.LOGGER.info(this.ярлык() + "Ходок: сухая шахта в {} — двери не на что встать, пересчитываю", (Object)at.method_23854());
                this.carryOn("сухая шахта: двери не на что встать");
                return true;
            }
            if (!this.дверь(at)) {
                this.method_5962().method_6239(середина.field_1352, this.method_23318(), середина.field_1350, 0.5);
                return true;
            }
            McFriend.LOGGER.info(this.ярлык() + "Ходок: сухая шахта в {} — дверь-пузырь, обкладываю землёй", (Object)at.method_23854());
            this.шахтаШаг = 1;
            this.шахтаПауза = 0;
            this.держаться();
            return true;
        }
        if (this.шахтаШаг == 1) {
            this.держаться();
            if (++this.шахтаПауза < Settings.get().layPause()) {
                return true;
            }
            this.шахтаПауза = 0;
            List<class_2338> стенки = Moves.shaftWalls((class_1922)level, at);
            if (!стенки.isEmpty()) {
                class_2338 стенка = стенки.get(0);
                class_2680 земля = class_2246.field_10566.method_9564();
                level.method_8652(стенка, земля, 3);
                this.method_6104(class_1268.field_5808);
                level.method_8396(null, стенка, земля.method_26231().method_10598(), class_3419.field_15245, 1.0f, 0.8f);
                if (!this.глядетьГлазами(class_243.method_24953((class_2382)стенка), true)) {
                    this.method_5988().method_19615(class_243.method_24953((class_2382)стенка));
                }
                return true;
            }
            level.method_8650(at, false);
            if (level.method_8320(at.method_10084()).method_26204() instanceof class_2323) {
                level.method_8650(at.method_10084(), false);
            }
            this.шахтаШаг = 2;
            return true;
        }
        if (this.шахтаШаг == 2) {
            if (!level.method_8316(at).method_15769() || !level.method_8316(at.method_10084()).method_15769()) {
                McFriend.LOGGER.info(this.ярлык() + "Ходок: сухая шахта в {} — натекло, ещё раз", (Object)at.method_23854());
                this.шахтаШаг = 0;
                return true;
            }
            McFriend.LOGGER.info(this.ярлык() + "Ходок: сухая шахта в {} — сухо, копаю дно", (Object)at.method_23854());
            this.шахтаШаг = 3;
        }
        return false;
    }

    private void report() {
        class_1937 class_19372;
        if (++this.sinceReport < 10 || !((class_19372 = this.method_37908()) instanceof class_3218)) {
            return;
        }
        class_3218 server = (class_3218)class_19372;
        this.sinceReport = 0;
        RouteReport report = new RouteReport(this.method_5628(), this.route.positions(), WalkerEntity.kinds(this.route), this.step, this.goal, 0, this.searchMillis, this.searchCells);
        for (class_3222 player : server.method_18456()) {
            if (!(player.method_5858((class_1297)this) < 4096.0)) continue;
            ServerPlayNetworking.send((class_3222)player, (class_8710)report);
        }
    }

    private static List<Integer> kinds(Route route) {
        ArrayList<Integer> out = new ArrayList<Integer>(route.size());
        for (Move move : route.moves()) {
            out.add(move.kind().ordinal());
        }
        return out;
    }

    static {
        ПОСЛЕ_ПЕРЕНОСА_ИДЁТ = true;
        постоятьНаСтенде = new ConcurrentHashMap<UUID, Predicate<Move>>();
        СПОСОБ_ЗЛЫЕ = 6;
    }

    public static enum Mode {
        FULL("полный"),
        DIRECTION("по направлению");

        private final String name;

        private Mode(String name) {
            this.name = name;
        }

        public String label() {
            return this.name;
        }
    }

    public static final class Счёт {
        public int прыжков;
        public int сходов;
        public int промахов;
        public int врезался;
        public int завис;
        public final Map<String, Integer> пересчётов = new TreeMap<String, Integer>();
    }

    private record Tally(int times, long until) {
    }
}

