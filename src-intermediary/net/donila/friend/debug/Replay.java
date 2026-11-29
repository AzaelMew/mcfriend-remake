/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.debug;

import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.UUID;
import java.util.function.Function;
import java.util.zip.GZIPInputStream;
import net.donila.friend.debug.RouteReport;
import net.donila.friend.entity.ModEntities;
import net.donila.friend.entity.WalkerEntity;
import net.donila.friend.move.Move;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.class_1268;
import net.minecraft.class_1282;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1304;
import net.minecraft.class_1308;
import net.minecraft.class_1531;
import net.minecraft.class_1799;
import net.minecraft.class_1935;
import net.minecraft.class_1937;
import net.minecraft.class_2168;
import net.minecraft.class_2170;
import net.minecraft.class_2248;
import net.minecraft.class_2259;
import net.minecraft.class_2338;
import net.minecraft.class_2390;
import net.minecraft.class_2394;
import net.minecraft.class_2404;
import net.minecraft.class_243;
import net.minecraft.class_2498;
import net.minecraft.class_2561;
import net.minecraft.class_2680;
import net.minecraft.class_2960;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3419;
import net.minecraft.class_3532;
import net.minecraft.class_7225;
import net.minecraft.class_7923;
import net.minecraft.class_8109;
import net.minecraft.class_8710;
import net.minecraft.server.MinecraftServer;
import org.joml.Vector3f;

public final class Replay {
    public static final String МЕТКА = "mcfriend_povtor";
    static final Path ПАПКА = Path.of(System.getProperty("mcfriend.replays", "Z:\\стенд-сервер\\отчёты\\повторы"), new String[0]);
    private static final int ДО_БЕДЫ = 400;
    private static final int ЧАСТИЦЫ_КАЖДЫЕ = 10;
    private static final int ФЛАГИ = 50;
    private static Показ идёт;
    private static final int КАНАЛ_ПОВТОРА = 3;

    private Replay() {
    }

    private static Запись прочитать(Path файл) throws IOException {
        Запись з = new Запись();
        class_7225.class_7226 реестр = class_7923.field_41175.method_46771();
        for (String строка : Files.readAllLines(файл, StandardCharsets.UTF_8)) {
            if (строка.isEmpty() || строка.startsWith("#")) continue;
            String[] ч = строка.split(" ");
            try {
                switch (ч[0]) {
                    case "поход": {
                        з.номер = Integer.parseInt(ч[1]);
                        break;
                    }
                    case "сид": {
                        з.сид = Long.parseLong(ч[1]);
                        break;
                    }
                    case "цель": {
                        з.цель = new class_2338(Integer.parseInt(ч[1]), Integer.parseInt(ч[2]), Integer.parseInt(ч[3]));
                        break;
                    }
                    case "т": {
                        int тик = Integer.parseInt(ч[1]);
                        if (з.первый < 0) {
                            з.первый = тик;
                        }
                        while (!з.кадры.isEmpty() && з.первый + з.кадры.size() < тик) {
                            з.кадры.add(з.кадры.get(з.кадры.size() - 1));
                        }
                        з.кадры.add(new Кадр(Double.parseDouble(ч[2]), Double.parseDouble(ч[3]), Double.parseDouble(ч[4]), Float.parseFloat(ч[5]), Float.parseFloat(ч[6]), Float.parseFloat(ч[7]), Float.parseFloat(ч[8]), Float.parseFloat(ч[9]), Integer.parseInt(ч[10]), ч[11], Integer.parseInt(ч[12])));
                        break;
                    }
                    case "б": {
                        з.блоки.add(new Блок(Integer.parseInt(ч[1]), new class_2338(Integer.parseInt(ч[2]), Integer.parseInt(ч[3]), Integer.parseInt(ч[4])), class_2259.method_41957((class_7225)реестр, (String)ч[5], (boolean)false).comp_622(), class_2259.method_41957((class_7225)реестр, (String)ч[6], (boolean)false).comp_622()));
                        break;
                    }
                    case "п": {
                        ArrayList<class_2338> куда = new ArrayList<class_2338>();
                        ArrayList<String> виды = new ArrayList<String>();
                        if (!"-".equals(ч[3])) {
                            for (String ход : ч[3].split(";")) {
                                String[] к = ход.split(",");
                                куда.add(new class_2338(Integer.parseInt(к[0]), Integer.parseInt(к[1]), Integer.parseInt(к[2])));
                                виды.add(к[3]);
                            }
                        }
                        з.пути.put(Integer.parseInt(ч[1]), new Путь(куда, виды));
                        break;
                    }
                    case "р": {
                        з.руки.put(Integer.parseInt(ч[1]), ч[2]);
                        break;
                    }
                    case "м": {
                        з.взмахи.add(Integer.parseInt(ч[1]));
                        break;
                    }
                    case "у": {
                        з.удары.put(Integer.parseInt(ч[1]), ч[2]);
                        break;
                    }
                    case "мб": {
                        з.злые.computeIfAbsent(Integer.parseInt(ч[1]), т -> new ArrayList()).add(new Злой(Integer.parseInt(ч[2]), ч[3], Double.parseDouble(ч[4]), Double.parseDouble(ч[5]), Double.parseDouble(ч[6]), Float.parseFloat(ч[7]), Float.parseFloat(ч[8]), Float.parseFloat(ч[9]), "1".equals(ч[10]), ч[11]));
                        break;
                    }
                    case "ты": {
                        з.ты.put(Integer.parseInt(ч[1]), new Игрок(Double.parseDouble(ч[2]), Double.parseDouble(ч[3]), Double.parseDouble(ч[4]), Float.parseFloat(ч[5]), "1".equals(ч[6])));
                        break;
                    }
                    case "д": {
                        з.дела.put(Integer.parseInt(ч[1]), ч.length > 2 ? ч[2].replace('_', ' ') : "");
                        break;
                    }
                    case "с": {
                        з.слова.put(Integer.parseInt(ч[1]), ч.length > 2 ? ч[2].replace('_', ' ') : "");
                        break;
                    }
                    case "итог": {
                        з.итог = ч[1].replace('_', ' ');
                        з.почему = ч[2].replace('_', ' ');
                        break;
                    }
                }
            }
            catch (CommandSyntaxException | RuntimeException плохо) {
                ++з.плохих;
            }
        }
        return з;
    }

