/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.debug;

import java.util.ArrayList;
import java.util.List;
import net.donila.friend.McFriend;
import net.donila.friend.debug.HoldKeys;
import net.donila.friend.entity.WalkerEntity;
import net.donila.friend.move.Terrain;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.class_1297;
import net.minecraft.class_1922;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_2382;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_5134;
import net.minecraft.class_8710;

public final class SpeedTest {
    private static final int COUNTDOWN = 80;
    private static final int STILL_TICKS = 5;
    private static final double STILL_SPEED = 0.004;
    private static final double ARRIVE_SLACK = 0.6;
    private static final int STOPPED_ON_TRACK = 10;
    private static final int MAX_RUN = 400;
    private static final int MAX_SETTLE = 100;
    private static final int SPRINT_AT = 25;
    private static final double[] WALKER_SPEEDS = new double[]{0.2, 0.3163, 0.3606, 0.75};
    private static SpeedTest active;
    private final class_3222 player;
    private final class_2338 startPos;
    private final class_2338 finishPos;
    private final class_243 start;
    private final class_243 axis;
    private final double length;
    private final float yaw;
    private final List<double[]> samples = new ArrayList<double[]>();
    private final List<String> summary = new ArrayList<String>();
    private final List<double[]> curve = new ArrayList<double[]>();
    private int legIndex;
    private Phase phase;
    private int ticks;
    private int stillFor;
    private class_243 last;
    private boolean movedYet;
    private WalkerEntity walker;

    private static double attributeOf(Leg leg) {
        return switch (leg.ordinal()) {
            case 3 -> WALKER_SPEEDS[0];
            case 4 -> 0.27738461538461534;
            case 5 -> WALKER_SPEEDS[2];
            case 6 -> WALKER_SPEEDS[3];
            default -> -1.0;
        };
    }

    private static boolean isWalker(Leg leg) {
        return SpeedTest.attributeOf(leg) > 0.0;
    }

    private SpeedTest(class_3222 player, class_2338 startPos, class_2338 finishPos) {
        this.player = player;
        this.startPos = startPos;
        this.finishPos = finishPos;
        this.start = class_243.method_24955((class_2382)startPos);
        class_243 end = class_243.method_24955((class_2382)finishPos);
        class_243 flat = new class_243(end.field_1352 - this.start.field_1352, 0.0, end.field_1350 - this.start.field_1350);
        this.length = flat.method_1033();
        this.axis = this.length < 1.0E-6 ? new class_243(0.0, 0.0, 1.0) : flat.method_1021(1.0 / this.length);
        this.yaw = (float)(Math.atan2(this.axis.field_1350, this.axis.field_1352) * 57.29577951308232) - 90.0f;
    }

    public static boolean running() {
        return active != null;
    }

    public static void start(class_3222 player, class_2338 from, class_2338 to) {
        SpeedTest test = new SpeedTest(player, from, to);
        if (test.length < 8.0) {
            SpeedTest.say(player, "Тропа коротка: нужно хотя бы 8 блоков, лучше 30");
            return;
        }
        active = test;
        McFriend.LOGGER.info("=== ЗАМЕР СКОРОСТИ: {} -> {}, длина {} бл ===", new Object[]{from.method_23854(), to.method_23854(), String.format("%.2f", test.length)});
        test.beginLeg(0);
    }

    public static void stop() {
        if (active != null) {
            active.restoreWalker();
            active.release();
            active = null;
        }
    }

    private void restoreWalker() {
        if (this.walker == null) {
            return;
        }
        this.walker.method_5996(class_5134.field_23719).method_6192(0.27738461538461534);
        this.walker.applyDefaultSpeed();
        McFriend.LOGGER.info("Ходок возвращён в боевое: база {} + признак бега", (Object)String.format("%.4f", 0.27738461538461534));
    }

    public static void tickAll() {
        if (active != null) {
            active.tick();
        }
    }

