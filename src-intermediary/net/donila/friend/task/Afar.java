/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.task;

import java.util.List;
import net.donila.friend.McFriend;
import net.donila.friend.entity.BoryaEntity;
import net.donila.friend.talk.Lines;
import net.donila.friend.task.NothingToDo;
import net.donila.friend.task.Sights;
import net.donila.friend.task.Task;
import net.donila.friend.task.Threat;
import net.minecraft.class_1297;
import net.minecraft.class_1308;
import net.minecraft.class_2960;

public final class Afar
implements Task {
    static final int RANK = 1;
    static final double ДАЛЬ = 32.0;
    static final int ПРОВЕРЯТЬ = 4;
    static final int ВСЛЕД = 20;
    private class_1297 кто;
    private boolean сказал;
    private int вслед;
    private boolean кончилось = true;

    @Override
    public String name() {
        return "издали";
    }

    @Override
    public int rank() {
        return 1;
    }

    @Override
    public String doing() {
        return this.кто == null ? "" : "смотрит на " + this.кто.method_5864().method_5897().getString();
    }

    @Override
    public boolean claims(BoryaEntity who) {
        if (who.field_6012 % 4 != 0) {
            return false;
        }
        if (who.неДоРазговоров()) {
            return false;
        }
        if (who.вода().занят(who)) {
            return false;
        }
        if (who.погода().вСухомУДождя()) {
            return false;
        }
        Task сейчас = who.tasks().current();
        if (сейчас != null && !(сейчас instanceof NothingToDo)) {
            return false;
        }
        return Afar.кого(who) != null;
    }

    @Override
    public void begin(BoryaEntity who) {
        this.кто = Afar.кого(who);
        this.сказал = false;
        this.вслед = 20;
        boolean bl = this.кончилось = this.кто == null;
        if (this.кончилось) {
            return;
        }
        class_2960 вид = Lines.имя(this.кто);
        long сейчас = who.method_37908().method_8510();
        Lines.Фраза фраза = Lines.про(this.кто, who.met(), who.method_59922());
        if (фраза.пусто()) {
            this.кончилось = true;
            return;
        }
        who.said().сказал(вид, сейчас);
        who.met().встретил(вид);
        who.bubble().сказать(фраза, this);
        who.eyes().смотреть(this.кто);
        who.eyes().выходка(фраза.взглядНачала(), фраза.прогон(0));
        this.сказал = true;
        McFriend.LOGGER.info("Боря: заметил издалека {} — «{}»", (Object)вид, (Object)фраза.текст());
    }

    @Override
    public void tick(BoryaEntity who) {
        if (this.кончилось) {
            return;
        }
        if (this.кто == null || !this.кто.method_5805() || this.кто.method_31481()) {
            this.кончилось = true;
            return;
        }
        who.eyes().смотреть(this.кто);
        if (who.bubble().говорит()) {
            return;
        }
        if (--this.вслед <= 0) {
            this.кончилось = true;
        }
    }

    @Override
    public void end(BoryaEntity who) {
        who.eyes().отпустить();
        this.кто = null;
        this.кончилось = true;
    }

    @Override
    public boolean done(BoryaEntity who) {
        return this.кончилось;
    }

    static class_1297 кого(BoryaEntity who) {
        long сейчас = who.method_37908().method_8510();
        List рядом = who.method_37908().method_8390(class_1308.class, who.method_5829().method_1014(32.0), кто -> кто.method_5805() && Lines.издалека((class_1297)кто) && !Threat.угроза((class_1297)кто) && (double)кто.method_5739((class_1297)who) <= Lines.издалекаДаль((class_1297)кто) && who.said().можно(Lines.имя((class_1297)кто), сейчас));
        class_1308 ближний = null;
        double ближе = 1024.0;
        for (class_1308 кто2 : рядом) {
            double даль = кто2.method_5858((class_1297)who);
            if (!(даль <= ближе) || !Sights.видно((class_1297)who, (class_1297)кто2)) continue;
            ближе = даль;
            ближний = кто2;
        }
        return ближний;
    }
}

