/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.client;

import net.donila.friend.client.BedPawRenderer;
import net.donila.friend.client.BoryaBagScreen;
import net.donila.friend.client.BoryaRenderer;
import net.donila.friend.client.BoxRenderer;
import net.donila.friend.client.BubbleHud;
import net.donila.friend.client.Bubbles;
import net.donila.friend.client.ChiselRenderer;
import net.donila.friend.client.EyesDebugRenderer;
import net.donila.friend.client.FaceLayer;
import net.donila.friend.client.FrameMeter;
import net.donila.friend.client.FriendRenderer;
import net.donila.friend.client.MarkScreen;
import net.donila.friend.client.PathDebugRenderer;
import net.donila.friend.client.PeeperRenderer;
import net.donila.friend.client.PlacedRenderer;
import net.donila.friend.client.RouteDebugRenderer;
import net.donila.friend.client.Tracer;
import net.donila.friend.client.WalkerRenderer;
import net.donila.friend.client.WalkerWatch;
import net.donila.friend.client.okno.ОкноБориКлиент;
import net.donila.friend.client.skills.SkillsScreen;
import net.donila.friend.mind.Settings;
import net.donila.friend.client.wheel.WheelScreen;
import net.donila.friend.client.ВерстакПризрак;
import net.donila.friend.client.КамераПовтора;
import net.donila.friend.client.МирЗагруженКлиент;
import net.donila.friend.client.ПроверкаКлиент;
import net.donila.friend.debug.BoxReport;
import net.donila.friend.debug.ChiselMode;
import net.donila.friend.debug.HoldKeys;
import net.donila.friend.debug.PathReport;
import net.donila.friend.debug.RouteReport;
import net.donila.friend.debug.TraceMode;
import net.donila.friend.entity.BoryaBag;
import net.donila.friend.entity.ModEntities;
import net.donila.friend.face.Peepers;
import net.donila.friend.home.BoryaBeds;
import net.donila.friend.home.HomeZones;
import net.donila.friend.home.PlacedMarks;
import net.donila.friend.skills.FightProgress;
import net.donila.friend.skills.MineProgress;
import net.donila.friend.skills.SkillTiers;
import net.donila.friend.skills.ОкноШахты;
import net.donila.friend.task.ВерстакПоказ;
import net.donila.friend.wheel.WheelAsk;
import net.donila.friend.wheel.WheelShow;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.HandledScreens;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.text.Text;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;

