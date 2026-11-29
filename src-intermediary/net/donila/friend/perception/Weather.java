/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.perception;

import java.util.HashMap;
import java.util.Locale;
import net.donila.friend.entity.BoryaEntity;
import net.minecraft.class_1937;
import net.minecraft.class_1959;
import net.minecraft.class_2338;
import net.minecraft.class_2397;
import net.minecraft.class_2680;
import net.minecraft.class_2902;

public final class Weather {
    public static volatile class_1959.class_1963 навязано;
    public static final int ДАЛЬ = 32;
    static final int ОСМОТР = 20;
    private Сводка сейчас = Сводка.ЯСНО;
    private Столб вокруг;
    private int доОсмотра;

    public void tick(BoryaEntity who) {
        class_1937 мир = who.method_37908();
        class_2338 ноги = who.method_24515();
        if (--this.доОсмотра <= 0) {
            this.доОсмотра = 20;
            this.вокруг = Weather.ближний(мир, ноги);
        }
        this.сейчас = Weather.оценить(мир, ноги, Weather.голова(who), this.вокруг);
    }

    public Сводка сейчас() {
        return this.сейчас;
    }

    public boolean снаружиДождь() {
        Осадки что = this.сейчас.что();
        Где где = this.сейчас.где();
        return !(что != Осадки.ДОЖДЬ && что != Осадки.ГРОЗА || где != Где.НА_НЁМ && где != Где.УКРЫТ);
    }

    public boolean вУкрытии() {
        return this.снаружиДождь() && this.сейчас.где() == Где.УКРЫТ;
    }

    public boolean вСухомУДождя() {
        Осадки что = this.сейчас.что();
        return this.вУкрытии() || (что == Осадки.ДОЖДЬ || что == Осадки.ГРОЗА) && this.сейчас.где() == Где.РЯДОМ;
    }

    public static class_2338 голова(BoryaEntity who) {
        class_2338 ноги = who.method_24515();
        return class_2338.method_49637((double)ноги.method_10263(), (double)who.method_5829().field_1325, (double)ноги.method_10260());
    }

    public static Сводка оценить(class_1937 мир, class_2338 ноги, class_2338 голова) {
        return Weather.оценить(мир, ноги, голова, Weather.ближний(мир, ноги));
    }

    private static Сводка оценить(class_1937 мир, class_2338 ноги, class_2338 голова, Столб вокруг) {
        class_1959.class_1963 наНём;
        if (!Weather.бываетПогода(мир) || !мир.method_8419()) {
            return Сводка.ЯСНО;
        }
        class_1959.class_1963 наНогах = Weather.падает(мир, ноги);
        class_1959.class_1963 наГолове = Weather.падает(мир, голова);
        class_1959.class_1963 class_19632 = наНогах == class_1959.class_1963.field_9382 || наГолове == class_1959.class_1963.field_9382 ? class_1959.class_1963.field_9382 : (наНём = наНогах != class_1959.class_1963.field_9384 ? наНогах : наГолове);
        if (наНём != class_1959.class_1963.field_9384) {
            return new Сводка(Weather.осадки(мир, наНём), Где.НА_НЁМ, Крыша.НЕТ, 0.0);
        }
        class_2338 верх = мир.method_8598(class_2902.class_2903.field_13197, ноги);
        class_1959.class_1963 тут = верх.method_10264() > ноги.method_10264() ? ((class_1959)мир.method_23753(верх).comp_349()).method_48162(верх) : class_1959.class_1963.field_9384;
        double доВерха = верх.method_10264() - ноги.method_10264();
        if (тут != class_1959.class_1963.field_9384 && (доВерха <= 32.0 || вокруг != null)) {
            return new Сводка(Weather.осадки(мир, тут), Где.УКРЫТ, Weather.крыша(мир, ноги, голова, верх), доВерха);
        }
        if (тут == class_1959.class_1963.field_9384 && вокруг != null) {
            return new Сводка(Weather.осадки(мир, вокруг.осадки()), Где.РЯДОМ, Крыша.НЕТ, вокруг.даль());
        }
        return Сводка.ЯСНО;
    }

    private static boolean бываетПогода(class_1937 мир) {
        return мир.method_8597().comp_642() && !мир.method_8597().comp_643();
    }

