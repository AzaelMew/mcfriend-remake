/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.debug;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Stream;
import net.donila.friend.McFriend;
import net.donila.friend.entity.BoryaEntity;
import net.donila.friend.face.Eyes;
import net.donila.friend.face.Trick;
import net.donila.friend.move.Move;
import net.donila.friend.move.Route;
import net.donila.friend.perception.Weather;
import net.donila.friend.talk.Lines;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.class_1282;
import net.minecraft.class_1297;
import net.minecraft.class_1548;
import net.minecraft.class_1802;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_3532;

public final class ActionLog {
    private static final int ХРАНИТЬ = 10;
    private static final int ПУЛЬС = 100;
    private static final float ДРОЖЬ = 0.3f;
    private static final double ШАГ = 0.02;
    private static final int НА_ХОДУ = 10;
    private static final boolean ПОДРОБНО = true;
    private static final DateTimeFormatter ЧАСЫ = DateTimeFormatter.ofPattern("HH:mm:ss");
    private static final DateTimeFormatter ИМЯ = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss");
    private static final boolean ВЫКЛЮЧЕН = System.getProperty("fabric-api.gametest") != null && System.getProperty("mcfriend.actionlog") == null;
    private static BufferedWriter писатель;
    private static boolean сломался;
    private static final Map<Integer, Было> БЫЛО;
    private static final int ДОЛГО_ИЩЕТ = 10;
    private static BufferedWriter писательКлиента;
    private static boolean сломалсяКлиент;
    private static int строкКлиента;
    private static final Map<Integer, float[]> БЫЛО_КЛИЕНТ;
    private static final Map<Integer, class_243> ГДЕ_КЛИЕНТ;
    private static final DateTimeFormatter ЧАСЫ_МС;

    private ActionLog() {
    }

    public static boolean пишет() {
        return !ВЫКЛЮЧЕН && !сломался;
    }

    private static String откуда(String где) {
        return где == null || где.isEmpty() ? "" : "   ← " + где;
    }

