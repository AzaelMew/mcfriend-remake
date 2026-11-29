/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.task;

import java.util.ArrayList;
import java.util.List;
import net.donila.friend.McFriend;
import net.donila.friend.entity.BoryaEntity;
import net.donila.friend.task.Burrow;
import net.minecraft.class_1297;
import net.minecraft.class_1308;
import net.minecraft.class_1922;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_3218;
import net.minecraft.class_3532;

final class Pillar {
    static final int НАД_ЗОМБИ = 3;
    static final int НЕ_ВЫШЕ = 5;
    static final int ПОДСТАВИТЬ = 12;
    static final int ПАУЗА = 4;
    static final int НЕ_НА_ЗЕМЛЕ = 20;
    static final double НА_СТОЛБЕ = 0.8;
    final class_2338 низ;
    final int высота;
    final List<class_2338> блоки = new ArrayList<class_2338>();
    boolean сказал;
    private class_2338 прыгнулС;
    private long прыгнулВ;
    private long паузаДо;
    private int неНаЗемле;

    private Pillar(class_2338 низ, int высота) {
        this.низ = низ.method_10062();
        this.высота = высота;
    }

    static Pillar под(BoryaEntity who, class_3218 мир, class_1308 от) {
        if (who.method_5799() || who.method_5771()) {
            return null;
        }
        class_2338 низ = who.method_24515();
        for (int i = 0; i < 3 && мир.method_8320(низ.method_10074()).method_26220((class_1922)мир, низ.method_10074()).method_1110(); ++i) {
            низ = низ.method_10074();
        }
        double злой = Math.max(от.method_23318(), Pillar.ступенька(мир, низ, от));
        int высота = Math.max(3, class_3532.method_15384((double)(злой + 3.0 - (double)низ.method_10264() - 0.01)));
        if (высота > 5 || Burrow.блоков(who) < высота) {
            return null;
        }
        class_2680 вНогах = мир.method_8320(низ);
        if (!вНогах.method_26215() && !вНогах.method_45474()) {
            return null;
        }
        int рост = class_3532.method_15386((float)who.method_17682());
        for (int i = 1; i <= высота + рост; ++i) {
            class_2338 над = низ.method_10086(i);
            if (мир.method_8320(над).method_26220((class_1922)мир, над).method_1110()) continue;
            return null;
        }
        return new Pillar(низ, высота);
    }

    static Pillar вверх(BoryaEntity who, class_3218 мир, int высота) {
        if (who.method_5799() || who.method_5771() || высота <= 0 || Burrow.блоков(who) < высота) {
            return null;
        }
        class_2338 низ = who.method_24515();
        class_2680 вНогах = мир.method_8320(низ);
        if (!вНогах.method_26215() && !вНогах.method_45474()) {
            return null;
        }
        int рост = class_3532.method_15386((float)who.method_17682());
        for (int i = 1; i <= высота + рост; ++i) {
            class_2338 над = низ.method_10086(i);
            if (мир.method_8320(над).method_26220((class_1922)мир, над).method_1110()) continue;
            return null;
        }
        return new Pillar(низ, высота);
    }

    static double ступенька(class_3218 мир, class_2338 низ, class_1308 от) {
        int рост = Math.max(1, class_3532.method_15386((float)от.method_17682()));
        double верх = Double.NEGATIVE_INFINITY;
        for (int dx = -1; dx <= 1; ++dx) {
            for (int dz = -1; dz <= 1; ++dz) {
                class_2338 блок;
                class_265 форма;
                if (dx == 0 && dz == 0 || (форма = мир.method_8320(блок = низ.method_10069(dx, 0, dz)).method_26220((class_1922)мир, блок)).method_1110() || форма.method_1105(class_2350.class_2351.field_11052) > 1.0) continue;
                boolean встанет = true;
                for (int i = 1; i <= рост && встанет; ++i) {
                    class_2338 над = блок.method_10086(i);
                    встанет = мир.method_8320(над).method_26220((class_1922)мир, над).method_1110();
                }
                if (!встанет) continue;
                верх = Math.max(верх, (double)блок.method_10264() + форма.method_1105(class_2350.class_2351.field_11052));
            }
        }
        return верх;
    }

    boolean готов() {
        return this.блоки.size() >= this.высота && this.прыгнулС == null;
    }

    boolean наСтолбе(BoryaEntity who) {
        double dx = who.method_23317() - ((double)this.низ.method_10263() + 0.5);
        double dz = who.method_23321() - ((double)this.низ.method_10260() + 0.5);
        double над = who.method_23318() - (double)this.низ.method_10264();
        return dx * dx + dz * dz <= 0.6400000000000001 && над >= -0.1 && над <= (double)this.блоки.size() + 1.5;
    }

