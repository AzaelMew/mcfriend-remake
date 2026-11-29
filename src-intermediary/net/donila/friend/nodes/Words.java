/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.nodes;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import net.donila.friend.McFriend;
import net.donila.friend.box.Box;
import net.donila.friend.diary.Diary;
import net.donila.friend.drop.Toss;
import net.donila.friend.entity.BoryaEntity;
import net.donila.friend.food.Food;
import net.donila.friend.meter.Meter;
import net.donila.friend.mind.Settings;
import net.donila.friend.nodes.Action;
import net.donila.friend.nodes.ChestWords;
import net.donila.friend.nodes.Question;
import net.donila.friend.nodes.Rules;
import net.donila.friend.nodes.Run;
import net.donila.friend.nodes.Step;
import net.donila.friend.talk.TalkAction;
import net.donila.friend.task.Gaze;
import net.donila.friend.task.Spots;
import net.minecraft.class_1263;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1301;
import net.minecraft.class_1304;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1922;
import net.minecraft.class_1935;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2960;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_7923;

public final class Words {
    static final String ДА = "да";
    static final String НЕТ = "нет";
    static final int COSTLY_EVERY = 20;
    private static final Set<String> METERS = Set.of("сытость", "отношения", "желание внимания");
    static final double FAR = 64.0;
    static final int ГЛЯНУТЬ_ОТДАВАЯ = 30;
    private static final Set<String> EVENTS = Set.of("игрок дал");
    private static final int FULL = 20;

    private Words() {
    }

    private static String yes(boolean answer) {
        return answer ? ДА : НЕТ;
    }

    public static Question costly(final Question question) {
        return new Question(){
            private int askedAt = Integer.MIN_VALUE;
            private String answer;
            private class_1657 player;

            @Override
            public String ask(Run run) {
                int now = run.who.field_6012;
                if (this.answer != null && now >= this.askedAt && now - this.askedAt < 20) {
                    run.player = this.player;
                    return this.answer;
                }
                this.answer = question.ask(run);
                this.askedAt = now;
                this.player = run.player;
                return this.answer;
            }
        };
    }

    private static String meter(String name) {
        if (!METERS.contains(name)) {
            throw new IllegalArgumentException("показателя «" + name + "» у Бори нет");
        }
        return name;
    }

    public static Question meterBelow(String meter, double number) {
        String name = Words.meter(meter);
        return run -> Words.yes(run.who.meters().value(name) < number);
    }

    public static Question meterAbove(String meter, double number) {
        String name = Words.meter(meter);
        return run -> Words.yes(run.who.meters().value(name) > number);
    }

    public static Question belt(String meter, double[] edges, String ... answers) {
        String name = Words.meter(meter);
        if (answers.length != edges.length + 1) {
            throw new IllegalArgumentException("у «" + name + "» поясов " + (edges.length + 1) + ", а ответов " + answers.length);
        }
        return run -> {
            Meter m = run.who.meters().get(name);
            if (!Arrays.equals(m.edges(), edges)) {
                throw new IllegalStateException("границы поясов «" + name + "» у показателя " + Arrays.toString(m.edges()) + ", а у этой ноды " + Arrays.toString(edges) + " — собранное из нод протухло, пересобери мод");
            }
            return answers[m.level()];
        };
    }

    public static Question sumBelow(String first, String second, double number) {
        String a = Words.meter(first);
        String b = Words.meter(second);
        return run -> Words.yes(run.who.meters().value(a) + run.who.meters().value(b) < number);
    }

    public static Action changeMeter(String meter, double delta) {
        String name = Words.meter(meter);
        return Words.instant(run -> run.who.meters().get(name).add(delta));
    }

    public static Question bagHas(String rule) {
        Predicate<class_1799> fits = Rules.of(rule);
        return run -> Words.yes(Box.has(run.who.bag(), fits));
    }

    public static Question giftMatches(String rule) {
        Predicate<class_1799> fits = Rules.of(rule);
        return run -> Words.yes(!run.gift().method_7960() && fits.test(run.gift()));
    }

    public static Question chance(double share) {
        return run -> Words.yes(run.who.method_59922().method_43058() < share);
    }

