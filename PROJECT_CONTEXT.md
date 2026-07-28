# ⚙️ A Quiet Machine: You're Still Here — Technical Context

## 1. Visión e Identidad del Proyecto
- **Nombre:** A Quiet Machine: You're Still Here
- **Género / Tema:** Horror psicológico / Gothic Steampunk Survival.
- **Enfoque de Juego:** Progresión industrial con Create + ambiente opresivo de aislamiento, terror implícito y perturbación mental sin spam de monstruos violentos.

## 2. Especificaciones Técnicas
- **Motor / Versión:** Minecraft 1.20.1 (Forge / NeoForge).
- **Pipeline de Renderizado:** Embeddium + Oculus (Shaders). `oculus.properties` indica `enableShaders=true` y `shaderPack=ComplementaryUnbound_r5.8.1.zip`. Existe `config/immediatelyfast.json`, pero no se detecta un jar `ImmediatelyFast` en `/mods/`.
- **Control de Versiones:** Git / GitHub. `.gitignore` excluye carpetas pesadas como `/mods/`, `/saves/`, `/logs/`, `/crash-reports/`, `/resourcepacks/`, `/shaderpacks/`, y también `.fabric/` / `.mixin.out/`.

## 3. Arquitectura y Estructura de Archivos
- Resumen rápido de las carpetas activas en este repositorio:
  - `config/`: Ajustes finos de balance, rendimiento y mecánicas de los mods. Incluye `thewatcher-common.properties`, `oculus.properties`, `immediatelyfast.json`, `modernfix-common.toml`, `modernfix-mixins.properties`, `embeddium-mixins.properties`, `midnightlurkerconfig.json`, `presencefootsteps/userconfig.json`, `sanity_renewed/default.toml` y muchos otros archivos de configuración.
  - `mods/`: Biblioteca de mods instalada en el workspace con Create, horror, rendimiento y utilidades.
  - `resourcepacks/`: Recursos gráficos/sonoros integrados presentes en el workspace y excluidos por `.gitignore`.
  - `local/`: Datos de caché específicos de asistentes y mods, por ejemplo `local/crash_assistant/mod_data_cache_v4`.
  - `kubejs/` o `crafttweaker/`: no se detectó carpeta `kubejs/` ni `crafttweaker/` en el repositorio raíz. No se encontraron scripts `.zs` ni carpetas de scripting.
- Notas adicionales:
  - El directorio `mods/` existe en el workspace, pero está aislado del repositorio por `.gitignore`.
  - La personalización del modpack parece gestionarse principalmente con archivos de configuración, no con scripts de KubeJS/CraftTweaker.

## 4. Núcleos Mecánicos y Modsets
Enumera y clasifica brevemente los mods clave detectados en las configuraciones:
- **Steampunk / Industria:**
  - `create-1.20.1-6.0.8.jar`
  - Addons de Create: `create_central_kitchen-1.20.1-for-create-6.0.8-1.5.0.jar`, `create_connected-1.2.3-mc1.20.1-all.jar`, `createaddition-1.20.1-1.3.3.jar`, `createbigcannons-5.11.4-mc.1.20.1-forge.jar`, `create_cold_sweat-1.1.2.jar`, `create_enchantment_industry-1.4.0-for-create-6.0.8.jar`, `createcobblestone-1.4.11+forge-1.20.1-142.jar`, `createdeco-2.0.3-1.20.1-forge.jar`, `createdieselgenerators-1.20.1-1.3.12.jar`, `creategoggles-1.20.1-6.1.1-[FORGE].jar`, `createbetterfps-1.20.1-1.1.2.jar`, `createhalitosis-1.0.2.jar`, `create_snt-0.6.9_forge.jar`, `better_create-1.0.0-forge-1.20.1.jar`, `bellsandwhistles-0.4.5-1.20.x-Create6.0+.jar`.
- **Terror / Atmósfera:**
  - `the-watcher-0.1.9-forge.jar`
  - `the_midnight_lurker_3.3.7.jar`
  - `SanityRenewed-20.1.1-mc1.20.1-forge.jar`
  - `PresenceFootsteps-1.20.1-1.9.1-beta.1.jar`
  - `moonlight-1.20-2.16.34-forge.jar`
  - Ambientación adicional: `Horror Day Light Cycle Ambience V1.0.0.jar`, `horror_element_mod-1.6.3-forge-1.20.1.jar`, `ExpandedCaveSounds-forge_neoforge-1.20.1-0.1.0.jar`, `DarkPaintings-Forge-1.20.1-17.0.6.jar`, `PaintersInc-1.20.1-1.0.0-forge.jar`, `rottencreatures-forge-1.20.1-1.1.0.jar`.
- **Combate / Táctica:**
  - No se detecta `TACZ` en la lista actual de mods.
  - El combate se apoya en `ScorchedGuns-0.5.5-1.20.1.jar`, `scorched_guns_blueprint_recipes-1.0.0-forge-1.20.1.jar`, `scorched_custom_compat-1.0.0-forge-1.20.1.jar`, `gunpowered-1.1.1-forge-1.20.1.jar`.
- **Rendimiento / Gráficos:**
  - `embeddium-0.3.31+mc1.20.1.jar`
  - `oculus-mc1.20.1-1.8.0.jar`
  - `modernfix-forge-5.27.66+mc1.20.1.jar`
  - `ferritecore-6.0.1-forge.jar`
  - Soporte adicional: `moonlight-1.20-2.16.34-forge.jar`, `dynamic-fps-3.11.4+minecraft-1.20.0-forge.jar`, `FastSuite-1.20.1-5.1.2.jar`, `fastasyncworldsave-1.20.1-2.6.jar`, `BadOptimizations-2.4.1-1.20.1.jar`, `createbetterfps-1.20.1-1.1.2.jar`, `betterbiomereblend-1.5.3.jar`.

## 5. Reglas de Modificación y Estado Actual
- **TheWatcher (Miedo/Fear System):** El archivo `config/thewatcher-common.properties` está activo. Los valores actuales son:
  - `environmentalEventsEnabled=true`
  - `shadowFearThreshold=100`
  - `actionEchoesEnabled=true`
  - `itemHauntingEnabled=true`
  - `fearDecreaseMultiplier=1.5`
  - `animalStaringEnabled=true`
  - `fearBarAnchor=RIGHT`
  - `torchFearReduction=0.6`
  - `fearIncreaseMultiplier=0.2`
  - `hotbarDriftEnabled=true`
  - `shadowEnabled=true`
  - `fakeCrashEnabled=true`
- **Regla General para IAs:** Cualquier cambio en la configuración debe priorizar el rendimiento sin romper el motor de `Oculus`/`Embeddium` ni sobrecargar el ciclo de eventos en segundo plano. Evitar modificaciones que generen incompatibilidades de renderizado o activen opciones gráficas conflictivas con el pipeline actual.
- **Estado actual:**
  - El modpack combina progresión industrial y terror ambiental.
  - La personalización principal se realiza mediante archivos de configuración de mods, no mediante scripts de KubeJS/CraftTweaker en el repositorio raíz.
  - `TheWatcher` está configurado para mantener amenaza y ruptura de cuarta pared, con miedo lento (`fearIncreaseMultiplier=0.2`) y recuperación de miedo más rápida (`fearDecreaseMultiplier=1.5`).
