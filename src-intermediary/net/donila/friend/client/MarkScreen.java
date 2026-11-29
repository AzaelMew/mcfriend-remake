/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.client;

import java.util.List;
import java.util.Objects;
import net.donila.friend.McFriend;
import net.donila.friend.debug.Отметка;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1132;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_364;
import net.minecraft.class_4185;
import net.minecraft.class_437;
import net.minecraft.class_5348;
import net.minecraft.class_5481;
import net.minecraft.class_7529;
import net.minecraft.server.MinecraftServer;

@Environment(value=EnvType.CLIENT)
public final class MarkScreen
extends class_437 {
    private static final int ШИРИНА = 360;
    private static final int ВЫСОТА = 80;
    private final int номер;
    private class_7529 поле;
    private String набрано = "";

    private MarkScreen(int номер) {
        super((class_2561)class_2561.method_43471((String)"mcfriend.mark.title"));
        this.номер = номер;
    }

    public static void открыть(class_310 игра) {
        int номер = Отметка.следующая();
        McFriend.LOGGER.info("ОТМЕТКА {} | ==== нажал клавишу, {} ====", (Object)номер, (Object)игра.field_1770);
        class_1132 сервер = игра.method_1576();
        if (сервер != null) {
            сервер.execute(() -> Отметка.снимок((MinecraftServer)сервер, номер));
        }
        игра.method_1507((class_437)new MarkScreen(номер));
    }

    protected void method_25426() {
        if (this.поле != null) {
            this.набрано = this.поле.method_44405();
        }
        int ширина = Math.min(360, this.field_22789 - 40);
        int слева = (this.field_22789 - ширина) / 2;
        int сверху = this.field_22790 / 2 - 40;
        this.поле = new class_7529(this.field_22793, слева, сверху, ширина, 80, (class_2561)class_2561.method_43473(), this.field_22785);
        this.поле.method_44402(2000);
        this.поле.method_44400(this.набрано);
        this.method_37063((class_364)this.поле);
        this.method_48265((class_364)this.поле);
        this.method_37063((class_364)class_4185.method_46430((class_2561)class_2561.method_43471((String)"mcfriend.mark.save"), кнопка -> this.method_25419()).method_46434(this.field_22789 / 2 - 60, сверху + 80 + 8, 120, 20).method_46431());
    }

    public boolean method_25404(int клавиша, int код, int моды) {
        if (!(клавиша != 257 && клавиша != 335 || class_437.method_25442())) {
            this.method_25419();
            return true;
        }
        return super.method_25404(клавиша, код, моды);
    }

    public void method_25419() {
        Отметка.текст(this.номер, this.поле.method_44405());
        if (this.field_22787 != null && this.field_22787.field_1724 != null) {
            this.field_22787.field_1724.method_7353((class_2561)class_2561.method_43469((String)"mcfriend.mark.saved", (Object[])new Object[]{this.номер}), false);
        }
        super.method_25419();
    }

    public void method_25394(class_332 холст, int x, int y, float доля) {
        super.method_25394(холст, x, y, доля);
        int сверху = this.поле.method_46427();
        List строки = this.field_22793.method_1728((class_5348)class_2561.method_43471((String)"mcfriend.mark.hint"), Math.min(360, this.field_22789 - 40));
        int n = строки.size();
        Objects.requireNonNull(this.field_22793);
        int где = сверху - 8 - n * (9 + 1);
        int n2 = this.field_22789 / 2;
        Objects.requireNonNull(this.field_22793);
        холст.method_27534(this.field_22793, this.field_22785, n2, где - 9 - 6, 0xFFFFFF);
        for (class_5481 строка : строки) {
            холст.method_35719(this.field_22793, строка, this.field_22789 / 2, где, 0xC0C0C0);
            Objects.requireNonNull(this.field_22793);
            где += 9 + 1;
        }
    }
}

