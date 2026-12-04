package net.donila.friend.debug;

import com.mojang.brigadier.arguments.StringArgumentType;
import java.io.IOException;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import net.donila.friend.entity.BoryaEntity;
import net.donila.friend.entity.ModEntities;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.text.Text;
import net.minecraft.util.Util;
import net.minecraft.server.world.ServerWorld;

/**
 * `/баг <текст>` — собирает диагностику, прячет секреты и открывает
 * готовый GitHub Issue в браузере. Копию body сохраняет в config/.
 */
public final class BugReport {
    private static final String РЕПО = "https://github.com/Serj-Kir/mcfriend-remake/issues/new";

    private BugReport() {
    }

    public static void register() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registry, окружение) ->
            dispatcher.register(CommandManager.literal("баг")
                .requires(src -> src.hasPermissionLevel(2))
                .then(CommandManager.argument("текст", StringArgumentType.greedyString())
                    .executes(c -> BugReport.создать(c.getSource(), StringArgumentType.getString(c, "текст"))))));
    }

    private static String спрятать(String s) {
        String r = s.replaceAll("sk-[A-Za-z0-9_-]+", "sk-***");
        r = r.replaceAll("(?i)(\"apiKey\"\\s*:\\s*\")[^\"]*(\")", "$1***$2");
        r = r.replaceAll("(?i)(accessToken[=:]\\s*)[A-Za-z0-9._-]+", "$1***");
        return r;
    }

    private static String хвостЛога(Path gameDir) {
        Path log = gameDir.resolve("logs/latest.log");
        if (!Files.exists(log)) {
            return "(latest.log не найден)";
        }
        try {
            List<String> строки = Files.readAllLines(log, StandardCharsets.UTF_8);
            int от = Math.max(0, строки.size() - 60);
            StringBuilder out = new StringBuilder();
            for (int i = от; i < строки.size(); ++i) {
                out.append(спрятать(строки.get(i))).append('\n');
            }
            return out.toString();
        } catch (IOException e) {
            return "(не удалось прочитать лог: " + e.getMessage() + ")";
        }
    }

    private static String конфиг(Path gameDir) {
        Path file = gameDir.resolve("config/mcfriend.json");
        if (!Files.exists(file)) {
            return "(конфиг не найден)";
        }
        try {
            return спрятать(Files.readString(file, StandardCharsets.UTF_8));
        } catch (IOException e) {
            return "(не удалось прочитать конфиг: " + e.getMessage() + ")";
        }
    }

    private static String состояние(ServerCommandSource источник) {
        StringBuilder out = new StringBuilder();
        for (ServerWorld мир : источник.getServer().getWorlds()) {
            for (BoryaEntity боря : мир.getEntitiesByType(ModEntities.BORYA, b -> b.isAlive())) {
                out.append("- ").append(мир.getRegistryKey().getValue())
                   .append(" ").append(боря.getBlockPos().toShortString())
                   .append(", дело: ").append(боря.tasks().now())
                   .append(", hp: ").append(String.format("%.1f/%.1f", боря.getHealth(), боря.getMaxHealth()))
                   .append(", скука: ").append(String.format("%.0f", боря.скука()))
                   .append(", отношение: ").append(String.format("%.1f", боря.отношение()))
                   .append(", хозяин: ").append(боря.хозяин())
                   .append('\n');
            }
        }
        return out.length() == 0 ? "(Боря не найден)" : out.toString();
    }

    /** Версия из fabric.mod.json, чтобы отчёт не врал после каждого релиза. */
    private static String версия() {
        return FabricLoader.getInstance().getModContainer("mcfriend")
            .map(контейнер -> контейнер.getMetadata().getVersion().getFriendlyString())
            .orElse("неизвестно");
    }

    private static int создать(ServerCommandSource источник, String текст) {
        Path gameDir = FabricLoader.getInstance().getGameDir();
        String версия = BugReport.версия();
        StringBuilder body = new StringBuilder();
        body.append("## Что не так\n\n").append(текст).append("\n\n");
        body.append("## Окружение\n\n")
            .append("- Мод: Боря ").append(версия).append(" (mcfriend)\n")
            .append("- Minecraft: 1.21.1, Java: ").append(System.getProperty("java.version")).append('\n')
            .append("- ОС: ").append(System.getProperty("os.name")).append(' ')
            .append(System.getProperty("os.version")).append('\n')
            .append("- Загрузчик: Fabric\n\n");
        body.append("## Состояние Бори\n\n").append(состояние(источник)).append('\n');
        body.append("## Конфиг (секреты скрыты)\n\n```json\n").append(конфиг(gameDir)).append("\n```\n\n");
        body.append("## Последние 60 строк latest.log (секреты скрыты)\n\n```\n")
            .append(хвостЛога(gameDir)).append("\n```\n");
        body.append("\nПроверь, нет ли в логе личных данных, перед отправкой.\n");

        String заголовок = текст.length() > 80 ? текст.substring(0, 80) + "…" : текст;
        String url = РЕПО + "?title=" + кодировать("[Баг " + версия + "] " + заголовок) + "&body=" + кодировать(body.toString());

        try {
            Files.createDirectories(gameDir.resolve("config"));
            Files.writeString(gameDir.resolve("config/mcfriend-last-bugreport.md"), body.toString(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            источник.sendFeedback(() -> Text.literal("Не смог сохранить копию отчёта: " + e.getMessage()), false);
        }
        // На выделенном сервере браузера нет: не пытаемся открыть URL на
        // хосте (это ещё и небезопасно), а просто оставляем файл отчёта.
        if (источник.getServer().isDedicated()) {
            источник.sendFeedback(() -> Text.literal("Отчёт сохранён: config/mcfriend-last-bugreport.md (сервер без браузера)"), false);
            return 1;
        }
        try {
            Util.getOperatingSystem().open(URI.create(url));
            источник.sendFeedback(() -> Text.literal("Открыл GitHub Issue в браузере. Копия: config/mcfriend-last-bugreport.md"), false);
        } catch (Exception e) {
            источник.sendFeedback(() -> Text.literal("Не смог открыть браузер: " + e.getMessage() + " — скопируй файл вручную"), false);
        }
        return 1;
    }

    private static String кодировать(String s) {
        StringBuilder out = new StringBuilder();
        for (byte b : s.getBytes(StandardCharsets.UTF_8)) {
            int c = b & 0xFF;
            if ((c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z') || (c >= '0' && c <= '9') || c == '-' || c == '_' || c == '.' || c == '~') {
                out.append((char)c);
            } else if (c == ' ') {
                out.append('+');
            } else {
                out.append('%').append(String.format("%02X", c));
            }
        }
        return out.toString();
    }
}