    public static void тик(BoryaEntity who) {
        boolean двигались;
        boolean ищет;
        Lines.Фраза фраза;
        int лицо;
        boolean голова;
        class_1297 стережёт;
        String почему;
        String дело;
        if (ВЫКЛЮЧЕН || сломался || who.method_37908().field_9236 || who.method_5752().contains("mcfriend_povtor")) {
            return;
        }
        Было было = БЫЛО.computeIfAbsent(who.method_5628(), id -> new Было());
        long сейчас = who.method_37908().method_8510();
        if (было.тик0 < 0L) {
            было.тик0 = сейчас;
            было.где = who.method_19538();
            было.поворот = who.method_5791();
            было.тело = who.field_6283;
            было.наклон = who.method_36455();
            было.пульс = сейчас;
            ActionLog.писать(who, было, сейчас, "НАЧАЛО", "Боря в " + ActionLog.где(who));
        }
        if (!(дело = who.tasks().now()).equals(было.дело)) {
            было.дело = дело;
            ActionLog.писать(who, было, сейчас, "ДЕЛО", дело + ActionLog.откуда(who.tasks().откуда()));
        }
        class_1297 цель = who.eyes().кто() != null ? who.eyes().кто() : who.eyes().точка();
        boolean глазами = who.eyes().глазами();
        if (цель != было.цель || глазами != было.глазами) {
            было.цель = цель;
            было.глазами = глазами;
            ActionLog.писать(who, было, сейчас, "ВЗГЛЯД", ActionLog.взгляд(who, цель, глазами) + ActionLog.откуда(who.eyes().откудаВзгляда()));
        }
        String string = почему = (стережёт = who.eyes().стережёт()) != null ? "" : who.враги().почемуНеСтережёт(who);
        if (стережёт != было.стережёт || !почему.equals(было.почему)) {
            было.стережёт = стережёт;
            было.почему = почему;
            ActionLog.писать(who, было, сейчас, "СЛЕДИТ", (String)(стережёт != null ? ActionLog.следит(who, стережёт) : "никого" + (String)(почему.isEmpty() ? "" : " — " + почему)));
        }
        if ((голова = who.eyes().ведётГолову()) != было.голова) {
            было.голова = голова;
            ActionLog.писать(who, было, сейчас, "ГОЛОВА", голова ? "пошла" : "встала");
        }
        if ((лицо = Math.abs(who.eyes().face().trick())) != было.лицо) {
            было.лицо = лицо;
            ActionLog.писать(who, было, сейчас, "ЛИЦО", ActionLog.имяЛица(лицо) + (лицо == 0 ? "" : ActionLog.откуда(who.eyes().откудаЛица())));
        }
        if ((фраза = who.bubble().фразаСейчас()) != null && фраза != было.фраза) {
            ActionLog.писать(who, было, сейчас, "ГОВОРИТ", "«" + фраза.текст() + "»" + ActionLog.откуда(who.bubble().откуда()));
        }
        было.фраза = фраза;
        было.говорит = who.bubble().говорит();
        class_243 где = who.method_19538();
        boolean идёт = где.method_1025(было.где) > 4.0E-4;
        было.где = где;
        if (идёт != было.идёт) {
            было.идёт = идёт;
            ActionLog.писать(who, было, сейчас, идёт ? "ИДЁТ" : "СТОИТ", "");
        }
        boolean щит = who.щитПоднят();
        boolean держит = who.method_6039();
        if (щит != было.щит) {
            было.щит = щит;
            if (щит) {
                было.щитС = сейчас;
                ActionLog.писать(who, было, сейчас, "ЩИТ", "поднял" + ActionLog.откуда(who.щитГде()));
            } else {
                было.щитОпущенВ = сейчас;
                ActionLog.писать(who, было, сейчас, "ЩИТ", "опустил, был поднят " + (сейчас - было.щитС) + " тиков" + ActionLog.откуда(who.щитГде()));
            }
        }
        if (держит != было.держит) {
            было.держит = держит;
            if (держит) {
                ActionLog.писать(who, было, сейчас, "ЩИТ", "держит: поднят " + (сейчас - было.щитС) + " тиков");
            }
        }
        if ((ищет = who.ищетДорогу()) && !было.ищет) {
            было.ищет = true;
            было.ищетС = сейчас;
            было.долго = false;
        } else if (ищет && !было.долго && сейчас - было.ищетС >= 10L) {
            было.долго = true;
            ActionLog.писать(who, было, сейчас, "ДОРОГА", "ищет уже " + (сейчас - было.ищетС) + " тиков, стоит" + ActionLog.до(who.цельХода()));
        } else if (!ищет && было.ищет) {
            было.ищет = false;
            if (было.долго && !who.getRoute().isEmpty()) {
                ActionLog.писать(who, было, сейчас, "ДОРОГА", "нашёл за " + (сейчас - было.ищетС) + " тиков" + ActionLog.до(who.цельХода()));
            }
        }
        Weather.Сводка погода = who.погода().сейчас();
        if (было.погода == null || !погода.тоЖе(было.погода)) {
            было.погода = погода;
            ActionLog.писать(who, было, сейчас, "ПОГОДА", погода.словами());
        }
        float поворот = who.method_5791();
        float тело = who.field_6283;
        float наклон = who.method_36455();
        float дПоворот = class_3532.method_15393((float)(поворот - было.поворот));
        float дТело = class_3532.method_15393((float)(тело - было.тело));
        float дНаклон = наклон - было.наклон;
        boolean bl = двигались = Math.abs(дПоворот) > 0.3f || Math.abs(дТело) > 0.3f || Math.abs(дНаклон) > 0.3f;
        if (двигались || идёт) {
            ActionLog.писать(who, было, сейчас, "ТИК", ActionLog.тик(who, поворот, дПоворот, тело, дТело, наклон, дНаклон, где, было.гдеТик));
        } else if (двигались && (!идёт || (сейчас - было.тик0) % 10L == 0L)) {
            ActionLog.писать(who, было, сейчас, "ПОВОРОТ", String.format(Locale.ROOT, "голова %.1f (%+.1f) тело %.1f (%+.1f) наклон %.1f (%+.1f)", Float.valueOf(поворот), Float.valueOf(дПоворот), Float.valueOf(тело), Float.valueOf(дТело), Float.valueOf(наклон), Float.valueOf(дНаклон)));
        }
        было.гдеТик = где;
        было.поворот = поворот;
        было.тело = тело;
        было.наклон = наклон;
        if (сейчас - было.пульс >= 100L) {
            было.пульс = сейчас;
            ActionLog.писать(who, было, сейчас, "ПУЛЬС", String.format(Locale.ROOT, "голова %.1f тело %.1f наклон %.1f · %s", Float.valueOf(поворот), Float.valueOf(тело), Float.valueOf(наклон), ActionLog.где(who)));
        }
        if ((сейчас - было.тик0) % 20L == 0L) {
            ActionLog.сбросить();
        }
    }

