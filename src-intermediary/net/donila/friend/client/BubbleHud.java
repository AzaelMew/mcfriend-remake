/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.client;

import java.util.List;
import java.util.Objects;
import net.donila.friend.client.mixin.GuiTexts;
import net.donila.friend.talk.Bubble;
import net.donila.friend.talk.Speaks;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_156;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_5348;
import net.minecraft.class_5481;

@Environment(value=EnvType.CLIENT)
public final class BubbleHud {
    private static Где где = Где.НАД_ИНВЕНТАРЁМ;
    private static final double ДАЛЕКО = 24.0;
    private static final double МИМО = 40.0;
    private static final int НАД_НИЗОМ = 62;
    private static final int ШИРИНА = 220;
    private static final int БЕЛЫЙ = -1;
    private static final int ФОН = Integer.MIN_VALUE;
    private static double поднята;
    private static long поднятаВ;

    private BubbleHud() {
    }

    public static Где где() {
        return где;
    }

    public static void где(Где выбор) {
        где = выбор;
    }

    public static boolean надГоловой() {
        return где != Где.НАД_ИНВЕНТАРЁМ;
    }

    public static void draw(class_332 холст) {
        class_310 игра = class_310.method_1551();
        if (игра.field_1724 == null || игра.field_1687 == null || игра.field_1690.field_1842) {
            return;
        }
        class_1297 говорящий = BubbleHud.найти((class_1657)игра.field_1724);
        if (говорящий == null) {
            return;
        }
        class_327 шрифт = игра.field_1772;
        String текст = ((Speaks)говорящий).bubble().текст();
        List строки = шрифт.method_1728((class_5348)class_2561.method_43470((String)текст), 220);
        if (строки.isEmpty()) {
            return;
        }
        int середина = холст.method_51421() / 2;
        int n = холст.method_51443() - 62;
        int n2 = холст.method_51443();
        Objects.requireNonNull(шрифт);
        int низ = n - (int)Math.round(BubbleHud.подъём(игра, n2, 9));
        for (int i = строки.size() - 1; i >= 0; --i) {
            class_5481 строка = (class_5481)строки.get(i);
            int ширина = шрифт.method_30880(строка);
            int x = середина - ширина / 2;
            int n3 = строки.size() - 1 - i;
            Objects.requireNonNull(шрифт);
            int y = низ - n3 * (9 + 2);
            Objects.requireNonNull(шрифт);
            холст.method_25294(x - 3, y - 2, x + ширина + 3, y + 9, Integer.MIN_VALUE);
            холст.method_51430(шрифт, строка, x, y, -1, true);
        }
    }

    private static double подъём(class_310 игра, int высота, int строка) {
        int строкаДействия;
        int имя;
        double нужно = 0.0;
        int верх = высота - 62 - 2;
        int низПлашки = высота - 62 + строка;
        GuiTexts гуи = (GuiTexts)игра.field_1705;
        if (гуи.mcfriend$таймерИмени() > 0 && !гуи.mcfriend$предметИмени().method_7960() && низПлашки > (имя = высота - 59 + (игра.field_1761 != null && !игра.field_1761.method_2908() ? 14 : 0)) - 3 && верх < имя + строка + 2) {
            нужно = Math.max(нужно, (double)(низПлашки - (имя - 3)));
        }
        if (гуи.mcfriend$таймерСтроки() > 0 && (double)низПлашки - нужно > (double)((строкаДействия = высота - 68 - 4) - 4) && (double)верх - нужно < (double)(строкаДействия + строка + 2)) {
            нужно = низПлашки - (строкаДействия - 4);
        }
        long сейчас = class_156.method_658();
        double шаг = Math.min(1.0, (double)(сейчас - поднятаВ) / 1000.0);
        поднятаВ = сейчас;
        if (Math.abs(нужно - (поднята += (нужно - поднята) * (1.0 - Math.exp(-шаг / 0.08)))) < 0.3) {
            поднята = нужно;
        }
        return поднята;
    }

    private static class_1297 найти(class_1657 игрок) {
        class_1297 лучший = null;
        double ближе = 576.0;
        for (class_1297 рядом : игрок.method_37908().method_8335((class_1297)игрок, игрок.method_5829().method_1014(24.0))) {
            double даль;
            Bubble облако;
            String текст;
            if (!(рядом instanceof Speaks)) continue;
            Speaks говорит = (Speaks)рядом;
            if (!(рядом instanceof class_1309) || (текст = (облако = говорит.bubble()).текст()) == null || текст.isEmpty() || где == Где.НАД_ГОЛОВОЙ && BubbleHud.смотрит(игрок, рядом) || !((даль = игрок.method_5858(рядом)) < ближе)) continue;
            ближе = даль;
            лучший = рядом;
        }
        return лучший;
    }

    private static boolean смотрит(class_1657 игрок, class_1297 кто) {
        class_243 куда = игрок.method_5828(1.0f).method_1029();
        class_243 туда = кто.method_33571().method_1020(игрок.method_33571());
        double длина = туда.method_1033();
        if (длина < 1.0E-4) {
            return true;
        }
        double косинус = куда.method_1026(туда.method_1021(1.0 / длина));
        double угол = Math.toDegrees(Math.acos(Math.max(-1.0, Math.min(1.0, косинус))));
        if (угол > 40.0) {
            return false;
        }
        return игрок.method_6057(кто);
    }

    @Environment(value=EnvType.CLIENT)
    public static enum Где {
        НАД_ГОЛОВОЙ,
        НАД_ИНВЕНТАРЁМ,
        И_ТАМ_И_ТАМ;

    }
}

