package net.donila.friend.task;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.donila.friend.entity.BoryaEntity;
import net.donila.friend.home.Placed;
import net.donila.friend.talk.Lines;
import net.donila.friend.talk.Remark;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.inventory.Inventory;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

/** Выполняет заказ игрока «добыть N блоков этого типа». */
public final class ДобычаПоЗаказу implements Task {
    private static final int РАДИУС = 48;
    // Бюджет скана за один проход (проход раз в 4 тика). 20k позиций давали
    // заметный лаг-спайк, 8k — всё ещё тяжёлый тик. 1500 позиций укладываются
    // в доли миллисекунды, а нужные блоки обычно находятся в первых сотнях.
    private static final int СКАНИРОВАНИЕ_ЗА_ТИК = 1500;
    private Iterator<BlockPos> сканер;
    private final List<BlockPos> цели = new ArrayList<BlockPos>();
    private long следующая = -1L;
    private long идтиДо = -1L;
    private long дойтиДо = -1L;
    private BlockPos цельПлан;
    private int trip = -1;

    @Override
    public String name() {
        return "добывает по заказу";
    }

    @Override
    public int rank() {
        return 4;
    }

    @Override
    public boolean claims(BoryaEntity who) {
        return who.заказДобычи().активен() && who.getWorld() instanceof ServerWorld
            && !who.isSleeping() && !who.вОбмороке() && !who.ordered();
    }

    @Override
    public void begin(BoryaEntity who) {
        this.начатьПоиск(who);
        this.цели.clear();
        this.цельПлан = null;
        this.дойтиДо = -1L;
        this.trip = -1;
    }

    @Override
    public void end(BoryaEntity who) {
        who.stop();
        this.цельПлан = null;
        this.дойтиДо = -1L;
        this.trip = -1;
    }

    @Override
    public boolean done(BoryaEntity who) {
        return !who.заказДобычи().активен();
    }

    @Override
    public void tick(BoryaEntity who) {
        ЗаказДобычи заказ = who.заказДобычи();
        if (!заказ.активен() || !(who.getWorld() instanceof ServerWorld мир)) {
            return;
        }
        long сейчас = мир.getTime();
        if (сейчас < this.следующая) {
            return;
        }
        this.следующая = сейчас + 4L;
        Block нужный = ДобычаПоЗаказу.блок(заказ.блок());
        if (нужный == null || нужный == Blocks.AIR) {
            Remark.сказать(who, Lines.ЗАКАЗ_НЕ_ЗНАЮ, null);
            заказ.сбросить();
            return;
        }
        if (this.цели.isEmpty()) {
            this.искать(who, мир, нужный);
        }
        if (this.цели.isEmpty()) {
            if (this.сканер == null || !this.сканер.hasNext()) {
                Remark.сказать(who, Lines.ЗАКАЗ_НЕТ, null);
                заказ.сбросить();
            }
            return;
        }
        BlockPos цель = this.цели.get(0);
        if (мир.getBlockState(цель).getBlock() != нужный) {
            this.цели.remove(0);
            return;
        }
        if (!(who.squaredDistanceTo(Vec3d.ofCenter(цель)) <= 16.0)) {
            if (!цель.equals(this.цельПлан)) {
                this.цельПлан = цель;
                this.дойтиДо = сейчас + 1200L;
            }
            // Если блок недостижим (в стене, под лавой, за забором), не стоим
            // над ним вечно: через минуту выкидываем цель и ищем следующую.
            if (сейчас > this.дойтиДо) {
                this.цели.remove(0);
                this.цельПлан = null;
                this.дойтиДо = -1L;
                return;
            }
            if (this.trip < 0 || who.trip() != this.trip || сейчас > this.идтиДо) {
                who.WalkTo(цель);
                this.trip = who.trip();
                this.идтиДо = сейчас + 600L;
            }
            return;
        }
        this.цельПлан = null;
        this.дойтиДо = -1L;
        BlockState состояние = мир.getBlockState(цель);
        ItemStack инструмент = ДобычаПоЗаказу.инструмент(who, состояние);
        for (ItemStack дроп : Block.getDroppedStacks(состояние, мир, цель, null, who, инструмент)) {
            if (!(who.bag() instanceof SimpleInventory мешок) || !мешок.addStack(дроп).isEmpty()) {
                net.donila.friend.drop.Toss.подНоги(who, дроп, Vec3d.ofCenter(цель));
            }
        }
        who.swingHand(Hand.MAIN_HAND);
        мир.breakBlock(цель, false, (net.minecraft.entity.Entity)who);
        this.цели.remove(0);
        заказ.добыл(1);
        if (!заказ.активен()) {
            Remark.сказать(who, Lines.ЗАКАЗ_ГОТОВО, null);
            who.stop();
        }
    }

    private void начатьПоиск(BoryaEntity who) {
        BlockPos центр = who.getBlockPos();
        int низ = Math.max(-64, центр.getY() - 32);
        int вверх = Math.min(320, центр.getY() + 32);
        this.сканер = BlockPos.iterate(центр.getX() - РАДИУС, низ, центр.getZ() - РАДИУС,
                центр.getX() + РАДИУС, вверх, центр.getZ() + РАДИУС).iterator();
    }

    private void искать(BoryaEntity who, ServerWorld мир, Block нужный) {
        Placed отметки = Placed.of(мир);
        int просканировано = 0;
        while (this.сканер != null && this.сканер.hasNext() && просканировано++ < СКАНИРОВАНИЕ_ЗА_ТИК) {
            BlockPos где = this.сканер.next();
            if (отметки.есть(где) || !мир.isChunkLoaded(где.getX() >> 4, где.getZ() >> 4)) {
                continue;
            }
            if (мир.getBlockState(где).getBlock() == нужный) {
                this.цели.add(где.toImmutable());
                if (this.цели.size() >= who.заказДобычи().надо()) {
                    break;
                }
            }
        }
        if (!this.цели.isEmpty()) {
            this.цели.sort(java.util.Comparator.comparingDouble(п -> п.getSquaredDistance(who.getBlockPos())));
        }
    }

    /**
     * Подходящий инструмент из мешка. Раньше дроп считался с пустой рукой,
     * поэтому камень, руда и прочие блоки «добывались», но ничего не падало.
     */
    private static ItemStack инструмент(BoryaEntity who, BlockState состояние) {
        ItemStack рука = who.getMainHandStack();
        if (!рука.isEmpty() && рука.isSuitableFor(состояние)) {
            return рука;
        }
        Inventory мешок = who.bag();
        for (int i = 0; i < мешок.size(); ++i) {
            ItemStack вещь = мешок.getStack(i);
            if (!вещь.isEmpty() && вещь.isSuitableFor(состояние)) {
                return вещь;
            }
        }
        return рука;
    }

    private static Block блок(String id) {
        if (id == null || id.isBlank()) {
            return null;
        }
        String полное = id.indexOf(':') < 0 ? "minecraft:" + id : id;
        Identifier и = Identifier.tryParse(полное);
        return и == null ? null : Registries.BLOCK.get(и);
    }
}