    private static String тик(BoryaEntity who, float голова, float дГолова, float тело, float дТело, float наклон, float дНаклон, class_243 где, class_243 был) {
        StringBuilder с = new StringBuilder(String.format(Locale.ROOT, "голова %.1f (%+.1f) наклон %.1f (%+.1f) тело %.1f (%+.1f) ход %.1f", Float.valueOf(class_3532.method_15393((float)голова)), Float.valueOf(дГолова), Float.valueOf(наклон), Float.valueOf(дНаклон), Float.valueOf(class_3532.method_15393((float)тело)), Float.valueOf(дТело), Float.valueOf(class_3532.method_15393((float)who.method_36454()))));
        if (был != null) {
            double dx = где.field_1352 - был.field_1352;
            double dz = где.field_1350 - был.field_1350;
            double d = Math.sqrt(dx * dx + dz * dz);
            с.append(d > 0.005 ? String.format(Locale.ROOT, " | сдвиг %.0f° %.3f бл, вверх %+.2f", Float.valueOf(class_3532.method_15393((float)((float)(Math.toDegrees(Math.atan2(dz, dx)) - 90.0)))), d, где.field_1351 - был.field_1351) : " | на месте");
        }
        с.append(who.method_24828() ? ", земля" : ", воздух");
        class_243 цель = who.eyes().итогЦель();
        if (цель != null) {
            class_243 глаза = who.method_33571();
            double dx = цель.field_1352 - глаза.field_1352;
            double dy = цель.field_1351 - глаза.field_1351;
            double dz = цель.field_1350 - глаза.field_1350;
            double гор = Math.sqrt(dx * dx + dz * dz);
            float вбок = class_3532.method_15393((float)((float)(Math.toDegrees(Math.atan2(dz, dx)) - 90.0) - голова));
            float вниз = (float)(-Math.toDegrees(Math.atan2(dy, гор))) - наклон;
            String мимо = who.eyes().итогМимо();
            с.append(String.format(Locale.ROOT, " | глаза: %s%s, %.1f бл, от головы вбок %+.0f°, %s %.0f°", who.eyes().итогЧей(), мимо.isEmpty() ? "" : " (" + мимо + ")", Math.sqrt(dx * dx + dy * dy + dz * dz), Float.valueOf(вбок), вниз >= 0.0f ? "вниз" : "вверх", Float.valueOf(Math.abs(вниз))));
        } else {
            с.append(" | глаза: никуда");
        }
        Route маршрут = who.getRoute();
        if (!маршрут.isEmpty()) {
            int ход = who.ходМаршрута();
            с.append(String.format(Locale.ROOT, " | маршрут %d/%d", ход, маршрут.size()));
            if (ход >= 0 && ход < маршрут.size()) {
                Move м = маршрут.move(ход);
                с.append(' ').append((Object)м.kind()).append(" → ").append(м.to().method_23854());
            }
        }
        if (who.вПрыжке()) {
            с.append(" | прыжок, в воздухе ").append(who.тиковВВоздухе()).append(" т");
        }
        if (who.бегом()) {
            с.append(" | бегом");
        }
        return с.toString();
    }

