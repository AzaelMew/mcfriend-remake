/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.task;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import net.donila.friend.McFriend;
import net.donila.friend.diary.Where;
import net.donila.friend.entity.BoryaEntity;
import net.donila.friend.entity.Появление;
import net.donila.friend.home.HomeMemory;
import net.donila.friend.move.Heat;
import net.donila.friend.move.Terrain;
import net.donila.friend.okno.ОкноБори;
import net.donila.friend.skills.OpenSkills;
import net.donila.friend.task.Follow;
import net.donila.friend.task.NothingToDo;
import net.donila.friend.task.Sights;
import net.donila.friend.task.Sleep;
import net.donila.friend.task.Spots;
import net.donila.friend.task.Task;
import net.donila.friend.task.Дорога;
import net.donila.friend.task.Теснота;
import net.minecraft.class_1297;
import net.minecraft.class_1301;
import net.minecraft.class_1657;
import net.minecraft.class_1703;
import net.minecraft.class_1922;
import net.minecraft.class_1937;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2382;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_2902;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3532;
import net.minecraft.class_5819;

public final class Teleport {
    public static final double ДАЛЬ = 60.0;
    public static final double ДАЛЬ_НА_БЕГУ = 20.0;
    public static volatile boolean НА_БЕГУ_ТОЛЬКО_РЯДОМ = true;
    static final double БЕЖИШЬ_ОТ = 4.0;
    static final double БЕЖИШЬ_ДО = 12.0;
    static final double БЕЖИШЬ_ЗА_3С = 15.0;
    static final long НА_БЕГУ_НЕ_ЧАЩЕ = 60L;
    public static final double ДОМОЙ_ДАЛЬ = 120.0;
    private static final int ДОМОЙ_ВОКРУГ = 6;
    static final double БЛИЖЕ = 10.0;
    static final double ДАЛЬШЕ = 16.0;
    static final int ПЕРЕПАД = 4;
    static final double ОБЗОР = 80.0;
    static final int ПРОВЕРЯТЬ = 20;
    private static final int ПОПЫТОК = 32;
    private static final Map<UUID, String> ОТКАЗ = new ConcurrentHashMap<UUID, String>();
    private static final Map<UUID, Long> ОТКАЗ_В = new ConcurrentHashMap<UUID, Long>();
    static final long ОТКАЗ_РАЗ_В = 200L;
    private static final Map<UUID, ArrayDeque<Был>> ТЫ_БЫЛ = new ConcurrentHashMap<UUID, ArrayDeque<Был>>();
    private static final Map<UUID, Long> НА_БЕГУ_В = new ConcurrentHashMap<UUID, Long>();
    static final double ЗА_СПИНУ_НЕ_БЛИЖЕ = 1.5;
    private static final int ЗА_СПИНУ_ОБХОД = 300;
    static final int ВЫБРАТЬСЯ_ОТ = 16;
    static final int ВЫБРАТЬСЯ_ДО = 64;
    static final double ЭКРАН = 40.0;
    public static volatile boolean НЕ_НА_ГЛАЗАХ = true;
    private static final int ОБХОД = 2000;
    private static final int[] ТУДА_И_ОБРАТНО = new int[]{0, 1, -1};
    static final double ВНИЗУ_БЛИЖЕ = 3.0;
    static final double ВНИЗУ_ДАЛЬШЕ = 7.5;

    static boolean держитсяРядом(BoryaEntity who) {
        return !НА_БЕГУ_ТОЛЬКО_РЯДОМ || who.switched("ходить за мной") || Появление.первыеДни(who.method_37908()) || who.шахта().сам().тренировочнаяНочь(who);
    }

    private Teleport() {
    }

