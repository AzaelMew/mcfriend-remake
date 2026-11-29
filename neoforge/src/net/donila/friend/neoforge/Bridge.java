package net.donila.friend.neoforge;

import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.core.BlockPos;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.ServerGamePacketListenerImpl;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.neoforged.fml.ModLoadingContext;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;
import net.neoforged.neoforge.event.entity.EntityLeaveLevelEvent;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.neoforge.event.entity.player.AttackEntityEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.level.BlockEvent;
import net.neoforged.neoforge.event.level.LevelEvent;
import net.neoforged.neoforge.event.server.ServerStartedEvent;
import net.neoforged.neoforge.event.server.ServerStoppedEvent;
import net.neoforged.neoforge.event.server.ServerStoppingEvent;
import net.neoforged.neoforge.event.tick.LevelTickEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.handling.IPayloadContext;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

/** Central bridge: queues Fabric-style callbacks and replays them on NeoForge events. */
public final class Bridge {
    private Bridge() {}

    public static final List<Consumer<MinecraftServer>> SERVER_STARTED = new ArrayList<>();
    public static final List<Consumer<MinecraftServer>> SERVER_STOPPING = new ArrayList<>();
    public static final List<Consumer<MinecraftServer>> SERVER_STOPPED = new ArrayList<>();
    public static final List<Consumer<MinecraftServer>> SERVER_TICK_PRE = new ArrayList<>();
    public static final List<Consumer<MinecraftServer>> SERVER_TICK_POST = new ArrayList<>();
    public static final List<Consumer<Level>> WORLD_TICK_POST = new ArrayList<>();
    public static final List<BiConsumer<MinecraftServer, ServerLevel>> WORLD_LOAD = new ArrayList<>();
    public static final List<BiConsumer<Entity, Level>> ENTITY_LOAD = new ArrayList<>();
    public static final List<BiConsumer<Entity, Level>> ENTITY_UNLOAD = new ArrayList<>();
    public static final List<Command> COMMANDS = new ArrayList<>();
    public static final List<UseBlock> USE_BLOCK = new ArrayList<>();
    public static final List<AttackBlock> ATTACK_BLOCK = new ArrayList<>();
    public static final List<UseEntity> USE_ENTITY = new ArrayList<>();
    public static final List<AttackEntity> ATTACK_ENTITY = new ArrayList<>();
    public static final List<UseItem> USE_ITEM = new ArrayList<>();
    public static final List<BreakBlock> BREAK_BLOCK = new ArrayList<>();
    public static final List<Tri<LivingEntity, net.minecraft.world.damagesource.DamageSource, Float>> AFTER_DAMAGE = new ArrayList<>();
    public static final List<BiConsumer<LivingEntity, net.minecraft.world.damagesource.DamageSource>> AFTER_DEATH = new ArrayList<>();
    public static final List<BiConsumer<ServerGamePacketListenerImpl, MinecraftServer>> PLAYER_JOIN = new ArrayList<>();
    public static final List<PlayerJoin3> PLAYER_JOIN3 = new ArrayList<>();
    public static final List<BiConsumer<ServerGamePacketListenerImpl, MinecraftServer>> PLAYER_QUIT = new ArrayList<>();
    public static final List<PlayerChangedWorld> PLAYER_CHANGED_WORLD = new ArrayList<>();

    public static final Map<ResourceLocation, Payload<?>> PAYLOADS = new LinkedHashMap<>();
    public static final Map<EntityType<? extends LivingEntity>, AttributeSupplier.Builder> ATTRIBUTES = new LinkedHashMap<>();
    public static final List<Runnable> DEFERRED_ATTRIBUTES = new ArrayList<>();
    public static final Map<ResourceKey<CreativeModeTab>, List<Consumer<net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroupEntries>>> TAB_ENTRIES = new LinkedHashMap<>();