    public static Question switchOn(String name) {
        if (!"ходить за мной".equals(name) && !"брать из моих сундуков".equals(name)) {
            throw new IllegalArgumentException("галочки «" + name + "» у Бори нет");
        }
        return run -> Words.yes(run.who.switched(name));
    }

    public static Question playerNear(double blocks) {
        return run -> {
            run.player = Words.nearest(run.who, blocks);
            return Words.yes(run.player != null);
        };
    }

    static class_1657 nearest(BoryaEntity who, double within) {
        return who.method_37908().method_8604(who.method_23317(), who.method_23318(), who.method_23321(), within, entity -> class_1301.field_6155.test(entity) && entity.method_5805());
    }

    public static Action lookAt(final String what, double seconds, double until) {
        final int from = (int)Math.round(Math.max(0.0, seconds) * 20.0);
        final int to = (int)Math.round(Math.max(0.0, until) * 20.0);
        return new Action(){
            private int left;

            @Override
            public Step start(Run run) {
                this.цель(run);
                this.left = to > from ? from + run.who.method_59922().method_43048(to - from + 1) : from;
                return this.left <= 0 ? Step.DONE : Step.RUNNING;
            }

            @Override
            public Step tick(Run run) {
                if (--this.left > 0) {
                    return Step.RUNNING;
                }
                run.who.eyes().отпустить();
                run.lookAt = null;
                return Step.DONE;
            }

            @Override
            public void stop(Run run) {
                if (this.left > 0) {
                    run.who.eyes().отпустить();
                    run.lookAt = null;
                }
            }

            @Override
            public boolean gazes() {
                return true;
            }

            @Override
            public String doing() {
                return "смотрит";
            }

            private void цель(Run run) {
                if ("вперёд себя".equals(what)) {
                    run.who.eyes().отпустить();
                    run.lookAt = null;
                    return;
                }
                if (!"игрока".equals(what)) {
                    throw new IllegalArgumentException("смотреть на «" + what + "» мод пока не умеет");
                }
                if (run.player == null) {
                    run.player = Words.nearest(run.who, 64.0);
                }
                if (run.player != null) {
                    run.who.eyes().смотреть((class_1297)run.player);
                }
                run.lookAt = run.player;
            }
        };
    }

    public static Action goTo(String where) {
        return switch (where) {
            case "сундук" -> new ChestWords.Walk();
            case "игрок" -> new PlayerWalk(4.0);
            default -> throw new IllegalArgumentException("идти к «" + where + "» мод пока не умеет");
        };
    }

    public static Action comeTo(double blocks) {
        return new PlayerWalk(blocks);
    }

    public static Question chestNear(String whose, double blocks) {
        if (!"игрока".equals(whose)) {
            throw new IllegalArgumentException("сундуки «" + whose + "» книжка мест пока не различает");
        }
        return new ChestWords.Near(blocks);
    }

    public static Action putIntoChest(String rule) {
        return new ChestWords.Put(Rules.of(rule));
    }

    public static Action waitFor(double seconds, double until) {
        final int from = (int)Math.round(Math.max(0.0, seconds) * 20.0);
        final int to = (int)Math.round(Math.max(0.0, until) * 20.0);
        return new Action(){
            private int waited;
            private int ticks;

            @Override
            public Step start(Run run) {
                this.waited = 0;
                this.ticks = to > from ? from + run.who.method_59922().method_43048(to - from + 1) : from;
                return this.ticks <= 0 ? Step.DONE : Step.RUNNING;
            }

            @Override
            public Step tick(Run run) {
                return ++this.waited >= this.ticks ? Step.DONE : Step.RUNNING;
            }

            @Override
            public String doing() {
                return "ждёт";
            }
        };
    }

