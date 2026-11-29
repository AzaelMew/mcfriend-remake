/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.mixin;

import java.util.ArrayList;
import net.donila.friend.entity.BoryaEntity;
import net.donila.friend.mixin.LookAtPlayerGoalAccess;
import net.donila.friend.talk.HearBorya;
import net.donila.friend.talk.Hears;
import net.donila.friend.talk.Lines;
import net.donila.friend.task.Threat;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1308;
import net.minecraft.class_1352;
import net.minecraft.class_1355;
import net.minecraft.class_1361;
import net.minecraft.class_1657;
import net.minecraft.class_1937;
import net.minecraft.class_4095;
import net.minecraft.class_4102;
import net.minecraft.class_4135;
import net.minecraft.class_4140;
import net.minecraft.class_4141;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={class_1308.class})
public abstract class MobHearsBorya
implements Hears {
    @Shadow
    @Final
    protected class_1355 field_6201;
    @Unique
    private BoryaEntity mcfriend$боря;
    @Unique
    private long mcfriend$до;

    @Inject(method={"<init>"}, at={@At(value="TAIL")})
    private void mcfriend$замечатьБорю(class_1299<? extends class_1308> type, class_1937 level, CallbackInfo info) {
        class_1308 сам = (class_1308)this;
        if (level == null || level.field_9236 || !Lines.знаем((class_1297)сам)) {
            return;
        }
        ArrayList<class_4135> наИгрока = new ArrayList<class_4135>();
        for (class_4135 дело : this.field_6201.method_35115()) {
            if (дело.method_19058().getClass() != class_1361.class || ((LookAtPlayerGoalAccess)дело.method_19058()).mcfriend$наКого() != class_1657.class) continue;
            наИгрока.add(дело);
        }
        for (class_4135 дело : наИгрока) {
            LookAtPlayerGoalAccess числа = (LookAtPlayerGoalAccess)дело.method_19058();
            this.field_6201.method_6277(дело.method_19057(), (class_1352)new class_1361(сам, BoryaEntity.class, числа.mcfriend$докуда(), числа.mcfriend$часто(), числа.mcfriend$толькоВбок()));
        }
        this.field_6201.method_6277(1, (class_1352)new HearBorya(сам));
    }

    @Override
    public void mcfriend$слушать(BoryaEntity боря, long до) {
        this.mcfriend$боря = боря;
        this.mcfriend$до = до;
        class_4095 мозг = ((class_1308)this).method_18868();
        if (мозг.method_18876(class_4140.field_18446, class_4141.field_18458) && !Threat.занят((class_1308)this)) {
            мозг.method_18878(class_4140.field_18446, (Object)new class_4102((class_1297)боря, true));
        }
    }

    @Override
    public BoryaEntity mcfriend$кого() {
        class_1308 сам = (class_1308)this;
        BoryaEntity боря = this.mcfriend$боря;
        if (боря == null || !боря.method_5805() || боря.method_37908() != сам.method_37908() || сам.method_37908().method_8510() > this.mcfriend$до) {
            this.mcfriend$боря = null;
            return null;
        }
        return боря;
    }
}