    public interface Command { void accept(CommandDispatcher<CommandSourceStack> d, CommandBuildContext b, Commands.CommandSelection s); }
    public interface UseBlock { InteractionResult accept(Player p, Level l, InteractionHand h, BlockHitResult hit); }
    public interface AttackBlock { InteractionResult accept(Player p, Level l, InteractionHand h, BlockPos pos, net.minecraft.core.Direction side); }
    public interface UseEntity { InteractionResult accept(Player p, Level l, InteractionHand h, Entity e, EntityHitResult hit); }
    public interface AttackEntity { InteractionResult accept(Player p, Level l, InteractionHand h, Entity e, EntityHitResult hit); }
    public interface UseItem { net.minecraft.world.InteractionResultHolder<ItemStack> accept(Player p, Level l, InteractionHand h); }
    public interface BreakBlock { void accept(Level l, Player p, BlockPos pos, BlockState state, BlockEntity entity); }
    public interface PlayerChangedWorld { void accept(ServerPlayer player, ServerLevel from, ServerLevel to); }
    public interface PlayerJoin3 { void accept(ServerGamePacketListenerImpl h, net.fabricmc.fabric.api.networking.v1.PacketSender s, MinecraftServer server); }
    public interface Tri<A, B, C> { void accept(A a, B b, C c); }

    public static final class Payload<T extends CustomPacketPayload> {
        public final CustomPacketPayload.Type<T> type;
        public final StreamCodec<RegistryFriendlyByteBuf, T> codec;
        public final boolean toClient;
        public final Consumer<HandlerContext<T>> handler;
        public Payload(CustomPacketPayload.Type<T> type, StreamCodec<RegistryFriendlyByteBuf, T> codec, boolean toClient, Consumer<HandlerContext<T>> handler) {
            this.type = type;
            this.codec = codec;
            this.toClient = toClient;
            this.handler = handler;
        }
    }

    /** Wrapped payload context exposing the Fabric-style server()/client()/player() methods. */
    public static final class HandlerContext<T extends CustomPacketPayload> {
        public final T payload;
        public final IPayloadContext context;
        public HandlerContext(T payload, IPayloadContext context) { this.payload = payload; this.context = context; }
    }

