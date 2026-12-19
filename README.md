# FightPreset

A client-side Fabric mod for Minecraft 1.21.11. Save a player inventory layout and compare the current inventory against it.

## Controls
- `H`: toggle inventory comparison overlay (planned in the next implementation milestone).
- `Right Shift`: open the preset manager.

## Features in this source snapshot
- Client-only Fabric entrypoint.
- JSON persistence in `.minecraft/config/fightpreset.json`.
- Capture the current player inventory into a named preset.
- Activate and delete saved presets from an in-game manager screen.
- Preset data stores item identifiers, slot indices and stack counts.

## Build
Requirements: Java 21 and Git.

```bash
git clone <your-repository-url>
cd FightPreset
./gradlew build
```

On Windows use `gradlew.bat build`. The jar is generated in `build/libs/`.

## Import into GitHub
1. Create a new empty repository named `FightPreset`.
2. Extract this project.
3. Run `git init`, `git add .`, `git commit -m "Initial FightPreset project"`.
4. Add the GitHub repository as `origin` and push the `main` branch.

## Current development status
This is an initial source scaffold, not a finished release. The visual slot overlay (green/red backgrounds and translucent ghost item rendering), complete icon picker, preset editing, and automated client testing still need implementation. Do not publish it as a finished mod yet.
