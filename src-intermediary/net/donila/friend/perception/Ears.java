/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.perception;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.function.Predicate;
import net.minecraft.class_1297;
import net.minecraft.class_1538;
import net.minecraft.class_1541;
import net.minecraft.class_1548;
import net.minecraft.class_1701;
import net.minecraft.class_1937;
import net.minecraft.class_243;
import net.minecraft.class_3218;
import net.minecraft.class_5321;
import net.minecraft.class_5709;
import net.minecraft.class_5712;
import net.minecraft.class_5714;
import net.minecraft.class_5716;
import net.minecraft.class_6880;

public final class Ears
implements class_5714 {
    public static final int СЛЫШНО = 16;
    private static final int ПОМНИТ = 100;
    private static final int НЕ_БОЛЬШЕ = 32;
    private final class_5716 где;
    private final ArrayDeque<Звук> звуки = new ArrayDeque();
    private static final List<class_6880.class_6883<class_5712>> СЛУШАЕМ = List.of(class_5712.field_28178, class_5712.field_28727, class_5712.field_28165, class_5712.field_28164, class_5712.field_28176, class_5712.field_28168, class_5712.field_28735);
    public static final int МОЛНИЮ_СЛЫШНО = 48;
    public static final int ВЗРЫВ_СЛЫШНО = 25;
    private final List<class_1297> вотВот = new ArrayList<class_1297>();
    private final LinkedHashSet<Integer> молнии = new LinkedHashSet();

    public Ears(class_1297 who) {
        this.где = new class_5709(who, 1.0f);
    }

    public class_5716 method_32946() {
        return this.где;
    }

    public int method_32948() {
        return 16;
    }

    private static boolean слушаем(class_6880<class_5712> что) {
        for (class_6880.class_6883<class_5712> какой : СЛУШАЕМ) {
            if (!что.method_40225(какой.method_40237())) continue;
            return true;
        }
        return false;
    }

    public void взрывы(class_1297 who) {
        class_1937 class_19372 = who.method_37908();
        if (!(class_19372 instanceof class_3218)) {
            return;
        }
        class_3218 мир = (class_3218)class_19372;
        long сейчас = мир.method_8510();
        for (class_1297 был : this.вотВот) {
            class_243 где;
            if (был.method_35049() != class_1297.class_5529.field_26999 || this.есть(сейчас, arg_0 -> Ears.lambda$взрывы$0(сейчас, где = был.method_19538(), arg_0))) continue;
            this.запомнить(new Звук((class_6880<class_5712>)class_5712.field_28178, где, был, сейчас));
        }
        this.вотВот.clear();
        this.вотВот.addAll(мир.method_8333(who, who.method_5829().method_1014(25.0), кто -> кто.method_5739(who) <= 25.0f && Ears.рванёт(кто)));
    }

    private static boolean рванёт(class_1297 кто) {
        class_1701 вагонетка;
        if (!кто.method_5805()) {
            return false;
        }
        if (кто instanceof class_1541) {
            class_1541 динамит = (class_1541)кто;
            return динамит.method_6969() <= 2;
        }
        if (кто instanceof class_1548) {
            class_1548 крипер = (class_1548)кто;
            return крипер.method_7003(1.0f) >= 1.0f;
        }
        return кто instanceof class_1701 && (вагонетка = (class_1701)кто).method_7578() && вагонетка.method_7577() <= 2;
    }

    public void небо(class_1297 who) {
        class_1937 class_19372 = who.method_37908();
        if (!(class_19372 instanceof class_3218)) {
            return;
        }
        class_3218 мир = (class_3218)class_19372;
        List удары = мир.method_8390(class_1538.class, who.method_5829().method_1014(48.0), удар -> удар.method_5805() && удар.method_5739(who) <= 48.0f);
        for (class_1538 удар2 : удары) {
            if (!this.молнии.add(удар2.method_5628())) continue;
            while (this.молнии.size() > 16) {
                Iterator и = this.молнии.iterator();
                и.next();
                и.remove();
            }
            this.запомнить(new Звук((class_6880<class_5712>)class_5712.field_28152, удар2.method_19538(), (class_1297)удар2, мир.method_8510()));
        }
    }

    public boolean method_32947(class_3218 мир, class_6880<class_5712> что, class_5712.class_7397 откуда, class_243 где) {
        if (!Ears.слушаем(что)) {
            return false;
        }
        this.запомнить(new Звук(что, где, откуда.comp_713(), мир.method_8510()));
        return true;
    }

    private void запомнить(Звук з) {
        this.забыть(з.когда());
        this.звуки.addLast(з);
        while (this.звуки.size() > 32) {
            this.звуки.removeFirst();
        }
    }

    public boolean есть(long сейчас, Predicate<Звук> какой) {
        this.забыть(сейчас);
        for (Звук з : this.звуки) {
            if (!какой.test(з)) continue;
            return true;
        }
        return false;
    }

    public Звук найти(long сейчас, Predicate<Звук> какой) {
        this.забыть(сейчас);
        for (Звук з : this.звуки) {
            if (!какой.test(з)) continue;
            return з;
        }
        return null;
    }

    public Звук взять(long сейчас, Predicate<Звук> какой) {
        this.забыть(сейчас);
        Iterator<Звук> и = this.звуки.iterator();
        while (и.hasNext()) {
            Звук з = и.next();
            if (!какой.test(з)) continue;
            и.remove();
            return з;
        }
        return null;
    }

    private void забыть(long сейчас) {
        while (!this.звуки.isEmpty() && сейчас - this.звуки.peekFirst().когда() > 100L) {
            this.звуки.removeFirst();
        }
    }

    public static String словами(class_6880<class_5712> что) {
        return что.method_40230().map(class_5321::method_29177).map(Object::toString).orElse("?");
    }

    private static /* synthetic */ boolean lambda$взрывы$0(long сейчас, class_243 где, Звук з) {
        return з.это((class_6880.class_6883<class_5712>)class_5712.field_28178) && сейчас - з.когда() <= 2L && з.где().method_1022(где) < 4.0;
    }

    public record Звук(class_6880<class_5712> что, class_243 где, class_1297 кто, long когда) {
        public boolean это(class_6880.class_6883<class_5712> какой) {
            return this.что.method_40225(какой.method_40237());
        }
    }
}

