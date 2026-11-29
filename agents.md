# Инструкции для агентов — мод «Боря» (mcfriend)

Проект: реверс-инженерный Fabric-мод «Боря» для Minecraft 1.21.1, Java 21.
Репозиторий: https://github.com/Serj-Kir/mcfriend-remake

## Что читать первым

1. `README.md` — обзор, команды, механики.
2. `FIXES.md` — хронология исправлений и почему они сделаны.
3. `DESLOP.md`, `LORE.md`, `PORT_PLAN.md`, `SERVER.md`, `VIRUS_SCAN.md`.
4. `.opencode/skills/mcfriend-mod/SKILL.md` — компактная карта кода.

## Жёсткие правила

- **Никогда не заменяй JAR в `mods/`, пока игра запущена** — это даёт
  `ZipException: invalid LOC header`. Проверяй `ps -eo args | grep '[M]illidaMinecraft'`.
  Перед заменой делай бэкап и проверяй `unzip -t`.
- Fabric — эталонная сборка. Forge/NeoForge собираются из переименованного
  байткода в `forge/` и `neoforge/`; их рантайм пока в разработке (атрибуты).
- Не меняй `src/`, `assets/` и `build.gradle` из подпроектов портов — только
  через корневой проект, затем пересобери порты.
- Серверный мод для Arclight живёт **вне репозитория**, в `../mcfriend-arclight/`.
  Не добавляй его в git.
- Не выдавай незавершённый порт за рабочий: проверяй BUILD SUCCESSFUL и
  состав JAR (`unzip -l ... | grep -c '\.class'`).

## Сборка и проверка

```bash
./gradlew build                       # Fabric
python3 tools/check_code.py           # полный чек компиляции и CFR-артефактов
bash prepare_publish.sh               # publish/: JAR + SHA256 + ZIP
bash make_release.sh                  # release/: ZIP по загрузчикам
bash make_source_zip.sh               # архив исходников
```

Порты:
```bash
(cd forge && ./gradlew build)         # у Forge свой Gradle 9.3.1
./gradlew -p neoforge build           # главный wrapper, память 1G в gradle.properties
```

Если Gradle-демон падает из-за памяти — уменьшай `org.gradle.jvmargs` до `-Xmx1G`.

## Структура кода

- `src/net/donila/friend/McFriend.java` — entrypoint, регистрации.
- `entity/BoryaEntity.java` — основная логика, состояние, NBT, атрибуты.
- `task/` — задачи; реестр в `task/TaskRegistry.java`; планировщик `task/Tasks.java`
  сортирует по `rank` по убыванию и останавливается при `rank <= current.rank`.
- `skills/` — `BoryaProgress`, `FightProgress`, `MineProgress`, `SkillTiers`,
  `BranchPoints`; три этапа у дружбы/сада/стада.
- `talk/Lines.java` + `assets/assets/mcfriend/lines/*.md` — диалоги. Новая
  константа обязательно регистрируется в списке загрузки (`НЕ_ЗВЕРИ` и т.д.).
- `client/skills/` — экраны навыков; узлы скрыты анимацией — смотри `началоКружка`.
- `mind/Llm.java` — AI-клиент; ключ/endpoint зашиты, не выноси в публичный конфиг.

## Известные ловушки

- `getMaxHealth()` final — бонус HP ставится атрибутом `GENERIC_MAX_HEALTH`.
- `Formatting.byId` отсутствует — используй массив констант и `getColorValue()`.
- `ScreenHandlerType` требует `(Factory, FeatureSet)`; `FeatureSet.empty()`.
- Кириллические имена классов ломают Loom dev-запуск — это не баг релиза.
- PluginScan ругается на `ClassLoader` — это чтение ресурсов, см. `VIRUS_SCAN.md`.

## Релизы

Версия поднимается в `build.gradle`, `assets/fabric.mod.json`, `neoforge/build.gradle`,
`forge/build.gradle` (`${version}` подставляется в mods.toml), плюс скрипты
`prepare_publish.sh`, `make_release.sh`. GitHub-релиз создаётся через `gh release create`.

## Git

- Репозиторий инициализирован в корне проекта, ветка `master`.
- Remote: `origin` → `https://github.com/Serj-Kir/mcfriend-remake.git` (публичный).
- Авторизация: `gh auth status` (токен в keyring). Если `git push` просит логин —
  повторить; `gh` авторизацию обновляет сам.
- Типовой цикл:
  ```bash
  git add -A
  git commit -m "короткое описание"
  git push origin master
  ```
- Проверять перед пушем: `git status -sb` (должно быть `master...origin/master`).
- `.gitignore` исключает `build/`, `.gradle/`, логи, ZIP-ы; бинарные JAR в
  `publish/` и `release/` при необходимости коммитятся как артефакты релиза.
- Теги релизов: `v1.1.0`, `v1.2.0`. Создавать через `gh release create <тег>
  --title "Боря X" --notes-file <changelog> <ассеты...>`; обновлять ассеты через
  `gh release upload <тег> ... --clobber`.
- Папка `../mcfriend-arclight/` (серверный мод для Arclight) **намеренно вне git** —
  не добавлять её в репозиторий.
