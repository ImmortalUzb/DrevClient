# Grave Client

A lightweight, client-side Fabric mod for Minecraft **1.21.11**, built with Java 21.

## Identity
- Dark graphite interface with a restrained violet accent
- Custom Grave monogram and wordmark in the ClickGUI
- Category navigation and module state chips
- English default with Uzbek keybind localization
- Lightweight rendering; no blur shaders or heavy visual effects

## Install
1. Install Minecraft 1.21.11, Fabric Loader, and Fabric API.
2. Download the `graveclient-0.2.0.jar` from the successful GitHub Actions build artifact.
3. Place the JAR in your Minecraft `mods` folder.

## Build
Run `gradle build` with Java 21. The remapped JAR is generated in `build/libs/`. GitHub Actions builds the project on each push and uploads the JAR as an artifact.

## Open the menu
Press **Right Shift** in-game.

## Current scope
The repository is an early client-side foundation: ClickGUI, module registry, keybind, and automatic module-state persistence. Several listed modules are placeholders and are not implemented gameplay features yet. Practice-oriented visualization only; no automated attacks against multiplayer players.

## License
MIT
