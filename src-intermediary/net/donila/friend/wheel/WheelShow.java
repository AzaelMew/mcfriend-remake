/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.wheel;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import net.donila.friend.McFriend;
import net.minecraft.class_2540;
import net.minecraft.class_8710;
import net.minecraft.class_9139;

public record WheelShow(String вопрос, List<Ответ> ответы, long кровать) implements class_8710
{
    public static final String ПАПКА = "папка:";
    public static final class_8710.class_9154<WheelShow> TYPE = new class_8710.class_9154(McFriend.id("wheel_show"));
    public static final class_9139<class_2540, WheelShow> CODEC = class_8710.method_56484(WheelShow::write, WheelShow::read);

    public static List<Ответ> вПапке(List<Ответ> все, String папка) {
        ArrayList<Ответ> круг = new ArrayList<Ответ>();
        HashSet<String> уже = new HashSet<String>();
        Object начало = папка.isEmpty() ? "" : папка + "/";
        for (Ответ о : все) {
            int конец;
            String путь;
            if (о.папка().equals(папка)) {
                круг.add(о);
                continue;
            }
            if (!о.папка().startsWith((String)начало) || о.папка().length() <= ((String)начало).length() || !уже.add(путь = (конец = о.папка().indexOf(47, ((String)начало).length())) < 0 ? о.папка() : о.папка().substring(0, конец))) continue;
            круг.add(new Ответ(ПАПКА + путь, путь.substring(((String)начало).length()), true, "", папка));
        }
        return круг;
    }

    public static String имяПапки(String папка) {
        return папка.substring(папка.lastIndexOf(47) + 1);
    }

    public static String выше(String папка) {
        int i = папка.lastIndexOf(47);
        return i < 0 ? "" : папка.substring(0, i);
    }

    public class_8710.class_9154<? extends class_8710> method_56479() {
        return TYPE;
    }

    private void write(class_2540 buf) {
        buf.method_10814(this.вопрос);
        buf.method_10804(this.ответы.size());
        for (Ответ о : this.ответы) {
            buf.method_10814(о.id());
            buf.method_10814(о.текст());
            buf.method_52964(о.можно());
            buf.method_10814(о.почему());
            buf.method_10814(о.папка());
        }
        buf.method_52974(this.кровать);
    }

    private static WheelShow read(class_2540 buf) {
        String вопрос = buf.method_19772();
        int n = buf.method_10816();
        ArrayList<Ответ> ответы = new ArrayList<Ответ>(n);
        for (int i = 0; i < n; ++i) {
            ответы.add(new Ответ(buf.method_19772(), buf.method_19772(), buf.readBoolean(), buf.method_19772(), buf.method_19772()));
        }
        return new WheelShow(вопрос, ответы, buf.readLong());
    }

    public record Ответ(String id, String текст, boolean можно, String почему, String папка) {
        public Ответ(String id, String текст, boolean можно, String почему) {
            this(id, текст, можно, почему, "");
        }

        public boolean папкаЛи() {
            return this.id.startsWith(WheelShow.ПАПКА);
        }

        public String открывает() {
            return this.id.substring(WheelShow.ПАПКА.length());
        }
    }
}