    public static void tick(BoryaEntity who) {
        class_2338 куда;
        boolean наБегу;
        Follow следом;
        class_3218 мир;
        block21: {
            block20: {
                class_1937 class_19372;
                if (who.field_6012 % 20 != 0 || !((class_19372 = who.method_37908()) instanceof class_3218)) break block20;
                мир = (class_3218)class_19372;
                if (!who.ordered() && !who.method_6113() && !who.кровать().несёт() && !Teleport.окноОткрыто(who)) break block21;
            }
            return;
        }
        if (Sleep.ночь(мир)) {
            who.кровать().проверить(who);
        }
        if (Sleep.пораСпать(who)) {
            return;
        }
        Task дело = who.tasks().current();
        class_1657 ты = мир.method_8604(who.method_23317(), who.method_23318(), who.method_23321(), -1.0, кто -> class_1301.field_6155.test(кто) && кто.method_5805());
        boolean неДойти = дело instanceof Follow && (следом = (Follow)дело).неДойти(who);
        boolean бежишь = ты != null && Teleport.тыБежишь(who, мир, ты);
        boolean bl = наБегу = бежишь && !неДойти && Teleport.держитсяРядом(who) && (double)who.method_5739((class_1297)ты) > 20.0 && (double)who.method_5739((class_1297)ты) <= 60.0 && Teleport.наБегуМожно(who, мир, ты, дело instanceof Follow);
        if (ты == null || (double)who.method_5739((class_1297)ты) <= 60.0 && !неДойти && !наБегу) {
            return;
        }
        if (дело != null && !(дело instanceof NothingToDo) && !(дело instanceof Follow)) {
            Teleport.отказ(who, мир, "занят делом «" + дело.name() + "»");
            return;
        }
        if (who.уДома()) {
            Teleport.отказ(who, мир, "живёт у дома без тебя");
            return;
        }
        if (who.свояШахта().вПоходе()) {
            Teleport.отказ(who, мир, "в походе в свою шахту");
            return;
        }
        if (who.шахта().нельзяЗаТобой()) {
            Teleport.отказ(who, мир, "ты в шахте, ему туда нельзя — ждёт, пока выйдешь");
            return;
        }
        if (who.пешкомПослеСмерти()) {
            if (неДойти && !who.естьКирка() && Where.подЗемлёй(мир, who.method_24515())) {
                int x = who.method_31477();
                int z = who.method_31479();
                мир.method_8497(x >> 4, z >> 4);
                class_2338 над = new class_2338(x, мир.method_8624(class_2902.class_2903.field_13203, x, z), z);
                if (Teleport.наверх(who, над)) {
                    who.tasks().прервать(who, "наверх после твоей смерти");
                    McFriend.LOGGER.info("Боря: после твоей смерти под землёй дороги нет, кирки нет — наверх над собой, дальше пешком");
                    return;
                }
                Teleport.отказ(who, мир, "после смерти под землёй без кирки — наверху над ним места не нашлось");
                return;
            }
            Teleport.отказ(who, мир, "после твоей смерти — пешком, пока не ближе 60");
            return;
        }
        if (who.погода().вУкрытии()) {
            Teleport.отказ(who, мир, "в укрытии от дождя");
            return;
        }
        if (!who.былРядом() && !who.шахта().можноПрыгнуть(who)) {
            Teleport.отказ(who, мир, "рядом с тобой не был — сперва дойдёт сам");
            return;
        }
        if (Teleport.видишь(ты, who.method_19538(), who.method_17682())) {
            Teleport.отказ(who, мир, "ты смотришь в его сторону");
            return;
        }
        boolean тыПодЗемлёй = Теснота.подЗемлёй((class_1937)мир, ты.method_24515());
        if (тыПодЗемлёй && !OpenSkills.шахта()) {
            Teleport.отказ(who, мир, "ты под землёй, а навыка «Шахта» нет");
            return;
        }
        class_2338 class_23382 = куда = неДойти ? Teleport.кТебе(мир, who, ты) : Teleport.куда(мир, who, ты);
        if (куда == null && !неДойти && тыПодЗемлёй) {
            куда = Teleport.кТебе(мир, who, ты);
        }
        if (куда == null) {
            Teleport.отказ(who, мир, "места рядом с тобой, где ты не видишь, не нашлось");
            return;
        }
        double было = who.method_5739((class_1297)ты);
        who.tasks().прервать(who, "телепорт к тебе");
        who.stop();
        who.method_5859((double)куда.method_10263() + 0.5, Terrain.footHeight((class_1922)мир, куда), (double)куда.method_10260() + 0.5);
        who.method_18799(class_243.field_1353);
        who.method_38785();
        if (наБегу) {
            НА_БЕГУ_В.put(who.method_5667(), мир.method_8510());
        }
        McFriend.LOGGER.info("Боря: {} — был в {} бл, стал в {} бл, {}", new Object[]{неДойти ? "дороги нет, телепорт к тебе" : (наБегу ? "ты бежишь, телепорт к тебе" : "телепорт к тебе"), String.format("%.0f", было), String.format("%.1f", Float.valueOf(who.method_5739((class_1297)ты))), куда.method_23854()});
    }