    public static String начать(class_3218 мир, int номер, class_3222 кто) {
        Запись з;
        Path файл = ПАПКА.resolve("поход-" + номер + ".txt");
        if (!Files.exists(файл, new LinkOption[0])) {
            return "Нет записи " + String.valueOf(файл) + ". Прогони походы на стенде.";
        }
        try {
            з = Replay.прочитать(файл);
        }
        catch (IOException беда) {
            return "Запись не читается: " + беда.getMessage();
        }
        if (з.кадры.isEmpty()) {
            return "В записи нет ни одного кадра.";
        }
        Replay.стоп();
        идёт = new Показ(з, мир, кто == null ? null : кто.method_5667());
        StringBuilder ответ = new StringBuilder(String.format(Locale.ROOT, "Повтор похода %d: %s%s, %.0f с.", з.номер, з.итог, "-".equals(з.почему) ? "" : " (" + з.почему + ")", (double)з.кадры.size() / 20.0));
        Path мирФайл = ПАПКА.resolve("поход-" + номер + ".мир");
        if (Files.exists(мирФайл, new LinkOption[0])) {
            try {
                int поменяли = 0;
                for (Клетка к : Replay.вокруг(мирФайл)) {
                    class_2680 было = мир.method_8320(к.где());
                    if (было == к.как()) continue;
                    Replay.идёт.стояло.add(new Клетка(к.где(), было));
                    мир.method_8652(к.где(), к.как(), 50);
                    ++поменяли;
                }
                ответ.append(" Мир вокруг пути — как на стенде: поправлено блоков ").append(поменяли).append('.');
            }
            catch (CommandSyntaxException | IOException | RuntimeException беда) {
                ответ.append(" Мир вокруг пути не прочитался: ").append(беда.getMessage()).append('.');
            }
        } else {
            ответ.append(" Мира вокруг пути в записи нет — деревья и корни могут не совпасть.");
        }
        if (з.сид != Long.MIN_VALUE && мир.method_8412() != з.сид) {
            ответ.append(" ВНИМАНИЕ: у этого мира сид ").append(мир.method_8412()).append(", а у записи ").append(з.сид).append(" — рельеф не совпадёт.");
        }
        if (з.плохих > 0) {
            ответ.append(" Строк не прочитано: ").append(з.плохих).append('.');
        }
        if (кто != null) {
            Кадр к = з.кадры.get(0);
            кто.method_14251(мир, к.x() - 4.0, к.y() + 3.0, к.z(), -90.0f, 25.0f);
        }
        return ответ.toString();
    }