    public static class_1959.class_1963 падает(class_1937 мир, class_2338 где) {
        if (!мир.method_8419() || !мир.method_8311(где) || мир.method_8598(class_2902.class_2903.field_13197, где).method_10264() > где.method_10264()) {
            return class_1959.class_1963.field_9384;
        }
        return ((class_1959)мир.method_23753(где).comp_349()).method_48162(где);
    }

    private static Осадки осадки(class_1937 мир, class_1959.class_1963 что) {
        if (что == class_1959.class_1963.field_9383) {
            return Осадки.СНЕГ;
        }
        return мир.method_8546() ? Осадки.ГРОЗА : Осадки.ДОЖДЬ;
    }

    private static Крыша крыша(class_1937 мир, class_2338 ноги, class_2338 голова, class_2338 верх) {
        class_2338.class_2339 где = new class_2338.class_2339();
        for (int y = Math.max(ноги.method_10264() + 1, голова.method_10264()); y < верх.method_10264(); ++y) {
            class_2680 блок = мир.method_8320((class_2338)где.method_10103(ноги.method_10263(), y, ноги.method_10260()));
            if (блок.method_26204() instanceof class_2397) {
                return Крыша.ЛИСТВА;
            }
            if (!блок.method_26227().method_15769()) {
                return Крыша.ВОДА;
            }
            if (!блок.method_51366()) continue;
            return Крыша.КРЫША;
        }
        return Крыша.КРЫША;
    }

    static Столб ближний(class_1937 мир, class_2338 ноги) {
        if (!Weather.бываетПогода(мир) || !мир.method_8419()) {
            return null;
        }
        Столб лучший = null;
        class_2338.class_2339 где = new class_2338.class_2339();
        HashMap<Long, class_1959.class_1963> кусочки = new HashMap<Long, class_1959.class_1963>();
        for (int dx = -32; dx <= 32; ++dx) {
            for (int dz = -32; dz <= 32; ++dz) {
                int y;
                int dy;
                double даль;
                int z;
                int x;
                if (dx * dx + dz * dz > 1024 || !мир.method_8393((x = ноги.method_10263() + dx) >> 4, (z = ноги.method_10260() + dz) >> 4) || (даль = Math.sqrt(dx * dx + dz * dz + (dy = (y = мир.method_8624(class_2902.class_2903.field_13197, x, z)) - ноги.method_10264()) * dy)) > 32.0 || лучший != null && даль >= лучший.даль()) continue;
                где.method_10103(x, y, z);
                class_1959.class_1963 что = кусочки.computeIfAbsent(class_2338.method_10064((int)(x >> 2), (int)(y >> 2), (int)(z >> 2)), к -> ((class_1959)мир.method_16359(x >> 2, y >> 2, z >> 2).comp_349()).method_48162((class_2338)где));
                if (что == class_1959.class_1963.field_9384) continue;
                лучший = new Столб(где.method_10062(), что, даль);
            }
        }
        return лучший;
    }

    public record Сводка(Осадки что, Где где, Крыша чем, double даль) {
        public static final Сводка ЯСНО = new Сводка(Осадки.ЯСНО, Где.НЕТ, Крыша.НЕТ, -1.0);

        public String словами() {
            return switch (this.где.ordinal()) {
                default -> throw new MatchException(null, null);
                case 0 -> this.что.слово;
                case 1 -> this.что.слово + ", " + this.где.слово;
                case 2 -> this.что.слово + ", " + this.где.слово + " " + this.чем.слово;
                case 3 -> String.format(Locale.ROOT, "%s рядом, %.0f бл", this.что.слово, this.даль);
            };
        }

        public boolean тоЖе(Сводка другая) {
            return this.что == другая.что && this.где == другая.где && this.чем == другая.чем;
        }
    }

    record Столб(class_2338 верх, class_1959.class_1963 осадки, double даль) {
    }

    public static enum Осадки {
        ЯСНО("ясно"),
        ДОЖДЬ("дождь"),
        ГРОЗА("гроза"),
        СНЕГ("снег");

        public final String слово;

        private Осадки(String слово) {
            this.слово = слово;
        }
    }

    public static enum Где {
        НЕТ(""),
        НА_НЁМ("льёт на меня"),
        УКРЫТ("в укрытии"),
        РЯДОМ("рядом");

        public final String слово;

        private Где(String слово) {
            this.слово = слово;
        }
    }

    public static enum Крыша {
        НЕТ(""),
        КРЫША("крышей"),
        ЛИСТВА("листвой"),
        ВОДА("водой");

        public final String слово;

        private Крыша(String слово) {
            this.слово = слово;
        }
    }
}