    public static void поНему(BoryaEntity who, class_1282 откуда, float было, boolean щит, int щитТиков, boolean держит, boolean вЩит, double толчок) {
        String удар;
        Было б;
        Было было2 = б = ВЫКЛЮЧЕН || сломался ? null : БЫЛО.get(who.method_5628());
        if (б == null) {
            return;
        }
        long сейчас = who.method_37908().method_8510();
        class_1297 кто = откуда.method_5529();
        class_1297 чем = откуда.method_5526();
        String имя = чем != null && чем != кто ? чем.method_5477().getString() + (String)(кто != null ? " от " + кто.method_5477().getString() : "") : кто.method_5477().getString();
        String string = удар = вЩит ? "в щит, урона нет" : String.format(Locale.ROOT, "урон %.1f, здоровье %.1f → %.1f", Float.valueOf(было - who.method_6032()), Float.valueOf(было), Float.valueOf(who.method_6032()));
        Object щитом = щит ? "щит поднят " + щитТиков + " тиков, " + (держит ? "держит" : "ещё не держит") : (б.щитОпущенВ >= 0L && сейчас - б.щитОпущенВ <= 40L ? "щит опущен " + (сейчас - б.щитОпущенВ) + " тиков назад" + ActionLog.откуда(who.щитГде()) : (who.method_6079().method_31574(class_1802.field_8255) ? "щит в руке, опущен" : "щита в руке нет"));
        class_243 точка = откуда.method_5510();
        String сторона = "";
        if (точка != null) {
            float туда = (float)Math.toDegrees(Math.atan2(точка.field_1350 - who.method_23321(), точка.field_1352 - who.method_23317())) - 90.0f;
            float вбок = class_3532.method_15393((float)(туда - who.method_5791()));
            сторона = String.format(Locale.ROOT, " · %s, вбок %+.0f° от головы%s", Math.abs(вбок) < 90.0f ? "спереди" : (Math.abs(вбок) < 135.0f ? "сбоку" : "сзади"), Float.valueOf(вбок), кто != null ? String.format(Locale.ROOT, ", %s в %.1f бл", кто.method_5477().getString(), Float.valueOf(кто.method_5739((class_1297)who))) : "");
        }
        ActionLog.писать(who, б, сейчас, "ПО НЕМУ", имя + " · " + удар + String.format(Locale.ROOT, ", толчок %.2f", толчок) + " · " + (String)щитом + сторона);
    }

    public static void дорогиНет(BoryaEntity who, class_2338 куда) {
        Было б;
        Было было = б = ВЫКЛЮЧЕН || сломался ? null : БЫЛО.get(who.method_5628());
        if (б == null) {
            return;
        }
        long сейчас = who.method_37908().method_8510();
        ActionLog.писать(who, б, сейчас, "ДОРОГА", "нет" + ActionLog.до(куда) + (String)(б.ищет ? ", искал " + (сейчас - б.ищетС) + " тиков" : ""));
    }

    public static void отскок(BoryaEntity who, class_1297 от, class_2338 куда) {
        String string;
        Было б;
        Было было = б = ВЫКЛЮЧЕН || сломался ? null : БЫЛО.get(who.method_5628());
        if (б == null) {
            return;
        }
        if (от instanceof class_1548) {
            class_1548 крипер = (class_1548)от;
            string = String.format(Locale.ROOT, ", раздут %.2f%s", Float.valueOf(крипер.method_7003(1.0f)), крипер.method_7007() > 0 || крипер.method_7000() ? ", шипит" : "");
        } else {
            string = "";
        }
        String раздут = string;
        ActionLog.писать(who, б, who.method_37908().method_8510(), "ОТСКОК", String.format(Locale.ROOT, "от %s в %.1f бл%s: бегом%s", от.method_5477().getString(), Float.valueOf(от.method_5739((class_1297)who)), раздут, ActionLog.до(куда)));
    }

    public static void вбок(BoryaEntity who, class_1297 стрелок, int натягивал, String куда) {
        Было б;
        Было было = б = ВЫКЛЮЧЕН || сломался ? null : БЫЛО.get(who.method_5628());
        if (б == null) {
            return;
        }
        ActionLog.писать(who, б, who.method_37908().method_8510(), "ВБОК", String.format(Locale.ROOT, "от %s в %.1f бл, натягивает %d тиков: %s", стрелок.method_5477().getString(), Float.valueOf(стрелок.method_5739((class_1297)who)), натягивал, куда));
    }

    private static String до(class_2338 куда) {
        return куда == null ? "" : " до " + куда.method_10263() + " " + куда.method_10264() + " " + куда.method_10260();
    }

    public static void бьёт(BoryaEntity who, class_1297 кого, boolean попал, float было, float стало, boolean вПрыжке) {
        Было б;
        Было было2 = б = ВЫКЛЮЧЕН || сломался ? null : БЫЛО.get(who.method_5628());
        if (б == null) {
            return;
        }
        String чем = who.method_6047().method_7960() ? "кулаком" : who.method_6047().method_7964().getString();
        ActionLog.писать(who, б, who.method_37908().method_8510(), "БЬЁТ", кого.method_5477().getString() + " · " + чем + (вПрыжке ? " · в прыжке" : "") + " · " + (попал ? String.format(Locale.ROOT, "здоровье %.1f → %.1f", Float.valueOf(было), Float.valueOf(стало)) : "не прошёл"));
    }

