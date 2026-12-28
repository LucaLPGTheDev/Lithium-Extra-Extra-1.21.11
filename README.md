# Lithium-Extra-Extra-1.21.11

A Fabric client mod for Minecraft Java Edition 1.21.11.

## Requirements

- Java 21
- Gradle 8.14 or newer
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

The keybind is displayed as **Open Debug Menu**. The default key uses the physical semicolon-key position: this is the Ä key on a German QWERTZ keyboard. Press it to toggle the registered modules.

## Included

- Central module registration and enable/disable lifecycle.
- Cart telemetry while riding a minecart: position, velocity, and nearby rail block coordinates.
- Rail detection using the vanilla rail block tag.
- One client tick event registration and one shared toggle keybind.

Projectile tracking, combat automation, and ignition automation are not part of this implementation.

## License

MIT