    public static boolean поближе(BoryaEntity who, class_1657 ты) {
        class_3218 мир;
        block7: {
            block6: {
                class_1937 class_19372 = who.method_37908();
                if (!(class_19372 instanceof class_3218)) break block6;
                мир = (class_3218)class_19372;
                if (ты != null && ты.method_37908() == мир && !Teleport.видишь(ты, who.method_19538(), who.method_17682()) && !who.шахта().нельзяЗаТобой() && !who.пешкомПослеСмерти() && !Teleport.окноОткрыто(who)) break block7;
            }
            return false;
        }
        class_2338 куда = Teleport.куда(мир, who, ты);
        if (куда == null && Теснота.подЗемлёй((class_1937)мир, ты.method_24515())) {
            if (!OpenSkills.шахта()) {
                Teleport.отказ(who, мир, "поближе: ты под землёй, а навыка «Шахта» нет");
                return false;
            }
            куда = Teleport.кТебе(мир, who, ты);
        }
        if (куда == null) {
            Teleport.отказ(who, мир, "поближе: места рядом с тобой, где ты не видишь, не нашлось");
            return false;
        }
        double было = who.method_5739((class_1297)ты);
        who.stop();
        who.method_5859((double)куда.method_10263() + 0.5, Terrain.footHeight((class_1922)мир, куда), (double)куда.method_10260() + 0.5);
        who.method_18799(class_243.field_1353);
        who.method_38785();
        McFriend.LOGGER.info("Боря: поближе к тебе по делу — был в {} бл, стал в {} бл, {}", new Object[]{String.format("%.0f", было), String.format("%.1f", Float.valueOf(who.method_5739((class_1297)ты))), куда.method_23854()});
        return true;
    }

    public static boolean заСпину(BoryaEntity who, class_1657 ты, double радиус) {
        class_3218 мир;
        block6: {
            block5: {
                class_1937 class_19372 = who.method_37908();
                if (!(class_19372 instanceof class_3218)) break block5;
                мир = (class_3218)class_19372;
                if (ты != null && !Teleport.видишь(ты, who.method_19538(), who.method_17682()) && !who.пешкомПослеСмерти() && !Teleport.окноОткрыто(who)) break block6;
            }
            return false;
        }
        double рост = who.method_17682();
        class_2338 от = Terrain.footing((class_1922)мир, ты.method_24515(), рост);
        if (!Terrain.standable((class_1922)мир, от, рост)) {
            return false;
        }
        class_243 взгляд = ты.method_5828(1.0f);
        double вперёдX = взгляд.field_1352;
        double вперёдZ = взгляд.field_1350;
        double длина = Math.hypot(вперёдX, вперёдZ);
        class_5819 жребий = who.method_59922();
        ArrayList<Место> места = new ArrayList<Место>();
        Heat жар = Heat.of((class_1922)мир);
        Дорога.обойти((class_1937)мир, от, рост, ТУДА_И_ОБРАТНО, 300, false, клетка -> Math.hypot((double)клетка.method_10263() + 0.5 - ты.method_23317(), (double)клетка.method_10260() + 0.5 - ты.method_23321()) <= радиус, туда -> {
            double dz;
            double dx = (double)туда.method_10263() + 0.5 - ты.method_23317();
            double даль = Math.hypot(dx, dz = (double)туда.method_10260() + 0.5 - ты.method_23321());
            if (даль >= 1.5 && !Terrain.climbable((class_1922)мир, туда) && !Terrain.door((class_1922)мир, туда) && Teleport.безопасно(мир, туда, жар)) {
                double сзади = длина < 0.01 ? 0.0 : -(вперёдX * dx + вперёдZ * dz) / (длина * даль);
                места.add(new Место((class_2338)туда, сзади + жребий.method_43058() * 0.1));
            }
            return false;
        });
        места.sort(Comparator.comparingDouble(Место::цена).reversed());
        for (Место место : места) {
            class_2338 где = место.где();
            if (Teleport.видишь(ты, new class_243((double)где.method_10263() + 0.5, Terrain.footHeight((class_1922)мир, где), (double)где.method_10260() + 0.5), рост)) continue;
            double было = who.method_5739((class_1297)ты);
            who.stop();
            who.method_5859((double)где.method_10263() + 0.5, Terrain.footHeight((class_1922)мир, где), (double)где.method_10260() + 0.5);
            who.method_18799(class_243.field_1353);
            who.method_38785();
            McFriend.LOGGER.info("Боря: к тебе за спину — был в {} бл, стал в {} бл, {}", new Object[]{String.format("%.0f", было), String.format("%.1f", Float.valueOf(who.method_5739((class_1297)ты))), где.method_23854()});
            return true;
        }
        return false;
    }

