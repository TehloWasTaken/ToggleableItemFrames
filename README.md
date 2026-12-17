<div align="center">
  <h1>Toggle Item Frames Continued</h1>
  <p>Make item frames invisible, no commands needed.</p>
  <img src="https://img.shields.io/badge/Mod_Loader-Fabric-black?style=for-the-badge&labelColor=black&color=%231bd96a" title="Mod Loader" alt="Mod Loader: Fabric">
  <img src="https://img.shields.io/badge/Game_Versions-26.1_--_26.4-black?style=for-the-badge&labelColor=black&color=%231bd96a" title="Game Versions" alt="Game Versions: 26.1 - 26.4">
  <img src="https://img.shields.io/badge/Side-Client_and_Server-black?style=for-the-badge&labelColor=black&color=%231bd96a" title="Side" alt="Side: Client and Server">
  <p><b>Unofficial fork of <a href="https://modrinth.com/mod/toggle-item-frames">Toggle Item Frames</a> by <a href="https://modrinth.com/user/lamaprogramer">lamaprogramer</a>, updated for newer Minecraft versions.</b></p>
</div>

## Description

This mod makes item frames easier to build with by allowing you to toggle the visibility of item frames! This is normally possible only through commands, however this mod provides an easier, more survival-friendly, method of creating and managing invisible item frames.

## Features

- **Toggle visibility:** sneak + right-click an item frame with an empty hand. *(Server)*
- **Find hidden frames:** hold an item frame to make surrounding invisible frames visible. *(Client)*
- **Clean look everywhere:** item frames are invisible by default on servers without the mod. *(Client)*
- **Configurable:** both client features can be turned off through [Mod Menu](https://modrinth.com/mod/modmenu) or the config file.

Works with regular and glow item frames. Players without the mod can still join and toggle frames on a server that has it.

## Uninstalling

Invisible item frames are a vanilla feature, so they stay invisible after removing the mod. Use this command to make loaded item frames visible again:

```
/execute as @e[type=item_frame] run data merge entity @s {Invisible:0b}
```

For glow item frames, use `glow_item_frame` instead.

## Credits

All credit for the idea, original code and icon goes to [lamaprogramer](https://modrinth.com/user/lamaprogramer). This fork is maintained by [TehloWasTaken](https://github.com/TehloWasTaken), so please report any problems [on its own issue page](https://github.com/TehloWasTaken/ToggleableItemFrames/issues).