@Environment(value=EnvType.CLIENT)
public class McFriendClient
implements ClientModInitializer {
    private static KeyBinding toggleEyes;
    private static KeyBinding togglePaths;
    private static KeyBinding toggleRoute;
    private static KeyBinding togglePlaced;
    private static KeyBinding openSkills;
    private static KeyBinding openWheel;
    private static KeyBinding openMark;
    private static KeyBinding lowGraphicsKey;
    private static KeyBinding revealSkillsKey;

    public static void показатьНавыки(MinecraftClient client) {
        FightProgress.показать(java.util.List.of(1, 2, 3, 4, 5), java.util.List.of("м1", "м2", "м3", "м4", "м5", "б1", "б2", "б3", "б4", "лук", "арбалет", "меткость", "скелеты", "крипер", "размах", "щит", "прыжок"));
        MineProgress.показать(java.util.List.of(1, 2, 3, 4, 5), java.util.List.of("к1", "к2", "к3", "к4", "к5", "сам", "удача1", "удача2", "удача3", "удача4", "находки"));
        for (String ветка : new String[]{"borya", "garden", "herd", "friend"}) {
            SkillTiers.показать(ветка, 5);
        }
        System.out.println("[Боря] Все ветки навыков показаны");
        if (client.player != null) {
            client.player.sendMessage((Text)Text.literal("Все ветки навыков показаны (/показать_навыки)"), false);
        }
    }

    public void onInitializeClient() {
        EntityRendererRegistry.register(ModEntities.FRIEND, FriendRenderer::new);
        EntityRendererRegistry.register(ModEntities.WALKER, WalkerRenderer::new);
        EntityRendererRegistry.register(ModEntities.BORYA, BoryaRenderer::new);
        HandledScreens.register(BoryaBag.ТИП, BoryaBagScreen::new);
        HandledScreens.register(net.donila.friend.entity.ЗаказДобычиМеню.ТИП, ЗаказДобычиScreen::new);
        EntityRendererRegistry.register(Peepers.PEEPER, PeeperRenderer::new);
        if (FabricLoader.getInstance().isDevelopmentEnvironment()) {
            toggleEyes = KeyBindingHelper.registerKeyBinding((KeyBinding)new KeyBinding("key.mcfriend.toggle_eyes", InputUtil.Type.KEYSYM, 295, "category.mcfriend"));
            togglePaths = KeyBindingHelper.registerKeyBinding((KeyBinding)new KeyBinding("key.mcfriend.toggle_paths", InputUtil.Type.KEYSYM, 296, "category.mcfriend"));
            toggleRoute = KeyBindingHelper.registerKeyBinding((KeyBinding)new KeyBinding("key.mcfriend.toggle_route", InputUtil.Type.KEYSYM, 297, "category.mcfriend"));
            togglePlaced = KeyBindingHelper.registerKeyBinding((KeyBinding)new KeyBinding("key.mcfriend.toggle_placed", InputUtil.Type.KEYSYM, 298, "category.mcfriend"));
        }
        SkillsScreen.клавиша = openSkills = KeyBindingHelper.registerKeyBinding((KeyBinding)new KeyBinding("key.mcfriend.skills", InputUtil.Type.KEYSYM, 75, "category.mcfriend"));
        WheelScreen.клавиша = openWheel = KeyBindingHelper.registerKeyBinding((KeyBinding)new KeyBinding("key.mcfriend.wheel", InputUtil.Type.KEYSYM, 82, "category.mcfriend"));
        ПроверкаКлиент.register();
        openMark = KeyBindingHelper.registerKeyBinding((KeyBinding)new KeyBinding("key.mcfriend.mark", InputUtil.Type.KEYSYM, 66, "category.mcfriend"));
        lowGraphicsKey = KeyBindingHelper.registerKeyBinding((KeyBinding)new KeyBinding("key.mcfriend.low_graphics", InputUtil.Type.KEYSYM, 71, "category.mcfriend"));
        revealSkillsKey = KeyBindingHelper.registerKeyBinding((KeyBinding)new KeyBinding("key.mcfriend.reveal_skills", InputUtil.Type.KEYSYM, 80, "category.mcfriend"));
        ОкноБориКлиент.register();
        ClientPlayNetworking.registerGlobalReceiver(ОкноШахты.TYPE, (payload, context) -> context.client().execute(() -> {
            SkillsScreen.шахтуСразу = true;
        }));
        ClientPlayNetworking.registerGlobalReceiver(WheelShow.TYPE, (payload, context) -> context.client().execute(() -> {
            if (context.client().currentScreen == null) {
                context.client().setScreen((Screen)new WheelScreen((WheelShow)payload));
            }
        }));
        ClientPlayNetworking.registerGlobalReceiver(PathReport.TYPE, (payload, context) -> context.client().execute(() -> PathDebugRenderer.accept(payload)));
        ClientPlayNetworking.registerGlobalReceiver(RouteReport.TYPE, (payload, context) -> context.client().execute(() -> RouteDebugRenderer.accept(payload)));
        ClientPlayNetworking.registerGlobalReceiver(ChiselMode.TYPE, (payload, context) -> context.client().execute(() -> ChiselRenderer.showing(payload.on())));
        ClientPlayNetworking.registerGlobalReceiver(TraceMode.TYPE, (payload, context) -> context.client().execute(() -> Tracer.set(context.client(), payload.on())));
        ClientPlayNetworking.registerGlobalReceiver(BoxReport.TYPE, (payload, context) -> context.client().execute(() -> BoxRenderer.accept(payload)));
        ClientPlayNetworking.registerGlobalReceiver(PlacedMarks.TYPE, (payload, context) -> context.client().execute(() -> PlacedRenderer.accept(payload)));
        ClientPlayNetworking.registerGlobalReceiver(BoryaBeds.TYPE, (payload, context) -> context.client().execute(() -> BedPawRenderer.accept(payload)));
        ClientPlayNetworking.registerGlobalReceiver(ВерстакПоказ.TYPE, (payload, context) -> context.client().execute(() -> ВерстакПризрак.показ(payload.on(), payload.печка())));
        ClientPlayNetworking.registerGlobalReceiver(HomeZones.TYPE, (payload, context) -> context.client().execute(() -> PlacedRenderer.accept(payload)));
        ClientPlayNetworking.registerGlobalReceiver(HoldKeys.TYPE, (payload, context) -> context.client().execute(() -> {
            MinecraftClient client = context.client();
            client.options.forwardKey.setPressed(payload.forward());
            client.options.sprintKey.setPressed(payload.sprint());
            client.options.jumpKey.setPressed(payload.jump());
            if (client.player != null) {
                client.player.setSprinting(payload.sprint());
            }
        }));
        ClientPlayConnectionEvents.DISCONNECT.register((handler, client) -> {
            PathDebugRenderer.forget();
            RouteDebugRenderer.forget();
            BoxRenderer.forget();
            PlacedRenderer.forget();
            BedPawRenderer.forget();
            ВерстакПризрак.forget();
            client.options.forwardKey.setPressed(false);
            client.options.sprintKey.setPressed(false);
            client.options.jumpKey.setPressed(false);
        });
        net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback.EVENT.register((команды, среда) ->
            команды.register(net.fabricmc.fabric.api.client.command.v2.ClientCommandManager.literal("показать_навыки")
                .executes(с -> {
                    McFriendClient.показатьНавыки(net.minecraft.client.MinecraftClient.getInstance());
                    return 1;
                })));
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (revealSkillsKey != null && revealSkillsKey.wasPressed()) {
                McFriendClient.показатьНавыки(client);
            }
            if (lowGraphicsKey != null && lowGraphicsKey.wasPressed()) {
                Settings s = Settings.get();
                s.lowGraphics = !s.lowGraphics;
                s.save();
                if (client.player != null) {
                    client.player.sendMessage((Text)Text.literal(s.lowGraphics ? "Лёгкая графика: ВКЛ" : "Лёгкая графика: ВЫКЛ"), false);
                }
            }
        });
        ClientTickEvents.END_CLIENT_TICK.register(Bubbles::слушать);
        ClientTickEvents.END_CLIENT_TICK.register(МирЗагруженКлиент::тик);
        КамераПовтора.init();
        HudRenderCallback.EVENT.register((холст, доля) -> BubbleHud.draw(холст));
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            WalkerWatch.tick(client);
            Tracer.tick(client);
            boolean можно = SkillsScreen.можноОткрыть(client);
            while (openSkills.wasPressed()) {
                if (!можно || client.currentScreen != null) continue;
                client.setScreen((Screen)new SkillsScreen());
            }
            if (client.currentScreen == null && client.player != null) {
                MineProgress.вИгре();
            }
            if (SkillsScreen.шахтуСразу && client.player != null) {
                if (client.currentScreen == null) {
                    client.setScreen((Screen)new SkillsScreen());
                } else {
                    Screen patt0$temp = client.currentScreen;
                    if (patt0$temp instanceof SkillsScreen) {
                        SkillsScreen главный = (SkillsScreen)patt0$temp;
                        главный.шахтуЕслиМожно();
                    }
                }
            }
            while (openMark.wasPressed()) {
                if (client.currentScreen != null || client.player == null) continue;
                MarkScreen.открыть(client);
            }
            boolean колесоМожно = WheelScreen.можноОткрыть(client);
            while (openWheel.wasPressed()) {
                BlockHitResult блок;
                if (!колесоМожно || client.currentScreen != null || client.player == null) continue;
                HitResult patt0$temp = client.crosshairTarget;
                long смотрю = patt0$temp instanceof BlockHitResult && (блок = (BlockHitResult)patt0$temp).getType() == HitResult.Type.BLOCK ? блок.getBlockPos().asLong() : Long.MIN_VALUE;
                ClientPlayNetworking.send((CustomPayload)new WheelAsk(смотрю));
            }
            while (togglePlaced != null && togglePlaced.wasPressed()) {
                int режим = PlacedRenderer.toggle();
                if (client.player == null) continue;
                ClientPlayerEntity clientPlayerEntity = client.player;
                clientPlayerEntity.sendMessage((Text)Text.literal((String)(switch (режим) {
                    case 1 -> "[дом] поставленное игроком";
                    case 2 -> "[дом] примерная зона";
                    default -> "[дом] скрыто";
                })), true);
            }
            PlacedRenderer.tick(client);
            while (toggleRoute != null && toggleRoute.wasPressed()) {
                int mode = RouteDebugRenderer.cycle();
                FaceLayer.lasers(mode != 0);
                if (client.player == null) continue;
                ClientPlayerEntity clientPlayerEntity = client.player;
                clientPlayerEntity.sendMessage((Text)Text.literal((String)(switch (mode) {
                    case 1 -> "[маршрут] плитки";
                    case 2 -> "[маршрут] плитки с номерами";
                    default -> "[маршрут] выключено";
                })), true);
            }
            while (togglePaths != null && togglePaths.wasPressed()) {
                PathDebugRenderer.toggle();
                if (client.player == null) continue;
                client.player.sendMessage((Text)Text.literal((String)(PathDebugRenderer.isEnabled() ? "[маршруты] показ включён" : "[маршруты] показ выключен")), true);
            }
            while (toggleEyes != null && toggleEyes.wasPressed()) {
                EyesDebugRenderer.toggle();
                if (client.player == null) continue;
                client.player.sendMessage((Text)Text.literal((String)(EyesDebugRenderer.isEnabled() ? "[глаза] показ фильтров включён" : "[глаза] показ фильтров выключен")), true);
            }
        });
        WorldRenderEvents.AFTER_ENTITIES.register(FrameMeter::frame);
        WorldRenderEvents.AFTER_ENTITIES.register(ChiselRenderer::render);
        WorldRenderEvents.AFTER_ENTITIES.register(EyesDebugRenderer::render);
        WorldRenderEvents.AFTER_ENTITIES.register(PathDebugRenderer::render);
        WorldRenderEvents.AFTER_ENTITIES.register(BoxRenderer::render);
        WorldRenderEvents.AFTER_ENTITIES.register(RouteDebugRenderer::render);
        WorldRenderEvents.AFTER_ENTITIES.register(PlacedRenderer::render);
        WorldRenderEvents.AFTER_ENTITIES.register(BedPawRenderer::render);
        WorldRenderEvents.AFTER_ENTITIES.register(ВерстакПризрак::render);
    }
}