    public static Question happened(String what, String rule, double minutes) {
        Words.event(what);
        if (minutes < 0.0) {
            throw new IllegalArgumentException("«" + what + "» за " + minutes + " минут — назад журнал не смотрит");
        }
        long within = Math.round(minutes * 60.0 * 20.0);
        if (within > Diary.life(what)) {
            throw new IllegalArgumentException("нода спрашивает про «" + what + "» за " + minutes + " минут, а журнал помнит его " + (double)Diary.life(what) / 1200.0 + ". Ответ был бы враньём — укороти вопрос или удлини память события");
        }
        Predicate<Diary.Entry> fits = Words.anything(rule) ? entry -> true : Words.byRule(Rules.of(rule));
        return run -> Words.yes(run.who.diary().happened(run.who.method_37908().method_8510(), what, within, fits));
    }

    private static String event(String name) {
        if (!EVENTS.contains(name)) {
            throw new IllegalArgumentException("события «" + name + "» мод не записывает. Есть: " + String.join((CharSequence)", ", EVENTS));
        }
        return name;
    }

    private static boolean anything(String rule) {
        return rule == null || rule.isBlank() || "что-нибудь".equals(rule);
    }

    private static Predicate<Diary.Entry> byRule(Predicate<class_1799> fits) {
        return entry -> {
            class_1799 thing = Words.thing(entry.thing());
            return !thing.method_7960() && fits.test(thing);
        };
    }

    static class_1799 thing(String name) {
        if (name == null || name.isEmpty()) {
            return class_1799.field_8037;
        }
        class_2960 id = class_2960.method_12829((String)name);
        if (id == null) {
            return class_1799.field_8037;
        }
        class_1792 item = (class_1792)class_7923.field_41178.method_10223(id);
        return item == class_1802.field_8162 ? class_1799.field_8037 : new class_1799((class_1935)item);
    }

    public static Action talk(String name, String task, String wait, double seconds, String eye, double look, String ... answers) {
        boolean waiting = switch (wait) {
            case ДА -> true;
            case НЕТ -> false;
            default -> throw new IllegalArgumentException("ждать ответа — «да» или «нет», а не «" + wait + "»");
        };
        boolean looking = switch (eye == null ? "" : eye.trim()) {
            case ДА, "" -> true;
            case НЕТ -> false;
            default -> throw new IllegalArgumentException("зрительный контакт — «да» или «нет», а не «" + eye + "»");
        };
        if (name.isBlank()) {
            throw new IllegalArgumentException("у разговора нет имени — не понять, куда писать промт");
        }
        int held = look > 0.0 ? (int)Math.round(look * 20.0) : 0;
        return new TalkAction(name.trim(), task, List.of(answers), waiting, (int)Math.round(seconds), looking, held);
    }

    public static Question flagSet(String name) {
        return run -> Words.yes(run.who.notes().flag(name));
    }

    public static Action setFlag(String name) {
        return Words.instant(run -> run.who.notes().flag(name, true));
    }

    public static Action clearFlag(String name) {
        return Words.instant(run -> run.who.notes().flag(name, false));
    }

    public static Question markSet(String name) {
        return run -> Words.yes(run.who.notes().mark(name, run.who.method_37908().method_8510()));
    }

    public static Action setMark(String name, double seconds) {
        return Words.instant(run -> run.who.notes().mark(name, seconds, run.who.method_37908().method_8510()));
    }

    public static Question counterReached(String name, double number) {
        return run -> Words.yes((double)run.who.notes().count(name) >= number);
    }

    public static Action countUp(String name) {
        return Words.instant(run -> run.who.notes().bump(name));
    }

    public static Action resetCounters() {
        return Words.instant(run -> run.who.notes().resetAll());
    }

    public static Question foodThatFits() {
        return run -> {
            Meter satiety = run.who.meters().get("сытость");
            if (satiety == null) {
                return НЕТ;
            }
            return Words.yes(!Food.best(run.who.bag(), satiety.max() - satiety.value()).method_7960());
        };
    }

    public static Action eat(String how) {
        boolean modest = switch (how) {
            case "скромное" -> true;
            case "сытное" -> false;
            default -> throw new IllegalArgumentException("есть можно «скромное» или «сытное», а не «" + how + "»");
        };
        return Words.eating(run -> {
            Meter satiety = run.who.meters().get("сытость");
            double room = satiety == null ? 10.0 : satiety.max() - satiety.value();
            class_1799 food = modest ? Food.modest(run.who.bag(), room) : Food.best(run.who.bag(), room);
            return food.method_7960() ? Food.smallest(run.who.bag()) : food;
        });
    }