    private static String взгляд(BoryaEntity who, Object цель, boolean глазами) {
        Object object;
        class_243 class_2432;
        if (цель == null) {
            return "никуда — прямо перед собой";
        }
        if (цель instanceof class_1297) {
            class_1297 кто = (class_1297)цель;
            class_2432 = кто.method_33571();
        } else {
            class_2432 = (class_243)цель;
        }
        class_243 точка = class_2432;
        class_243 глаза = who.method_33571();
        double dx = точка.field_1352 - глаза.field_1352;
        double dy = точка.field_1351 - глаза.field_1351;
        double dz = точка.field_1350 - глаза.field_1350;
        double вбокДаль = Math.sqrt(dx * dx + dz * dz);
        float туда = (float)Math.toDegrees(Math.atan2(dz, dx)) - 90.0f;
        float вбок = class_3532.method_15393((float)(туда - who.method_5791()));
        float вверх = (float)Math.toDegrees(Math.atan2(dy, вбокДаль)) + who.method_36455();
        if (цель instanceof class_1297) {
            class_1297 кто = (class_1297)цель;
            object = "на " + кто.method_5477().getString();
        } else {
            object = String.format(Locale.ROOT, "в точку %.1f %.1f %.1f", точка.field_1352, точка.field_1351, точка.field_1350);
        }
        String что = object;
        return String.format(Locale.ROOT, "%s — вбок %+.0f°, %s %.0f°, %.1f бл · %s", что, Float.valueOf(вбок), вверх >= 0.0f ? "вверх" : "вниз", Float.valueOf(Math.abs(вверх)), Math.sqrt(вбокДаль * вбокДаль + dy * dy), глазами ? "одними глазами" : "с головой");
    }

    private static String следит(BoryaEntity who, class_1297 кого) {
        String взгляд = ActionLog.взгляд(who, кого, false);
        return взгляд.substring(0, взгляд.lastIndexOf(" · "));
    }

    private static String имяЛица(int лицо) {
        return Trick.имя(лицо);
    }

    private static String где(BoryaEntity who) {
        return String.format(Locale.ROOT, "%.1f %.1f %.1f", who.method_23317(), who.method_23318(), who.method_23321());
    }

    public static void тикКлиента(BoryaEntity who) {
        if (ВЫКЛЮЧЕН || сломалсяКлиент || !who.method_37908().field_9236) {
            return;
        }
        float голова = who.method_5791();
        float тело = who.field_6283;
        float наклон = who.method_36455();
        float[] было = БЫЛО_КЛИЕНТ.put(who.method_5628(), new float[]{голова, тело, наклон});
        class_243 где = who.method_19538();
        class_243 был = ГДЕ_КЛИЕНТ.put(who.method_5628(), где);
        if (было == null || был == null) {
            return;
        }
        float дГ = class_3532.method_15393((float)(голова - было[0]));
        float дТ = class_3532.method_15393((float)(тело - было[1]));
        float дН = наклон - было[2];
        double dx = где.field_1352 - был.field_1352;
        double dz = где.field_1350 - был.field_1350;
        double d = Math.sqrt(dx * dx + dz * dz);
        if (Math.abs(дГ) <= 0.3f && Math.abs(дТ) <= 0.3f && Math.abs(дН) <= 0.3f && d <= 0.02) {
            return;
        }
        BufferedWriter куда = ActionLog.писательКлиента();
        if (куда == null) {
            return;
        }
        Eyes глаза = who.eyes();
        try {
            куда.write(String.format(Locale.ROOT, "%s т=%-7d КЛИЕНТ голова %.1f (%+.1f) наклон %.1f (%+.1f) тело %.1f (%+.1f) | %s | зрачки Л %+.2f %+.2f П %+.2f %+.2f%n", LocalTime.now().format(ЧАСЫ_МС), who.field_6012, Float.valueOf(class_3532.method_15393((float)голова)), Float.valueOf(дГ), Float.valueOf(наклон), Float.valueOf(дН), Float.valueOf(class_3532.method_15393((float)тело)), Float.valueOf(дТ), d > 0.005 ? String.format(Locale.ROOT, "сдвиг %.0f° %.3f бл", Float.valueOf(class_3532.method_15393((float)((float)(Math.toDegrees(Math.atan2(dz, dx)) - 90.0)))), d) : "на месте", Float.valueOf(глаза.зрачокХ(true)), Float.valueOf(глаза.зрачокУ(true)), Float.valueOf(глаза.зрачокХ(false)), Float.valueOf(глаза.зрачокУ(false))));
            if (++строкКлиента % 20 == 0) {
                куда.flush();
            }
        }
        catch (IOException беда) {
            сломалсяКлиент = true;
            McFriend.LOGGER.warn("Логи действий Бори (клиент) выключены: {}", (Object)беда.toString());
        }
    }