    public static void init() {
        var bus = NeoForge.EVENT_BUS;
        bus.addListener(ServerTickEvent.Pre.class, e -> { for (var c : SERVER_TICK_PRE) safe(c, e.getServer()); });
        bus.addListener(ServerTickEvent.Post.class, e -> { for (var c : SERVER_TICK_POST) safe(c, e.getServer()); });
        bus.addListener(LevelTickEvent.Post.class, e -> { for (var c : WORLD_TICK_POST) safe(c, e.getLevel()); });
        bus.addListener(ServerStartedEvent.class, e -> { for (var c : SERVER_STARTED) safe(c, e.getServer()); });
        bus.addListener(ServerStoppingEvent.class, e -> { for (var c : SERVER_STOPPING) safe(c, e.getServer()); });
        bus.addListener(ServerStoppedEvent.class, e -> { for (var c : SERVER_STOPPED) safe(c, e.getServer()); });
        bus.addListener(LevelEvent.Load.class, e -> {
            if (e.getLevel() instanceof ServerLevel sl) {
                for (var c : WORLD_LOAD) safe(c, sl.getServer(), sl);
            }
        });
        bus.addListener(EntityJoinLevelEvent.class, e -> { for (var c : ENTITY_LOAD) safe(c, e.getEntity(), e.getLevel()); });
        bus.addListener(EntityLeaveLevelEvent.class, e -> { for (var c : ENTITY_UNLOAD) safe(c, e.getEntity(), e.getLevel()); });
        bus.addListener(RegisterCommandsEvent.class, e -> {
            for (var c : COMMANDS) {
                try { c.accept(e.getDispatcher(), e.getBuildContext(), e.getCommandSelection()); }
                catch (Throwable t) { McFriendNeoForge.LOGGER.error("command registration failed", t); }
            }
        });
        bus.addListener(PlayerInteractEvent.RightClickBlock.class, e -> {
            for (var c : USE_BLOCK) {
                InteractionResult r = c.accept(e.getEntity(), e.getLevel(), e.getHand(), e.getHitVec());
                if (r != InteractionResult.PASS) { e.setCancellationResult(r); e.setCanceled(true); return; }
            }
        });
        bus.addListener(PlayerInteractEvent.LeftClickBlock.class, e -> {
            for (var c : ATTACK_BLOCK) {
                InteractionResult r = c.accept(e.getEntity(), e.getLevel(), e.getHand(), e.getPos(), e.getFace());
                if (r != InteractionResult.PASS) { e.setCanceled(true); return; }
            }
        });
        bus.addListener(PlayerInteractEvent.EntityInteractSpecific.class, e -> {
            for (var c : USE_ENTITY) {
                InteractionResult r = c.accept(e.getEntity(), e.getLevel(), e.getHand(), e.getTarget(), null);
                if (r != InteractionResult.PASS) { e.setCancellationResult(r); e.setCanceled(true); return; }
            }
        });
        bus.addListener(AttackEntityEvent.class, e -> {
            for (var c : ATTACK_ENTITY) {
                InteractionResult r = c.accept(e.getEntity(), e.getEntity().level(), InteractionHand.MAIN_HAND, e.getTarget(), null);
                if (r != InteractionResult.PASS) { e.setCanceled(true); return; }
            }
        });
        bus.addListener(net.neoforged.neoforge.event.entity.living.LivingEntityUseItemEvent.Start.class, e -> {});
        bus.addListener(BlockEvent.BreakEvent.class, e -> {
            for (var c : BREAK_BLOCK) safe3(c, (Level) e.getLevel(), e.getPlayer(), e.getPos(), e.getState(), null);
        });
        bus.addListener(LivingDamageEvent.Post.class, e -> {
            for (var c : AFTER_DAMAGE) safe(c, e.getEntity(), e.getSource(), e.getNewDamage());
        });
        bus.addListener(LivingDeathEvent.class, e -> {
            for (var c : AFTER_DEATH) safe(c, e.getEntity(), e.getSource());
        });
        bus.addListener(PlayerEvent.PlayerLoggedInEvent.class, e -> {
            if (e.getEntity() instanceof ServerPlayer sp) {
                for (var c : PLAYER_JOIN) safe(c, sp.connection, sp.server);
                for (var c : PLAYER_JOIN3) {
                    try { c.accept(sp.connection, new net.fabricmc.fabric.api.networking.v1.PacketSender() {}, sp.server); }
                    catch (Throwable t) { McFriendNeoForge.LOGGER.error("mcfriend join callback failed", t); }
                }
            }
        });
        bus.addListener(PlayerEvent.PlayerLoggedOutEvent.class, e -> {
            if (e.getEntity() instanceof ServerPlayer sp) {
                for (var c : PLAYER_QUIT) safe(c, sp.connection, sp.server);
            }
        });
        bus.addListener(PlayerEvent.PlayerChangedDimensionEvent.class, e -> {
            if (e.getEntity() instanceof ServerPlayer sp) {
                ServerLevel from = sp.server.getLevel(e.getFrom());
                ServerLevel to = sp.server.getLevel(e.getTo());
                for (var c : PLAYER_CHANGED_WORLD) {
                    try { c.accept(sp, from, to); }
                    catch (Throwable t) { McFriendNeoForge.LOGGER.error("mcfriend dimension callback failed", t); }
                }
            }
        });

        var modBus = ModLoadingContext.get().getActiveContainer().getEventBus();
        modBus.addListener(EntityAttributeCreationEvent.class, e -> {
            for (Runnable task : DEFERRED_ATTRIBUTES) {
                try { task.run(); }
                catch (Throwable t) { McFriendNeoForge.LOGGER.error("deferred attribute setup failed", t); }
            }
            ATTRIBUTES.forEach((type, builder) -> {
                try { e.put(type, builder.build()); }
                catch (Throwable t) { McFriendNeoForge.LOGGER.error("attribute registration failed for {}", type, t); }
            });
        });
        modBus.addListener(BuildCreativeModeTabContentsEvent.class, e -> {
            List<Consumer<net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroupEntries>> entries = TAB_ENTRIES.get(e.getTabKey());
            if (entries == null) return;
            var wrapped = new net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroupEntries(e);
            for (var c : entries) c.accept(wrapped);
        });
        modBus.addListener(RegisterPayloadHandlersEvent.class, Bridge::registerPayloads);
    }

