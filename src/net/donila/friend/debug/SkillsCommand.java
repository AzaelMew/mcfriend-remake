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
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.text.Text;

public final class SkillsCommand {
    private SkillsCommand() {
    }

    public static void register() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registry, environment) -> dispatcher.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal((String)"навыки").requires(кто -> кто.hasPermissionLevel(2))).then(((LiteralArgumentBuilder)CommandManager.literal((String)"уровень").executes(c -> SkillsCommand.уровни((ServerCommandSource)c.getSource(), 1))).then(CommandManager.argument((String)"сколько", (ArgumentType)IntegerArgumentType.integer((int)1, (int)100)).executes(c -> SkillsCommand.уровни((ServerCommandSource)c.getSource(), IntegerArgumentType.getInteger((CommandContext)c, (String)"сколько")))))).then(CommandManager.literal((String)"сброс").executes(c -> {
            FightProgress.сброс();
            return SkillsCommand.сказать((ServerCommandSource)c.getSource());
        }))).then(((LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal((String)"шахта").then(((LiteralArgumentBuilder)CommandManager.literal((String)"уровень").executes(c -> SkillsCommand.уровниШахты((ServerCommandSource)c.getSource(), 1))).then(CommandManager.argument((String)"сколько", (ArgumentType)IntegerArgumentType.integer((int)1, (int)100)).executes(c -> SkillsCommand.уровниШахты((ServerCommandSource)c.getSource(), IntegerArgumentType.getInteger((CommandContext)c, (String)"сколько")))))).then(CommandManager.literal((String)"опыт").then(CommandManager.argument((String)"сколько", (ArgumentType)IntegerArgumentType.integer((int)1, (int)100000)).executes(c -> {
            MineProgress.добавитьОпыт(IntegerArgumentType.getInteger((CommandContext)c, (String)"сколько"));
            return SkillsCommand.сказатьШахта((ServerCommandSource)c.getSource());
        })))).then(CommandManager.literal((String)"сброс").executes(c -> {
            MineProgress.сброс();
            return SkillsCommand.сказатьШахта((ServerCommandSource)c.getSource());
        })))));
    }

    private static int уровни(ServerCommandSource откуда, int сколько) {
        for (int i = 0; i < сколько; ++i) {
            FightProgress.плюсУровень();
        }
        return SkillsCommand.сказать(откуда);
    }

    private static int сказать(ServerCommandSource откуда) {
        откуда.sendFeedback(() -> Text.literal((String)("Бой: уровень " + FightProgress.уровень() + ", очков " + FightProgress.очки())), false);
        return 1;
    }

    private static int уровниШахты(ServerCommandSource откуда, int сколько) {
        for (int i = 0; i < сколько; ++i) {
            MineProgress.плюсУровень();
        }
        return SkillsCommand.сказатьШахта(откуда);
    }

    private static int сказатьШахта(ServerCommandSource откуда) {
        откуда.sendFeedback(() -> Text.literal((String)("Шахта: уровень " + MineProgress.уровень() + ", очков " + MineProgress.очки() + ", опыт " + MineProgress.опыт() + " из " + MineProgress.нужноОпыта())), false);
        return 1;
    }
}