    public static Action eatGift() {
        return Words.eating(run -> {
            class_1799 same = Words.alike(run.who.bag(), run.gift());
            if (same.method_7960()) {
                McFriend.LOGGER.info("Боря: «съесть ту вещь» — {}", run.gift().method_7960() ? "а вещи и не давали; иду дальше" : "«" + run.gift().method_7964().getString() + "» в мешке нет; иду дальше");
            }
            return same;
        });
    }

    public static Action giveBack() {
        return Words.instant(run -> {
            class_1657 to;
            class_1799 gift = run.gift();
            if (gift.method_7960()) {
                McFriend.LOGGER.info("Боря: «вернуть ту вещь» — а вещи и не давали; иду дальше");
                return;
            }
            class_1799 back = Toss.take(run.who.bag(), gift, gift.method_7947());
            if (back.method_7960()) {
                McFriend.LOGGER.info("Боря: «вернуть ту вещь» — {} в мешке нет; иду дальше", (Object)gift.method_7964().getString());
                return;
            }
            class_1657 class_16572 = to = run.giver() != null ? run.giver() : run.player;
            if (to != null) {
                run.who.eyes().оглянуться(to.method_33571(), 30);
            }
            Toss.toss((class_1309)run.who, back, to == null ? null : to.method_19538().method_1031(0.0, 0.5, 0.0));
            McFriend.LOGGER.info("Боря: вернул {} {}", (Object)Toss.name(back), to == null ? "просто наземь" : "человеку " + to.method_5477().getString());
        });
    }

    public static Action giveTo(String rule, String how, int count, String which) {
        String mode;
        Predicate<class_1799> fits = Rules.of(rule);
        String string = mode = how == null ? "" : how.trim();
        if (!("число".equals(mode) || "сколько не хватает".equals(mode) || "половину своего".equals(mode))) {
            throw new IllegalArgumentException("отдавать можно «число», «сколько не хватает» или «половину своего», а не «" + how + "»");
        }
        boolean modest = switch (which == null ? "" : which.trim()) {
            case "скромное", "" -> true;
            case "сытное" -> false;
            default -> throw new IllegalArgumentException("отдавать можно «скромное» или «сытное», а не «" + which + "»");
        };
        return Words.instant(run -> {
            class_1657 to;
            class_1657 class_16572 = to = run.player != null ? run.player : Words.nearest(run.who, 64.0);
            if (to == null) {
                McFriend.LOGGER.info("Боря: «отдать игроку» — а игрока рядом нет; иду дальше");
                return;
            }
            run.player = to;
            class_1263 bag = run.who.bag();
            class_1799 pick = Words.pickOut(bag, fits, modest);
            if (pick.method_7960()) {
                McFriend.LOGGER.info("Боря: «отдать игроку» — {} в мешке нет; иду дальше", (Object)rule);
                return;
            }
            int want = switch (mode) {
                case "сколько не хватает" -> Words.toFill(to, pick);
                case "половину своего" -> Math.max(1, Words.sameCount(bag, pick) / 2);
                default -> count;
            };
            class_1799 out = Toss.take(bag, pick, want);
            if (out.method_7960()) {
                McFriend.LOGGER.info("Боря: «отдать игроку» — просил себя отдать {} шт., а отдавать нечего; иду дальше", (Object)want);
                return;
            }
            run.who.eyes().оглянуться(to.method_33571(), 30);
            Toss.toss((class_1309)run.who, out, to.method_19538().method_1031(0.0, 0.5, 0.0));
            McFriend.LOGGER.info("Боря: отдал {} человеку {}", (Object)Toss.name(out), (Object)to.method_5477().getString());
        });
    }

    private static class_1799 pickOut(class_1263 bag, Predicate<class_1799> fits, boolean modest) {
        class_1799 best = class_1799.field_8037;
        double mark = 0.0;
        if (bag == null) {
            return best;
        }
        for (int slot = 0; slot < bag.method_5439(); ++slot) {
            class_1799 there = bag.method_5438(slot);
            if (there.method_7960() || !fits.test(there)) continue;
            double gives = Food.restores(there);
            if (!best.method_7960() && !(modest ? gives < mark : gives > mark)) continue;
            best = there;
            mark = gives;
        }
        return best;
    }