    private void beginLeg(int index) {
        this.legIndex = index;
        this.phase = Phase.COUNTDOWN;
        this.ticks = 0;
        this.stillFor = 0;
        this.samples.clear();
        this.last = null;
        this.movedYet = false;
        Leg leg = Leg.values()[index];
        if (this.walker == null) {
            this.walker = this.findWalker();
        }
        if (SpeedTest.isWalker(leg) && this.walker == null) {
            SpeedTest.say(this.player, "Ходока рядом нет — пропускаю его прогон");
            this.summary.add("Ходок: не найден");
            this.nextLeg();
            return;
        }
        class_2338 aside = this.findAside();
        if (SpeedTest.isWalker(leg)) {
            this.walker.method_5728(false);
            this.walker.method_5996(class_5134.field_23719).method_6192(SpeedTest.attributeOf(leg));
            this.walker.stop();
            this.walker.method_5808(this.start.field_1352, this.startPos.method_10264(), this.start.field_1350, this.yaw, 0.0f);
            this.walker.method_5636(this.yaw);
            this.walker.method_18799(class_243.field_1353);
            if (aside != null) {
                this.player.field_13987.method_14363((double)aside.method_10263() + 0.5, (double)aside.method_10264(), (double)aside.method_10260() + 0.5, this.yaw, 0.0f);
            }
        } else {
            if (this.walker != null) {
                this.walker.stop();
                if (aside != null) {
                    this.walker.method_5808((double)aside.method_10263() + 0.5, aside.method_10264(), (double)aside.method_10260() + 0.5, this.yaw, 0.0f);
                    this.walker.method_18799(class_243.field_1353);
                }
            }
            this.player.field_13987.method_14363(this.start.field_1352, (double)this.startPos.method_10264(), this.start.field_1350, this.yaw, 0.0f);
        }
        this.player.method_18799(class_243.field_1353);
        SpeedTest.say(this.player, SpeedTest.name(leg) + " — приготовься, отпусти клавиши");
    }

    private void tick() {
        ++this.ticks;
        switch (this.phase.ordinal()) {
            case 0: {
                this.countdown();
                break;
            }
            case 1: {
                this.run();
                break;
            }
            case 2: {
                this.settle();
            }
        }
    }

    private void countdown() {
        if (this.ticks % 20 == 0 && this.ticks < 80) {
            SpeedTest.say(this.player, String.valueOf((80 - this.ticks) / 20));
        }
        if (this.ticks < 80) {
            return;
        }
        this.phase = Phase.RUNNING;
        this.ticks = 0;
        this.last = this.subject().method_19538();
        Leg leg = Leg.values()[this.legIndex];
        if (SpeedTest.isWalker(leg)) {
            this.walker.sendTo(this.finishPos);
        } else {
            ServerPlayNetworking.send((class_3222)this.player, (class_8710)new HoldKeys(true, leg == Leg.PLAYER_SPRINT, false));
        }
        SpeedTest.say(this.player, "ПОШЁЛ");
    }

    private void run() {
        boolean stopped;
        double along = this.sample();
        double speed = this.samples.get(this.samples.size() - 1)[1];
        if (Leg.values()[this.legIndex] == Leg.WALK_TO_SPRINT && this.samples.size() == 25) {
            ServerPlayNetworking.send((class_3222)this.player, (class_8710)new HoldKeys(true, true, false));
            McFriend.LOGGER.info("--- НАЖАЛИ БЕГ на тике {}, скорость была {} ---", (Object)25, (Object)String.format("%.4f", speed));
        }
        if (speed > 0.004) {
            this.movedYet = true;
        }
        this.stillFor = this.movedYet && speed < 0.004 ? this.stillFor + 1 : 0;
        boolean arrived = along >= this.length - 0.6;
        boolean bl = stopped = this.stillFor >= 10;
        if (arrived || stopped || this.ticks > 400) {
            this.release();
            this.phase = Phase.SETTLING;
            this.ticks = 0;
            this.stillFor = 0;
        }
    }

