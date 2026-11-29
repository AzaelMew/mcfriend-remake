/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.home;

import java.util.List;
import net.donila.friend.entity.BoryaEntity;
import net.donila.friend.task.Sleep;
import net.minecraft.class_1309;
import net.minecraft.class_2561;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_5250;
import net.minecraft.class_5575;

public final class NightSkip {
    static final int НАДПИСЬ_КАЖДЫЕ = 20;
    public static final String ИДЁТ = "mcfriend.sleep.borya_going";
    public static final String ЗАСЫПАЕТ = "mcfriend.sleep.borya_falling_asleep";
    public static final String ЗЛИТСЯ = "mcfriend.sleep.borya_angry";
    public static final String НЕ_НАШЁЛ = "mcfriend.sleep.borya_no_bed";
    public static volatile String надпись;
    public static volatile long надписьКогда;

    private NightSkip() {
    }

    public static boolean можно(class_3218 мир) {
        List бори = мир.method_18198(class_5575.method_31795(BoryaEntity.class), class_1309::method_5805);
        if (бори.isEmpty()) {
            return true;
        }
        boolean спятВсе = true;
        for (BoryaEntity боря : бори) {
            if (Sleep.спитДолго(боря) || боря.вОбмороке()) continue;
            спятВсе = false;
        }
        if (спятВсе) {
            return true;
        }
        if (мир.method_8510() % 20L == 0L) {
            boolean ненашёл = false;
            boolean идёт = false;
            boolean злится = false;
            for (BoryaEntity боря : бори) {
                if (Sleep.спитДолго(боря) || боря.method_6113() || боря.вОбмороке()) continue;
                if (мир.method_8510() < боря.обиделсяДо()) {
                    злится = true;
                    continue;
                }
                боря.кровать().проверить(боря);
                if (Sleep.идётСпать(боря)) {
                    идёт = true;
                    continue;
                }
                ненашёл = true;
            }
            String ключ = злится ? ЗЛИТСЯ : (ненашёл ? НЕ_НАШЁЛ : (идёт ? ИДЁТ : ЗАСЫПАЕТ));
            class_5250 текст = class_2561.method_43471((String)ключ);
            for (class_3222 игрок : мир.method_18456()) {
                if (!игрок.method_6113()) continue;
                игрок.method_7353((class_2561)текст, true);
            }
            надпись = ключ;
            надписьКогда = мир.method_8510();
        }
        return false;
    }

    static {
        надписьКогда = -1L;
    }
}

