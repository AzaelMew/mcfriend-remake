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
import net.donila.friend.skills.MineProgress;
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
import net.minecraft.class_239;
import net.minecraft.class_2561;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_3675;
import net.minecraft.class_3929;
import net.minecraft.class_3965;
import net.minecraft.class_437;
import net.minecraft.class_746;
import net.minecraft.class_8710;

@Environment(value=EnvType.CLIENT)
public class McFriendClient
implements ClientModInitializer {
    private static class_304 toggleEyes;
    private static class_304 togglePaths;
    private static class_304 toggleRoute;
    private static class_304 togglePlaced;
    private static class_304 openSkills;
    private static class_304 openWheel;
    private static class_304 openMark;

    public void onInitializeClient() {
        EntityRendererRegistry.register(ModEntities.FRIEND, FriendRenderer::new);
        EntityRendererRegistry.register(ModEntities.WALKER, WalkerRenderer::new);
        EntityRendererRegistry.register(ModEntities.BORYA, BoryaRenderer::new);
        class_3929.method_17542(BoryaBag.ТИП, BoryaBagScreen::new);
        EntityRendererRegistry.register(Peepers.PEEPER, PeeperRenderer::new);
        if (FabricLoader.getInstance().isDevelopmentEnvironment()) {
            toggleEyes = KeyBindingHelper.registerKeyBinding((class_304)new class_304("key.mcfriend.toggle_eyes", class_3675.class_307.field_1668, 295, "category.mcfriend"));
            togglePaths = KeyBindingHelper.registerKeyBinding((class_304)new class_304("key.mcfriend.toggle_paths", class_3675.class_307.field_1668, 296, "category.mcfriend"));
            toggleRoute = KeyBindingHelper.registerKeyBinding((class_304)new class_304("key.mcfriend.toggle_route", class_3675.class_307.field_1668, 297, "category.mcfriend"));
            togglePlaced = KeyBindingHelper.registerKeyBinding((class_304)new class_304("key.mcfriend.toggle_placed", class_3675.class_307.field_1668, 298, "category.mcfriend"));
        }
        SkillsScreen.клавиша = openSkills = KeyBindingHelper.registerKeyBinding((class_304)new class_304("key.mcfriend.skills", class_3675.class_307.field_1668, 75, "category.mcfriend"));
        WheelScreen.клавиша = openWheel = KeyBindingHelper.registerKeyBinding((class_304)new class_304("key.mcfriend.wheel", class_3675.class_307.field_1668, 82, "category.mcfriend"));
        ПроверкаКлиент.register();
        openMark = KeyBindingHelper.registerKeyBinding((class_304)new class_304("key.mcfriend.mark", class_3675.class_307.field_1668, 66, "category.mcfriend"));
        ОкноБориКлиент.register();
        ClientPlayNetworking.registerGlobalReceiver(ОкноШахты.TYPE, (payload, context) -> context.client().execute(() -> {
            SkillsScreen.шахтуСразу = true;
        }));
        ClientPlayNetworking.registerGlobalReceiver(WheelShow.TYPE, (payload, context) -> context.client().execute(() -> {
            if (context.client().field_1755 == null) {
                context.client().method_1507((class_437)new WheelScreen((WheelShow)payload));
            }
        }));
        ClientPlayNetworking.registerGlobalReceiver(PathReport.TYPE, (payload, context) -> PathDebugRenderer.accept(payload));
        ClientPlayNetworking.registerGlobalReceiver(RouteReport.TYPE, (payload, context) -> RouteDebugRenderer.accept(payload));
        ClientPlayNetworking.registerGlobalReceiver(ChiselMode.TYPE, (payload, context) -> context.client().execute(() -> ChiselRenderer.showing(payload.on())));
        ClientPlayNetworking.registerGlobalReceiver(TraceMode.TYPE, (payload, context) -> context.client().execute(() -> Tracer.set(context.client(), payload.on())));
        ClientPlayNetworking.registerGlobalReceiver(BoxReport.TYPE, (payload, context) -> context.client().execute(() -> BoxRenderer.accept(payload)));
        ClientPlayNetworking.registerGlobalReceiver(PlacedMarks.TYPE, (payload, context) -> context.client().execute(() -> PlacedRenderer.accept(payload)));
        ClientPlayNetworking.registerGlobalReceiver(BoryaBeds.TYPE, (payload, context) -> context.client().execute(() -> BedPawRenderer.accept(payload)));
        ClientPlayNetworking.registerGlobalReceiver(ВерстакПоказ.TYPE, (payload, context) -> context.client().execute(() -> ВерстакПризрак.показ(payload.on(), payload.печка())));
        ClientPlayNetworking.registerGlobalReceiver(HomeZones.TYPE, (payload, context) -> context.client().execute(() -> PlacedRenderer.accept(payload)));
        ClientPlayNetworking.registerGlobalReceiver(HoldKeys.TYPE, (payload, context) -> {
            class_310 client = class_310.method_1551();
            client.field_1690.field_1894.method_23481(payload.forward());
            client.field_1690.field_1867.method_23481(payload.sprint());
            client.field_1690.field_1903.method_23481(payload.jump());
            if (client.field_1724 != null) {
                client.field_1724.method_5728(payload.sprint());
            }
        });
        ClientPlayConnectionEvents.DISCONNECT.register((handler, client) -> {
            PathDebugRenderer.forget();
            RouteDebugRenderer.forget();
            BoxRenderer.forget();
            PlacedRenderer.forget();
            BedPawRenderer.forget();
            ВерстакПризрак.forget();
            client.field_1690.field_1894.method_23481(false);
            client.field_1690.field_1867.method_23481(false);
            client.field_1690.field_1903.method_23481(false);
        });
        ClientTickEvents.END_CLIENT_TICK.register(Bubbles::слушать);
        ClientTickEvents.END_CLIENT_TICK.register(МирЗагруженКлиент::тик);
        КамераПовтора.init();
        HudRenderCallback.EVENT.register((холст, доля) -> BubbleHud.draw(холст));
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            WalkerWatch.tick(client);
            Tracer.tick(client);
            boolean можно = SkillsScreen.можноОткрыть(client);
            while (openSkills.method_1436()) {
                if (!можно || client.field_1755 != null) continue;
                client.method_1507((class_437)new SkillsScreen());
            }
            if (client.field_1755 == null && client.field_1724 != null) {
                MineProgress.вИгре();
            }
            if (SkillsScreen.шахтуСразу && client.field_1724 != null) {
                if (client.field_1755 == null) {
                    client.method_1507((class_437)new SkillsScreen());
                } else {
                    class_437 patt0$temp = client.field_1755;
                    if (patt0$temp instanceof SkillsScreen) {
                        SkillsScreen главный = (SkillsScreen)patt0$temp;
                        главный.шахтуЕслиМожно();
                    }
                }
            }
            while (openMark.method_1436()) {
                if (client.field_1755 != null || client.field_1724 == null) continue;
                MarkScreen.открыть(client);
            }
            boolean колесоМожно = WheelScreen.можноОткрыть(client);
            while (openWheel.method_1436()) {
                class_3965 блок;
                if (!колесоМожно || client.field_1755 != null || client.field_1724 == null) continue;
                class_239 patt0$temp = client.field_1765;
                long смотрю = patt0$temp instanceof class_3965 && (блок = (class_3965)patt0$temp).method_17783() == class_239.class_240.field_1332 ? блок.method_17777().method_10063() : Long.MIN_VALUE;
                ClientPlayNetworking.send((class_8710)new WheelAsk(смотрю));
            }
            while (togglePlaced != null && togglePlaced.method_1436()) {
                int режим = PlacedRenderer.toggle();
                if (client.field_1724 == null) continue;
                class_746 class_7462 = client.field_1724;
                class_7462.method_7353((class_2561)class_2561.method_43470((String)(switch (режим) {
                    case 1 -> "[дом] поставленное игроком";
                    case 2 -> "[дом] примерная зона";
                    default -> "[дом] скрыто";
                })), true);
            }
            PlacedRenderer.tick(client);
            while (toggleRoute != null && toggleRoute.method_1436()) {
                int mode = RouteDebugRenderer.cycle();
                FaceLayer.lasers(mode != 0);
                if (client.field_1724 == null) continue;
                class_746 class_7463 = client.field_1724;
                class_7463.method_7353((class_2561)class_2561.method_43470((String)(switch (mode) {
                    case 1 -> "[маршрут] плитки";
                    case 2 -> "[маршрут] плитки с номерами";
                    default -> "[маршрут] выключено";
                })), true);
            }
            while (togglePaths != null && togglePaths.method_1436()) {
                PathDebugRenderer.toggle();
                if (client.field_1724 == null) continue;
                client.field_1724.method_7353((class_2561)class_2561.method_43470((String)(PathDebugRenderer.isEnabled() ? "[маршруты] показ включён" : "[маршруты] показ выключен")), true);
            }
            while (toggleEyes != null && toggleEyes.method_1436()) {
                EyesDebugRenderer.toggle();
                if (client.field_1724 == null) continue;
                client.field_1724.method_7353((class_2561)class_2561.method_43470((String)(EyesDebugRenderer.isEnabled() ? "[глаза] показ фильтров включён" : "[глаза] показ фильтров выключен")), true);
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

