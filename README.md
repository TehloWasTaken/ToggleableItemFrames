> **This is an unofficial fork.** It continues [Toggle Item Frames](https://modrinth.com/mod/toggle-item-frames) by [lamaprogramer](https://modrinth.com/user/lamaprogramer), which currently stops at Minecraft 1.21.10. The idea, the original code and the icon are all theirs. I only keep the mod working on newer versions. Please report problems with this fork [here](https://github.com/TehloWasTaken/ToggleableItemFrames/issues), not to the original author.

# Toggle Item Frames Continued

Make item frames invisible, or visible again, without commands.

## Features

- **Toggle a frame:** sneak + right-click it with an empty hand. *(Needs the mod on the server, or singleplayer.)*
- **Find hidden frames:** hold an item frame or glow item frame to see every invisible frame around you. *(Needs the mod on the client.)*
- **Servers without the mod:** all item frames look invisible to you by default. You can turn this off. *(Needs the mod on the client.)*

Players without the mod can still join a server that has it, and can toggle frames there too.

## Requirements

- Minecraft Java Edition 26.1 to 26.4, one file for all of them
- Fabric Loader 0.19.0 or newer, and [Fabric API](https://modrinth.com/mod/fabric-api)
- Optional: [Mod Menu](https://modrinth.com/mod/modmenu) for the settings screen

## Settings

Change these in Mod Menu or in `config/toggleableitemframes.json`:

| Setting | Default | What it does |
|---|---|---|
| `showInvisibleFramesWhenHeld` | `true` | Shows invisible frames while you hold an item frame |
| `invisibleIfNotSupportedByServer` | `true` | Hides all frames on servers without the mod |

## Switching from the original

Remove the original jar and add this one. Don't install both: they use the same mod ID. Your settings and invisible frames are kept.

## Removing the mod

Invisible frames stay invisible, because that is a vanilla feature. To show all frames in loaded chunks again, run:

```
/execute as @e[type=item_frame] run data merge entity @s {Invisible:0b}
/execute as @e[type=glow_item_frame] run data merge entity @s {Invisible:0b}
```

## Changes from the original

- Works on Minecraft 26.1 to 26.4
- The client and server no longer need exactly the same mod version
- The two settings now work independently of each other
- A damaged or empty config file falls back to the defaults
- Simpler settings screen

## Credits

- **Original mod, code and icon:** lamaprogramer / Iamaprogrammer ([Modrinth](https://modrinth.com/mod/toggle-item-frames), [GitHub](https://github.com/lamaprogramer/ToggleableItemFrames))
- **Fork maintainer:** TehloWasTaken ([GitHub](https://github.com/TehloWasTaken/ToggleableItemFrames))

Released under the MIT License, the same as the original.

## Building

Needs Java 25. The jar ends up in `build/libs`.

```
./gradlew build
```

The mod is compiled against the oldest supported version. To run the game tests on a newer one:

```
./gradlew runGameTest -Pminecraft_version=26.4 -Pfabric_version=0.169.4+26.4
```