    private static int sameCount(class_1263 bag, class_1799 like) {
        int found = 0;
        for (int slot = 0; slot < bag.method_5439(); ++slot) {
            class_1799 there = bag.method_5438(slot);
            if (there.method_7960() || !class_1799.method_31577((class_1799)there, (class_1799)like)) continue;
            found += there.method_7947();
        }
        return found;
    }

    private static int toFill(class_1657 to, class_1799 food) {
        double gives = Food.restores(food) * 2.0;
        if (gives <= 0.0) {
            return 1;
        }
        int missing = Math.max(0, 20 - to.method_7344().method_7586());
        return Math.max(1, (int)Math.ceil((double)missing / gives));
    }

    private static class_1799 alike(class_1263 bag, class_1799 want) {
        if (bag == null || want == null || want.method_7960()) {
            return class_1799.field_8037;
        }
        for (int slot = 0; slot < bag.method_5439(); ++slot) {
            class_1799 stack = bag.method_5438(slot);
            if (stack.method_7960() || !class_1799.method_31577((class_1799)stack, (class_1799)want)) continue;
            return stack;
        }
        return class_1799.field_8037;
    }

    private static Action eating(final Function<Run, class_1799> choose) {
        return new Action(){
            private class_1799 food = class_1799.field_8037;
            private boolean dressed;
            private class_1799 costume = class_1799.field_8037;
            private int pause;
            private int waited;
            private int chewed;
            private int chewing;

            @Override
            public Step start(Run run) {
                this.food = (class_1799)choose.apply(run);
                if (this.food.method_7960()) {
                    return Step.DONE;
                }
                class_1799 held = run.who.method_6047();
                if (held.method_7960() || run.who.stow(held).method_7960()) {
                    this.costume = this.food.method_46651(1);
                    run.who.method_6122(class_1268.field_5808, this.costume);
                    run.who.method_5946(class_1304.field_6173, 0.0f);
                    this.dressed = true;
                }
                this.pause = Settings.get().eatPause();
                this.waited = 0;
                this.chewed = 0;
                this.chewing = Math.max(1, Food.chewTicks(this.food) - 1);
                return Step.RUNNING;
            }

            @Override
            public Step tick(Run run) {
                if (this.food.method_7960()) {
                    this.undress(run);
                    return Step.DONE;
                }
                if (this.waited < this.pause) {
                    ++this.waited;
                    if (this.waited == this.pause && this.dressed) {
                        run.who.method_6019(class_1268.field_5808);
                    }
                    return Step.RUNNING;
                }
                if (++this.chewed < this.chewing) {
                    return Step.RUNNING;
                }
                if (this.dressed && !run.who.method_6115()) {
                    this.undress(run);
                    return Step.DONE;
                }
                if (this.dressed) {
                    run.who.method_6021();
                }
                String name = this.food.method_7964().getString();
                double gives = Food.eat(run.who.bag(), this.food);
                Meter satiety = run.who.meters().get("сытость");
                if (satiety != null) {
                    satiety.add(gives);
                }
                run.who.усталость().поел(run.who);
                run.who.method_37908().method_43128(null, run.who.method_23317(), run.who.method_23318(), run.who.method_23321(), class_3417.field_19149, class_3419.field_15254, 0.4f, 1.0f);
                McFriend.LOGGER.info("Боря: съел {} — сытости прибыло {}", (Object)name, (Object)String.format("%.1f", gives));
                this.undress(run);
                return Step.DONE;
            }

            @Override
            public void stop(Run run) {
                run.who.method_6021();
                this.undress(run);
            }

            private void undress(Run run) {
                this.food = class_1799.field_8037;
                if (!this.dressed) {
                    return;
                }
                this.dressed = false;
                if (run.who.method_6047() == this.costume) {
                    run.who.method_6122(class_1268.field_5808, class_1799.field_8037);
                    run.who.method_5946(class_1304.field_6173, 2.0f);
                } else {
                    Words.strip(run.who.bag(), this.costume);
                }
                this.costume = class_1799.field_8037;
            }

            @Override
            public String doing() {
                return "ест";
            }
        };
    }

