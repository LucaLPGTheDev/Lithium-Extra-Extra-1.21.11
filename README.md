# Lithium Extra++

A Fabric client mod for Minecraft Java Edition 1.21.11.

## Requirements

- Java 21
- Gradle 9.2.0 or newer
- Minecraft 1.21.11
- Fabric Loader 0.18.4+
- Fabric API 0.141.7+1.21.11

## Build

Run:

```sh
gradle build
```

The remapped mod JAR is written to `build/libs/`.

## Controls

- **Open Debug Menu**: default Ä key position on a German QWERTZ keyboard (GLFW semicolon key); toggles the Cart module.
- **Cycle Diagnostic Display**: F8; cycles through FULL, COMPACT, and PLAYER_ONLY layouts.

## Diagnostics

When the Cart module is enabled, the HUD displays the selected diagnostic layout:

- Player XYZ coordinates.
- Minecart riding status and minecart XYZ coordinates.
- Minecart velocity.
- Rail detection status and the nearest rail block coordinates.

Rail lookup searches a 5x3x5 block region around the minecart and selects the closest rail block center. The HUD uses Fabric's HudElementRegistry API. A single client tick event handles module updates and both keybinds.

This project provides read-only diagnostics. It does not automate combat or explosive placement.

## License

MIT
