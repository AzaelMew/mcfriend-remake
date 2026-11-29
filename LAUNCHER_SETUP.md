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
- Минимальный набор модов: fabric-api, mcfriend, millida-mod, cloth-config.
  Оптимизаторы остаются `*.jar.disabled`.
- JAR в mods заменён на новый (с чатом): `md5 15307afd…`, проверен `unzip -t`.

## Откат
Бэкапы: `.bak-20261128-105056` (конфиг), `.bak-20261128-10xxxx` (JAR/конфиги).

```bash
cd ~/.local/share/net.millida.launcher/minecraft
cp loader-cache/fabric-1.21.1-0.20.1-profile.json.bak-20261128-105056 loader-cache/fabric-1.21.1-0.20.1-profile.json
cd profiles/Minecraft12112/mods
for f in *.disabled; do mv "$f" "${f%.disabled}"; done
```
