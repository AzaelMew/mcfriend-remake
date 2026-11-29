/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.wood;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import net.donila.friend.wood.Axes;
import net.donila.friend.wood.Trees;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerWorldEvents;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.minecraft.class_1747;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_18;
import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2487;
import net.minecraft.class_2499;
import net.minecraft.class_2519;
import net.minecraft.class_2520;
import net.minecraft.class_2960;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3489;
import net.minecraft.class_7225;
import net.minecraft.class_7923;

public final class Chops {
    static final int ПОМНИТ = 5;
    public static final long ПЕРЕРЫВ = 600L;
    private static volatile Помнит сейчас = new Помнит();

    private Chops() {
    }

    public static void register() {
        ServerWorldEvents.LOAD.register((сервер, мир) -> {
            if (мир.method_27983() == class_1937.field_25179) {
                сейчас = Помнит.of(мир);
            }
        });
        ServerLifecycleEvents.SERVER_STOPPED.register(сервер -> {
            сейчас = new Помнит();
        });
        PlayerBlockBreakEvents.AFTER.register((мир, игрок, где, что, блок) -> {
            class_3218 сервер;
            class_3222 кто;
            block5: {
                block4: {
                    if (!(игрок instanceof class_3222)) break block4;
                    кто = (class_3222)игрок;
                    if (!(мир instanceof class_3218)) break block4;
                    сервер = (class_3218)мир;
                    if (Trees.бревно(что)) break block5;
                }
                return;
            }
            if (!Chops.листваРядом(сервер, где)) {
                return;
            }
            Помнит.of(сервер).рубка(кто.method_5667(), new Рубка(сервер.method_8510(), где.method_10062(), что.method_26204(), Axes.ступень(кто.method_6047())));
        });
    }

    static boolean листваРядом(class_3218 мир, class_2338 где) {
        for (class_2338 p : class_2338.method_10097((class_2338)где.method_10069(-2, -1, -2), (class_2338)где.method_10069(2, 3, 2))) {
            if (!Trees.живаяЛиства(мир.method_8320(p))) continue;
            return true;
        }
        return false;
    }

    public static Set<class_2248> породы(class_3218 мир, UUID кто) {
        Object object;
        LinkedHashSet<class_2248> породы = new LinkedHashSet<class_2248>(Помнит.of(мир).породы(кто));
        if (кто != null && (object = мир.method_18470(кто)) instanceof class_3222) {
            class_3222 игрок = (class_3222)object;
            for (class_1799 s : игрок.method_31548().field_7547) {
                class_1792 class_17922;
                if (!s.method_31573(class_3489.field_15539) || !((class_17922 = s.method_7909()) instanceof class_1747)) continue;
                class_1747 б = (class_1747)class_17922;
                породы.add(б.method_7711());
            }
        }
        return породы;
    }

    public static long серия(UUID кто) {
        return сейчас.серия(кто);
    }

    public static void забыть(UUID кто) {
        сейчас.забыть(кто);
    }

    public static void рубил(class_3222 кто, class_2338 где, class_2248 порода, int топор) {
        Помнит.of(кто.method_51469()).рубка(кто.method_5667(), new Рубка(кто.method_51469().method_8510(), где.method_10062(), порода, топор));
    }

    public static Рубка последняя(UUID кто) {
        return сейчас.последняя(кто);
    }

