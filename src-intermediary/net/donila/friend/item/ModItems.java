/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.item;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.donila.friend.McFriend;
import net.donila.friend.debug.RouteReport;
import net.donila.friend.debug.Slice;
import net.donila.friend.entity.WalkerEntity;
import net.donila.friend.item.Call;
import net.donila.friend.item.Chisel;
import net.donila.friend.item.Exit;
import net.donila.friend.item.Frame;
import net.donila.friend.item.Gauge;
import net.donila.friend.item.Marker;
import net.donila.friend.item.Recorder;
import net.donila.friend.item.Stamp;
import net.donila.friend.move.Breaking;
import net.donila.friend.move.Move;
import net.donila.friend.move.Moves;
import net.donila.friend.move.Route;
import net.donila.friend.move.Router;
import net.donila.friend.move.Terrain;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1271;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1761;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1838;
import net.minecraft.class_1922;
import net.minecraft.class_1935;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2378;
import net.minecraft.class_238;
import net.minecraft.class_2382;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_3222;
import net.minecraft.class_5134;
import net.minecraft.class_5321;
import net.minecraft.class_7923;
import net.minecraft.class_7924;
import net.minecraft.class_8710;
import net.minecraft.server.MinecraftServer;

public class ModItems {
    public static final class_1792 WAND = (class_1792)class_2378.method_10230((class_2378)class_7923.field_41178, (class_2960)McFriend.id("wand"), (Object)((Object)new Wand(new class_1792.class_1793().method_7889(1))));
    private static final class_5321<class_1761> TOOLS = class_5321.method_29179((class_5321)class_7924.field_44688, (class_2960)class_2960.method_60656((String)"tools_and_utilities"));
    public static final class_1792 MARKER = (class_1792)class_2378.method_10230((class_2378)class_7923.field_41178, (class_2960)McFriend.id("marker"), (Object)((Object)new Marker(new class_1792.class_1793().method_7889(1))));
    public static final class_1792 GAUGE = (class_1792)class_2378.method_10230((class_2378)class_7923.field_41178, (class_2960)McFriend.id("gauge"), (Object)((Object)new Gauge(new class_1792.class_1793().method_7889(1))));
    public static final class_1792 CHISEL = (class_1792)class_2378.method_10230((class_2378)class_7923.field_41178, (class_2960)McFriend.id("chisel"), (Object)((Object)new Chisel(new class_1792.class_1793().method_7889(1))));
    public static final class_1792 FRAME = (class_1792)class_2378.method_10230((class_2378)class_7923.field_41178, (class_2960)McFriend.id("frame"), (Object)((Object)new Frame(new class_1792.class_1793().method_7889(1))));
    public static final class_1792 STAMP = (class_1792)class_2378.method_10230((class_2378)class_7923.field_41178, (class_2960)McFriend.id("stamp"), (Object)((Object)new Stamp(new class_1792.class_1793().method_7889(1))));
    public static final class_1792 CALL = (class_1792)class_2378.method_10230((class_2378)class_7923.field_41178, (class_2960)McFriend.id("call"), (Object)((Object)new Call(new class_1792.class_1793().method_7889(1))));
    public static final class_1792 EXIT = (class_1792)class_2378.method_10230((class_2378)class_7923.field_41178, (class_2960)McFriend.id("exit"), (Object)((Object)new Exit(new class_1792.class_1793().method_7889(1))));
    public static final class_1792 RECORDER = (class_1792)class_2378.method_10230((class_2378)class_7923.field_41178, (class_2960)McFriend.id("recorder"), (Object)((Object)new Recorder(new class_1792.class_1793().method_7889(1))));

    public static void register() {
        ItemGroupEvents.modifyEntriesEvent(TOOLS).register(entries -> {
            entries.method_45421((class_1935)WAND);
            entries.method_45421((class_1935)MARKER);
            entries.method_45421((class_1935)GAUGE);
            entries.method_45421((class_1935)CHISEL);
            entries.method_45421((class_1935)CALL);
            entries.method_45421((class_1935)EXIT);
            entries.method_45421((class_1935)RECORDER);
            entries.method_45421((class_1935)STAMP);
            entries.method_45421((class_1935)FRAME);
        });
    }