    public static boolean кТебеНетДороги(BoryaEntity who, class_1657 ты, String почему) {
        class_3218 мир;
        block8: {
            block7: {
                class_1937 class_19372 = who.method_37908();
                if (!(class_19372 instanceof class_3218)) break block7;
                мир = (class_3218)class_19372;
                if (ты != null && ты.method_37908() == мир && !Teleport.окноОткрыто(who)) break block8;
            }
            return false;
        }
        if (who.пешкомПослеСмерти()) {
            Teleport.отказ(who, мир, почему + ": после твоей смерти — пешком");
            return false;
        }
        if (Teleport.видишь(ты, who.method_19538(), who.method_17682())) {
            Teleport.отказ(who, мир, почему + ": ты смотришь в его сторону");
            return false;
        }
        if (Теснота.подЗемлёй((class_1937)мир, ты.method_24515()) && !OpenSkills.шахта()) {
            Teleport.отказ(who, мир, почему + ": ты под землёй, а навыка «Шахта» нет");
            return false;
        }
        class_2338 куда = Teleport.кТебе(мир, who, ты);
        if (куда == null) {
            Teleport.отказ(who, мир, почему + ": места рядом с тобой, где ты не видишь, не нашлось");
            return false;
        }
        double было = who.method_5739((class_1297)ты);
        who.stop();
        who.method_5859((double)куда.method_10263() + 0.5, Terrain.footHeight((class_1922)мир, куда), (double)куда.method_10260() + 0.5);
        who.method_18799(class_243.field_1353);
        who.method_38785();
        McFriend.LOGGER.info("Боря: {} — дороги нет, перенёсся к тебе: был в {} бл, стал в {} бл, {}", new Object[]{почему, String.format("%.0f", было), String.format("%.1f", Float.valueOf(who.method_5739((class_1297)ты))), куда.method_23854()});
        return true;
    }

    private static boolean тыБежишь(BoryaEntity who, class_3218 мир, class_1657 ты) {
        long сейчас = мир.method_8510();
        ArrayDeque было = ТЫ_БЫЛ.computeIfAbsent(who.method_5667(), кто -> new ArrayDeque());
        if (!(было.isEmpty() || ((Был)было.peekLast()).кто().equals(ты.method_5667()) && сейчас - ((Был)было.peekLast()).когда() <= 25L)) {
            было.clear();
        }
        было.addLast(new Был(сейчас, ты.method_5667(), ты.method_19538()));
        while (было.size() > 4) {
            было.removeFirst();
        }
        if (было.size() < 4) {
            return false;
        }
        class_243 прошлая = null;
        for (Был точка : было) {
            double шаг;
            if (прошлая != null && ((шаг = Math.hypot(точка.где().field_1352 - прошлая.field_1352, точка.где().field_1350 - прошлая.field_1350)) < 4.0 || шаг > 12.0)) {
                return false;
            }
            прошлая = точка.где();
        }
        class_243 первая = ((Был)было.peekFirst()).где();
        class_243 последняя = ((Был)было.peekLast()).где();
        return Math.hypot(последняя.field_1352 - первая.field_1352, последняя.field_1350 - первая.field_1350) >= 15.0;
    }