    private static BufferedWriter писательКлиента() {
        if (писательКлиента != null || сломалсяКлиент) {
            return писательКлиента;
        }
        try {
            Path папка = FabricLoader.getInstance().getGameDir().resolve("mcfriend").resolve("действия").resolve("клиент");
            Files.createDirectories(папка, new FileAttribute[0]);
            try (Stream<Path> файлы = Files.list(папка);){
                List<Path> старые = файлы.filter(ф -> ф.getFileName().toString().endsWith(".txt")).sorted().toList();
                int i = 0;
                while (i + 10 - 1 < старые.size()) {
                    Files.deleteIfExists(старые.get(i));
                    ++i;
                }
            }
            Path файл = папка.resolve(LocalDateTime.now().format(ИМЯ) + ".txt");
            писательКлиента = Files.newBufferedWriter(файл, StandardCharsets.UTF_8, new OpenOption[0]);
            McFriend.LOGGER.info("Логи действий Бори, клиент: {}", (Object)файл);
        }
        catch (IOException беда) {
            сломалсяКлиент = true;
            McFriend.LOGGER.warn("Логи действий Бори (клиент) выключены: {}", (Object)беда.toString());
        }
        return писательКлиента;
    }

    private static void писать(BoryaEntity who, Было было, long сейчас, String что, String подробно) {
        BufferedWriter куда = ActionLog.писатель();
        if (куда == null) {
            return;
        }
        try {
            куда.write(String.format(Locale.ROOT, "%s т=%-7d %s%-8s %s%n", LocalTime.now().format(ЧАСЫ), сейчас - было.тик0, БЫЛО.size() > 1 ? "#" + who.method_5628() + " " : "", что, подробно));
        }
        catch (IOException беда) {
            ActionLog.сломаться(беда);
        }
    }

    private static void сбросить() {
        if (писатель == null) {
            return;
        }
        try {
            писатель.flush();
        }
        catch (IOException беда) {
            ActionLog.сломаться(беда);
        }
    }

    private static BufferedWriter писатель() {
        if (писатель != null || сломался) {
            return писатель;
        }
        try {
            Path папка = FabricLoader.getInstance().getGameDir().resolve("mcfriend").resolve("действия");
            Files.createDirectories(папка, new FileAttribute[0]);
            try (Stream<Path> файлы = Files.list(папка);){
                List<Path> старые = файлы.filter(ф -> ф.getFileName().toString().endsWith(".txt")).sorted().toList();
                int i = 0;
                while (i + 10 - 1 < старые.size()) {
                    Files.deleteIfExists(старые.get(i));
                    ++i;
                }
            }
            Path файл = папка.resolve(LocalDateTime.now().format(ИМЯ) + ".txt");
            писатель = Files.newBufferedWriter(файл, StandardCharsets.UTF_8, new OpenOption[0]);
            McFriend.LOGGER.info("Логи действий Бори: {}", (Object)файл);
        }
        catch (IOException беда) {
            ActionLog.сломаться(беда);
        }
        return писатель;
    }

    private static void сломаться(IOException беда) {
        сломался = true;
        McFriend.LOGGER.warn("Логи действий Бори выключены: {}", (Object)беда.toString());
    }

    static {
        БЫЛО = new HashMap<Integer, Было>();
        БЫЛО_КЛИЕНТ = new HashMap<Integer, float[]>();
        ГДЕ_КЛИЕНТ = new HashMap<Integer, class_243>();
        ЧАСЫ_МС = DateTimeFormatter.ofPattern("HH:mm:ss.SSS");
    }

    private static final class Было {
        long тик0 = -1L;
        String дело = "";
        Object цель;
        boolean глазами;
        class_1297 стережёт;
        String почему = "";
        boolean голова;
        int лицо;
        boolean говорит;
        Lines.Фраза фраза;
        boolean идёт;
        float поворот;
        float тело;
        float наклон;
        class_243 где;
        long пульс;
        Weather.Сводка погода;
        boolean щит;
        boolean держит;
        long щитС = -1L;
        long щитОпущенВ = -1L;
        boolean ищет;
        long ищетС;
        boolean долго;
        class_243 гдеТик;

        private Было() {
        }
    }
}