    public static void стоп() {
        Показ п = идёт;
        if (п == null) {
            return;
        }
        идёт = null;
        Replay.применитьДо(п, Integer.MIN_VALUE, false);
        for (int i = п.стояло.size() - 1; i >= 0; --i) {
            Клетка к = п.стояло.get(i);
            п.мир.method_8652(к.где(), к.как(), 50);
        }
        if (п.актёр != null && !п.актёр.method_31481()) {
            п.актёр.method_31472();
        }
        п.куклы.values().forEach(class_1297::method_31472);
        п.куклы.clear();
        if (п.ты != null) {
            п.ты.method_31472();
        }
    }

    private static List<Клетка> вокруг(Path файл) throws IOException, CommandSyntaxException {
        class_7225.class_7226 реестр = class_7923.field_41175.method_46771();
        ArrayList<class_2680> палитра = new ArrayList<class_2680>();
        ArrayList<Клетка> клетки = new ArrayList<Клетка>();
        try (BufferedReader чтение = new BufferedReader(new InputStreamReader((InputStream)new GZIPInputStream(Files.newInputStream(файл, new OpenOption[0])), StandardCharsets.UTF_8));){
            String строка;
            while ((строка = чтение.readLine()) != null) {
                String[] ч = строка.split(" ");
                if ("з".equals(ч[0])) {
                    палитра.add(class_2259.method_41957((class_7225)реестр, (String)ч[2], (boolean)false).comp_622());
                    continue;
                }
                if (!"в".equals(ч[0])) continue;
                клетки.add(new Клетка(new class_2338(Integer.parseInt(ч[1]), Integer.parseInt(ч[2]), Integer.parseInt(ч[3])), (class_2680)палитра.get(Integer.parseInt(ч[4]))));
            }
        }
        return клетки;
    }

    public static class_1297 актёр() {
        Показ п = идёт;
        return п == null ? null : п.актёр;
    }

    public static int тикПоказа() {
        Показ п = идёт;
        return п == null || п.актёр == null ? -1 : п.тик();
    }

    private static void тик(MinecraftServer сервер) {
        boolean конец;
        Показ п = идёт;
        if (п == null) {
            return;
        }
        ++п.тики;
        if (п.актёр == null || п.актёр.method_31481()) {
            п.актёр = null;
            Кадр к = п.кадр();
            if (!п.мир.method_37118(class_2338.method_49637((double)к.x(), (double)к.y(), (double)к.z()))) {
                return;
            }
            Replay.завестиАктёра(п);
            Replay.применитьДо(п, п.тик(), false);
            п.показан = п.тик();
        }
        if (!п.пауза) {
            п.позиция = Math.min((double)п.всего(), п.позиция + п.скорость);
        }
        int сейчас = п.тик();
        Replay.применитьДо(п, сейчас, true);
        for (int т = п.показан + 1; т <= сейчас; ++т) {
            String сказал;
            String чем;
            if (п.запись.взмахи.contains(т)) {
                п.актёр.method_6104(class_1268.field_5808);
            }
            if ((чем = п.запись.удары.get(т)) != null) {
                п.мир.method_48760((class_1297)п.актёр, Replay.удар((class_1297)п.актёр, чем));
            }
            if ((сказал = п.запись.слова.get(т)) == null) continue;
            Replay.сказать(п, "Боря: «" + сказал + "»");
        }
        п.показан = Math.max(п.показан, сейчас);
        Replay.рука(п, false);
        Replay.поставить(п);
        Replay.вокруг(п);
        boolean bl = конец = п.позиция >= (double)п.всего();
        if (конец && "погиб".equals(п.запись.итог) && !п.умер) {
            п.мир.method_8421((class_1297)п.актёр, (byte)3);
            п.умер = true;
        }
        if (конец && !п.сказалКонец) {
            п.сказалКонец = true;
            Replay.сказать(п, "Конец записи: " + п.запись.итог + (String)("-".equals(п.запись.почему) ? "" : " (" + п.запись.почему + ")") + ". Назад — /повтор беда или /повтор тик N, убрать — /повтор стоп.");
        }
        Replay.надписи(п);
    }