    void держать(BoryaEntity who) {
        class_243 v = who.method_18798();
        who.method_18800(0.0, v.field_1351, 0.0);
        who.method_5808((double)this.низ.method_10263() + 0.5, who.method_23318(), (double)this.низ.method_10260() + 0.5, who.method_36454(), who.method_36455());
    }

    boolean строить(BoryaEntity who, class_3218 мир) {
        long сейчас = мир.method_8510();
        if (this.прыгнулС != null) {
            return this.прыжок(who, мир, сейчас);
        }
        this.держать(who);
        if (сейчас < this.паузаДо || !who.method_24828() && this.неНаЗемле++ < 20) {
            return true;
        }
        this.неНаЗемле = 0;
        class_2338 ноги = who.method_24515();
        int рост = class_3532.method_15386((float)who.method_17682());
        for (int i = 1; i <= рост; ++i) {
            class_2338 над = ноги.method_10086(i);
            if (мир.method_8320(над).method_26220((class_1922)мир, над).method_1110()) continue;
            McFriend.LOGGER.info("Боря: столб от зомби — над головой {}", (Object)мир.method_8320(над).method_26204());
            return false;
        }
        if (Burrow.блоков(who) == 0) {
            McFriend.LOGGER.info("Боря: столб от зомби — блоки кончились на {}", (Object)this.блоки.size());
            return false;
        }
        who.stop();
        who.method_5993().method_6233();
        this.прыгнулС = ноги.method_10062();
        this.прыгнулВ = сейчас;
        return true;
    }

    private boolean прыжок(BoryaEntity who, class_3218 мир, long сейчас) {
        boolean выше;
        class_2338 клетка = this.прыгнулС;
        class_243 v = who.method_18798();
        who.method_18800(0.0, v.field_1351, 0.0);
        who.method_5808((double)клетка.method_10263() + 0.5, who.method_23318(), (double)клетка.method_10260() + 0.5, who.method_36454(), who.method_36455());
        boolean bl = выше = who.method_23318() >= (double)клетка.method_10264() + 1.0;
        if (!выше && сейчас - this.прыгнулВ <= 12L) {
            return true;
        }
        this.прыгнулС = null;
        class_2680 вНогах = мир.method_8320(клетка);
        if (!вНогах.method_26215() && вНогах.method_45474()) {
            мир.method_8651(клетка, false, (class_1297)who);
        }
        if (!мир.method_8320(клетка).method_26215() || !Burrow.поставить(who, мир, клетка)) {
            McFriend.LOGGER.info("Боря: столб от зомби — не поставил в {} ({})", (Object)клетка.method_23854(), (Object)мир.method_8320(клетка).method_26204());
            return false;
        }
        this.блоки.add(клетка.method_10062());
        McFriend.LOGGER.info("Боря: столб от зомби — блок {} из {} в {} ({})", new Object[]{this.блоки.size(), this.высота, клетка.method_23854(), выше ? "в прыжке" : "подставил"});
        if (!выше) {
            who.method_5808((double)клетка.method_10263() + 0.5, (double)клетка.method_10264() + 1.0, (double)клетка.method_10260() + 0.5, who.method_36454(), who.method_36455());
        }
        this.паузаДо = сейчас + 4L;
        return true;
    }

    boolean разобрать(BoryaEntity who, class_3218 мир) {
        this.блоки.removeIf(б -> мир.method_8320(б).method_26215());
        if (this.блоки.isEmpty()) {
            return true;
        }
        if (!who.method_24828()) {
            return false;
        }
        class_2338 под = who.method_24515().method_10074();
        int i = this.блоки.indexOf(под);
        if (i < 0) {
            McFriend.LOGGER.info("Боря: столб от зомби — стою не на нём, {} блоков осталось", (Object)this.блоки.size());
            this.блоки.clear();
            return true;
        }
        this.держать(who);
        if (Burrow.выкопать(who, мир, под, this)) {
            this.блоки.remove(i);
        }
        double поворот = Math.toRadians(who.method_5791());
        who.eyes().ноги(new class_243((double)под.method_10263() + 0.5 - Math.sin(поворот) * 0.35, (double)под.method_10264() + 1.0, (double)под.method_10260() + 0.5 + Math.cos(поворот) * 0.35), true);
        return this.блоки.isEmpty();
    }
}

