/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.task;

import java.util.List;
import net.donila.friend.McFriend;
import net.donila.friend.entity.BoryaEntity;
import net.donila.friend.move.Terrain;
import net.donila.friend.talk.Lines;
import net.donila.friend.talk.Sounds;
import net.donila.friend.task.Afar;
import net.donila.friend.task.HomeIdle;
import net.donila.friend.task.NothingToDo;
import net.donila.friend.task.Spots;
import net.donila.friend.task.Task;
import net.donila.friend.task.Tell;
import net.donila.friend.task.Threat;
import net.donila.friend.task.Wood;
import net.minecraft.class_1297;
import net.minecraft.class_1301;
import net.minecraft.class_1308;
import net.minecraft.class_1657;
import net.minecraft.class_1922;
import net.minecraft.class_2338;
import net.minecraft.class_2382;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_2960;
import net.minecraft.class_3532;
import net.minecraft.class_5819;

public final class Fear
implements Task {
    static final int RANK = 3;
    static final double БЛИЗКО = 3.0;
    static final long ИСПУГ_НЕ_ЧАЩЕ = 600L;
    static final double ОТЛЕТЕЛА = 6.0;
    private class_1297 испугалсяКого;
    private long испугалсяВ = -1000L;
    static final double БЕЖАТЬ_ОТ = 6.0;
    static final double БЕЖАТЬ_ДО = 9.0;
    static final double ПОДАЛЬШЕ = 6.0;
    static final int ПОПЫТОК = 24;
    static final int БЕЖАТЬ_ТИКОВ = 200;
    static final int СМОТРЕТЬ_ОТ = 100;
    static final int СМОТРЕТЬ_ДО = 200;
    static final double ПЯТИТЬСЯ_ДО = 5.0;
    static final int ПЯТИТЬСЯ_ТИКОВ = 100;
    static final double ДАЛЕКО = 24.0;
    private Phase phase = Phase.DONE;
    private class_1297 страшный;
    private int left;
    private int trip = -1;
    private int прошло;
    static final double ЛИЦОМ_ХОД = 0.35;
    static final float ПЯТИТЬСЯ_ХОД = 0.3f;
    private static final double НАЗАД_В_ПРЫЖКЕ = 0.1;

    @Override
    public String name() {
        return "страх";
    }

    @Override
    public int rank() {
        return 3;
    }

    @Override
    public String doing() {
        return this.phase.label;
    }

    @Override
    public boolean claims(BoryaEntity who) {
        Task сейчас;
        if (this.испугалсяКого != null && (!this.испугалсяКого.method_5805() || (double)this.испугалсяКого.method_5739((class_1297)who) > 6.0)) {
            this.испугалсяКого = null;
        }
        if (!((сейчас = who.tasks().current()) == null || сейчас instanceof NothingToDo || сейчас instanceof Afar || сейчас instanceof Tell || сейчас instanceof Wood || сейчас instanceof HomeIdle)) {
            return false;
        }
        return Fear.страшный(who, 3.0) != null;
    }

    @Override
    public void begin(BoryaEntity who) {
        this.страшный = Fear.страшный(who, 3.0);
        this.trip = -1;
        if (this.страшный == null) {
            this.phase = Phase.DONE;
            return;
        }
        this.испугаться(who);
    }

    @Override
    public void tick(BoryaEntity who) {
        if (this.phase == Phase.DONE) {
            return;
        }
        class_1297 он = this.страшный;
        if (он == null || !он.method_5805() || он.method_31481() || (double)он.method_5739((class_1297)who) > 24.0 || Threat.угроза(он)) {
            this.кончить(who);
            return;
        }
        ++this.прошло;
        switch (this.phase.ordinal()) {
            case 0: {
                boolean дошёл;
                boolean bl = дошёл = !this.идёт(who);
                if (!дошёл && this.прошло <= 200) break;
                if (!дошёл) {
                    who.stop();
                }
                who.удирает(false);
                this.смотреть(who);
                break;
            }
            case 1: {
                if (!((double)он.method_5739((class_1297)who) >= 5.0) && this.прошло <= 100 && Fear.шагНазад(who, он)) break;
                who.крадётся(false);
                this.смотреть(who);
                break;
            }
            case 2: {
                who.eyes().смотреть(он);
                class_1297 рядом = Fear.страшный(who, 3.0);
                if (рядом != null) {
                    this.страшный = рядом;
                    this.испугаться(who);
                    return;
                }
                if (--this.left > 0) break;
                this.кончить(who);
                break;
            }
        }
    }

    @Override
    public void end(BoryaEntity who) {
        if (this.идёт(who)) {
            who.stop();
        }
        who.hurry(false);
        who.удирает(false);
        who.безЛопаты(false);
        who.крадётся(false);
        who.eyes().отпустить();
        this.phase = Phase.DONE;
        this.страшный = null;
        this.trip = -1;
    }

    @Override
    public boolean done(BoryaEntity who) {
        return this.phase == Phase.DONE;
    }

    private void испугаться(BoryaEntity who) {
        boolean тотЖеИспуг;
        class_1297 он = this.страшный;
        class_2960 вид = Lines.имя(он);
        long сейчас = who.method_37908().method_8510();
        boolean bl = тотЖеИспуг = он == this.испугалсяКого && сейчас - this.испугалсяВ < 600L;
        if (!тотЖеИспуг) {
            this.испугалсяКого = он;
            this.испугалсяВ = сейчас;
        }
        Lines.Фраза фраза = null;
        if (!тотЖеИспуг && !who.молчитБезТебя() && who.said().можно(вид, сейчас)) {
            фраза = Lines.про(он, who.met(), who.method_59922());
        }
        if (фраза != null && !фраза.пусто()) {
            who.said().сказал(вид, сейчас);
            who.met().встретил(вид);
            who.bubble().сказать(фраза, this);
            who.eyes().выходка(фраза.взглядНачала(), фраза.прогон(0));
            McFriend.LOGGER.info("Боря: испугался {} — «{}»", (Object)вид, (Object)фраза.текст());
        } else if (!тотЖеИспуг) {
            Sounds.ай((class_1297)who);
            who.eyes().выходка(5, 1.5f);
            McFriend.LOGGER.info("Боря: испугался {} — молча, кричал меньше минуты назад", (Object)вид);
        }
        this.прошло = 0;
        if (фраза != null && фраза.пятится()) {
            this.phase = Phase.BACK;
            who.stop();
            who.крадётся(true);
            who.eyes().смотреть(он);
            return;
        }
        class_2338 куда = this.куда(who, он);
        if (куда == null) {
            McFriend.LOGGER.info("Боря: бежать от {} некуда — смотрю отсюда", (Object)вид);
            this.смотреть(who);
            return;
        }
        this.phase = Phase.RUN;
        who.безЛопаты(true);
        who.удирает(true);
        who.eyes().отпустить();
        who.sendTo(куда);
        this.trip = who.trip();
    }

    private void смотреть(BoryaEntity who) {
        this.phase = Phase.WATCH;
        this.left = 100 + who.method_59922().method_43048(101);
        this.trip = -1;
        who.безЛопаты(false);
        who.удирает(false);
        if (this.страшный != null) {
            who.eyes().смотреть(this.страшный);
        }
    }

    private void кончить(BoryaEntity who) {
        if (this.идёт(who)) {
            who.stop();
        }
        who.hurry(false);
        who.удирает(false);
        who.безЛопаты(false);
        who.крадётся(false);
        who.eyes().отпустить();
        this.phase = Phase.DONE;
        this.страшный = null;
    }

    private boolean идёт(BoryaEntity who) {
        return this.trip >= 0 && who.trip() == this.trip;
    }

    private class_2338 куда(BoryaEntity who, class_1297 он) {
        class_2338 рядомСТобой = this.куда(who, он, true);
        return рядомСТобой != null ? рядомСТобой : this.куда(who, он, false);
    }

    private class_2338 куда(BoryaEntity who, class_1297 он, boolean поводок) {
        double прочьZ;
        class_5819 жребий = who.method_59922();
        Spots.Columns колонны = Spots.of(who.method_37908());
        class_1657 игрок = Fear.игрок(who);
        double прочьX = who.method_23317() - он.method_23317();
        double прочь = Math.hypot(прочьX, прочьZ = who.method_23321() - он.method_23321()) < 0.01 ? жребий.method_43058() * Math.PI * 2.0 : Math.atan2(прочьZ, прочьX);
        for (int попытка = 0; попытка < 24; ++попытка) {
            class_2338 клетка;
            int z;
            double угол = прочь + (жребий.method_43058() - 0.5) * Math.PI;
            double даль = 6.0 + жребий.method_43058() * 3.0;
            int x = class_3532.method_15357((double)(who.method_23317() + Math.cos(угол) * даль));
            if (!колонны.loaded(x, z = class_3532.method_15357((double)(who.method_23321() + Math.sin(угол) * даль))) || поводок && игрок != null && Math.hypot((double)x + 0.5 - игрок.method_23317(), (double)z + 0.5 - игрок.method_23321()) > 24.0 || (клетка = Spots.ground((class_1922)who.method_37908(), x, z, who.method_31478(), 3, 3, who.method_17682())) == null || class_243.method_24955((class_2382)клетка).method_1022(он.method_19538()) < 6.0) continue;
            return клетка;
        }
        return null;
    }

    private static class_1657 игрок(BoryaEntity who) {
        return who.method_37908().method_8604(who.method_23317(), who.method_23318(), who.method_23321(), 64.0, entity -> class_1301.field_6155.test(entity) && entity.method_5805());
    }

    static boolean шагНазад(BoryaEntity who, class_1297 он) {
        if (!Fear.шагНазад(who, он.method_23317(), он.method_23321())) {
            return false;
        }
        who.eyes().смотреть(он);
        return true;
    }

    static boolean лицомК(BoryaEntity who, class_1297 он, class_2338 куда) {
        double кX = он.method_23317() - who.method_23317();
        double кZ = он.method_23321() - who.method_23321();
        double идтиX = (double)куда.method_10263() + 0.5 - who.method_23317();
        double идтиZ = (double)куда.method_10260() + 0.5 - who.method_23321();
        double идти = Math.hypot(идтиX, идтиZ);
        if (Math.hypot(кX, кZ) < 0.01 || идти < 0.01 || !Fear.ровно(who, class_2338.method_49637((double)(who.method_23317() + идтиX / идти * 0.8), (double)who.method_23318(), (double)(who.method_23321() + идтиZ / идти * 0.8)))) {
            return false;
        }
        float лицом = (float)(class_3532.method_15349((double)кZ, (double)кX) * 57.2957763671875) - 90.0f;
        who.method_36456(лицом);
        who.method_5636(лицом);
        double sin = class_3532.method_15374((float)(лицом * ((float)Math.PI / 180)));
        double cos = class_3532.method_15362((float)(лицом * ((float)Math.PI / 180)));
        who.ходом((float)((идтиZ * cos - идтиX * sin) / идти), (float)((идтиX * cos + идтиZ * sin) / идти), 0.35);
        who.eyes().смотреть(он);
        return true;
    }

    static void телом(BoryaEntity who, class_1297 он) {
        double кZ;
        double кX = он.method_23317() - who.method_23317();
        if (Math.hypot(кX, кZ = он.method_23321() - who.method_23321()) < 0.01) {
            return;
        }
        float лицом = (float)(class_3532.method_15349((double)кZ, (double)кX) * 57.2957763671875) - 90.0f;
        who.method_36456(лицом);
        who.method_5636(лицом);
    }

    static boolean шагНазад(BoryaEntity who, class_243 точка) {
        if (!Fear.шагНазад(who, точка.field_1352, точка.field_1350)) {
            return false;
        }
        who.eyes().смотреть(точка, false);
        return true;
    }

    private static boolean шагНазад(BoryaEntity who, double отX, double отZ) {
        double кZ;
        double кX = отX - who.method_23317();
        double длина = Math.hypot(кX, кZ = отZ - who.method_23321());
        if (длина < 0.01) {
            return false;
        }
        class_2338 сзади = class_2338.method_49637((double)(who.method_23317() - кX / длина * 0.8), (double)who.method_23318(), (double)(who.method_23321() - кZ / длина * 0.8));
        if (!Fear.ровно(who, сзади)) {
            return false;
        }
        float лицом = (float)(class_3532.method_15349((double)кZ, (double)кX) * 57.2957763671875) - 90.0f;
        who.method_36456(лицом);
        who.method_5636(лицом);
        who.method_5962().method_6243(-0.3f, 0.0f);
        return true;
    }

    static void назадВПрыжке(BoryaEntity who, class_1297 он, class_2338 ноги) {
        double кZ;
        double кX = он.method_23317() - who.method_23317();
        double длина = Math.hypot(кX, кZ = он.method_23321() - who.method_23321());
        if (длина < 0.01) {
            return;
        }
        for (double шаг : new double[]{0.8, 1.4}) {
            if (Fear.ровно(who, ноги, class_2338.method_49637((double)(who.method_23317() - кX / длина * шаг), (double)ноги.method_10264(), (double)(who.method_23321() - кZ / длина * шаг)))) continue;
            return;
        }
        who.method_18800(-кX / длина * 0.1, who.method_18798().field_1351, -кZ / длина * 0.1);
    }

    private static boolean ровно(BoryaEntity who, class_2338 клетка) {
        return Fear.ровно(who, who.method_24515(), клетка);
    }

    private static boolean ровно(BoryaEntity who, class_2338 ноги, class_2338 клетка) {
        class_2680 здесь = who.method_37908().method_8320(ноги);
        class_2680 там = who.method_37908().method_8320(клетка);
        if (Terrain.wet(там) || Terrain.climbable(там)) {
            return false;
        }
        if (!Terrain.standable((class_1922)who.method_37908(), клетка, who.method_17682(), там)) {
            return false;
        }
        return клетка.method_10264() == ноги.method_10264() && Math.abs(Terrain.footHeight((class_1922)who.method_37908(), клетка, там) - Terrain.footHeight((class_1922)who.method_37908(), ноги, здесь)) < 0.6;
    }

    static class_1297 страшный(BoryaEntity who, double радиус) {
        List рядом = who.method_37908().method_8390(class_1308.class, who.method_5829().method_1014(радиус), кто -> кто.method_5805() && Lines.боится((class_1297)кто) && !Threat.угроза((class_1297)кто));
        class_1308 ближний = null;
        double ближе = радиус * радиус;
        for (class_1308 кто2 : рядом) {
            double даль = кто2.method_5858((class_1297)who);
            if (!(даль <= ближе)) continue;
            ближе = даль;
            ближний = кто2;
        }
        return ближний;
    }

    private static enum Phase {
        RUN("убегает от пчелы"),
        BACK("пятится от пчелы"),
        WATCH("смотрит издалека"),
        DONE("отбоялся");

        final String label;

        private Phase(String label) {
            this.label = label;
        }
    }
}