    private void settle() {
        this.sample();
        double speed = this.samples.get(this.samples.size() - 1)[1];
        int n = this.stillFor = speed < 0.004 ? this.stillFor + 1 : 0;
        if (this.stillFor >= 5 || this.ticks > 100) {
            this.report();
            this.nextLeg();
        }
    }

    private double sample() {
        class_243 now = this.subject().method_19538();
        double dx = now.field_1352 - this.last.field_1352;
        double dz = now.field_1350 - this.last.field_1350;
        double speed = Math.sqrt(dx * dx + dz * dz);
        double along = (now.field_1352 - this.start.field_1352) * this.axis.field_1352 + (now.field_1350 - this.start.field_1350) * this.axis.field_1350;
        this.samples.add(new double[]{along, speed, this.phase == Phase.RUNNING ? 1.0 : 0.0});
        this.last = now;
        return along;
    }

    private class_1297 subject() {
        return SpeedTest.isWalker(Leg.values()[this.legIndex]) ? this.walker : this.player;
    }

    private void nextLeg() {
        if (this.legIndex + 1 >= Leg.values().length) {
            this.finish();
            return;
        }
        this.beginLeg(this.legIndex + 1);
    }

    private void release() {
        ServerPlayNetworking.send((class_3222)this.player, (class_8710)new HoldKeys(false, false, false));
    }

    private void report() {
        Leg leg = Leg.values()[this.legIndex];
        McFriend.LOGGER.info("--- {} ---", (Object)SpeedTest.name(leg));
        McFriend.LOGGER.info("тик | скорость бл/тик | пройдено бл | фаза");
        double max = 0.0;
        for (double[] s : this.samples) {
            max = Math.max(max, s[2] > 0.5 ? s[1] : 0.0);
        }
        int accelTicks = -1;
        int brakeTicks = 0;
        double brakeFrom = -1.0;
        double brakeTo = 0.0;
        for (int i = 0; i < this.samples.size(); ++i) {
            boolean moving;
            double[] s = this.samples.get(i);
            boolean bl = moving = s[2] > 0.5;
            if (moving && accelTicks < 0 && s[1] >= max * 0.95) {
                accelTicks = i + 1;
            }
            if (!moving) {
                if (brakeFrom < 0.0) {
                    brakeFrom = s[0];
                }
                brakeTo = s[0];
                ++brakeTicks;
            }
            McFriend.LOGGER.info("{} | {} | {} | {}", new Object[]{String.format("%3d", i + 1), String.format("%.4f", s[1]), String.format("%7.3f", s[0]), moving ? "ход" : "торможение"});
        }
        double perBlock = max < 1.0E-6 ? 0.0 : 1.0 / max;
        McFriend.LOGGER.info("ИТОГ {}: предел {} бл/тик = {} бл/сек = {} тиков на блок", new Object[]{SpeedTest.name(leg), String.format("%.4f", max), String.format("%.3f", max * 20.0), String.format("%.2f", perBlock)});
        double brakeDistance = Math.max(0.0, brakeTo - brakeFrom);
        double accelBlocks = accelTicks > 0 && accelTicks <= this.samples.size() ? this.samples.get(accelTicks - 1)[0] : -1.0;
        McFriend.LOGGER.info("разгон: до 95% предела за {} тиков = {} бл пути | торможение: {} тиков, проехал {} бл", new Object[]{accelTicks < 0 ? "?" : Integer.valueOf(accelTicks), accelBlocks < 0.0 ? "?" : String.format("%.2f", accelBlocks), brakeTicks, String.format("%.3f", brakeDistance)});
        if (max > 0.1 && brakeDistance < 0.15) {
            McFriend.LOGGER.info("ВНИМАНИЕ: торможение НЕ замерено — упёрся в преграду. Нужно 3-4 блока свободного пола за финишем.");
        }
        if (SpeedTest.isWalker(leg)) {
            this.curve.add(new double[]{SpeedTest.attributeOf(leg), max});
        }
        this.summary.add(String.format("%s: %.4f бл/тик, %.2f тиков на блок, разгон %s тиков = %s бл, юз %.2f бл", SpeedTest.name(leg), max, perBlock, accelTicks < 0 ? "?" : String.valueOf(accelTicks), accelBlocks < 0.0 ? "?" : String.format("%.2f", accelBlocks), Math.max(0.0, brakeTo - brakeFrom)));
    }