    private static void завестиАктёра(Показ п) {
        WalkerEntity актёр = (WalkerEntity)ModEntities.WALKER.method_5883((class_1937)п.мир);
        if (актёр == null) {
            return;
        }
        актёр.method_5780(МЕТКА);
        актёр.method_5977(true);
        актёр.method_5875(true);
        актёр.method_5684(true);
        Кадр к = п.кадр();
        актёр.method_5808(к.x(), к.y(), к.z(), к.поворот(), к.наклон());
        актёр.method_5847(к.голова());
        актёр.method_5636(к.тело());
        п.актёр = актёр;
        п.умер = false;
        п.надпись = "";
        Replay.рука(п, true);
        п.мир.method_8649((class_1297)актёр);
    }

    private static void поставить(Показ п) {
        List<Кадр> кадры = п.запись.кадры;
        int i = class_3532.method_15340((int)((int)Math.floor(п.позиция)), (int)0, (int)(кадры.size() - 1));
        int j = Math.min(i + 1, кадры.size() - 1);
        float доля = (float)(п.позиция - Math.floor(п.позиция));
        Кадр а = кадры.get(i);
        Кадр б = кадры.get(j);
        п.актёр.method_5814(class_3532.method_16436((double)доля, (double)а.x(), (double)б.x()), class_3532.method_16436((double)доля, (double)а.y(), (double)б.y()), class_3532.method_16436((double)доля, (double)а.z(), (double)б.z()));
        п.актёр.method_36456(class_3532.method_17821((float)доля, (float)а.поворот(), (float)б.поворот()));
        п.актёр.method_5636(class_3532.method_17821((float)доля, (float)а.тело(), (float)б.тело()));
        п.актёр.method_5847(class_3532.method_17821((float)доля, (float)а.голова(), (float)б.голова()));
        п.актёр.method_36457(class_3532.method_16439((float)доля, (float)а.наклон(), (float)б.наклон()));
        п.актёр.method_18799(class_243.field_1353);
    }

    private static void вокруг(Показ п) {
        HashSet<Integer> есть = new HashSet<Integer>();
        for (Злой з : п.запись.злые.getOrDefault(п.тик(), List.of())) {
            class_1308 кукла = п.куклы.get(з.id());
            if (кукла == null || кукла.method_31481()) {
                кукла = Replay.завестиКуклу(п, з);
            }
            if (кукла == null) continue;
            есть.add(з.id());
            кукла.method_5814(з.x(), з.y(), з.z());
            кукла.method_36456(з.поворот());
            кукла.method_5636(з.тело());
            кукла.method_5847(з.голова());
            кукла.method_18799(class_243.field_1353);
        }
        п.куклы.entrySet().removeIf(е -> {
            if (есть.contains(е.getKey())) {
                return false;
            }
            ((class_1308)е.getValue()).method_31472();
            return true;
        });
        Игрок ты = п.запись.ты.get(п.тик());
        if (ты == null) {
            return;
        }
        if (п.ты == null || п.ты.method_31481()) {
            class_1531 стойка = (class_1531)class_1299.field_6131.method_5883((class_1937)п.мир);
            if (стойка == null) {
                return;
            }
            стойка.method_5780(МЕТКА);
            стойка.method_5875(true);
            стойка.method_5684(true);
            стойка.method_5808(ты.x(), ты.y(), ты.z(), ты.поворот(), 0.0f);
            п.ты = стойка;
            п.мир.method_8649((class_1297)стойка);
        }
        п.ты.method_5814(ты.x(), ты.y(), ты.z());
        п.ты.method_36456(ты.поворот());
        п.ты.method_5665(п.надписи ? class_2561.method_43470((String)(ты.наблюдатель() ? "ТЫ (наблюдатель)" : "ТЫ")) : null);
        п.ты.method_5880(п.надписи);
    }

