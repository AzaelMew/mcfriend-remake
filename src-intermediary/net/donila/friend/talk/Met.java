/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.talk;

import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import net.minecraft.class_2487;
import net.minecraft.class_2499;
import net.minecraft.class_2519;
import net.minecraft.class_2520;
import net.minecraft.class_2960;

public final class Met {
    private final Map<class_2960, Integer> сколько = new LinkedHashMap<class_2960, Integer>();
    private final Set<String> сказаноРаз = new HashSet<String>();
    private final Map<class_2960, Set<String>> колода = new LinkedHashMap<class_2960, Set<String>>();
    private final Map<class_2960, String> прошлая = new LinkedHashMap<class_2960, String>();
    private boolean молчит;

    public Set<String> колода(class_2960 вид) {
        return this.колода.computeIfAbsent(вид, любой -> new HashSet());
    }

    public String прошлая(class_2960 вид) {
        return this.прошлая.get(вид);
    }

    public void молчит(boolean да) {
        this.молчит = да;
    }

    public void прошлая(class_2960 вид, String текст) {
        if (this.молчит) {
            return;
        }
        this.прошлая.put(вид, текст);
    }

    public int встреч(class_2960 вид) {
        return this.сколько.getOrDefault(вид, 0);
    }

    public void встретил(class_2960 вид) {
        if (this.молчит) {
            return;
        }
        this.сколько.merge(вид, 1, Integer::sum);
    }

    public boolean сказанаРаз(class_2960 вид, String текст) {
        return this.сказаноРаз.contains(Met.ключ(вид, текст));
    }

    public void сказалРаз(class_2960 вид, String текст) {
        if (this.молчит) {
            return;
        }
        this.сказаноРаз.add(Met.ключ(вид, текст));
    }

    public void забыть(class_2960 вид) {
        this.сколько.remove(вид);
        this.сказаноРаз.removeIf(к -> к.startsWith(String.valueOf(вид) + "|"));
        this.колода.remove(вид);
        this.прошлая.remove(вид);
    }

    public Map<class_2960, Integer> снимок() {
        return new LinkedHashMap<class_2960, Integer>(this.сколько);
    }

    private static String ключ(class_2960 вид, String текст) {
        return String.valueOf(вид) + "|" + текст;
    }

    public void save(class_2487 tag) {
        class_2487 встречи = new class_2487();
        for (Map.Entry<class_2960, Integer> entry : this.сколько.entrySet()) {
            встречи.method_10569(entry.getKey().toString(), entry.getValue().intValue());
        }
        class_2499 раз = new class_2499();
        for (String string : this.сказаноРаз) {
            раз.add((Object)class_2519.method_23256((String)string));
        }
        class_2487 class_24872 = new class_2487();
        for (Map.Entry<class_2960, Set<String>> entry : this.колода.entrySet()) {
            class_2499 class_24992 = new class_2499();
            for (String текст : entry.getValue()) {
                class_24992.add((Object)class_2519.method_23256((String)текст));
            }
            class_24872.method_10566(entry.getKey().toString(), (class_2520)class_24992);
        }
        class_2487 class_24873 = new class_2487();
        for (Map.Entry<class_2960, String> entry : this.прошлая.entrySet()) {
            class_24873.method_10582(entry.getKey().toString(), entry.getValue());
        }
        class_2487 class_24874 = new class_2487();
        class_24874.method_10566("сколько", (class_2520)встречи);
        class_24874.method_10566("один раз", (class_2520)раз);
        class_24874.method_10566("колода", (class_2520)class_24872);
        class_24874.method_10566("прошлая", (class_2520)class_24873);
        tag.method_10566("Встречи", (class_2520)class_24874);
    }

    public void load(class_2487 tag) {
        this.сколько.clear();
        this.сказаноРаз.clear();
        this.колода.clear();
        this.прошлая.clear();
        if (!tag.method_10545("Встречи")) {
            return;
        }
        class_2487 всё = tag.method_10562("Встречи");
        class_2487 встречи = всё.method_10562("сколько");
        for (String вид : встречи.method_10541()) {
            class_2960 кто = class_2960.method_12829((String)вид);
            if (кто == null) continue;
            this.сколько.put(кто, встречи.method_10550(вид));
        }
        class_2499 раз = всё.method_10554("один раз", 8);
        for (int i = 0; i < раз.size(); ++i) {
            this.сказаноРаз.add(раз.method_10608(i));
        }
        class_2487 колоды = всё.method_10562("колода");
        for (String вид : колоды.method_10541()) {
            class_2960 кто = class_2960.method_12829((String)вид);
            if (кто == null) continue;
            class_2499 сказано = колоды.method_10554(вид, 8);
            for (int i = 0; i < сказано.size(); ++i) {
                this.колода(кто).add(сказано.method_10608(i));
            }
        }
        class_2487 последние = всё.method_10562("прошлая");
        for (String вид : последние.method_10541()) {
            class_2960 кто = class_2960.method_12829((String)вид);
            if (кто == null) continue;
            this.прошлая.put(кто, последние.method_10558(вид));
        }
    }
}

