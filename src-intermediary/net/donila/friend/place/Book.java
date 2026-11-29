/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.place;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.function.Predicate;
import net.minecraft.class_18;
import net.minecraft.class_2338;
import net.minecraft.class_2382;
import net.minecraft.class_2487;
import net.minecraft.class_2499;
import net.minecraft.class_2520;
import net.minecraft.class_3218;
import net.minecraft.class_4284;
import net.minecraft.class_7225;

public final class Book
extends class_18 {
    private static final String FILE = "mcfriend_места";
    private static final class_18.class_8645<Book> FACTORY = new class_18.class_8645(Book::new, (tag, lookup) -> {
        Book book = new Book();
        book.load((class_2487)tag);
        return book;
    }, class_4284.field_45079);
    public static final long FRESH = 6000L;
    public static final int LIMIT = 2000;
    private final Map<class_2338, Note> notes = new HashMap<class_2338, Note>();
    private long tidied = Long.MIN_VALUE;
    private static final long TIDY_EVERY = 20L;

    public static Book of(class_3218 level) {
        return (Book)level.method_17983().method_17924(FACTORY, FILE);
    }

    public class_2487 method_75(class_2487 tag, class_7225.class_7874 lookup) {
        this.save(tag);
        return tag;
    }

    public void own(class_2338 where, Whose whose) {
        if (whose == Whose.UNKNOWN) {
            Note note = this.notes.get(where);
            if (note != null) {
                note.whose = Whose.UNKNOWN;
                if (note.empty()) {
                    this.notes.remove(where);
                }
            }
            return;
        }
        this.at((class_2338)where).whose = whose;
        this.method_80();
    }

    public class_2338 nearestOwn(class_2338 from, double radius, Predicate<class_2338> fits) {
        class_2338 best = null;
        double closest = radius * radius;
        for (Map.Entry<class_2338, Note> one : this.notes.entrySet()) {
            double away;
            if (one.getValue().whose != Whose.OWN || (away = one.getKey().method_10262((class_2382)from)) > closest || fits != null && !fits.test(one.getKey())) continue;
            closest = away;
            best = one.getKey();
        }
        return best;
    }

    public Whose whose(class_2338 where) {
        Note note = this.notes.get(where);
        return note == null ? Whose.UNKNOWN : note.whose;
    }

    public void looked(class_2338 where, Set<String> found, long now) {
        Note note = this.at(where);
        note.lookedAt = now;
        note.found = found == null || found.isEmpty() ? Set.of() : Set.copyOf(found);
        this.maybeTidy(now);
    }

    public long since(class_2338 where, long now) {
        Note note = this.notes.get(where);
        if (note == null || note.lookedAt < 0L || now - note.lookedAt > 6000L) {
            return -1L;
        }
        return now - note.lookedAt;
    }

    public boolean found(class_2338 where, String mark, long now) {
        if (this.since(where, now) < 0L) {
            return false;
        }
        return this.notes.get((Object)where).found.contains(mark);
    }

    public class_2338 nearest(class_2338 from, String mark, long now) {
        class_2338 best = null;
        double closest = Double.MAX_VALUE;
        for (Map.Entry<class_2338, Note> one : this.notes.entrySet()) {
            double away;
            if (!one.getValue().found.contains(mark) || this.since(one.getKey(), now) < 0L || !((away = one.getKey().method_10262((class_2382)from)) < closest)) continue;
            closest = away;
            best = one.getKey();
        }
        return best;
    }

    private void maybeTidy(long now) {
        if (this.notes.size() > 2000 || now - this.tidied >= 20L) {
            this.tidy(now);
        }
    }

    public void tidy(long now) {
        this.tidied = now;
        Iterator<Map.Entry<class_2338, Note>> walk = this.notes.entrySet().iterator();
        int shortOnes = 0;
        while (walk.hasNext()) {
            Note note = walk.next().getValue();
            if (note.lookedAt >= 0L && now - note.lookedAt > 6000L) {
                note.lookedAt = -1L;
                note.found = Set.of();
            }
            if (note.empty()) {
                walk.remove();
                continue;
            }
            if (note.lookedAt < 0L) continue;
            ++shortOnes;
        }
        if (shortOnes <= 2000) {
            return;
        }
        this.notes.entrySet().stream().filter(one -> ((Note)one.getValue()).lookedAt >= 0L).sorted((a, b) -> Long.compare(((Note)a.getValue()).lookedAt, ((Note)b.getValue()).lookedAt)).limit(shortOnes - 2000).toList().forEach(one -> {
            ((Note)one.getValue()).lookedAt = -1L;
            ((Note)one.getValue()).found = Set.of();
            if (((Note)one.getValue()).empty()) {
                this.notes.remove(one.getKey());
            }
        });
    }

    public int size() {
        return this.notes.size();
    }

    public void save(class_2487 tag) {
        class_2499 list = new class_2499();
        for (Map.Entry<class_2338, Note> one : this.notes.entrySet()) {
            if (one.getValue().whose == Whose.UNKNOWN) continue;
            class_2487 note = new class_2487();
            note.method_10569("х", one.getKey().method_10263());
            note.method_10569("у", one.getKey().method_10264());
            note.method_10569("з", one.getKey().method_10260());
            note.method_10582("чьё", one.getValue().whose.name());
            list.add((Object)note);
        }
        tag.method_10566("Места", (class_2520)list);
    }

    public void load(class_2487 tag) {
        this.notes.clear();
        class_2499 list = tag.method_10554("Места", 10);
        for (int i = 0; i < list.size(); ++i) {
            Whose whose;
            class_2487 note = list.method_10602(i);
            try {
                whose = Whose.valueOf(note.method_10558("чьё"));
            }
            catch (IllegalArgumentException unknown) {
                continue;
            }
            this.at((class_2338)new class_2338((int)note.method_10550((String)"х"), (int)note.method_10550((String)"у"), (int)note.method_10550((String)"з"))).whose = whose;
        }
    }

    private Note at(class_2338 where) {
        return this.notes.computeIfAbsent(where.method_10062(), any -> new Note());
    }

    public String say(class_2338 where, long now) {
        Note note = this.notes.get(where);
        if (note == null) {
            return "ничего не знаю";
        }
        StringBuilder out = new StringBuilder();
        out.append(switch (note.whose.ordinal()) {
            default -> throw new MatchException(null, null);
            case 0 -> "твой";
            case 1 -> "чужой";
            case 2 -> "чей — не знаю";
        });
        long since = this.since(where, now);
        if (since < 0L) {
            return out.append(", не заглядывал").toString();
        }
        out.append(", заглядывал ").append(since / 20L).append(" с назад");
        if (!note.found.isEmpty()) {
            out.append(", видел: ").append(String.join((CharSequence)", ", new HashSet<String>(note.found)));
        } else {
            out.append(", пусто");
        }
        return out.toString();
    }

    public static enum Whose {
        OWN,
        FOREIGN,
        UNKNOWN;

    }

    private static final class Note {
        Whose whose = Whose.UNKNOWN;
        long lookedAt = -1L;
        Set<String> found = Set.of();

        private Note() {
        }

        boolean empty() {
            return this.whose == Whose.UNKNOWN && this.lookedAt < 0L;
        }
    }
}

