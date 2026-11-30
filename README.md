# BK Client

Samodzielny mod klienta Minecraft **1.21.4 / Fabric / Java 21**.

## Moduły

W modzie pozostają moduły NoPush i Tracers.

- **NoPush** — niezależne wyłączanie wypychania przez graczy, płyny i bloki.
- **Tracers** — linie do pozostałych graczy.

## Sterowanie

- **Prawy Shift** — otwiera ClickGUI.
- **O** — włącza lub wyłącza tracery graczy.
- Bind Air Freeze można zmienić w GUI.
- Tracery można również włączać i wyłączać w GUI.
- Konfiguracja jest zapisywana w `.minecraft/config/bkclient.json`.

## Build

Wymagane: Java 21, Gradle 8.10, Minecraft 1.21.4 i Fabric Loader 0.16+.

```bash
gradle build
```

Plik moda powstaje w `build/libs/`. GitHub Actions buduje projekt przy każdym pushu do main i publikuje artefakt BK-Client-Mod.