    private static void strip(class_1263 bag, class_1799 stack) {
        for (int slot = 0; slot < bag.method_5439(); ++slot) {
            if (bag.method_5438(slot) != stack) continue;
            bag.method_5447(slot, class_1799.field_8037);
            bag.method_5431();
            return;
        }
    }

    private static Action instant(final Consumer<Run> what) {
        return new Action(){

            @Override
            public Step start(Run run) {
                what.accept(run);
                return Step.DONE;
            }

            @Override
            public Step tick(Run run) {
                return Step.DONE;
            }
        };
    }

    static final class PlayerWalk
    implements Action {
        static final double DEFAULT = 4.0;
        static final double NEAREST = 1.0;
        static final double FARTHEST = 16.0;
        static final double REAIM = 3.0;
        static final int CHECK = 10;
        static final int GIVE_UP = 1200;
        private final double close;
        private final int inner;
        private final int outer;
        private final double reaim;
        private class_1657 player;
        private class_243 aimedAt;
        private int trip = -1;
        private int walked;
        private int nextCheck;

        PlayerWalk(double blocks) {
            double want = Math.max(1.0, Math.min(16.0, blocks));
            this.outer = (int)Math.round(want);
            this.inner = Math.max(1, this.outer - 2);
            this.close = Math.max(1.0, want - 1.0);
            this.reaim = Math.max(1.0, Math.min(3.0, this.close));
        }

        @Override
        public Step start(Run run) {
            this.player = run.player != null ? run.player : Words.nearest(run.who, 64.0);
            this.trip = -1;
            this.walked = 0;
            if (this.player == null) {
                return Step.done("не дошёл");
            }
            run.player = this.player;
            return this.close(run) ? Step.done("дошёл") : this.aim(run);
        }

        @Override
        public Step tick(Run run) {
            BoryaEntity who = run.who;
            if (this.player.method_31481() || !this.player.method_5805()) {
                this.stop(run);
                return Step.done("не дошёл");
            }
            Gaze.глазами(who, (class_1297)this.player);
            if (this.close(run)) {
                this.stop(run);
                return Step.done("дошёл");
            }
            if (!this.mine(who)) {
                Gaze.отпустить(who, this.player);
                return Step.done((double)who.method_5739((class_1297)this.player) <= (double)this.outer + 1.0 ? "дошёл" : "не дошёл");
            }
            if (++this.walked > 1200) {
                this.stop(run);
                return Step.done("не дошёл");
            }
            if (who.field_6012 >= this.nextCheck) {
                this.nextCheck = who.field_6012 + 10;
                if (this.player.method_19538().method_1025(this.aimedAt) > this.reaim * this.reaim) {
                    return this.aim(run);
                }
            }
            return Step.RUNNING;
        }

        @Override
        public void stop(Run run) {
            if (this.mine(run.who)) {
                run.who.stop();
            }
            Gaze.отпустить(run.who, this.player);
        }

        @Override
        public String doing() {
            return "идёт к игроку";
        }

        @Override
        public boolean gazes() {
            return true;
        }

        private boolean close(Run run) {
            return (double)run.who.method_5739((class_1297)this.player) <= this.close;
        }

        private boolean mine(BoryaEntity who) {
            return this.trip >= 0 && who.trip() == this.trip;
        }

        private Step aim(Run run) {
            BoryaEntity who = run.who;
            class_2338 spot = Spots.near((class_1922)who.method_37908(), Spots.of(who.method_37908()), this.player.method_24515(), this.inner, this.outer, 4, 3, who.method_24515(), who.method_17682());
            if (spot == null) {
                this.stop(run);
                return Step.done("не дошёл");
            }
            who.sendTo(spot);
            this.aimedAt = this.player.method_19538();
            this.trip = who.trip();
            this.nextCheck = who.field_6012 + 10;
            return Step.RUNNING;
        }
    }
}

