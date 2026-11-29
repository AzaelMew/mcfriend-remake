/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.perception;

import java.util.ArrayList;
import java.util.List;
import net.donila.friend.entity.FriendEntity;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalBlockTags;
import net.minecraft.class_1297;
import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2382;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_3959;
import net.minecraft.class_3965;

public final class Eyes {
    private static final int RADIUS = 6;
    private static final double FIELD_OF_VIEW = 0.5;
    private static final int MIN_LIGHT = 5;

    private Eyes() {
    }

    public static boolean isOre(class_2680 state) {
        return state.method_26164(ConventionalBlockTags.ORES);
    }

    public static class_243 gaze(FriendEntity friend) {
        return friend.method_5631(friend.method_36455(), friend.method_5791());
    }

    public static List<Sighting> look(FriendEntity friend) {
        ArrayList<Sighting> seen = new ArrayList<Sighting>();
        for (Sighting sighting : Eyes.inspect(friend)) {
            if (sighting.verdict() != Verdict.SEEN) continue;
            seen.add(sighting);
        }
        return seen;
    }

    public static List<Sighting> inspect(FriendEntity friend) {
        class_1937 level = friend.method_37908();
        class_2338 center = friend.method_24515();
        class_243 eye = friend.method_33571();
        class_243 look = Eyes.gaze(friend);
        ArrayList<Sighting> result = new ArrayList<Sighting>();
        for (class_2338 pos : class_2338.method_10097((class_2338)center.method_10069(-6, -6, -6), (class_2338)center.method_10069(6, 6, 6))) {
            class_2680 state = level.method_8320(pos);
            if (!Eyes.isOre(state)) continue;
            class_2338 here = pos.method_10062();
            class_2248 block = state.method_26204();
            class_243 target = class_243.method_24953((class_2382)here);
            double distance = eye.method_1022(target);
            class_2338 air = Eyes.exposedFace(level, here);
            if (air == null) {
                result.add(new Sighting(here, block, Verdict.BURIED, distance));
                continue;
            }
            class_243 toTarget = target.method_1020(eye).method_1029();
            if (look.method_1026(toTarget) < 0.5) {
                result.add(new Sighting(here, block, Verdict.OUT_OF_VIEW, distance));
                continue;
            }
            class_3965 hit = level.method_17742(new class_3959(eye, target, class_3959.class_3960.field_17558, class_3959.class_242.field_1348, (class_1297)friend));
            if (hit.method_17783() != class_239.class_240.field_1332 || !hit.method_17777().equals((Object)here)) {
                result.add(new Sighting(here, block, Verdict.BLOCKED, distance));
                continue;
            }
            if (level.method_22339(air) < 5) {
                result.add(new Sighting(here, block, Verdict.TOO_DARK, distance));
                continue;
            }
            result.add(new Sighting(here, block, Verdict.SEEN, distance));
        }
        return result;
    }

    private static class_2338 exposedFace(class_1937 level, class_2338 pos) {
        for (class_2350 dir : class_2350.values()) {
            class_2338 side = pos.method_10093(dir);
            if (!level.method_8320(side).method_26215()) continue;
            return side.method_10062();
        }
        return null;
    }

    public record Sighting(class_2338 pos, class_2248 block, Verdict verdict, double distance) {
    }

    public static enum Verdict {
        SEEN,
        BURIED,
        OUT_OF_VIEW,
        BLOCKED,
        TOO_DARK;

    }
}

