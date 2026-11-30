# Отчёт: Forge-порт «Бори» через bytecode-remap + шимы

## Результат сборки

```
cd forge && ./gradlew build
-> forge/build/libs/mcfriend-forge-1.0.0.jar  (4,9 МБ, 838 классов)
```

В JAR есть **вся игровая логика** из root `src/`, а не 13 классов, как в
первой версии порта:

```
net/donila/friend/entity/BoryaEntity.class
net/donila/friend/task/Tasks.class, TaskRegistry.class, все task-классы
net/donila/friend/talk/Bubble.class, Lines.class, Talk.class
net/donila/friend/move/*, home/*, diary/*, skills/*, client/* ...
net/fabricmc/**  — 44 шима Fabric API поверх Forge API
```

Проверка: `unzip -l build/libs/mcfriend-forge-1.0.0.jar | grep -c '\.class'` → **838**.
Текущая сборка 1.2.1: `mcfriend-forge-1.2.1.jar` → **849 классов**, `unzip -t` OK;
в байткоде есть правка `FightScreen` (`removeIf` в `следующее()`).

## Механизм (по образцу `neoforge/`)

1. `tools/mcfriend-1.3.0-named.jar` — уже скомпилированная Fabric-логика
   (Yarn-имена, 758 классов). Пересоздан из корневого
   `build/libs/mcfriend-1.2.1.jar` ремапом intermediary → named
   (Yarn 1.21.1+build.3), поэтому порты содержат актуальные правки 1.2.1.
   Раньше здесь лежал `mcfriend-1.0.0-named.jar` (747 классов) — из-за этого
   правки после 1.0.0 в порты не попадали.
2. `tools/yarn-to-mojang-full.tiny` — FULL tiny-v2: Yarn → Mojang для
   **классов, полей и методов**. В оригинале NeoForge-агента мапились только
   классы, из-за чего в байткоде оставались `Identifier.of`, `getServerWorld`
   и другие Yarn-имена; это исправлено генератором `tools/make_full_tiny.py`
   (объединение Fabric Yarn v2 + Mojang official mappings по obf-дескрипторам).
3. `gradle:remapGame` — `tiny-remapper` (named → mojang).
4. `gradle:patchGame` — `tools/java/GamePatcher.java` (ASM) дополнительно
   правит остаточные вызовы ванильных методов/полей по `tools/member-map.json`.
5. `compileOnly remapped/mcfriend-game-patched.jar` — шимы компилируются
   против переименованной логики; `jar` включает её в итоговый JAR.
6. Шимы `net.fabricmc.*` переведены на Forge:
   `FMLPaths`/`FMLEnvironment`, `MinecraftForge.EVENT_BUS` + `IEventBus`,
   `RegisterCommandsEvent`, `TickEvent`, `PlayerInteractEvent`, `BlockEvent`,
   DeferredRegister-мост для атрибутов, `ChannelBuilder`/`SimpleChannel`
   (`PayloadFlow`, `PacketDistributor`) вместо Fabric networking.
7. `@Mod("mcfriend")` — `net.donila.friend.forge.McFriendForge`.

## Что реально работает (проверено на выделенном сервере Forge 1.21.1-52.1.21)

- Мод обнаруживается Forge, `@Mod` конструируется, шимы и event bus
  инициализируются без `NoSuchMethodError` (первоначальный `ResourceLocation.of`
  исправлён полным remap + ASM-патчем).
- Сущности `mcfriend:friend`, `mcfriend:walker`, `mcfriend:borya`
  **реально регистрируются** в реестрах Forge (в логе видны их ID).
- Сервер доходит до `Done (12 s)!` без crash.
- Сборка и JAR стабильны; class count 838 ≈ 836 у NeoForge-порта.

## Честный список пробелов (полный рантайм-порт НЕ закончен)

1. **Инициализация игровой логики прерывается**: при вызове
   `FriendEntity.createAttributes()` Forge бросает
   `IllegalStateException: Trying to access unbound value
   'forge:swim_speed'`. Fabric-код создаёт атрибуты в `@Mod`-конструкторе,
   а Forge связывает holder атрибутов позже. В итоге:
   `Entity ... has no attributes`,события/задачи/диалоги **не работают в рантайме**,
   хотя их классы есть в JAR.
2. Попытка перенести инициализацию на `RegisterEvent`/`EntityAttributeCreationEvent`
   упирается в другую проблему Forge 52: прямые `Registry.register` из Fabric-кода
   Calls `NamespacedWrapper`: `Registry is already frozen` /
   `Can not register to a locked registry`. Для корректной работы нужна
   замена прямых регистраций на `DeferredRegister` (или ранний вызов до
   заморозки реестров) — это следующий шаг, в этой итерации не сделан.
3. Временный `RegistryAccessHack` снимает `frozen`/`locked` через reflection;
   он позволяет регистрацию сущностей, но не решает проблему holder-ов атрибутов
   и не рекомендуется для продакшена.
4. Миксины оригинала (18+4) по-прежнему отключены: в `mcfriend-forge.mixins.json`
   пустые списки. Клиентский HUD/world-render не подключён (у Forge 52.1 нет
   `RenderGuiEvent`, а `RenderLevelStageEvent` не даёт `PoseStack`).
5. Сеть: `Bridge.registerPayloads()` теперь вызывается после game-init; на
   рабочем сервере зарегистрированных payload может быть 0, потому что
   game-init обрывается до `PayloadTypeRegistry.register`.
6. Проверка шла из ASCII-копии `/tmp/opencode/mcfriend-forge-test` из-за
   бага Forge 52 `Bad escape` на кириллическом пути проекта; в обычном пути
   `runServer` тоже падает до загрузки мода.
7. По ошибке был один раз вызван `./gradlew build` из корня (из-за ошибки в пути),
   что пересобрало `build/libs/mcfriend-1.0.0*.jar` — содержимоеFabric-мода
   от этого не изменилось, но факт фиксирую.

## Итог

Цель «JAR содержит ~836 классов и собирается» **достигнута**: 838 классов,
сборка проходит. Цель «играбельный мод» **не достигнута**: из-за разницы в
модели регистраций Forge инициализация логики обрывается на атрибутах;
сервер грузится, но Боря не спавнится и задачи не работают. Дальнейший шаг —
перевод всех прямых `Registry.register`/создания атрибутов на Forge
`DeferredRegister`/`EntityAttributeCreationEvent` до вызова game-init.
