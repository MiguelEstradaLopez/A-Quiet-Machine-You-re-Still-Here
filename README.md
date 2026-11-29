# A Quiet Machine: You're Still Here

Configuration, source code and technical record for the Forge 1.20.1 modpack **A Quiet Machine: You're Still Here**.

## Current state

- Phase 1B.2 is technically closed.
- Phase 1B.3.A is complete.
- Phase 1B.3.B is incomplete. TFMG has a confirmed unsafe `EntityHitResult` to `BlockHitResult` conversion in its goggle overlay path. Serene Better Winter has a confirmed model-wrapping conflict with Create 6.0.8 and `create_new_age:basic_energiser`.
- Dreamshift rift rendering and its cooldown work remain pending.
- Mineral audit data was recovered, remains partial, and has not been implemented.
- Progression, tools, minerals and loot remain proposals rather than completed implementation.

## Repository layout

- `aqmcore/` contains the AQM Core Forge source, Gradle wrapper and documentation.
- `modpack/config/` contains reproducible configuration, excluding runtime backups and caches.
- `modpack/kubejs/` contains AQM scripts, data and local assets.
- `modpack/curseforge-manifest.json`, `modpack/MOD_MANIFEST.csv` and `modpack/MOD_DEPENDENCY_MANIFEST.csv` describe the modpack dependency set. Third-party JARs are intentionally absent.

## Installation

Use Minecraft 1.20.1, Forge 47.4.10 and Java 17. Import the CurseForge manifest, acquire third-party dependencies from their authorised sources, then apply the configuration and KubeJS folders to the instance. Build AQM Core through its Gradle wrapper from `aqmcore/`.

The tracked files are project source, configuration and evidence. Worlds, logs, crash reports, caches, binary mods, personal launcher state, experimental profiles and backups are excluded.

## License and distribution

AQM-authored source and configuration are included for project maintenance. Every third-party mod, datapack, resource pack and binary remains subject to its own licence and distribution channel.