    private static class_1308 завестиКуклу(Показ п, Злой з) {
        Object var3_2 = class_1299.method_5898((String)з.тип()).map(т -> т.method_5883((class_1937)п.мир)).orElse(null);
        if (!(var3_2 instanceof class_1308)) {
            return null;
        }
        class_1308 кукла = var3_2;
        кукла.method_5780(МЕТКА);
        кукла.method_5977(true);
        кукла.method_5875(true);
        кукла.method_5684(true);
        кукла.method_5803(true);
        кукла.method_7217(з.ребёнок());
        кукла.method_5673(class_1304.field_6173, new class_1799((class_1935)class_7923.field_41178.method_10223(class_2960.method_60654((String)з.рука()))));
        кукла.method_5808(з.x(), з.y(), з.z(), з.поворот(), 0.0f);
        п.куклы.put(з.id(), кукла);
        п.мир.method_8649((class_1297)кукла);
        return кукла;
    }

    private static void применитьДо(Показ п, int тик, boolean живьём) {
        Блок б;
        List<Блок> блоки = п.запись.блоки;
        while (п.применено < блоки.size() && блоки.get(п.применено).тик() <= тик) {
            б = блоки.get(п.применено++);
            п.мир.method_8652(б.где(), б.стало(), 50);
            if (!живьём) continue;
            Replay.эффект(п.мир, б);
        }
        while (п.применено > 0 && блоки.get(п.применено - 1).тик() > тик) {
            б = блоки.get(--п.применено);
            п.мир.method_8652(б.где(), б.было(), 50);
        }
    }

    private static boolean пусто(class_2680 блок) {
        return блок.method_26215() || блок.method_26204() instanceof class_2404;
    }

    private static void эффект(class_3218 мир, Блок б) {
        if (!Replay.пусто(б.было()) && Replay.пусто(б.стало())) {
            мир.method_20290(2001, б.где(), class_2248.method_9507((class_2680)б.было()));
        } else if (Replay.пусто(б.было()) && !Replay.пусто(б.стало())) {
            class_2498 звук = б.стало().method_26231();
            мир.method_8396(null, б.где(), звук.method_10598(), class_3419.field_15245, (звук.method_10597() + 1.0f) / 2.0f, звук.method_10599() * 0.8f);
        }
    }

    private static void рука(Показ п, boolean всегда) {
        Map.Entry<Integer, String> было = п.запись.руки.floorEntry(п.тик());
        String надо = было == null ? "minecraft:air" : было.getValue();
        String сейчас = class_7923.field_41178.method_10221((Object)п.актёр.method_6047().method_7909()).toString();
        if (всегда || !сейчас.equals(надо)) {
            п.актёр.method_6122(class_1268.field_5808, new class_1799((class_1935)class_7923.field_41178.method_10223(class_2960.method_60654((String)надо))));
        }
    }

    private static class_1282 удар(class_1297 кому, String чем) {
        class_8109 источники = кому.method_48923();
        return switch (чем) {
            case "drown" -> источники.method_48824();
            case "inWall" -> источники.method_48822();
            case "lava" -> источники.method_48817();
            case "inFire" -> источники.method_48794();
            case "onFire" -> источники.method_48813();
            case "fall" -> источники.method_48827();
            default -> источники.method_48830();
        };
    }

    private static void перейти(Показ п, int тик) {
        п.позиция = class_3532.method_15340((int)(тик - п.запись.первый), (int)0, (int)п.всего());
        п.сказалКонец = false;
        if (п.умер && п.актёр != null) {
            п.актёр.method_31472();
            п.актёр = null;
        }
        if (п.актёр != null) {
            Replay.применитьДо(п, п.тик(), false);
            Replay.рука(п, true);
            Replay.поставить(п);
        }
        п.показан = п.тик();
    }