    private static boolean наБегуМожно(BoryaEntity who, class_3218 мир, class_1657 ты, boolean бежитСам) {
        Long был = НА_БЕГУ_В.get(who.method_5667());
        if (бежитСам && был != null && мир.method_8510() - был < 60L) {
            return false;
        }
        return !Where.подЗемлёй(мир, ты.method_24515()) && !Where.подЗемлёй(мир, who.method_24515());
    }

    static void отказ(BoryaEntity who, class_3218 мир, String почему) {
        long сейчас = мир.method_8510();
        String было = ОТКАЗ.get(who.method_5667());
        Long когда = ОТКАЗ_В.get(who.method_5667());
        if (почему.equals(было) && когда != null && сейчас - когда < 200L) {
            return;
        }
        ОТКАЗ.put(who.method_5667(), почему);
        ОТКАЗ_В.put(who.method_5667(), сейчас);
        McFriend.LOGGER.info("Боря: перенос к тебе не вышел — {}", (Object)почему);
    }

    public static boolean домой(BoryaEntity who, HomeMemory.Дом дом) {
        class_3218 мир;
        block5: {
            block4: {
                class_1937 class_19372 = who.method_37908();
                if (!(class_19372 instanceof class_3218)) break block4;
                мир = (class_3218)class_19372;
                if (!who.пешкомПослеСмерти()) break block5;
            }
            return false;
        }
        class_1657 ты = Teleport.ближний(мир, who);
        if (ты == null || (double)who.method_5739((class_1297)ты) <= 120.0) {
            return false;
        }
        return Teleport.перенести(мир, who, ты, class_2338.method_49637((double)дом.x(), (double)дом.низ(), (double)дом.z()), "ты далеко, сразу домой");
    }

    public static boolean вМир(BoryaEntity who, class_2338 около, String почему) {
        class_1937 class_19372 = who.method_37908();
        if (!(class_19372 instanceof class_3218)) {
            return false;
        }
        class_3218 мир = (class_3218)class_19372;
        if (Teleport.перенести(мир, who, null, около, почему)) {
            return true;
        }
        Heat жар = Heat.of((class_1922)мир);
        for (int r = 8; r <= 48; r += 8) {
            for (int шаг = 0; шаг < 16; ++шаг) {
                double угол = (double)шаг * Math.PI / 8.0;
                int x = около.method_10263() + (int)Math.round(Math.cos(угол) * (double)r);
                int z = около.method_10260() + (int)Math.round(Math.sin(угол) * (double)r);
                мир.method_8497(x >> 4, z >> 4);
                class_2338 ноги = new class_2338(x, мир.method_8624(class_2902.class_2903.field_13203, x, z), z);
                if (!Terrain.standable((class_1922)мир, ноги, who.method_17682()) || !мир.method_8316(ноги).method_15769() || !мир.method_8316(ноги.method_10074()).method_15769() || !Teleport.безопасно(мир, ноги, жар)) continue;
                who.stop();
                who.method_5859((double)ноги.method_10263() + 0.5, Terrain.footHeight((class_1922)мир, ноги), (double)ноги.method_10260() + 0.5);
                who.method_18799(class_243.field_1353);
                who.method_38785();
                McFriend.LOGGER.info("Боря: {}, {} (в {} бл от места: ближе встать негде)", new Object[]{почему, ноги.method_23854(), r});
                return true;
            }
        }
        return false;
    }

