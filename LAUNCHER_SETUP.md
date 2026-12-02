# Состояние лаунчера (последняя правка 10:50)

## Хронология вылетов
- 21.0.13.1 + G1 → SIGSEGV в `G1CMOopClosure` (дважды).
- 25 + ZGC → SIGSEGV в `ZBarrier::mark_from_old_slow_path`.
- 25 + G1, `-XX:-UseCompressedOops` → SIGSEGV в **C2-скомпилированном**
  `ThreadExecutor.runTasks()` на Render thread (`hs_err_pid103359.log`).
- Отдельно: `ZipException / MarkScreen` — я подменял JAR во время игры;
  исправлено, JAR целый (`unzip -t`).

## Сейчас
- Java **25**, G1, **compressed oops по умолчанию** (флаг убран).
- `-XX:TieredStopAtLevel=1` — только C1 JIT, **C2 выключен**: падение было
  именно в C2-коде. `-Xmx2G -Xms1G`.
- `-Xshare:off` — **CDS выключен**. Без этого флага в логе краша виден
  `sharing`, и JVM падает в `OopOopIterateBoundedDispatch<G1RebuildRemSetClosure>`
  при перестройке remembered set (issue #3, Temurin 25.0.5.1+2).
- Минимальный набор модов: fabric-api, mcfriend, millida-mod, cloth-config.
  Оптимизаторы остаются `*.jar.disabled`.
- JAR в mods заменён на новый (с чатом): `md5 15307afd…`, проверен `unzip -t`.

## Рекомендованные флаги (issue #3)

Рабочий набор для лаунчера (Java 25 + G1):

```
-Xmx2G -Xms1G -Xshare:off -XX:TieredStopAtLevel=1
```

Чего **не делать**:

- `-XX:-UseCompressedOops` — в сочетании с C2 даёт SIGSEGV в
  `ThreadExecutor.runTasks()` на Render thread.
- ZGC на Java 25 — SIGSEGV в `ZBarrier::mark_from_old_slow_path`.
- Включать CDS (`sharing` в строке `Java VM`) — см. краш выше.

Краш такого рода происходит на уровне JVM **до** загрузки мода: это не баг
кода «Бори». Если с указанными флагами вылет повторяется — попробуйте Java 21
(Temurin 21) с тем же набором флагов и приложите `hs_err_pid*.log` к issue.

Тестовый клиент Gradle (`./gradlew runClient`) использует тот же набор флагов —
`loom.runs.client.vmArgs` в `build.gradle`.

## Откат
Бэкапы: `.bak-20261128-105056` (конфиг), `.bak-20261128-10xxxx` (JAR/конфиги).

```bash
cd ~/.local/share/net.millida.launcher/minecraft
cp loader-cache/fabric-1.21.1-0.20.1-profile.json.bak-20261128-105056 loader-cache/fabric-1.21.1-0.20.1-profile.json
cd profiles/Minecraft12112/mods
for f in *.disabled; do mv "$f" "${f%.disabled}"; done
```
