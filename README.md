# Dragon Mounts Patches (UNOFFICIAL)

An unofficial NeoForge port for Minecraft 1.21.1 of the JEI breed-variant support from [Dragon Mounts Patches](https://www.curseforge.com/minecraft/mc-mods/dragon-mounts-patches) by MuonR.

## What it does

When JEI is installed, the patch gives Dragon Mounts: Legacy's dragon spawn eggs and hatchable eggs a subtype based on their registered dragon breed. JEI can then show different breeds as separate entries instead of merging them into one item.

This port reads Dragon Mounts: Legacy's 1.21.1 breed data component. It does not bundle Dragon Mounts: Legacy or any of its assets.

## Requirements

- Minecraft 1.21.1
- NeoForge 21.1.269 or newer in the 21.1 line
- JEI for NeoForge 1.21.1
- [Dragon Mounts: Legacy (NeoForge Port)](https://www.curseforge.com/minecraft/mc-mods/dragon-mounts-legacy-neoforge-port)

Install this add-on on the client with JEI and Dragon Mounts: Legacy. It does not add server-side gameplay.

## Compatibility note

The original 1.20.1 project also guarded Dragon Mounts' camera keybind while no player was active. The 1.21.1 Dragon Mounts: Legacy build already checks for a missing player before accessing the vehicle, so this port does not add a duplicate mixin for that behavior.

## Attribution and license

The original Dragon Mounts Patches project declares MIT in its CurseForge and Modrinth metadata and in its build configuration. This port retains that license and credits MuonR. The required Dragon Mounts: Legacy dependency is distributed separately under its own project terms.

Original source: https://github.com/muon-rw/DragonMountsPatches
Port source: https://github.com/JustHari01/Dragon-Mounts-Patches-1.21.1-NeoForge-Port

## AI assistance

The project icon was generated with AI. AI assistance was also used to adapt the JEI subtype integration to NeoForge 1.21.1 and review the release materials.