    public static final class Помнит
    extends class_18 {
        static final class_18.class_8645<Помнит> FACTORY = new class_18.class_8645(Помнит::new, Помнит::load, null);
        static final String ИМЯ = "mcfriend_chops";
        private final Map<UUID, Deque<class_2960>> породы = new HashMap<UUID, Deque<class_2960>>();
        private final Map<UUID, Deque<Рубка>> рубки = new HashMap<UUID, Deque<Рубка>>();
        private final Map<UUID, Long> серии = new HashMap<UUID, Long>();
        static final String РУБКИ = "рубки";
        static final String СЕРИИ = "серии";

        public static Помнит of(class_3218 мир) {
            return (Помнит)мир.method_8503().method_30002().method_17983().method_17924(FACTORY, ИМЯ);
        }

        void рубка(UUID кто, Рубка р) {
            Deque мои = this.рубки.computeIfAbsent(кто, к -> new ArrayDeque());
            if (мои.isEmpty() || р.когда() - ((Рубка)мои.peekFirst()).когда() > 600L) {
                this.серии.put(кто, р.когда());
            }
            мои.addFirst(р);
            while (мои.size() > 40) {
                мои.removeLast();
            }
            this.срубил(кто, р.порода());
            this.method_80();
        }

        Рубка последняя(UUID кто) {
            Deque<Рубка> мои = this.рубки.get(кто);
            return мои == null || мои.isEmpty() ? null : мои.peekFirst();
        }

        long серия(UUID кто) {
            return this.серии.getOrDefault(кто, -1L);
        }

        void забыть(UUID кто) {
            boolean было = this.рубки.remove(кто) != null;
            if (было |= this.серии.remove(кто) != null) {
                this.method_80();
            }
        }

        void срубил(UUID кто, class_2248 порода) {
            Deque мои;
            class_2960 имя = class_7923.field_41175.method_10221((Object)порода);
            if (имя.equals((мои = this.породы.computeIfAbsent(кто, к -> new ArrayDeque())).peekFirst())) {
                return;
            }
            мои.remove(имя);
            мои.addFirst(имя);
            while (мои.size() > 5) {
                мои.removeLast();
            }
            this.method_80();
        }

        public List<class_2248> породы(UUID кто) {
            ArrayList<class_2248> всё = new ArrayList<class_2248>();
            for (class_2960 имя : (Deque)this.породы.getOrDefault(кто, new ArrayDeque())) {
                class_7923.field_41175.method_17966(имя).ifPresent(всё::add);
            }
            return всё;
        }

        public class_2487 method_75(class_2487 tag, class_7225.class_7874 registries) {
            for (Map.Entry<UUID, Deque<class_2960>> entry : this.породы.entrySet()) {
                class_2499 class_24992 = new class_2499();
                for (class_2960 имя : entry.getValue()) {
                    class_24992.add((Object)class_2519.method_23256((String)имя.toString()));
                }
                tag.method_10566(entry.getKey().toString(), (class_2520)class_24992);
            }
            class_2487 рубки = new class_2487();
            for (Map.Entry<UUID, Deque<Рубка>> entry : this.рубки.entrySet()) {
                class_2499 список = new class_2499();
                for (Рубка р : entry.getValue()) {
                    class_2487 одна = new class_2487();
                    одна.method_10544("когда", р.когда());
                    одна.method_10544("где", р.где().method_10063());
                    одна.method_10582("порода", class_7923.field_41175.method_10221((Object)р.порода()).toString());
                    одна.method_10569("топор", р.топор());
                    список.add((Object)одна);
                }
                рубки.method_10566(entry.getKey().toString(), (class_2520)список);
            }
            tag.method_10566(РУБКИ, (class_2520)рубки);
            class_2487 class_24872 = new class_2487();
            this.серии.forEach((кто, с) -> серии.method_10544(кто.toString(), с.longValue()));
            tag.method_10566(СЕРИИ, (class_2520)class_24872);
            return tag;
        }

        public static Помнит load(class_2487 tag, class_7225.class_7874 registries) {
            class_2960 имя;
            Помнит п = new Помнит();
            class_2487 рубки = tag.method_10562(РУБКИ);
            for (String кто : рубки.method_10541()) {
                try {
                    ArrayDeque<Рубка> мои = new ArrayDeque<Рубка>();
                    for (class_2520 т : рубки.method_10554(кто, 10)) {
                        class_2487 одна = (class_2487)т;
                        имя = class_2960.method_12829((String)одна.method_10558("порода"));
                        class_2248 порода = имя == null ? null : (class_2248)class_7923.field_41175.method_17966(имя).orElse(null);
                        if (порода == null) continue;
                        мои.addLast(new Рубка(одна.method_10537("когда"), class_2338.method_10092((long)одна.method_10537("где")), порода, одна.method_10550("топор")));
                    }
                    п.рубки.put(UUID.fromString(кто), мои);
                }
                catch (IllegalArgumentException мои) {}
            }
            class_2487 серии = tag.method_10562(СЕРИИ);
            for (String кто : серии.method_10541()) {
                try {
                    п.серии.put(UUID.fromString(кто), серии.method_10537(кто));
                }
                catch (IllegalArgumentException illegalArgumentException) {}
            }
            for (String кто : tag.method_10541()) {
                try {
                    ArrayDeque<class_2960> мои = new ArrayDeque<class_2960>();
                    for (class_2520 т : tag.method_10554(кто, 8)) {
                        имя = class_2960.method_12829((String)т.method_10714());
                        if (имя == null) continue;
                        мои.addLast(имя);
                    }
                    п.породы.put(UUID.fromString(кто), мои);
                }
                catch (IllegalArgumentException illegalArgumentException) {}
            }
            return п;
        }
    }

    public record Рубка(long когда, class_2338 где, class_2248 порода, int топор) {
    }
}