    public static boolean наверх(BoryaEntity who, class_2338 куда) {
        class_3218 мир;
        block3: {
            block2: {
                class_1937 class_19372 = who.method_37908();
                if (!(class_19372 instanceof class_3218)) break block2;
                мир = (class_3218)class_19372;
                if (!Teleport.окноОткрыто(who)) break block3;
            }
            return false;
        }
        return Teleport.перенести(мир, who, Teleport.ближний(мир, who), куда, "застрял внизу, сам наверх");
    }

    public static boolean окноОткрыто(BoryaEntity who) {
        if (who.method_5682() == null) {
            return false;
        }
        for (class_3222 п : who.method_5682().method_3760().method_14571()) {
            ОкноБори окно;
            class_1703 class_17032 = п.field_7512;
            if (!(class_17032 instanceof ОкноБори) || (окно = (ОкноБори)class_17032).чей() != who) continue;
            return true;
        }
        return false;
    }

    public static boolean выбраться(BoryaEntity who, HomeMemory.Дом дом) {
        class_3218 мир;
        block9: {
            block8: {
                class_1937 class_19372 = who.method_37908();
                if (!(class_19372 instanceof class_3218)) break block8;
                мир = (class_3218)class_19372;
                if (дом != null && !Teleport.окноОткрыто(who)) break block9;
            }
            return false;
        }
        class_1657 ты = Teleport.ближний(мир, who);
        if (ты != null && Teleport.видишь(ты, who.method_19538(), who.method_17682())) {
            return false;
        }
        int x = who.method_31477();
        int z = who.method_31479();
        if (Where.подЗемлёй(мир, who.method_24515())) {
            мир.method_8497(x >> 4, z >> 4);
            return Teleport.перенести(мир, who, ты, new class_2338(x, мир.method_8624(class_2902.class_2903.field_13203, x, z), z), "застрял под землёй по дороге домой, сам наверх");
        }
        double dx = дом.x() - who.method_23317();
        double dz = дом.z() - who.method_23321();
        double до = Math.hypot(dx, dz);
        Heat жар = Heat.of((class_1922)мир);
        if (до < 1.0) {
            return false;
        }
        int r = 16;
        while ((double)r <= Math.min(64.0, до)) {
            for (double угол : new double[]{0.0, 0.35, -0.35, 0.7, -0.7}) {
                double c = Math.cos(угол);
                double s = Math.sin(угол);
                int tx = class_3532.method_15357((double)(who.method_23317() + (dx * c - dz * s) / до * (double)r));
                int tz = class_3532.method_15357((double)(who.method_23321() + (dx * s + dz * c) / до * (double)r));
                мир.method_8497(tx >> 4, tz >> 4);
                class_2338 ноги = new class_2338(tx, мир.method_8624(class_2902.class_2903.field_13203, tx, tz), tz);
                if (!Terrain.standable((class_1922)мир, ноги, who.method_17682()) || !мир.method_8316(ноги).method_15769() || !мир.method_8316(ноги.method_10074()).method_15769() || !Teleport.безопасно(мир, ноги, жар) || ты != null && Teleport.видишь(ты, class_243.method_24955((class_2382)ноги), who.method_17682())) continue;
                who.stop();
                who.method_5859((double)ноги.method_10263() + 0.5, Terrain.footHeight((class_1922)мир, ноги), (double)ноги.method_10260() + 0.5);
                who.method_18799(class_243.field_1353);
                who.method_38785();
                McFriend.LOGGER.info("Боря: застрял по дороге домой — выбрался в сторону дома на {} бл, {}", (Object)r, (Object)ноги.method_23854());
                return true;
            }
            r += 8;
        }
        return false;
    }

    public static boolean наЭкране(class_1657 ты, BoryaEntity who) {
        class_243 ноги = who.method_19538();
        double рост = who.method_17682();
        return Teleport.вКонусе(ты, ноги.method_1031(0.0, 0.2, 0.0)) || Teleport.вКонусе(ты, ноги.method_1031(0.0, рост / 2.0, 0.0)) || Teleport.вКонусе(ты, ноги.method_1031(0.0, рост - 0.1, 0.0));
    }

