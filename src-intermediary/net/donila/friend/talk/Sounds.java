/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.talk;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.donila.friend.McFriend;
import net.donila.friend.task.Постройки;
import net.minecraft.class_1297;
import net.minecraft.class_2378;
import net.minecraft.class_2960;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_7923;

public final class Sounds {
    private static final Map<String, List<class_3414>> ГОЛОСА = new LinkedHashMap<String, List<class_3414>>();
    private static final Map<String, Integer> ПРОШЛЫЙ = new LinkedHashMap<String, Integer>();
    private static final Map<String, String> ПОКА = Map.of("злой", "ворчит");
    public static final String УРОН = "урон";
    public static final String МУРЧИТ = "мурчит";

    private Sounds() {
    }

    public static void register() {
        Sounds.завести("спокойно", "calm", 6);
        Sounds.завести("радость", "joy", 0);
        Sounds.завести("испуг", "fear", 0);
        Sounds.завести("вопрос", "ask", 0);
        Sounds.завести("ворчит", "mad", 5);
        Sounds.завести("злой", "angry", 0);
    }

    private static String какое(String настроение) {
        if (Sounds.есть(настроение)) {
            return настроение;
        }
        String замена = ПОКА.get(настроение);
        return замена != null && Sounds.есть(замена) ? замена : "спокойно";
    }

    private static boolean есть(String настроение) {
        return ГОЛОСА.containsKey(настроение) && !ГОЛОСА.get(настроение).isEmpty();
    }

    public static void ай(class_1297 who) {
        who.method_37908().method_43129(null, who, class_3417.field_14867, class_3419.field_15254, Постройки.тише(who), 1.0f);
    }

    public static void голосом(class_1297 who, String настроение) {
        if (УРОН.equals(настроение)) {
            Sounds.ай(who);
            return;
        }
        List<class_3414> голоса = ГОЛОСА.get(Sounds.какое(настроение));
        if (голоса == null || голоса.isEmpty()) {
            return;
        }
        who.method_37908().method_43129(null, who, голоса.get(who.method_59922().method_43048(голоса.size())), class_3419.field_15254, Постройки.тише(who), 1.0f);
    }

    public static boolean знаю(String настроение) {
        return УРОН.equals(настроение) || ГОЛОСА.containsKey(настроение);
    }

    private static void завести(String настроение, String файл, int сколько) {
        ArrayList<class_3414> голоса = new ArrayList<class_3414>();
        for (int номер = 1; номер <= сколько; ++номер) {
            class_2960 имя = McFriend.id(файл + номер);
            голоса.add((class_3414)class_2378.method_10230((class_2378)class_7923.field_41172, (class_2960)имя, (Object)class_3414.method_47908((class_2960)имя)));
        }
        ГОЛОСА.put(настроение, голоса);
    }

    public static void мяу(class_1297 who, String настроение) {
        float громкость = Постройки.тише(who);
        if (УРОН.equals(настроение)) {
            who.method_37908().method_55116(who, class_3417.field_14867, class_3419.field_15254, громкость, 1.0f);
            return;
        }
        if (МУРЧИТ.equals(настроение)) {
            who.method_37908().method_55116(who, class_3417.field_14741, class_3419.field_15254, громкость, 1.0f);
            return;
        }
        String какое = Sounds.какое(настроение);
        List<class_3414> голоса = ГОЛОСА.get(какое);
        if (голоса == null || голоса.isEmpty()) {
            return;
        }
        who.method_37908().method_55116(who, Sounds.выбрать(какое, голоса), class_3419.field_15254, громкость, 1.0f);
    }

    private static class_3414 выбрать(String настроение, List<class_3414> голоса) {
        if (голоса.size() == 1) {
            return голоса.get(0);
        }
        Integer прошлый = ПРОШЛЫЙ.get(настроение);
        int взят = (int)(Math.random() * (double)(голоса.size() - (прошлый == null ? 0 : 1)));
        if (прошлый != null && взят >= прошлый) {
            ++взят;
        }
        ПРОШЛЫЙ.put(настроение, взят);
        return голоса.get(взят);
    }
}