    private static void надписи(Показ п) {
        Кадр к = п.кадр();
        int пузыри = class_3532.method_15340((int)((int)Math.ceil((double)к.воздух() / 30.0)), (int)0, (int)10);
        Map.Entry<Integer, String> дело = п.запись.дела.floorEntry(п.тик());
        String надпись = (String)(дело == null ? "" : дело.getValue() + " · ") + Replay.ход(п, к) + " · воздух " + пузыри + "/10 · хп " + Math.round(к.хп());
        if (п.надписи) {
            if (!надпись.equals(п.надпись)) {
                п.актёр.method_5665((class_2561)class_2561.method_43470((String)надпись));
            }
            п.актёр.method_5880(true);
            п.надпись = надпись;
        } else if (!п.надпись.isEmpty()) {
            п.актёр.method_5665(null);
            п.актёр.method_5880(false);
            п.надпись = "";
        }
        class_3222 кто = Replay.игрок(п);
        if (кто == null) {
            return;
        }
        if (п.тики % 4L == 0L) {
            кто.method_7353((class_2561)class_2561.method_43470((String)String.format(Locale.ROOT, "повтор %d · %.1f с из %.1f · ×%s%s · %s", п.запись.номер, п.позиция / 20.0, (double)п.всего() / 20.0, Replay.скорость(п.скорость), п.пауза ? " · пауза" : "", надпись)), true);
        }
        if (п.тики % 10L == 0L) {
            Replay.линия(п, кто, к);
        }
    }

    private static void линия(Показ п, class_3222 кто, Кадр к) {
        Map.Entry<Integer, Путь> e = п.запись.пути.floorEntry(п.тик());
        ArrayList<class_2338> шаги = new ArrayList<class_2338>();
        ArrayList<Integer> виды = new ArrayList<Integer>();
        int шаг = -1;
        if (п.надписи && e != null && !e.getValue().куда().isEmpty()) {
            Путь путь = e.getValue();
            шаги.add(п.актёр.method_24515());
            шаги.addAll(путь.куда());
            for (String вид : путь.виды()) {
                int номер = 0;
                try {
                    номер = Move.Kind.valueOf(вид).ordinal();
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    // empty catch block
                }
                виды.add(номер);
            }
            шаг = Math.max(0, к.шаг());
        }
        ServerPlayNetworking.send((class_3222)кто, (class_8710)new RouteReport(п.актёр.method_5628(), шаги, виды, шаг, п.надписи ? п.запись.цель : null, 3));
        if (п.надписи) {
            for (int h = 0; h < 4; ++h) {
                п.мир.method_14166(кто, (class_2394)new class_2390(new Vector3f(0.6f, 0.3f, 1.0f), 2.0f), true, (double)п.запись.цель.method_10263() + 0.5, (double)п.запись.цель.method_10264() + 0.5 + (double)h, (double)п.запись.цель.method_10260() + 0.5, 2, 0.1, 0.1, 0.1, 0.0);
            }
        }
    }

    private static String ход(Показ п, Кадр к) {
        Map.Entry<Integer, Путь> путь = п.запись.пути.floorEntry(п.тик());
        String ход = путь == null || к.шаг() >= путь.getValue().виды().size() ? "стоит" : Replay.словом(путь.getValue().виды().get(к.шаг()));
        return к.флаги().contains("d") ? ход + " · думает" : ход;
    }

    private static String словом(String вид) {
        return switch (вид) {
            case "WALK" -> "шаг";
            case "DIAGONAL" -> "наискось";
            case "ASCEND" -> "вверх";
            case "DESCEND" -> "вниз";
            case "JUMP" -> "прыжок";
            case "DROP" -> "сход";
            case "DIG" -> "копает";
            case "DOOR" -> "дверь";
            case "SWIM" -> "плывёт";
            case "LADDER" -> "лестница";
            case "BRIDGE" -> "мост";
            case "PILLAR" -> "столб";
            default -> вид;
        };
    }

    private static String скорость(double скорость) {
        return скорость == Math.rint(скорость) ? String.valueOf((int)скорость) : String.format(Locale.ROOT, "%.2f", скорость).replaceAll("0+$", "");
    }

    private static class_3222 игрок(Показ п) {
        return п.кто == null ? null : п.мир.method_8503().method_3760().method_14602(п.кто);
    }

    private static void сказать(Показ п, String текст) {
        class_3222 кто = Replay.игрок(п);
        if (кто != null) {
            кто.method_43496((class_2561)class_2561.method_43470((String)текст));
        }
    }

