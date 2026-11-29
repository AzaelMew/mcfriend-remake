/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.client;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import net.donila.friend.talk.Bubble;
import net.donila.friend.talk.Sounds;
import net.donila.friend.talk.Speaks;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1297;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_5348;
import net.minecraft.class_5481;
import net.minecraft.class_898;

@Environment(value=EnvType.CLIENT)
public final class Bubbles {
    private static final float ВЫШЕ = 0.5f;
    private static final double ДАЛЕКО = 24.0;
    private static final double СЛЫШНО = 32.0;
    private static final int ШИРИНА = 140;
    private static final int СТРОК = 3;
    private static final int ФОН = Integer.MIN_VALUE;
    private static final int БЕЛЫЙ = -1;
    private static final int ПУСТО = 0;
    private static final int ЯРКО = 0xF000F0;
    private static final Map<Integer, Integer> СКАЗАННОЕ = new HashMap<Integer, Integer>();

    private Bubbles() {
    }

    public static void draw(class_1297 who, class_4587 pose, class_4597 buffers, int light) {
        Speaks говорящий;
        block8: {
            block7: {
                if (!(who instanceof Speaks)) break block7;
                говорящий = (Speaks)who;
                if (!who.method_5767()) break block8;
            }
            return;
        }
        Bubble облако = говорящий.bubble();
        String текст = облако.текст();
        if (текст == null || текст.isEmpty()) {
            return;
        }
        class_310 игра = class_310.method_1551();
        class_898 рисует = игра.method_1561();
        if (рисует.method_23168(who) > 576.0) {
            return;
        }
        class_327 шрифт = игра.field_1772;
        List строки = шрифт.method_1728((class_5348)class_2561.method_43470((String)текст), 140);
        if (строки.isEmpty()) {
            return;
        }
        int всего = Math.min(3, строки.size());
        pose.method_22903();
        pose.method_46416(0.0f, who.method_17682() + 0.5f, 0.0f);
        pose.method_22907(рисует.method_24197());
        pose.method_22905(0.025f, -0.025f, 0.025f);
        Objects.requireNonNull(шрифт);
        int высота = всего * 9;
        for (int i = 0; i < всего; ++i) {
            class_5481 строка = (class_5481)строки.get(i);
            float слева = (float)(-шрифт.method_30880(строка)) / 2.0f;
            Objects.requireNonNull(шрифт);
            float сверху = i * 9 - высота;
            шрифт.method_22942(строка, слева, сверху, 0, false, pose.method_23760().method_23761(), buffers, class_327.class_6415.field_33993, Integer.MIN_VALUE, 0xF000F0);
            шрифт.method_22942(строка, слева, сверху, -1, true, pose.method_23760().method_23761(), buffers, class_327.class_6415.field_33993, 0, 0xF000F0);
        }
        pose.method_22909();
    }

    public static void слушать(class_310 игра) {
        if (игра.field_1724 == null || игра.field_1687 == null) {
            return;
        }
        for (class_1297 рядом : игра.field_1687.method_18112()) {
            if (!(рядом instanceof Speaks)) continue;
            Speaks говорит = (Speaks)рядом;
            if (рядом.method_5858((class_1297)игра.field_1724) > 1024.0) continue;
            Bubble облако = говорит.bubble();
            int номер = облако.номер();
            Integer было = СКАЗАННОЕ.put(рядом.method_5628(), номер);
            if (было == null || было == номер || облако.текст().isEmpty() && !"мурчит".equals(облако.настроение())) continue;
            Sounds.мяу(рядом, облако.настроение());
        }
    }
}

