/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.debug;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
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
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import net.donila.friend.McFriend;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.fabricmc.fabric.api.event.player.UseItemCallback;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.class_1269;
import net.minecraft.class_1271;
import net.minecraft.class_1799;
import net.minecraft.class_2168;
import net.minecraft.class_2170;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2561;
import net.minecraft.class_3222;
import net.minecraft.class_3486;
import net.minecraft.class_7923;
import net.minecraft.server.MinecraftServer;

public final class PlayerTrace {
    private static final DateTimeFormatter ИМЯ = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss");
    private static final DateTimeFormatter ЧАСЫ = DateTimeFormatter.ofPattern("HH:mm:ss");
    private static final Map<UUID, BufferedWriter> ПИШЕМ = new HashMap<UUID, BufferedWriter>();

    private PlayerTrace() {
    }

    public static void register() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registry, environment) -> dispatcher.register((LiteralArgumentBuilder)class_2170.method_9247((String)"запись").executes(c -> {
            class_3222 кто = ((class_2168)c.getSource()).method_9207();
            ((class_2168)c.getSource()).method_9226(() -> class_2561.method_43470((String)PlayerTrace.переключить(кто)), false);
            return 1;
        })));
        ServerTickEvents.END_SERVER_TICK.register(PlayerTrace::тик);
        ServerLifecycleEvents.SERVER_STOPPING.register(сервер -> PlayerTrace.закрытьВсё());
        ServerPlayConnectionEvents.JOIN.register((связь, отправитель, сервер) -> {
            if (!ПИШЕМ.containsKey(связь.method_32311().method_5667())) {
                PlayerTrace.начать(связь.method_32311());
            }
        });
        ServerPlayConnectionEvents.DISCONNECT.register((связь, сервер) -> {
            BufferedWriter был = ПИШЕМ.remove(связь.method_32311().method_5667());
            if (был != null) {
                PlayerTrace.закрыть(был);
            }
        });
        PlayerBlockBreakEvents.AFTER.register((мир, игрок, где, что, блок) -> {
            if (игрок instanceof class_3222) {
                class_3222 кто = (class_3222)игрок;
                PlayerTrace.строка(кто, String.format(Locale.ROOT, "ломает %d %d %d %d %s", кто.method_51469().method_8510(), где.method_10263(), где.method_10264(), где.method_10260(), PlayerTrace.имя(что.method_26204())));
            }
        });
        UseBlockCallback.EVENT.register((игрок, мир, рука, удар) -> {
            if (!мир.field_9236 && игрок instanceof class_3222) {
                class_3222 кто = (class_3222)игрок;
                class_2338 где = удар.method_17777();
                PlayerTrace.строка(кто, String.format(Locale.ROOT, "ставит %d %s | нажал %d %d %d %s | там %s", кто.method_51469().method_8510(), PlayerTrace.предмет(игрок.method_5998(рука)), где.method_10263(), где.method_10264(), где.method_10260(), удар.method_17780().method_10151(), PlayerTrace.имя(мир.method_8320(где).method_26204())));
            }
            return class_1269.field_5811;
        });
        UseItemCallback.EVENT.register((игрок, мир, рука) -> {
            if (!мир.field_9236 && игрок instanceof class_3222) {
                class_3222 кто = (class_3222)игрок;
                PlayerTrace.строка(кто, String.format(Locale.ROOT, "жмёт %d %s", кто.method_51469().method_8510(), PlayerTrace.предмет(игрок.method_5998(рука))));
            }
            return class_1271.method_22430((Object)игрок.method_5998(рука));
        });
    }

    private static String переключить(class_3222 кто) {
        BufferedWriter был = ПИШЕМ.remove(кто.method_5667());
        if (был != null) {
            PlayerTrace.закрыть(был);
            return "Запись выключена.";
        }
        String файл = PlayerTrace.начать(кто);
        return файл.startsWith("Не вышло") ? файл : "Запись включена: " + файл + ". Выключить — /запись.";
    }

    private static String начать(class_3222 кто) {
        try {
            Path папка = FabricLoader.getInstance().getGameDir().resolve("mcfriend").resolve("игрок");
            Files.createDirectories(папка, new FileAttribute[0]);
            Path файл = папка.resolve(LocalDateTime.now().format(ИМЯ) + ".txt");
            BufferedWriter в = Files.newBufferedWriter(файл, StandardCharsets.UTF_8, new OpenOption[0]);
            в.write("# запись игрока " + кто.method_5477().getString() + ", мир " + String.valueOf(кто.method_51469().method_27983().method_29177()) + ", начало " + String.valueOf(LocalDateTime.now()) + "\n");
            ПИШЕМ.put(кто.method_5667(), в);
            McFriend.LOGGER.info("Запись игрока: {}", (Object)файл);
            return файл.getFileName().toString();
        }
        catch (IOException ошибка) {
            return "Не вышло завести файл записи: " + ошибка.getMessage();
        }
    }

    private static void тик(MinecraftServer сервер) {
        if (ПИШЕМ.isEmpty() || сервер.method_3780() % 2 != 0) {
            return;
        }
        for (class_3222 кто : сервер.method_3760().method_14571()) {
            if (!ПИШЕМ.containsKey(кто.method_5667())) continue;
            PlayerTrace.строка(кто, String.format(Locale.ROOT, "т %d %.2f %.2f %.2f %.0f %.0f | вода %s голова %s воздух %d земля %s крадётся %s бежит %s плывёт %s | хп %.1f | %s", кто.method_51469().method_8510(), кто.method_23317(), кто.method_23318(), кто.method_23321(), Float.valueOf(кто.method_36454()), Float.valueOf(кто.method_36455()), PlayerTrace.да(кто.method_5799()), PlayerTrace.да(кто.method_5777(class_3486.field_15517)), кто.method_5669(), PlayerTrace.да(кто.method_24828()), PlayerTrace.да(кто.method_5715()), PlayerTrace.да(кто.method_5624()), PlayerTrace.да(кто.method_5681()), Float.valueOf(кто.method_6032()), PlayerTrace.предмет(кто.method_6047())));
        }
    }

    private static void строка(class_3222 кто, String текст) {
        BufferedWriter в = ПИШЕМ.get(кто.method_5667());
        if (в == null) {
            return;
        }
        try {
            в.write(LocalTime.now().format(ЧАСЫ));
            в.write(32);
            в.write(текст);
            в.write(10);
            в.flush();
        }
        catch (IOException ошибка) {
            ПИШЕМ.remove(кто.method_5667());
            PlayerTrace.закрыть(в);
        }
    }

    private static void закрытьВсё() {
        for (BufferedWriter в : ПИШЕМ.values()) {
            PlayerTrace.закрыть(в);
        }
        ПИШЕМ.clear();
    }

    private static void закрыть(BufferedWriter в) {
        try {
            в.close();
        }
        catch (IOException iOException) {
            // empty catch block
        }
    }

    private static String да(boolean б) {
        return б ? "да" : "нет";
    }

    private static String имя(class_2248 блок) {
        return class_7923.field_41175.method_10221((Object)блок).method_12832();
    }

    private static String предмет(class_1799 что) {
        return что.method_7960() ? "пусто" : class_7923.field_41178.method_10221((Object)что.method_7909()).method_12832() + "×" + что.method_7947();
    }
}

