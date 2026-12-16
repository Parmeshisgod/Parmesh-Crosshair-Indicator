# Parmesh's Crosshair Indicator

A client-side Fabric mod for Minecraft Java 26.3. It preserves the player's existing crosshair and draws four corner brackets around the screen centre while Minecraft has an entity selected under the crosshair. This includes players and pickable mobs/animals/other entities.

## Build requirements

- Minecraft Java 26.3
- JDK 25 (Minecraft 26.x uses Java 25)
- Fabric Loader 0.20.1 or newer
- Fabric API 0.166.2+26.3
- IntelliJ IDEA (recommended) or another Gradle-capable Java IDE

## Build the mod

1. Install JDK 25 and make sure your IDE's Gradle JVM is set to JDK 25.
2. Open this folder (`CrosshairIndicator`) as a Gradle project in IntelliJ IDEA.
3. Let Gradle sync and download the Minecraft/Fabric development dependencies.
4. Run the Gradle task `build`.
5. The mod JAR will be created in `build/libs/`.

Copy the JAR into `.minecraft/mods` alongside Fabric Loader and Fabric API for Minecraft 26.3.

## Current behaviour

- Draws white four-corner brackets around the centre crosshair.
- Leaves the normal crosshair untouched.
- Uses Minecraft's current targeted-entity result, so it responds to any entity Minecraft considers pickable and currently under the crosshair.
- The indicator is client-side; no server mod is needed.

## Customizing

Change `INDICATOR_COLOR`, `ARM_LENGTH`, `THICKNESS`, and `GAP_FROM_CENTER` near the top of `CrosshairIndicatorClient.java`, then rebuild.

## Important

This is the first source build, not a tested precompiled JAR. The 26.3 rendering APIs and toolchain are recent; if Gradle or the compiler reports an API mismatch, share the full error and we can patch it against your exact Fabric 26.3 environment.
