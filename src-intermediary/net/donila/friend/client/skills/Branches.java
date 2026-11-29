/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.client.skills;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import net.donila.friend.McFriend;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1935;
import net.minecraft.class_2960;

@Environment(value=EnvType.CLIENT)
final class Branches {
    static final Set<String> ЗАБАГОВАНЫ;
    static final String ЗАБАГОВАНО = "Пока очень забаговано";
    static final int ЗАБАГОВАНО_ЦВЕТ = 0xFF5555;
    private static final String[] МАТЕРИАЛ;
    private static final String[] ЧЕМ;
    private static final class_1792[][] ИНСТРУМЕНТЫ;
    static final Ветка БОРЯ;

    private Branches() {
    }

    static {
        int[][] пустые;
        ЗАБАГОВАНЫ = Set.of("шахта", "добыча");
        МАТЕРИАЛ = new String[]{"Деревянные", "Каменные и золотые", "Железные", "Алмазные", "Незеритовые"};
        ЧЕМ = new String[]{"деревянными", "каменными и золотыми", "железными", "алмазными", "незеритовыми"};
        ИНСТРУМЕНТЫ = new class_1792[][]{{class_1802.field_8406, class_1802.field_8876, class_1802.field_8167}, {class_1802.field_8062, class_1802.field_8776, class_1802.field_8431}, {class_1802.field_8475, class_1802.field_8699, class_1802.field_8609}, {class_1802.field_8556, class_1802.field_8250, class_1802.field_8527}, {class_1802.field_22025, class_1802.field_22023, class_1802.field_22026}};
        ArrayList<Узел> узлы = new ArrayList<Узел>();
        for (int i = 0; i < 5; ++i) {
            class_1792[] и = ИНСТРУМЕНТЫ[i];
            узлы.add(new Узел("и" + (i + 1), 0, i + 1, Вид.МОЖНО, new class_1799((class_1935)и[0]), -1.0f, -2.0f, -11.0f, 13.0f, List.of(new Веер(new class_1799((class_1935)и[1]), -38.0f), new Веер(new class_1799((class_1935)и[2]), 38.0f)), true, Знак.НИЧЕГО, МАТЕРИАЛ[i] + " инструменты", "Работает " + ЧЕМ[i] + " инструментами."));
        }
        узлы.add(new Узел("бой", 1, 1, Вид.МОЖНО, new class_1799((class_1935)class_1802.field_8371), -1.0f, -2.0f, -11.0f, 13.0f, List.of(), true, Знак.НИЧЕГО, "Бой", "Учится драться. Открывает ветку боя."));
        узлы.add(new Узел("шахта", 1, 2, Вид.МОЖНО, new class_1799((class_1935)class_1802.field_16539), -1.0f, -2.0f, -11.0f, 13.0f, List.of(), true, Знак.НИЧЕГО, "Шахта", "Ходит с тобой в шахту."));
        узлы.add(new Узел("добыча", 1, 4, Вид.МОЖНО, new class_1799((class_1935)class_1802.field_8465), -1.0f, -2.0f, -11.0f, 13.0f, List.of(), true, Знак.НИЧЕГО, "Добыча", "Сам делает себе вещи."));
        for (int[] п : пустые = new int[][]{{1, 5}, {2, 1}, {2, 3}, {2, 5}, {3, 2}, {3, 3}, {3, 5}}) {
            узлы.add(new Узел("?" + п[0] + п[1], п[0], п[1], Вид.ПУСТО, class_1799.field_8037, 0.0f, 0.0f, 0.0f, 0.0f, List.of(), true, Знак.НИЧЕГО, "", ""));
        }
        БОРЯ = new Ветка("borya", "Боря", McFriend.id("textures/gui/skills/branch_borya.png"), List.copyOf(узлы), List.of("Инструменты", "Ловкость", "Выносливость", "Мешок"), Set.of());
    }

    @Environment(value=EnvType.CLIENT)
    record Узел(String id, int ряд, int ст, Вид вид, class_1799 значок, float sx, float sy, float рукX, float рукY, List<Веер> веер, boolean место, Знак знак, String имя, String что) {
    }

    @Environment(value=EnvType.CLIENT)
    static enum Вид {
        ЕСТЬ,
        МОЖНО,
        ПУСТО;

    }

    @Environment(value=EnvType.CLIENT)
    record Веер(class_1799 что, float угол) {
    }

    @Environment(value=EnvType.CLIENT)
    static enum Знак {
        НИЧЕГО,
        КРИТ,
        ВЗМАХ;

    }

    @Environment(value=EnvType.CLIENT)
    record Ветка(String id, String название, class_2960 окно, List<Узел> узлы, List<String> ряды, Set<Integer> безСвязей) {
    }
}

