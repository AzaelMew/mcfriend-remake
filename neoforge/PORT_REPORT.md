# Отчёт: NeoForge-порт «Бори»

## Состояние сборки

```
./gradlew -p neoforge build   -> BUILD SUCCESSFUL
neoforge/build/libs/mcfriend-neoforge-1.0.0.jar — ~4,9 МБ, 836 классов
```

В JAR входит **вся игровая логика Fabric-версии** (remap байткода Yarn→Mojang
через tiny-remapper + ASM `RefFixer`), включая `BoryaEntity`, все задачи,
диалоги, move/home/skills/client, и 40+ шимов `net.fabricmc.*` поверх NeoForge.

## Что исправлено в этой итерации

- Шим `net.fabricmc.fabric.api.event.Event` был **интерфейсом**, а реальный
  Fabric `Event` — класс; из-за этого был `IncompatibleClassChangeError` при
  `Event.register`. Переделан в класс — ошибка ушла.
- Добавлены остаточные маппинги Yarn→Mojang в `tools/ref-fixes.tsv`:
  `Item.Properties.maxCount→stacksTo`, `Registries.ITEM_GROUP→CREATIVE_MODE_TAB`,
  `ResourceLocation.ofVanilla→withDefaultNamespace`, `ResourceKey.of→create`,
  `EntityDataSerializers.NBT_COMPOUND→COMPOUND_TAG`,
  `SynchedEntityData.registerData→defineId`.

## Честный список пробелов (порт НЕ пригоден для игры)

Сервер NeoForge 1.21.1 стартует до `Done`, но инициализация мода обрывается:

```
Боря: ошибка инициализации серверной части
NullPointerException: Trying to access unbound value:
ResourceKey[minecraft:attribute / neoforge:swim_speed]
  at Peeper.createAttributes -> LivingEntity.createLivingAttributes
  -> McFriend.onInitialize
```

Причина та же, что и у Forge-порта: Fabric-код создаёт атрибуты сущностей
в конструкторе/`@Mod`-инициализации, а NeoForge связывает holder'ы атрибутов
позже. Сущности `mcfriend:*` поэтому не инициализируются; спавн и задачи
Бори в рантайме **не работают**, хотя getClass-ы присутствуют в JAR.

Для полного рантайма нужно перенести регистрацию сущностей и атрибутов на
`DeferredRegister` / `EntityAttributeCreationEvent` (как принято в NeoForge),
и заменить прямые `Registry.register` из Fabric-кода. Это отдельная работа.

## Как собрать

```bash
cd <корень проекта>
./gradlew -p neoforge build
# JAR: neoforge/build/libs/mcfriend-neoforge-1.0.0.jar
```

## Итог

- **Сборка:** зелёная.
- **Загрузка мода:** partially (ошибка атрибутов).
- **Геймплей:** не проверен/не работает в рантайме.
- Для игроков рекомендуется Fabric-сборка (полностью рабочая).
