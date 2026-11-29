/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.entity;

import net.donila.friend.McFriend;
import net.donila.friend.entity.BoryaEntity;
import net.donila.friend.entity.FriendEntity;
import net.donila.friend.entity.WalkerEntity;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.class_1299;
import net.minecraft.class_1311;
import net.minecraft.class_2378;
import net.minecraft.class_2960;
import net.minecraft.class_5132;
import net.minecraft.class_7923;

public class ModEntities {
    public static final class_1299<FriendEntity> FRIEND = (class_1299)class_2378.method_10230((class_2378)class_7923.field_41177, (class_2960)McFriend.id("friend"), (Object)class_1299.class_1300.method_5903(FriendEntity::new, (class_1311)class_1311.field_6294).method_17687(0.6f, 1.8f).method_5905("friend"));
    public static final class_1299<WalkerEntity> WALKER = (class_1299)class_2378.method_10230((class_2378)class_7923.field_41177, (class_2960)McFriend.id("walker"), (Object)class_1299.class_1300.method_5903(WalkerEntity::new, (class_1311)class_1311.field_6294).method_17687(0.6f, 1.8f).method_5905("walker"));
    public static final class_1299<BoryaEntity> BORYA = (class_1299)class_2378.method_10230((class_2378)class_7923.field_41177, (class_2960)McFriend.id("borya"), (Object)class_1299.class_1300.method_5903(BoryaEntity::new, (class_1311)class_1311.field_6294).method_17687(0.6f, 1.8f).method_27299(10).method_5905("borya"));

    public static void register() {
        FabricDefaultAttributeRegistry.register(FRIEND, (class_5132.class_5133)FriendEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(WALKER, (class_5132.class_5133)WalkerEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(BORYA, (class_5132.class_5133)WalkerEntity.createAttributes());
    }
}

