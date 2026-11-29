/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.move;

import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import net.donila.friend.McFriend;
import net.donila.friend.move.Moves;
import net.donila.friend.move.Route;
import net.donila.friend.move.Router;
import net.donila.friend.move.Snapshot;
import net.minecraft.class_1937;
import net.minecraft.class_2338;

public final class Thinker {
    private static final ExecutorService POOL = Executors.newFixedThreadPool(Math.max(1, Integer.getInteger("mcfriend.thinkers", 1)), job -> {
        Thread thread = new Thread(job, "Ходок: поиск пути");
        thread.setDaemon(true);
        thread.setPriority(1);
        return thread;
    });
    private static final int SNAPSHOT_RADIUS = 160;
    private static final double SLICE_MS = 20.0;
    private static final double HARD_MS = 8000.0;
    private static final int AIM_NODES = 300000;
    private static final int EDGE_ASKS = 20000;
    public static volatile boolean ПО_РАБОТЕ = false;
    private static final int РАБОТА_СРАЗУ = 1000;
    private static final int РАБОТА_ДАЛЬШЕ = 12000;
    private static final int РАБОТА_ДО_УПОРА = 60000;
    private static final int РАБОТА_КУСОК = 250;
    private final Router.Search search;
    private final Snapshot world;
    private final class_2338 from;
    private final int chunks;
    private final double cap;
    private final boolean aiming;
    private volatile Route answer;
    private volatile boolean ready;
    private volatile boolean dropped;
    private volatile double spent;
    private volatile boolean edged;
    private volatile String chose = "";
    private static final double STICKY = 0.5;

    private Thinker(Router.Search search, Snapshot world, class_2338 from, int chunks, double cap, boolean aiming) {
        this.search = search;
        this.world = world;
        this.from = from;
        this.chunks = chunks;
        this.cap = cap;
        this.aiming = aiming;
    }

    public static Thinker start(class_1937 level, class_2338 from, class_2338 goal, Moves.Body body, double cap, boolean aiming) {
        return Thinker.start(level, from, goal, body, cap, aiming, Set.of());
    }

    public static Thinker start(class_1937 level, class_2338 from, class_2338 goal, Moves.Body body, double cap, boolean aiming, Set<class_2338> sticky) {
        return Thinker.start(level, from, goal, body, cap, aiming, sticky, Set.of());
    }

    public static Thinker start(class_1937 level, class_2338 from, class_2338 goal, Moves.Body body, double cap, boolean aiming, Set<class_2338> sticky, Set<Router.Leap> banned) {
        return Thinker.start(level, from, goal, body, cap, aiming, sticky, banned, Set.of(), Set.of());
    }

    public static Thinker start(class_1937 level, class_2338 from, class_2338 goal, Moves.Body body, double cap, boolean aiming, Set<class_2338> sticky, Set<Router.Leap> banned, Set<class_2338> gone, Set<class_2338> put) {
        return Thinker.start(level, from, goal, body, cap, aiming, sticky, banned, gone, put, Set.of());
    }

    public static Thinker start(class_1937 level, class_2338 from, class_2338 goal, Moves.Body body, double cap, boolean aiming, Set<class_2338> sticky, Set<Router.Leap> banned, Set<class_2338> gone, Set<class_2338> put, Set<class_2338> dry) {
        Snapshot world = Snapshot.around(level, from, 160);
        Router.Search search = Router.begin(world, from, goal, body);
        if (!(gone.isEmpty() && put.isEmpty() && dry.isEmpty())) {
            search.pending(gone, put, dry);
        }
        if (!sticky.isEmpty()) {
            search.sticky(sticky, 0.5);
        }
        if (!banned.isEmpty()) {
            search.avoid(banned);
        }
        if (aiming) {
            search.cap(300000);
        }
        Thinker thinker = new Thinker(search, world, from, world.size(), cap, aiming);
        POOL.execute(thinker::chew);
        return thinker;
    }

    private void chew() {
        try {
            this.grind();
        }
        catch (Throwable trouble) {
            McFriend.LOGGER.error("Ходок: ПОИСК УПАЛ В СВОЁМ ПОТОКЕ (снимок мира, {} кусков)", (Object)this.chunks, (Object)trouble);
            this.answer = Route.NONE;
            this.ready = true;
        }
    }

    private void grind() {
        if (ПО_РАБОТЕ) {
            this.grindByWork();
            return;
        }
        long began = System.nanoTime();
        while (!this.dropped) {
            boolean over = this.search.think(20.0);
            this.spent = (double)(System.nanoTime() - began) / 1000000.0;
            if (over) break;
            if (this.aiming && this.world.unknown() >= 20000) {
                this.edged = true;
                break;
            }
            if (!(this.aiming && this.spent >= 8000.0) && (this.cap <= 0.0 || this.spent < this.cap || this.search.aiming().isEmpty())) continue;
            break;
        }
        if (this.dropped) {
            return;
        }
        this.answer = this.pick();
        this.chose = this.search.candidates();
        this.ready = true;
    }

    private void grindByWork() {
        int soft;
        long began = System.nanoTime();
        int n = this.cap <= 0.0 ? Integer.MAX_VALUE : (soft = this.cap < 1000.0 ? 1000 : 12000);
        while (!this.dropped) {
            boolean over = this.search.thinkUpTo(this.search.visited() + 250);
            this.spent = (double)(System.nanoTime() - began) / 1000000.0;
            if (over) break;
            if (this.aiming && this.world.unknown() >= 20000) {
                this.edged = true;
                break;
            }
            if ((!this.aiming || this.search.visited() < 60000) && (this.search.visited() < soft || this.search.aiming().isEmpty())) continue;
            break;
        }
        if (this.dropped) {
            return;
        }
        this.answer = this.pick();
        this.chose = this.search.candidates();
        this.ready = true;
    }

    private Route pick() {
        Route aimed;
        if (this.search.reached()) {
            return this.search.route();
        }
        if (this.aiming && !(aimed = this.search.aiming()).isEmpty()) {
            return aimed;
        }
        return this.search.route();
    }

    public boolean ready() {
        return this.ready;
    }

    public Route answer() {
        return this.answer == null ? Route.NONE : this.answer;
    }

    public class_2338 from() {
        return this.from;
    }

    public double spent() {
        return this.spent;
    }

    public int chunks() {
        return this.chunks;
    }

    public boolean edged() {
        return this.edged;
    }

    public String chose() {
        return this.chose;
    }

    public void drop() {
        this.dropped = true;
    }
}

