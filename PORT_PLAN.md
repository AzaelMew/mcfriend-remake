# План порта на 3 загрузчика

## Почему один JAR на три загрузчика невозможен

- У Fabric, NeoForge и Forge **разные точки входа**, системы событий, сети и
  регистрации. В исходнике ~200 обращений к Fabric API (`ServerTickEvents`,
  `UseBlockCallback`, `PayloadTypeRegistry`, `FabricLoader`, клиентские рендеры).
  Эти классы просто не существуют в Forge/NeoForge.
- Диапазон 1.21.1–1.21.11 требует **отдельных сборок под каждую минорную
  версию**: меняются маппинки, API данных и регистрации. Один JAR на весь
  диапазон Minecraft не принимает ни один загрузчик.
- Поэтому «3 JAR» = 3 независимых порта (минимум под 1.21.1), каждый со своей
  сборкой и своим набором зависимостей.

## Что реально можно сделать по шагам

1. **Fabric 1.21.1** — готов, рабочий JAR (`build/libs/mcfriend-1.0.0.jar`).
2. **NeoForge 1.21.1** — отдельный подпроект:
   - заменить `McFriend`/`McFriendClient` на `@Mod` + `FMLClientSetupEvent`/`FMLCommonSetupEvent`;
   - `FabricLoader.getConfigDir()` → `FMLPaths.CONFIGDIR.get()`;
   - события тиков/блоков/команд → `NeoForge.EVENT_BUS`;
   - `PayloadTypeRegistry`/`ServerPlayNetworking` → `RegisterPayloadHandlersEvent`;
   - entity/item/sound registration → `DeferredRegister`;
   - клиент: рендеры/экраны/клавиши → NeoForge equivalents;
   - микшины: свой `mixins.json` + refmap.
3. **Forge 1.21.1** — тот же подход с Forge API (`NetworkRegistry`, `RegisterCommandsEvent` и т.д.).
4. **1.21.11** — повторить сборки с маппингами 1.21.11 и адаптацией под новые API
   (в 1.21.2+ менялись data components, регистрации и часть клиентских событий).
5. **Больше контента** — новые задачи/предметы/реплики можно добавлять в общий
   слой, но только после того, как порты заработают.

## Оценка

Полный порт — это не «пересобрать», а переписать ~200 вызовов Fabric API плюс
отладка на каждом загрузчике. В одном проходе рабочие 3 JAR получить
нереально; нужно делать по одному загрузчику за раз, проверяя запуск.