    private static boolean вКонусе(class_1657 ты, class_243 точка) {
        class_243 глаза = ты.method_33571();
        class_243 до = точка.method_1020(глаза);
        double длина = до.method_1033();
        if (длина < 0.01) {
            return true;
        }
        if (ты.method_5828(1.0f).method_1026(до) / длина < Math.cos(Math.toRadians(40.0))) {
            return false;
        }
        return Sights.видноТочку((class_1297)ты, глаза, точка);
    }

    private static class_1657 ближний(class_3218 мир, BoryaEntity who) {
        return мир.method_8604(who.method_23317(), who.method_23318(), who.method_23321(), -1.0, кто -> class_1301.field_6155.test(кто) && кто.method_5805());
    }

    private static boolean перенести(class_3218 мир, BoryaEntity who, class_1657 ты, class_2338 около, String почему) {
        if (ты != null && Teleport.видишь(ты, who.method_19538(), who.method_17682())) {
            return false;
        }
        for (int dx = -6; dx <= 6; dx += 6) {
            for (int dz = -6; dz <= 6; dz += 6) {
                мир.method_22350(около.method_10069(dx, 0, dz));
            }
        }
        Heat жар = Heat.of((class_1922)мир);
        double рост = who.method_17682();
        class_2338 куда = Spots.near((class_1922)мир, Spots.of((class_1937)мир), около, 0, 6, 3, 3, около, рост, место -> Teleport.безопасно(мир, место, жар) && (ты == null || !НЕ_НА_ГЛАЗАХ || !Teleport.видишь(ты, new class_243((double)место.method_10263() + 0.5, Terrain.footHeight((class_1922)мир, место), (double)место.method_10260() + 0.5), рост)));
        if (куда == null) {
            return false;
        }
        who.stop();
        who.method_5859((double)куда.method_10263() + 0.5, Terrain.footHeight((class_1922)мир, куда), (double)куда.method_10260() + 0.5);
        who.method_18799(class_243.field_1353);
        who.method_38785();
        McFriend.LOGGER.info("Боря: {}, {}", (Object)почему, (Object)куда.method_23854());
        return true;
    }

    private static class_2338 куда(class_3218 мир, BoryaEntity who, class_1657 ты) {
        class_5819 жребий = who.method_59922();
        Heat жар = Heat.of((class_1922)мир);
        double кБоре = Math.atan2(who.method_23321() - ты.method_23321(), who.method_23317() - ты.method_23317());
        for (int попытка = 0; попытка < 32; ++попытка) {
            class_2338 ноги;
            int поверх;
            double угол = кБоре + (жребий.method_43058() - 0.5) * Math.PI;
            double даль = 10.0 + жребий.method_43058() * 6.0;
            int x = class_3532.method_15357((double)(ты.method_23317() + Math.cos(угол) * даль));
            int z = class_3532.method_15357((double)(ты.method_23321() + Math.sin(угол) * даль));
            if (!мир.method_22340(new class_2338(x, ты.method_31478(), z)) || Math.abs((поверх = мир.method_8624(class_2902.class_2903.field_13203, x, z)) - ты.method_31478()) > 4 || (ноги = Spots.ground((class_1922)мир, x, z, поверх, 0, 0, who.method_17682())) == null || !Teleport.безопасно(мир, ноги, жар) || Teleport.видишь(ты, new class_243((double)x + 0.5, Terrain.footHeight((class_1922)мир, ноги), (double)z + 0.5), who.method_17682())) continue;
            return ноги;
        }
        return null;
    }

