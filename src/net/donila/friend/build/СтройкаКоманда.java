package net.donila.friend.build;

import java.util.UUID;
import net.donila.friend.box.Box;
import net.donila.friend.entity.BoryaEntity;
import net.donila.friend.entity.ModEntities;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.block.BarrelBlock;
import net.minecraft.block.BlockState;
import net.minecraft.block.ChestBlock;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;

/** Команда заказа постройки: /строй фарма|дом|торг, /строй стоп. */
public final class СтройкаКоманда {
    private СтройкаКоманда() {
    }

    public static void register() {
        // Вид постройки — литералы, а не StringArgumentType.word(): Brigadier
        // читает word() только из [0-9A-Za-z_.+-], поэтому кириллическое
        // «/строй дом» падало с «Ожидался пробел, разделяющий аргументы».
        CommandRegistrationCallback.EVENT.register((dispatcher, registry, environment) ->
            dispatcher.register(CommandManager.literal("строй")
                .then(CommandManager.literal("дом")
                    .executes(c -> СтройкаКоманда.заказать(c.getSource(), "дом")))
                .then(CommandManager.literal("торг")
                    .executes(c -> СтройкаКоманда.заказать(c.getSource(), "торг")))
                .then(CommandManager.literal("фарма")
                    .executes(c -> СтройкаКоманда.заказать(c.getSource(), "фарма")))
                .then(CommandManager.literal("стоп")
                    .executes(c -> СтройкаКоманда.заказать(c.getSource(), "стоп")))));
    }

    private static int заказать(ServerCommandSource источник, String слово) {
        ServerWorld мир = источник.getWorld();
        PlayerEntity игрок = источник.getPlayer();
        if (игрок == null) {
            источник.sendMessage(Text.literal("Команду можно вызвать только в игре."));
            return 0;
        }
        if ("стоп".equalsIgnoreCase(слово)) {
            for (BoryaEntity боря : мир.getEntitiesByType(ModEntities.BORYA, б -> б.isAlive() && б.хозяин() != null && б.хозяин().equals(игрок.getUuid()))) {
                боря.стройки().clear();
                боря.stop();
            }
            источник.sendMessage(Text.literal("Боря больше не строит."));
            return 1;
        }
        Чертёж.Вид вид = Чертёж.Вид.из(слово);
        if (вид == null) {
            источник.sendMessage(Text.literal("Такого чертежа нет: фарма, дом или торг."));
            return 0;
        }
        BoryaEntity боря = СтройкаКоманда.свой(мир, игрок.getUuid());
        if (боря == null) {
            источник.sendMessage(Text.literal("Рядом нет твоего Бори."));
            return 0;
        }
        if (боря.стройки().первый() != null) {
            источник.sendMessage(Text.literal("Боря ещё достраивает прошлую постройку. '/строй стоп' — отменить."));
            return 0;
        }
        BlockPos сундук = СтройкаКоманда.сундук(мир, игрок.getBlockPos());
        if (сундук == null) {
            источник.sendMessage(Text.literal("Положи рядом сундук с материалами (в радиусе 10 блоков)."));
            return 0;
        }
        BlockPos место = игрок.getBlockPos().up().offset(игрок.getHorizontalFacing(), 4);
        Чертёж чертёж = Чертёж.of(вид);
        for (Чертёж.Элемент э : чертёж.элементы()) {
            BlockPos где = место.add(э.смещение());
            BlockState состояние = мир.getBlockState(где);
            if (!состояние.isAir() && !состояние.isReplaceable()) {
                источник.sendMessage(Text.literal("Место занято — выбери площадку почище."));
                return 0;
            }
        }
        боря.стройки().заказать(new Проект(вид, место, сундук, игрок.getUuid()));
        источник.sendMessage(Text.literal("Боря начал строить: " + вид.ключ + ". Материалы берёт из сундука."));
        return 1;
    }

    private static BoryaEntity свой(ServerWorld мир, UUID ids) {
        for (BoryaEntity б : мир.getEntitiesByType(ModEntities.BORYA, б -> б.isAlive() && ids.equals(б.хозяин()))) {
            return б;
        }
        return null;
    }

    private static BlockPos сундук(ServerWorld мир, BlockPos центр) {
        BlockPos лучший = null;
        double ближайший = Double.MAX_VALUE;
        for (BlockPos где : BlockPos.iterate(центр.getX() - 10, центр.getY() - 5, центр.getZ() - 10, центр.getX() + 10, центр.getY() + 5, центр.getZ() + 10)) {
            if (!мир.isChunkLoaded(где.getX() >> 4, где.getZ() >> 4)) {
                continue;
            }
            net.minecraft.block.Block блок = мир.getBlockState(где).getBlock();
            if (!(блок instanceof ChestBlock) && !(блок instanceof BarrelBlock)) {
                continue;
            }
            if (Box.at(мир, где) == null) {
                continue;
            }
            double d = где.getSquaredDistance(центр);
            if (d < ближайший) {
                ближайший = d;
                лучший = где;
            }
        }
        return лучший;
    }
}
