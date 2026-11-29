/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.debug;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Locale;
import net.donila.friend.move.Moves;
import net.minecraft.class_1937;
import net.minecraft.class_2259;
import net.minecraft.class_2338;
import net.minecraft.class_2680;

public final class Cut {
    private static final Path FOLDER = Path.of("Z:/polygon/срезы", new String[0]);
    public static final long MAX_CELLS = 2000000L;

    private Cut() {
    }

    public static Done write(class_1937 level, class_2338 a, class_2338 b, class_2338 start, class_2338 goal, Moves.Body body, String tool, String name) throws IOException {
        class_2338 low = new class_2338(Math.min(a.method_10263(), b.method_10263()), Math.min(a.method_10264(), b.method_10264()), Math.min(a.method_10260(), b.method_10260()));
        class_2338 high = new class_2338(Math.max(a.method_10263(), b.method_10263()), Math.max(a.method_10264(), b.method_10264()), Math.max(a.method_10260(), b.method_10260()));
        StringBuilder out = new StringBuilder(65536);
        out.append("{\n");
        out.append("  \"формат\": \"срез-из-игры\",\n");
        out.append("  \"версия\": 1,\n");
        out.append("  \"снят\": \"").append(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))).append("\",\n");
        out.append("  \"начало\": ").append(Cut.cell(start)).append(",\n");
        out.append("  \"цель\": ").append(Cut.cell(goal)).append(",\n");
        Cut.body(out, body, tool);
        LinkedHashMap<String, Integer> words = new LinkedHashMap<String, Integer>();
        ArrayList<String> cells = new ArrayList<String>();
        for (int x = low.method_10263(); x <= high.method_10263(); ++x) {
            for (int y = low.method_10264(); y <= high.method_10264(); ++y) {
                for (int z = low.method_10260(); z <= high.method_10260(); ++z) {
                    class_2338 at = new class_2338(x, y, z);
                    class_2680 state = level.method_8320(at);
                    if (state.method_26215()) continue;
                    String spec = class_2259.method_9685((class_2680)state);
                    int index = words.computeIfAbsent(spec, key -> words.size());
                    cells.add(String.format(Locale.ROOT, "[%d,%d,%d,%d]", x, y, z, index));
                }
            }
        }
        out.append("  \"мир\": {\n");
        out.append("    \"от\": ").append(Cut.cell(low)).append(",\n");
        out.append("    \"до\": ").append(Cut.cell(high)).append(",\n");
        out.append("    \"словарь\": [");
        int written = 0;
        for (String spec : words.keySet()) {
            out.append(written++ > 0 ? ",\n      " : "\n      ").append('\"').append(spec.replace("\"", "\\\"")).append('\"');
        }
        out.append("\n    ],\n");
        out.append("    \"блоки\": [");
        for (int i = 0; i < cells.size(); ++i) {
            out.append(i > 0 ? "," : "").append(i % 8 == 0 ? "\n      " : " ").append((String)cells.get(i));
        }
        out.append("\n    ]\n");
        out.append("  }\n");
        out.append("}\n");
        Files.createDirectories(FOLDER, new FileAttribute[0]);
        String file = name + ".json";
        Files.writeString(FOLDER.resolve(file), (CharSequence)out.toString(), StandardCharsets.UTF_8, new OpenOption[0]);
        Files.writeString(FOLDER.resolve("последний.json"), (CharSequence)out.toString(), StandardCharsets.UTF_8, new OpenOption[0]);
        long total = (long)(high.method_10263() - low.method_10263() + 1) * (long)(high.method_10264() - low.method_10264() + 1) * (long)(high.method_10260() - low.method_10260() + 1);
        return new Done(file, cells.size(), total);
    }

    public static long cells(class_2338 a, class_2338 b) {
        return (long)(Math.abs(a.method_10263() - b.method_10263()) + 1) * (long)(Math.abs(a.method_10264() - b.method_10264()) + 1) * (long)(Math.abs(a.method_10260() - b.method_10260()) + 1);
    }

    private static void body(StringBuilder out, Moves.Body body, String tool) {
        out.append("  \"тело\": {\n");
        out.append(Cut.num("ценаШага", body.walkCost())).append(",\n");
        out.append(Cut.num("шаг", body.stepHeight())).append(",\n");
        out.append(Cut.num("рост", body.height())).append(",\n");
        out.append(Cut.num("ширина", body.width())).append(",\n");
        out.append(Cut.num("дольВВоздухе", body.airKeep())).append(",\n");
        out.append("    \"прыгает\": ").append(body.canJump()).append(",\n");
        out.append("    \"честнаяОпора\": ").append(body.honest()).append(",\n");
        out.append("    \"копает\": ").append(body.digging().allowed()).append(",\n");
        out.append(Cut.num("эффективность", body.digging().mining())).append(",\n");
        out.append(Cut.num("спешка", body.digging().haste())).append(",\n");
        out.append("    \"инструмент\": \"").append(tool == null ? "" : tool).append("\"\n");
        out.append("  },\n");
    }

    private static String num(String key, double value) {
        return String.format(Locale.ROOT, "    \"%s\": %.6f", key, value);
    }

    private static String cell(class_2338 pos) {
        return String.format(Locale.ROOT, "[%d, %d, %d]", pos.method_10263(), pos.method_10264(), pos.method_10260());
    }

    public record Done(String name, int blocks, long cells) {
    }
}

