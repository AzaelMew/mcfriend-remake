/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.face;

import net.donila.friend.McFriend;
import net.donila.friend.face.EyeWand;
import net.donila.friend.face.FacePanel;
import net.donila.friend.face.Peeper;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.class_1299;
import net.minecraft.class_1311;
import net.minecraft.class_1761;
import net.minecraft.class_1792;
import net.minecraft.class_1935;
import net.minecraft.class_2378;
import net.minecraft.class_2960;
import net.minecraft.class_5132;
import net.minecraft.class_5321;
import net.minecraft.class_7923;
import net.minecraft.class_7924;

public final class Peepers {
    public static final class_1299<Peeper> PEEPER = (class_1299)class_2378.method_10230((class_2378)class_7923.field_41177, (class_2960)McFriend.id("lupoglazych"), (Object)class_1299.class_1300.method_5903(Peeper::new, (class_1311)class_1311.field_6294).method_17687(0.6f, 1.8f).method_5905("lupoglazych"));
    public static final class_1792 GAZE = (class_1792)class_2378.method_10230((class_2378)class_7923.field_41178, (class_2960)McFriend.id("gaze"), (Object)((Object)new EyeWand(new class_1792.class_1793().method_7889(1))));
    private static final class_5321<class_1761> TOOLS = class_5321.method_29179((class_5321)class_7924.field_44688, (class_2960)class_2960.method_60656((String)"tools_and_utilities"));

    private Peepers() {
    }

    public static void register() {
        FabricDefaultAttributeRegistry.register(PEEPER, (class_5132.class_5133)Peeper.createAttributes());
        ItemGroupEvents.modifyEntriesEvent(TOOLS).register(entries -> entries.method_45421((class_1935)GAZE));
        FacePanel.start();
    }
}