    private static void registerPayloads(RegisterPayloadHandlersEvent event) {
        var registrar = event.registrar("1");
        for (var p : PAYLOADS.values()) {
            if (p.codec == null) {
                McFriendNeoForge.LOGGER.warn("payload {} has no codec, skipped", p.type.id());
                continue;
            }
            try {
                registerOne(registrar, (Payload) p);
            } catch (Throwable t) {
                McFriendNeoForge.LOGGER.error("payload registration failed for {}", p.type.id(), t);
            }
        }
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    private static <T extends CustomPacketPayload> void registerOne(net.neoforged.neoforge.network.registration.PayloadRegistrar registrar, Payload<T> p) {
        if (p.toClient) {
            registrar.playToClient(p.type, p.codec, (payload, ctx) -> {
                if (p.handler != null) p.handler.accept(new HandlerContext<>(payload, ctx));
            });
        } else {
            registrar.playToServer(p.type, p.codec, (payload, ctx) -> {
                if (p.handler != null) p.handler.accept(new HandlerContext<>(payload, ctx));
            });
        }
    }

    public static <T extends CustomPacketPayload> void registerPayload(CustomPacketPayload.Type<T> type, StreamCodec<RegistryFriendlyByteBuf, T> codec, boolean toClient) {
        PAYLOADS.computeIfAbsent(type.id(), k -> new Payload<>(type, codec, toClient, null));
    }

    @SuppressWarnings("unchecked")
    public static <T extends CustomPacketPayload> void registerHandler(CustomPacketPayload.Type<T> type, Consumer<HandlerContext<T>> handler, boolean toClient) {
        Payload<?> old = PAYLOADS.get(type.id());
        Payload<T> typed = new Payload<>(type, old == null ? null : (StreamCodec<RegistryFriendlyByteBuf, T>) old.codec, toClient, handler);
        PAYLOADS.put(type.id(), typed);
    }

    /** Called from the remapped game logic instead of ModEntities.register(). */
    public static void deferEntityAttributes() {
        DEFERRED_ATTRIBUTES.add(() -> net.donila.friend.entity.ModEntities.register());
    }

    public static void sendToPlayer(ServerPlayer player, CustomPacketPayload payload) {
        PacketDistributor.sendToPlayer(player, payload);
    }

    public static void sendToServer(CustomPacketPayload payload) {
        PacketDistributor.sendToServer(payload);
    }

    @SafeVarargs
    private static <A> void safe(Consumer<A> c, A a, Object... ignored) {
        try { c.accept(a); } catch (Throwable t) { McFriendNeoForge.LOGGER.error("mcfriend event callback failed", t); }
    }
    @SafeVarargs
    private static <A, B> void safe(BiConsumer<A, B> c, A a, B b, Object... ignored) {
        try { c.accept(a, b); } catch (Throwable t) { McFriendNeoForge.LOGGER.error("mcfriend event callback failed", t); }
    }
    @SafeVarargs
    private static <A, B, C> void safe(Tri<A, B, C> c, A a, B b, C x, Object... ignored) {
        try { c.accept(a, b, x); } catch (Throwable t) { McFriendNeoForge.LOGGER.error("mcfriend event callback failed", t); }
    }
    private static void safe3(BreakBlock c, Level l, Player p, BlockPos pos, BlockState state, BlockEntity be) {
        try { c.accept(l, p, pos, state, be); } catch (Throwable t) { McFriendNeoForge.LOGGER.error("mcfriend break callback failed", t); }
    }
}