    public static void register() {
        if (!FabricLoader.getInstance().isDevelopmentEnvironment()) {
            return;
        }
        CommandRegistrationCallback.EVENT.register((dispatcher, registry, environment) -> dispatcher.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)class_2170.method_9247((String)"повтор").requires(кто -> кто.method_9259(2))).executes(c -> Replay.список((class_2168)c.getSource()))).then(class_2170.method_9244((String)"номер", (ArgumentType)IntegerArgumentType.integer((int)1)).executes(c -> Replay.пуск((class_2168)c.getSource(), IntegerArgumentType.getInteger((CommandContext)c, (String)"номер"))))).then(class_2170.method_9247((String)"пауза").executes(c -> Replay.сПоказом((class_2168)c.getSource(), п -> {
            п.пауза = !п.пауза;
            return п.пауза ? "Пауза. Ещё раз /повтор пауза — дальше." : "Дальше.";
        })))).then(class_2170.method_9247((String)"скорость").then(class_2170.method_9244((String)"во_сколько", (ArgumentType)DoubleArgumentType.doubleArg((double)0.05, (double)4.0)).executes(c -> Replay.сПоказом((class_2168)c.getSource(), п -> {
            п.скорость = DoubleArgumentType.getDouble((CommandContext)c, (String)"во_сколько");
            return "Скорость ×" + Replay.скорость(п.скорость) + ".";
        }))))).then(class_2170.method_9247((String)"беда").executes(c -> Replay.сПоказом((class_2168)c.getSource(), п -> {
            Replay.перейти(п, п.запись.последний() - 400);
            п.пауза = false;
            return "За 20 секунд до конца записи.";
        })))).then(class_2170.method_9247((String)"тик").then(class_2170.method_9244((String)"n", (ArgumentType)IntegerArgumentType.integer((int)0)).executes(c -> Replay.сПоказом((class_2168)c.getSource(), п -> {
            Replay.перейти(п, IntegerArgumentType.getInteger((CommandContext)c, (String)"n"));
            return "Тик " + п.тик() + " из " + п.запись.последний() + ".";
        }))))).then(class_2170.method_9247((String)"надписи").executes(c -> Replay.сПоказом((class_2168)c.getSource(), п -> {
            п.надписи = !п.надписи;
            return п.надписи ? "Надписи и путь включены." : "Надписи и путь выключены — можно снимать.";
        })))).then(class_2170.method_9247((String)"стоп").executes(c -> {
            boolean был = идёт != null;
            Replay.стоп();
            ((class_2168)c.getSource()).method_9226(() -> class_2561.method_43470((String)(был ? "Повтор убран, блоки вернул как было." : "Повтора нет.")), false);
            return 1;
        }))));
        ServerTickEvents.END_SERVER_TICK.register(Replay::тик);
        ServerLifecycleEvents.SERVER_STOPPING.register(сервер -> Replay.стоп());
        ServerEntityEvents.ENTITY_LOAD.register((сущность, мир) -> {
            Показ п = идёт;
            if (сущность.method_5752().contains(МЕТКА) && (п == null || п.актёр != сущность && п.ты != сущность && !п.куклы.containsValue(сущность))) {
                сущность.method_31472();
            }
        });
    }

    private static int пуск(class_2168 кто, int номер) {
        String ответ = Replay.начать(кто.method_9211().method_30002(), номер, кто.method_44023());
        кто.method_9226(() -> class_2561.method_43470((String)ответ), false);
        return 1;
    }

    private static int сПоказом(class_2168 кто, Function<Показ, String> что) {
        Показ п = идёт;
        if (п == null) {
            кто.method_9213((class_2561)class_2561.method_43470((String)"Повтора нет. Начать: /повтор <номер>."));
            return 0;
        }
        String ответ = что.apply(п);
        кто.method_9226(() -> class_2561.method_43470((String)ответ), false);
        return 1;
    }

    private static int список(class_2168 кто) {
        TreeMap<Integer, String> всё = new TreeMap<Integer, String>();
        try (DirectoryStream<Path> файлы = Files.newDirectoryStream(ПАПКА, "поход-*.txt");){
            for (Path path : файлы) {
                String имя = path.getFileName().toString();
                int номер = Integer.parseInt(имя.substring("поход-".length(), имя.length() - ".txt".length()));
                Object итог = "не дописан";
                for (String строка : Files.readAllLines(path, StandardCharsets.UTF_8)) {
                    if (!строка.startsWith("итог ")) continue;
                    String[] ч = строка.split(" ");
                    итог = ч[1].replace('_', ' ') + (String)("-".equals(ч[2]) ? "" : " (" + ч[2].replace('_', ' ') + ")") + String.format(Locale.ROOT, ", %.0f с", (double)Integer.parseInt(ч[3]) / 20.0);
                }
                всё.put(номер, (String)итог);
            }
        }
        catch (IOException | RuntimeException беда) {
            кто.method_9213((class_2561)class_2561.method_43470((String)("Записи не читаются: " + String.valueOf(ПАПКА) + " — " + беда.getMessage())));
            return 0;
        }
        if (всё.isEmpty()) {
            кто.method_9213((class_2561)class_2561.method_43470((String)("Записей нет в " + String.valueOf(ПАПКА) + ". Прогони походы на стенде.")));
            return 0;
        }
        StringBuilder текст = new StringBuilder("Записи походов:");
        for (Map.Entry entry : всё.entrySet()) {
            текст.append("\n  ").append(entry.getKey()).append(" — ").append((String)entry.getValue());
        }
        текст.append("\nПоказать: /повтор <номер>.");
        кто.method_9226(() -> class_2561.method_43470((String)текст.toString()), false);
        return 1;
    }

    private static final class Запись {
        int номер;
        long сид = Long.MIN_VALUE;
        class_2338 цель = class_2338.field_10980;
        String итог = "?";
        String почему = "-";
        int первый = -1;
        int плохих;
        final List<Кадр> кадры = new ArrayList<Кадр>();
        final List<Блок> блоки = new ArrayList<Блок>();
        final TreeMap<Integer, Путь> пути = new TreeMap();
        final TreeMap<Integer, String> руки = new TreeMap();
        final Set<Integer> взмахи = new HashSet<Integer>();
        final TreeMap<Integer, String> удары = new TreeMap();
        final Map<Integer, List<Злой>> злые = new HashMap<Integer, List<Злой>>();
        final Map<Integer, Игрок> ты = new HashMap<Integer, Игрок>();
        final TreeMap<Integer, String> дела = new TreeMap();
        final Map<Integer, String> слова = new HashMap<Integer, String>();

        private Запись() {
        }

        int последний() {
            return this.первый + this.кадры.size() - 1;
        }
    }

    private record Кадр(double x, double y, double z, float поворот, float тело, float голова, float наклон, float хп, int воздух, String флаги, int шаг) {
    }

    private record Блок(int тик, class_2338 где, class_2680 было, class_2680 стало) {
    }

    private record Путь(List<class_2338> куда, List<String> виды) {
    }

    private record Злой(int id, String тип, double x, double y, double z, float поворот, float тело, float голова, boolean ребёнок, String рука) {
    }

    private record Игрок(double x, double y, double z, float поворот, boolean наблюдатель) {
    }

    private static final class Показ {
        final Запись запись;
        final class_3218 мир;
        final UUID кто;
        WalkerEntity актёр;
        final Map<Integer, class_1308> куклы = new HashMap<Integer, class_1308>();
        class_1531 ты;
        double позиция;
        int применено;
        final List<Клетка> стояло = new ArrayList<Клетка>();
        int показан;
        double скорость = 1.0;
        boolean пауза;
        boolean надписи = true;
        boolean умер;
        boolean сказалКонец;
        String надпись = "";
        long тики;

        Показ(Запись запись, class_3218 мир, UUID кто) {
            this.запись = запись;
            this.мир = мир;
            this.кто = кто;
            this.показан = запись.первый;
        }

        int тик() {
            return this.запись.первый + (int)Math.floor(this.позиция);
        }

        int всего() {
            return this.запись.кадры.size() - 1;
        }

        Кадр кадр() {
            return this.запись.кадры.get(class_3532.method_15340((int)((int)Math.floor(this.позиция)), (int)0, (int)this.всего()));
        }
    }

    private record Клетка(class_2338 где, class_2680 как) {
    }
}