    private static class_2338 кТебе(class_3218 мир, BoryaEntity who, class_1657 ты) {
        double рост = who.method_17682();
        boolean низ = Теснота.подЗемлёй((class_1937)мир, ты.method_24515());
        class_2338 от = Terrain.footing((class_1922)мир, ты.method_24515(), рост);
        if (!Terrain.standable((class_1922)мир, от, рост)) {
            return null;
        }
        class_5819 жребий = who.method_59922();
        ArrayList<Место> места = new ArrayList<Место>();
        Heat жар = Heat.of((class_1922)мир);
        Дорога.обойти((class_1937)мир, от, рост, ТУДА_И_ОБРАТНО, 2000, false, клетка -> Math.hypot((double)клетка.method_10263() + 0.5 - ты.method_23317(), (double)клетка.method_10260() + 0.5 - ты.method_23321()) <= 16.0, туда -> {
            if (!Terrain.climbable((class_1922)мир, туда) && !Terrain.door((class_1922)мир, туда) && Teleport.безопасно(мир, туда, жар)) {
                места.add(new Место((class_2338)туда, низ ? Teleport.ценаВнизу(who, ты, туда, жребий) : Teleport.цена(who, ты, туда, жребий)));
            }
            return false;
        });
        места.sort(Comparator.comparingDouble(Место::цена).reversed());
        for (Место место : места) {
            class_2338 где = место.где();
            if (Teleport.видишь(ты, new class_243((double)где.method_10263() + 0.5, Terrain.footHeight((class_1922)мир, где), (double)где.method_10260() + 0.5), рост)) continue;
            return где;
        }
        return null;
    }

    private static double цена(BoryaEntity who, class_1657 ты, class_2338 где, class_5819 жребий) {
        double dz;
        double dx = (double)где.method_10263() + 0.5 - ты.method_23317();
        double даль = Math.hypot(dx, dz = (double)где.method_10260() + 0.5 - ты.method_23321());
        if (даль < 10.0) {
            return даль;
        }
        boolean своя = dx * (who.method_23317() - ты.method_23317()) + dz * (who.method_23321() - ты.method_23321()) > 0.0;
        return (своя ? 200.0 : 100.0) + жребий.method_43058();
    }

    private static double ценаВнизу(BoryaEntity who, class_1657 ты, class_2338 где, class_5819 жребий) {
        double dz;
        double dx = (double)где.method_10263() + 0.5 - ты.method_23317();
        double даль = Math.hypot(dx, dz = (double)где.method_10260() + 0.5 - ты.method_23321());
        if (даль < 3.0) {
            return даль;
        }
        if (даль > 7.5) {
            return 50.0 - даль;
        }
        boolean своя = dx * (who.method_23317() - ты.method_23317()) + dz * (who.method_23321() - ты.method_23321()) > 0.0;
        return (своя ? 200.0 : 100.0) + жребий.method_43058();
    }

    private static boolean безопасно(class_3218 мир, class_2338 ноги, Heat жар) {
        class_2680 под = мир.method_8320(ноги.method_10074());
        class_2680 тут = мир.method_8320(ноги);
        return !Terrain.burning((class_1922)мир, ноги) && !Terrain.burning((class_1922)мир, ноги.method_10074()) && !под.method_27852(class_2246.field_10092) && !под.method_27852(class_2246.field_17350) && !под.method_27852(class_2246.field_23860) && !под.method_27852(class_2246.field_10029) && !тут.method_27852(class_2246.field_10036) && !тут.method_27852(class_2246.field_22089) && !тут.method_27852(class_2246.field_27879) && !тут.method_27852(class_2246.field_16999) && !тут.method_27852(class_2246.field_10343) && жар.body(ноги) >= 3;
    }

    private static boolean видишь(class_1657 ты, class_243 ноги, double рост) {
        return Teleport.видишь(ты, ноги.method_1031(0.0, 0.2, 0.0)) || Teleport.видишь(ты, ноги.method_1031(0.0, рост / 2.0, 0.0)) || Teleport.видишь(ты, ноги.method_1031(0.0, рост - 0.1, 0.0));
    }

    private static boolean видишь(class_1657 ты, class_243 точка) {
        class_243 глаза = ты.method_33571();
        class_243 до = точка.method_1020(глаза);
        double длина = до.method_1033();
        if (длина < 0.01) {
            return true;
        }
        if (ты.method_5828(1.0f).method_1026(до) / длина < Math.cos(Math.toRadians(80.0))) {
            return false;
        }
        return Sights.видноТочку((class_1297)ты, глаза, точка);
    }

    private record Место(class_2338 где, double цена) {
    }

    private record Был(long когда, UUID кто, class_243 где) {
    }
}

