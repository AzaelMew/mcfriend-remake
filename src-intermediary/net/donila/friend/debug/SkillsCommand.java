/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.debug;

import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import net.donila.friend.skills.FightProgress;
import net.donila.friend.skills.MineProgress;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.class_2168;
import net.minecraft.class_2170;
import net.minecraft.class_2561;

public final class SkillsCommand {
    private SkillsCommand() {
    }

    public static void register() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registry, environment) -> dispatcher.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)class_2170.method_9247((String)"навыки").requires(кто -> кто.method_9259(2))).then(((LiteralArgumentBuilder)class_2170.method_9247((String)"уровень").executes(c -> SkillsCommand.уровни((class_2168)c.getSource(), 1))).then(class_2170.method_9244((String)"сколько", (ArgumentType)IntegerArgumentType.integer((int)1, (int)100)).executes(c -> SkillsCommand.уровни((class_2168)c.getSource(), IntegerArgumentType.getInteger((CommandContext)c, (String)"сколько")))))).then(class_2170.method_9247((String)"сброс").executes(c -> {
            FightProgress.сброс();
            return SkillsCommand.сказать((class_2168)c.getSource());
        }))).then(((LiteralArgumentBuilder)((LiteralArgumentBuilder)class_2170.method_9247((String)"шахта").then(((LiteralArgumentBuilder)class_2170.method_9247((String)"уровень").executes(c -> SkillsCommand.уровниШахты((class_2168)c.getSource(), 1))).then(class_2170.method_9244((String)"сколько", (ArgumentType)IntegerArgumentType.integer((int)1, (int)100)).executes(c -> SkillsCommand.уровниШахты((class_2168)c.getSource(), IntegerArgumentType.getInteger((CommandContext)c, (String)"сколько")))))).then(class_2170.method_9247((String)"опыт").then(class_2170.method_9244((String)"сколько", (ArgumentType)IntegerArgumentType.integer((int)1, (int)100000)).executes(c -> {
            MineProgress.добавитьОпыт(IntegerArgumentType.getInteger((CommandContext)c, (String)"сколько"));
            return SkillsCommand.сказатьШахта((class_2168)c.getSource());
        })))).then(class_2170.method_9247((String)"сброс").executes(c -> {
            MineProgress.сброс();
            return SkillsCommand.сказатьШахта((class_2168)c.getSource());
        })))));
    }

    private static int уровни(class_2168 откуда, int сколько) {
        for (int i = 0; i < сколько; ++i) {
            FightProgress.плюсУровень();
        }
        return SkillsCommand.сказать(откуда);
    }

    private static int сказать(class_2168 откуда) {
        откуда.method_9226(() -> class_2561.method_43470((String)("Бой: уровень " + FightProgress.уровень() + ", очков " + FightProgress.очки())), false);
        return 1;
    }

    private static int уровниШахты(class_2168 откуда, int сколько) {
        for (int i = 0; i < сколько; ++i) {
            MineProgress.плюсУровень();
        }
        return SkillsCommand.сказатьШахта(откуда);
    }

    private static int сказатьШахта(class_2168 откуда) {
        откуда.method_9226(() -> class_2561.method_43470((String)("Шахта: уровень " + MineProgress.уровень() + ", очков " + MineProgress.очки() + ", опыт " + MineProgress.опыт() + " из " + MineProgress.нужноОпыта())), false);
        return 1;
    }
}

