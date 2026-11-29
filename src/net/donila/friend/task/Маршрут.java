package net.donila.friend.task;

import java.util.List;
import net.donila.friend.McFriend;
import net.donila.friend.entity.BoryaEntity;
import net.donila.friend.move.Route;
import net.donila.friend.move.Router;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

/**
 * Долгий переход к игроку как path finding: Боря строит маршрут через Router
 * и идёт по промежуточным точкам, а не просто «напрямую».
 */
public final class Маршрут implements Task {
    static final int RANK = 12;
    private Route путь = Route.NONE;
    private int пересчёт;
    private int конец;

    @Override
    public String name() {
        return "строит маршрут";
    }

    @Override
    public int rank() {
        return RANK;
    }

    private static PlayerEntity хозяин(BoryaEntity who) {
        if (who.хозяин() == null) {
            return null;
        }
        return who.getWorld().getPlayerByUuid(who.хозяин());
    }

    @Override
    public boolean claims(BoryaEntity who) {
        if (who.isSleeping() || who.вОбмороке() || who.ordered() || !(who.getWorld() instanceof ServerWorld)) {
            return false;
        }
        Task дело = who.tasks().current();
        if (дело instanceof Fight || дело instanceof Foe || дело instanceof Faint || дело instanceof Fallen || дело instanceof Sleep) {
            return false;
        }
        PlayerEntity хозяин = Маршрут.хозяин(who);
        return хозяин != null && !хозяин.isSpectator() && хозяин.squaredDistanceTo(who) > 1024.0;
    }

    @Override
    public void begin(BoryaEntity who) {
        this.пересчёт = 0;
        this.конец = who.age + 2400;
        this.путь = Route.NONE;
        this.пересчитать(who);
    }

    private void пересчитать(BoryaEntity who) {
        PlayerEntity хозяин = Маршрут.хозяин(who);
        if (хозяин == null) {
            return;
        }
        this.путь = Router.find((net.minecraft.world.BlockView)who.getWorld(),
            who.getBlockPos(), хозяин.getBlockPos(), who.body());
        McFriend.LOGGER.info("Боря: маршрут к тебе — {} шагов, {}", this.путь.size(),
            this.путь.reached() ? "дошёл" : "ищу обход");
    }

    @Override
    public void tick(BoryaEntity who) {
        if (who.age >= this.пересчёт) {
            this.пересчёт = who.age + 200;
            this.пересчитать(who);
        }
        PlayerEntity хозяин = Маршрут.хозяин(who);
        if (хозяин == null) {
            return;
        }
        List<BlockPos> точки = this.путь.positions();
        if (точки.isEmpty()) {
            who.WalkTo(хозяин.getBlockPos());
            return;
        }
        int индекс = Math.min(3, точки.size() - 1);
        who.WalkTo(точки.get(индекс));
    }

    @Override
    public boolean done(BoryaEntity who) {
        PlayerEntity хозяин = Маршрут.хозяин(who);
        return who.age >= this.конец || хозяин == null || хозяин.squaredDistanceTo(who) <= 256.0 || who.isSleeping() || who.вОбмороке();
    }

    @Override
    public void end(BoryaEntity who) {
        McFriend.LOGGER.info("Боря: переход по маршруту завершён, шагов {}", this.путь.size());
    }
}
