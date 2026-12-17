<div align="center">
  <img src="https://img.shields.io/badge/Mod_Loader-Fabric-black?style=for-the-badge&labelColor=black&color=%231bd96a" title="Mod Loader" alt="Mod Loader: Fabric">
  <img src="https://img.shields.io/badge/Game_Versions-26.1_--_26.4-black?style=for-the-badge&labelColor=black&color=%231bd96a" title="Game Versions" alt="Game Versions: 26.1 - 26.4">
</div>

<div align="center">
  <h1>⚠️ This is an unofficial fork ⚠️</h1>
  <h3>All credit for this mod goes to the original creator, <a href="https://modrinth.com/user/lamaprogramer">lamaprogramer</a>.</h3>
  <p>The original stops at Minecraft 1.21.10. This fork only keeps it working on newer versions.<br>Please report issues with the button below, <b>not</b> to the original creator.</p>
  <a href="https://modrinth.com/mod/toggle-item-frames"><img src="https://img.shields.io/badge/Original_Mod-Toggle_Item_Frames-black?style=for-the-badge&labelColor=black&color=%23ff9800" alt="Original mod: Toggle Item Frames"></a>
  <a href="https://github.com/TehloWasTaken/ToggleableItemFrames/issues"><img src="https://img.shields.io/badge/Fork_Issues-Report_Here-black?style=for-the-badge&labelColor=black&color=%23ff9800" alt="Report issues with this fork"></a>
</div>

<div align="center">
  <h1>Description</h1>
</div>

This mod makes item frames easier to build with by allowing you to toggle the visibility of item frames! This is normally possible only through commands, however this mod provides an easier, more survival-friendly, method of creating and managing invisible item frames.

### As a side note:
As this mod is just an interface for vanilla features, if you want your invisible item frames to go back to normal **after** the mod is uninstalled, you'll have to use this command:

`/execute as @e[type=item_frame] run data merge entity @s {Invisible:0b}`

This will make all item frames in the loaded area visible again. For glow item frames, use `glow_item_frame` instead.

<div align="center">
  <h1>Features</h1>
</div>

- Toggle item frame visibility by sneak + right-click with an empty hand. (Server Only)

- Hold an item frame to make surrounding item frames visible. (Client Only)

- All item frames will be invisible by default on servers without the mod, this can be changed via config. (Client Only)
