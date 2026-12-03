# SVisuals
A lightweight, customizable Fabric client mod for Minecraft **1.21.11**.

## Requirements
- Java 21
- Minecraft 1.21.11
- Fabric Loader and Fabric API for 1.21.11

## Build
Run `gradle build`. The remapped mod JAR is generated in `build/libs/`. GitHub Actions also builds the project on pushes and uploads the JAR as a workflow artifact.

## Open the ClickGUI
Press **Right Shift** in-game.

## Foundation in this initial commit
- Client entrypoint and ClickGUI keybind
- Category-based module registry
- Rounded-panel ClickGUI with category tabs
- Module toggles and automatic state persistence
- English and Uzbek language resources
- GitHub Actions build workflow

Visible modules are scaffolding/placeholders until their behavior is implemented and tested. This is not yet a complete ESP/HUD/combat client.

## Principles
- Standalone client-only mod; no external hacked-client dependency
- Minimal effects and background work
- Practice-oriented features only; no automated attacks against multiplayer players

## License
MIT
