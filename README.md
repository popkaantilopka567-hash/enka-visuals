# Enka Visuals

Client-side Fabric project for Minecraft Java 1.21.11. The supplied Object Sans Heavy font is included in the resources as a brand asset; Minecraft's built-in GUI font is used for this first playable pass.

## Included

- Right Shift opens and closes the Enka Visuals menu.
- A burgundy, warm white, and sand-colored menu with Visuals, HUD, and Client tabs.
- Working toggles for a custom crosshair, compact health/status card, and active-effect panel.
- Additional visual-module cards are shown as coming soon and are not wired yet.
- No combat automation, targeting assistance, or server-side behavior.

## Build

Use JDK 21 or newer and Gradle 8.14 or newer. From this folder run `gradle build`; the remapped mod jar will be under `build/libs/`. Install Fabric Loader and Fabric API for Minecraft 1.21.11, then place the jar in the instance's `mods` folder.

The initial project does not include a Gradle wrapper. Open the folder in an IDE with Gradle support or install Gradle to build it.