    private void finish() {
        McFriend.LOGGER.info("=== ЗАМЕР ЗАКОНЧЕН ===");
        for (String line : this.summary) {
            McFriend.LOGGER.info(line);
        }
        McFriend.LOGGER.info("В ценах сейчас стоит {} тиков на блок", (Object)String.format("%.2f", WalkerEntity.defaultBody().walkCost()));
        this.reportCurve();
        SpeedTest.say(this.player, "Замер закончен — числа в логе");
        this.restoreWalker();
        this.release();
        active = null;
    }

    private void reportCurve() {
        double last;
        if (this.curve.size() < 2) {
            return;
        }
        McFriend.LOGGER.info("--- Ходок: атрибут против скорости ---");
        McFriend.LOGGER.info("атрибут | бл/тик | тиков на блок | во сколько раз к атрибуту");
        for (double[] point : this.curve) {
            McFriend.LOGGER.info("{} | {} | {} | {}", new Object[]{String.format("%7.4f", point[0]), String.format("%.4f", point[1]), String.format("%6.2f", point[1] < 1.0E-6 ? 0.0 : 1.0 / point[1]), String.format("%.3f", point[1] / point[0])});
        }
        double first = this.curve.get(0)[1] / this.curve.get(0)[0];
        boolean straight = Math.abs(first - (last = this.curve.get(this.curve.size() - 1)[1] / this.curve.get(this.curve.size() - 1)[0])) / Math.max(first, last) < 0.05;
        McFriend.LOGGER.info("связь {}", (Object)(straight ? "ПРЯМАЯ — можно считать делением" : "НЕ прямая — нужное значение придётся подбирать по таблице"));
        McFriend.LOGGER.info("для бега нужна скорость 0.2806 бл/тик — смотри, между какими строками она лежит");
    }

    private class_2338 findAside() {
        int[][] tries;
        for (int[] shift : tries = new int[][]{{-3, 0}, {3, 0}, {-2, 0}, {2, 0}, {0, -3}, {0, -5}}) {
            double x = this.start.field_1352 - this.axis.field_1350 * (double)shift[0] + this.axis.field_1352 * (double)shift[1];
            double z = this.start.field_1350 + this.axis.field_1352 * (double)shift[0] + this.axis.field_1350 * (double)shift[1];
            class_2338 spot = class_2338.method_49637((double)x, (double)this.startPos.method_10264(), (double)z);
            if (!Terrain.standable((class_1922)this.player.method_37908(), spot, 1.8)) continue;
            return spot;
        }
        McFriend.LOGGER.info("Замер: некуда отставить второго — рядом нет свободного места");
        return null;
    }

    private WalkerEntity findWalker() {
        class_238 around = new class_238(this.startPos).method_1014(256.0);
        List found = ((class_3218)this.player.method_37908()).method_18467(WalkerEntity.class, around);
        return found.isEmpty() ? null : (WalkerEntity)((Object)found.get(0));
    }

    private static String name(Leg leg) {
        return switch (leg.ordinal()) {
            case 0 -> "игрок пешком";
            case 1 -> "игрок бегом";
            case 2 -> "игрок: шёл и побежал";
            default -> String.format("Ходок при атрибуте %.4f", SpeedTest.attributeOf(leg));
        };
    }

    private static void say(class_3222 player, String text) {
        player.method_7353((class_2561)class_2561.method_43470((String)("[замер] " + text)), true);
    }

    private static enum Leg {
        PLAYER_WALK,
        PLAYER_SPRINT,
        WALK_TO_SPRINT,
        WALKER_SLOW,
        WALKER,
        WALKER_FAST,
        WALKER_FASTER;

    }

    private static enum Phase {
        COUNTDOWN,
        RUNNING,
        SETTLING;

    }
}