    public static class Wand
    extends class_1792 {
        private static final double SEARCH = 256.0;
        private static final int LOG_MOVES = 80;
        private static final Map<UUID, class_2338> STARTS = new HashMap<UUID, class_2338>();
        private static final Map<UUID, Plan> PLANS = new HashMap<UUID, Plan>();
        private static float millis;
        private static int cells;

        public static class_2338[] lastPair(class_1657 player) {
            class_2338[] class_2338Array;
            Plan plan = PLANS.get(player.method_5667());
            if (plan == null) {
                class_2338Array = null;
            } else {
                class_2338[] class_2338Array2 = new class_2338[2];
                class_2338Array2[0] = plan.from();
                class_2338Array = class_2338Array2;
                class_2338Array2[1] = plan.to();
            }
            return class_2338Array;
        }

        public static void watchTools(MinecraftServer server) {
            for (class_3222 player : server.method_3760().method_14571()) {
                Plan plan = PLANS.get(player.method_5667());
                if (plan == null) continue;
                class_1799 now = player.method_6079();
                double mining = player.method_45325(class_5134.field_51581);
                if (now.method_7909() == plan.tool() && Math.abs(mining - plan.mining()) < 1.0E-6) continue;
                Wand.replan(player, plan.from(), plan.to());
            }
        }

        private static void replan(class_3222 player, class_2338 from, class_2338 to) {
            long began = System.nanoTime();
            Found found = Wand.plan((class_1657)player, from, to);
            double ms = (double)(System.nanoTime() - began) / 1000000.0;
            Route route = found.route();
            Wand.remember((class_1657)player, from, to);
            Wand.draw((class_1657)player, from, to, route);
            class_1799 tool = player.method_6079();
            player.method_7353((class_2561)class_2561.method_43470((String)String.format("[%s · %s] %d ходов, цена %.0f тиков", tool.method_7960() ? "рукой" : tool.method_7964().getString(), found.run() ? "бегом" : "шагом", route.size(), route.cost())), true);
            McFriend.LOGGER.info("Указка: переложила маршрут под «{}» {} — {} ходов, цена {}, {} мс", new Object[]{tool.method_7960() ? "рукой" : tool.method_7964().getString(), found.run() ? "БЕГОМ" : "ШАГОМ", route.size(), String.format("%.1f", route.cost()), String.format("%.1f", ms)});
        }

        private static void remember(class_1657 player, class_2338 from, class_2338 to) {
            PLANS.put(player.method_5667(), new Plan(from, to, player.method_6079().method_7909(), player.method_45325(class_5134.field_51581)));
        }

        public Wand(class_1792.class_1793 properties) {
            super(properties);
        }

        public class_1269 method_7884(class_1838 context) {
            class_1937 level = context.method_8045();
            if (level.field_9236) {
                return class_1269.field_5812;
            }
            class_1657 player = context.method_8036();
            class_2338 spot = Terrain.footing((class_1922)level, context.method_8037().method_10093(context.method_8038()), 1.8);
            if (player != null && player.method_5715()) {
                return this.plan(context, player, spot);
            }
            return this.send(context, player, spot);
        }

        public class_1271<class_1799> method_7836(class_1937 level, class_1657 player, class_1268 hand) {
            class_1799 held = player.method_5998(hand);
            if (level.field_9236) {
                return class_1271.method_22427((Object)held);
            }
            if (!player.method_5715()) {
                return class_1271.method_22430((Object)held);
            }
            List walkers = level.method_18467(WalkerEntity.class, player.method_5829().method_1014(256.0));
            if (walkers.isEmpty()) {
                player.method_7353((class_2561)class_2561.method_43470((String)"[ходок] Ходока рядом нет"), true);
                return class_1271.method_22431((Object)held);
            }
            walkers.sort(Comparator.comparingDouble(arg_0 -> ((class_1657)player).method_5858(arg_0)));
            WalkerEntity.Mode became = ((WalkerEntity)((Object)walkers.get(0))).flipMode();
            player.method_7353((class_2561)class_2561.method_43470((String)("[ходок] Поиск: " + became.label())), true);
            return class_1271.method_22427((Object)held);
        }

        private class_1269 plan(class_1838 context, class_1657 player, class_2338 spot) {
            class_2338 start = STARTS.remove(player.method_5667());
            if (start == null) {
                STARTS.put(player.method_5667(), spot);
                Wand.say(context, "Начало: " + spot.method_23854() + ". Ткни с шифтом ещё раз — конец");
                Wand.clear(player);
                return class_1269.field_21466;
            }
            long began = System.nanoTime();
            Found found = Wand.plan(player, start, spot);
            double ms = (double)(System.nanoTime() - began) / 1000000.0;
            Route route = found.route();
            Wand.describe(context.method_8045(), start, spot, route, found.body(), ms);
            Wand.remember(player, start, spot);
            Wand.draw(player, start, spot, route);
            Wand.say(context, (String)(route.reached() ? String.format("Маршрут %s: %d ходов, цена %.1f", found.run() ? "бегом" : "шагом", route.size(), route.cost()) : "До конца дороги нет. Дотянулся на " + route.size() + " ходов"));
            return class_1269.field_21466;
        }

        private static void describe(class_1937 level, class_2338 start, class_2338 goal, Route route, Moves.Body body, double ms) {
            McFriend.LOGGER.info("=== МАРШРУТ {} -> {} ===", (Object)start.method_23854(), (Object)goal.method_23854());
            Moves.Digging digs = body.digging();
            McFriend.LOGGER.info("тело: шаг блока {} тиков, переступает {}, рост {}, прыжок={}, копает {}", new Object[]{String.format("%.2f", body.walkCost()), String.format("%.2f", body.stepHeight()), String.format("%.2f", body.height()), body.canJump(), !digs.allowed() ? "НЕТ" : (digs.tool().method_7960() ? "РУКОЙ" : digs.tool().method_7964().getString())});
            if (route.isEmpty()) {
                McFriend.LOGGER.info("ходов нет вообще. {} | просмотрено {} | за {} мс", new Object[]{route.why(), route.visited(), String.format("%.1f", ms)});
                return;
            }
            int shown = Math.min(route.size(), 80);
            for (int i = 0; i < shown; ++i) {
                Move move = route.moves().get(i);
                McFriend.LOGGER.info("{}. {} -> {}  {}  {} тиков", new Object[]{i + 1, move.from().method_23854(), move.to().method_23854(), Wand.name(move.kind()), String.format("%.2f", move.cost())});
                if (move.kind() != Move.Kind.JUMP) continue;
                McFriend.LOGGER.info(Slice.overJump(level, move.from(), move.to(), body));
            }
            if (route.size() > shown) {
                McFriend.LOGGER.info("... и ещё {} ходов", (Object)(route.size() - shown));
            }
            McFriend.LOGGER.info("итого: {} ходов, цена {} тиков, посчитал за {} мс", new Object[]{route.size(), String.format("%.1f", route.cost()), String.format("%.1f", ms)});
            McFriend.LOGGER.info("ПОЧЕМУ ЗАКОНЧИЛ: {} | просмотрено клеток {} | за радиусом {}", new Object[]{route.why(), route.visited(), route.clipped()});
        }

        private static String name(Move.Kind kind) {
            return switch (kind) {
                default -> throw new MatchException(null, null);
                case Move.Kind.WALK -> "шаг     ";
                case Move.Kind.DIAGONAL -> "наискось";
                case Move.Kind.ASCEND -> "подъём  ";
                case Move.Kind.DESCEND -> "спуск   ";
                case Move.Kind.JUMP -> "ПРЫЖОК  ";
                case Move.Kind.DROP -> "СХОД    ";
                case Move.Kind.DIG -> "ПРОКОПАТЬ";
                case Move.Kind.DOOR -> "ДВЕРЬ";
                case Move.Kind.LADDER -> "ЛЕСТНИЦА";
                case Move.Kind.SWIM -> "ЛИФТ    ";
                case Move.Kind.BRIDGE -> "МОСТ    ";
                case Move.Kind.PILLAR -> "СТОЛБ   ";
                case Move.Kind.STEP_OUT -> "ИЗ ВОДЫ ";
                case Move.Kind.DRY_SHAFT -> "СУХАЯ ШАХТА";
            };
        }

        private static void draw(class_1657 player, class_2338 start, class_2338 goal, Route route) {
            if (!(player instanceof class_3222)) {
                return;
            }
            class_3222 server = (class_3222)player;
            List<class_2338> steps = route.isEmpty() ? List.of(start) : route.positions();
            ArrayList<Integer> kinds = new ArrayList<Integer>(route.size());
            for (Move move : route.moves()) {
                kinds.add(move.kind().ordinal());
            }
            ServerPlayNetworking.send((class_3222)server, (class_8710)new RouteReport(player.method_5628(), steps, kinds, -1, goal, 1, millis, cells));
        }

        private static void clear(class_1657 player) {
            if (player instanceof class_3222) {
                class_3222 server = (class_3222)player;
                ServerPlayNetworking.send((class_3222)server, (class_8710)new RouteReport(player.method_5628(), List.of(), List.of(), -1, null, 1));
            }
        }

        private static Found plan(class_1657 player, class_2338 from, class_2338 to) {
            double far = Math.sqrt(from.method_10262((class_2382)to));
            boolean run = WalkerEntity.runsFrom(far);
            Moves.Body body = Wand.bodyOf(player, run);
            long began = System.nanoTime();
            Route route = Router.find((class_1922)player.method_37908(), from, to, body);
            if (!run && !WalkerEntity.walkFits(route, far, body)) {
                Moves.Body faster = Wand.bodyOf(player, true);
                Route again = Router.find((class_1922)player.method_37908(), from, to, faster);
                millis = (float)((double)(System.nanoTime() - began) / 1000000.0);
                cells = again.visited();
                return new Found(again, faster, true);
            }
            millis = (float)((double)(System.nanoTime() - began) / 1000000.0);
            cells = route.visited();
            return new Found(route, body, run);
        }

        public static Moves.Body bodyFor(class_1657 player, boolean run) {
            return Wand.bodyOf(player, run);
        }

        private static Moves.Body bodyOf(class_1657 player, boolean run) {
            List walkers = player.method_37908().method_18467(WalkerEntity.class, player.method_5829().method_1014(256.0));
            Moves.Digging digs = new Moves.Digging(true, player.method_6079(), Breaking.mining((class_1309)player), Breaking.haste((class_1309)player));
            return (walkers.isEmpty() ? WalkerEntity.defaultBody(run) : ((WalkerEntity)((Object)walkers.get(0))).body(run)).jumping().honestly().digging(digs);
        }

        private class_1269 send(class_1838 context, class_1657 player, class_2338 destination) {
            class_238 around = player != null ? player.method_5829().method_1014(256.0) : new class_238(context.method_8037()).method_1014(256.0);
            List walkers = context.method_8045().method_18467(WalkerEntity.class, around);
            if (walkers.isEmpty()) {
                Wand.say(context, "Ходока рядом нет");
                return class_1269.field_5814;
            }
            walkers.sort(Comparator.comparingDouble(walker -> walker.method_5649(destination.method_10263(), destination.method_10264(), destination.method_10260())));
            WalkerEntity walker2 = (WalkerEntity)((Object)walkers.get(0));
            walker2.sendTo(destination, context.method_8036());
            Wand.say(context, "Думаю, как дойти до " + destination.method_23854());
            return class_1269.field_21466;
        }

        private static void say(class_1838 context, String text) {
            if (context.method_8036() != null) {
                context.method_8036().method_7353((class_2561)class_2561.method_43470((String)("[ходок] " + text)), true);
            }
        }

        private record Plan(class_2338 from, class_2338 to, class_1792 tool, double mining) {
        }

        private record Found(Route route, Moves.Body body, boolean run) {
        }
    }
}

