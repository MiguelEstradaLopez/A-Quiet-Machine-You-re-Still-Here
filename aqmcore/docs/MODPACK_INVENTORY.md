# Inventario del Modpack — A Quiet Machine

> **Instancia:** `E:\CurseForge\Instances\A Quiet Machine - You're Still Here (1)`  
> **Minecraft:** `1.20.1` | **Forge:** `47.4.10` (`CONFIRMADO` en `minecraftinstance.json`)

---

## 1. Mods clave para el desarrollo de AQM Core [CONFIRMADO]

| Mod / Archivo JAR | Rol en AQM | Notas / Auditoría |
|---|---|---|
| `create-1.20.1-6.0.8.jar` | Núcleo industrial | + múltiples addons (`createaddition`, `createdieselgenerators`, `createbigcannons`, `Steam_Rails`, `tfmg`, etc.) |
| `betterdays-1.20.1-3.3.4.5-FORGE.jar` | Ciclo día/noche (20m/15m) | `speedMethod = "MINUTES"` |
| `SereneSeasons-forge-1.20.1-9.1.0.3.jar` | Estaciones | `sub_season_duration = 10`, `day_duration = 24000` |
| `incontrol-1.20-9.5.1.jar` | Reglas de spawn por día/luz/mob | `config/incontrol/spawn.json` |
| `dangerousstructures-1.1.0.jar` | Spawns en estructuras | Usa `MobSpawnType.NATURAL` + `onFinalizeSpawn` |
| `[forge]ctov-3.4.14.jar` | Aldeas mejoradas | 0 variantes zombi |
| `kubejs-forge-2001.6.5-build.26.jar` | Scripting | `EntityEvents.spawned` sin `MobSpawnType` |
| `ColdSweat-2.4.5.jar` | Temperatura | Futuro módulo `AQM Environment` |
| `ThirstWasTaken-1.20.1-1.4.0.jar` | Sed | Futuro módulo `AQM Hydration` |
| `VIVI2-Sleep-Deprived-Forge-1.20.1-0.0.1.jar` | Privación de sueño | Terror psicológico |
| `The-Man-From-The-Fog-1.4-1.20.1.jar` | Terror ambiental | — |
| `WhisperingSpirits-forge-1.20.1-v1.4.0.jar` | Terror ambiental | Limitado en `spawn.json` |
| `dreamshift-0.2.2-hotfix-forge.jar` | Terror / sueños | — |
| `door_knocker-forge-1.20.1-1.3.jar` | Terror ambiental | — |
| `ScorchedGuns-0.5.5-1.20.1.jar` | Armas de fuego | — |
| `Apotheosis-1.20.1-7.4.8.jar` | Progresión / encantamientos | — |
| `alexsmobs-1.22.9.jar` | Fauna | — |
| `YungsApi-1.20-Forge-4.0.6.jar` + `YungsBetter*` | Estructuras vanilla mejoradas | Compatibles con `StructureStart` |
| `DistantHorizons-forge-2.4.4-b-dev-1.20.1.jar` | LODs / renderizado lejano | — |
| `embeddium-0.3.31+mc1.20.1.jar` + `oculus-mc1.20.1-1.8.0.jar` | Renderizado / shaders | — |

---

## Corte vigente en SSD

El recuento físico verificado en E: es de **224 JAR activos**. Ambient está ausente, Dynamic Waters está en `mods` como `.jar.disabled` y Fast Async World Save 2.6 sigue activo. HDD Mode 1.0.0 está presente en las copias experimentales y ausente de los JAR activos de la instancia principal. La configuración y el caché de Crash Assistant de HDD Mode permanecen en la instancia. [Listado actual](E:/Dev/aqm-environment-install-1b1/production-jars-224-ssd.txt)

## Corte histórico de la implementación 1B.1

El corte físico del 28 de noviembre registra **225 JAR activos**. El propietario retiró `ambient-1.1.0.jar`, desactivó `dynamicwaters-14.0.0-forge-1.20.1.jar` y añadió `hddmode-1.0.0-forge1.20.1.jar`. Dynamic Waters está presente como `.jar.disabled`. `fastasyncworldsave-1.20.1-2.6.jar` sigue activo junto a HDD Mode. Los cortes de 226 y 227 anteriores se conservan como antecedentes. [Implementación y respaldo](ENVIRONMENT_STAGE_1B1_INSTALL.md) · [Lista física histórica](E:/Dev/aqm-environment-install-1b1/production-jars-225.txt)

## Incorporaciones ambientales · 28 de noviembre de 2026

El corte ambiental anterior contenía 226 JAR activos directamente en `mods`. Este corte físico incluye los nueve archivos de la tabla y se conserva por separado del inventario histórico del 27 de noviembre. La versión indicada se cotejó con el descriptor o manifiesto local.

| Archivo activo | ID y versión | Dependencias y función |
| --- | --- | --- |
| `immersive_nature-1.20.1-1.5.0-forge.jar` | `immersive_nature` 1.20.1-1.5.0 | Moonlight y Kiwi 11.x. Create y compatibilidades de naturaleza opcionales. Crecimientos, erosión, nieve y fluidos. |
| `Kiwi-1.20.1-Forge-11.10.3.jar` | `kiwi` 11.10.3+forge | Biblioteca requerida por Immersive Nature. |
| `dafishingmod-1.0.0.jar` | `dafishingmod` 1.0.0 | Forge y Minecraft. Pesca con validación de bioma y altura, calidad regional y agotamiento persistente. |
| `soundofrain-0.6.0.jar` | `soundofrain` 0.6.0 | Forge y Minecraft. Sonidos de lluvia por material. |
| `dsrebirth-1.20.1-1.4.4.jar` | `dsrebirth` 1.4.4 | Forge y Minecraft. Cloth Config opcional. Ambiente, niebla, clima visual, sonidos, pasos y viento. |
| `ambient-1.1.0.jar` | `ambient` 1.0.0 interno, archivo 1.1.0 alfa | Forge y Minecraft. Estaciones, termodinámica, oxígeno y cultivos. Distinto de AmbientEnvironment y AmbientSounds. |
| `dynamicwaters-14.0.0-forge-1.20.1.jar` | `dynamicwaters` 14.0.0 | Forge 47.4.10+ y Minecraft 1.20.1. Hidrología con datapack de compatibilidad Tectonic y filtro propio para estructuras. |
| `createpickywheels-forge-1.20.1-6.0.8-6.jar` | `createpickywheels` 1.20.1-6.0.8-6 | Create 6+, Forge 47.1.3+ y Minecraft 1.20.1. Ruedas y molinos condicionados por fuente, bioma y entorno. |
| `particlerain-4.0.4-1.20.1-forge.jar` | `particlerain` 4.0.4 | Forge y Minecraft, cliente. Precipitación visual, salpicaduras y audio configurable. |

[Auditoría ambiental y propuestas individuales](ENVIRONMENT_ADDITIONS_AUDIT.md)

[Consolidación experimental Fase 1B.1](ENVIRONMENT_STAGE_1B1.md). Sus perfiles aislados contienen 225 JAR con Dynamic Waters y 224 sin él, excluyendo al Inspector de prueba. Se partió del corte principal de 226 JAR. En la lectura de cierre de Fase 1B.1 se contaron 227 por la incorporación observada de `hddmode-1.0.0-forge1.20.1.jar`. Ese JAR queda fuera de los resultados experimentales.


## 2. Corte del 2026-11-27

| Capa | Recuento | Fuente |
|---|---:|---|
| JARs físicos activos directamente en mods | 218 | Enumeración del directorio |
| Archivos .jar.disabled | 3 | Enumeración del directorio |
| Entradas JAR embebidas bajo los JARs activos | 206 | Apertura recursiva de archivos. Cuenta instancias empaquetadas, incluidas repeticiones y candidatos. |
| Dependencias que Forge añadió en ese arranque | 80 | logs/latest.log 14:33:24 |
| IDs Forge declarados en los JARs físicos activos | 218 | IDs únicos en META-INF/mods.toml, independientemente de su registro final |
| IDs Fabric declarados en los JARs físicos activos | 7 | Metadatos de distribución, incluidos archivos duales |
| Recuento declarado anterior | 219 | logs/modlist.txt. La cabecera no describe su método y no coincide con 218 JARs. |

Un conteo de módulos registrados exige el ModList efectivo de Forge del mismo arranque. Los archivos embebidos seleccionados pueden ser bibliotecas, aportar más de un módulo o quedar fuera del registro. No se deduce sumando las filas.

Desactivados observados. Antique Atlas 1.20.1.jar.disabled, Antique Atlas-1.20.1-8.0.1-Forge.jar.disabled y scguns_cnc-1.6.1.jar.disabled. La existencia de estas versiones desactivadas no implica que otro proveedor del atlas esté ausente.

La [auditoría de rendimiento](PERFORMANCE_MODS_AUDIT.md), [auditoría ambiental](ENVIRONMENT_INTEGRATION_AUDIT.md) y [auditoría de progresión](PROGRESSION_AUDIT.md) detallan las incorporaciones y su estado.

### JARs físicos activos y metadatos

Columnas. Archivo, IDs Forge declarados, ID Fabric declarado, JARs internos directos.

~~~text
[1.20.1] SecurityCraft v1.10.2.1.jar | securitycraft |  | 0
[forge]ctov-3.4.14.jar | ctov |  | 0
advanceddarkness_2.2.jar | examplemod |  | 0
AI-Improvements-1.20-0.5.2.jar | aiimprovements |  | 0
alexsmobs-1.22.9.jar | alexsmobs |  | 0
alexsmobsdelight-1.1.0.jar | alexsmobsdelight |  | 0
almanac-forge-1.20.1-1.26.11.1.jar | almanac |  | 1
AmbientSounds_FORGE_v6.3.11_mc1.20.1.jar | ambientsounds | ambientsounds | 0
amendments-1.20-2.2.6.jar | amendments |  | 1
ancient_remnants-1.0.2.2.jar | ancient_remnants |  | 0
AntiqueAtlas-RLCRAFT.jar | antiqueatlas |  | 0
Apotheosis-1.20.1-7.4.8.jar | apotheosis |  | 0
Apothic Supplementaries - Enchanting - 0.1.2a.jar | apothic_sups_enchanting |  | 0
ApothicAttributes-1.20.1-1.3.7.jar | attributeslib |  | 0
appleskin-forge-mc1.20.1-2.5.1.jar | appleskin |  | 0
architectury-9.2.14-forge.jar | architectury |  | 0
AttributeFix-Forge-1.20.1-21.0.5.jar | attributefix |  | 0
baguettelib-1.20.1-Forge-2.0.7.jar | baguettelib |  | 0
balm-forge-1.20.1-7.3.44.jar | balm |  | 1
bbetter_seasons-1.2.0-1.20.1.jar | bbetter_seasons |  | 0
bellsandwhistles-0.4.5-1.20.x-Create6.0+.jar | bellsandwhistles |  | 0
bettercombat-forge-1.9.0+1.20.1.jar | bettercombat |  | 1
BetterCompatibilityChecker-forge-4.0.8+mc1.20.1.jar | bcc |  | 0
betterdays-1.20.1-3.3.4.5-FORGE.jar | betterdays |  | 1
betterfpsdist-1.20.1-6.0.jar | betterfpsdist |  | 0
blueprint-1.20.1-7.1.5.jar | blueprint |  | 0
Bookshelf-Forge-1.20.1-20.2.15.jar | bookshelf |  | 0
BorderlessWindow-1.20-1.6.0.jar | borderlesswindow |  | 0
carryon-forge-1.20.1-2.1.2.7.jar | carryon |  | 1
caverns_and_chasms-1.20.1-2.1.3.jar | caverns_and_chasms |  | 1
cc_compat-1.3.0.jar | cc_compat |  | 0
cfwinfo-1.9.0+mc1.20.1.jar | cfwinfo |  | 0
Chunky-1.3.8.jar | chunky |  | 0
citadel-2.6.3-1.20.1.jar | citadel |  | 0
click-2.2.0.jar | click |  | 0
cloth-config-11.1.136-forge.jar | cloth_config |  | 0
ColdSweat-2.4.5.jar | cold_sweat |  | 0
connectivity-1.20.1-7.7.jar | connectivity |  | 0
Connector-1.0.0-beta.49+1.20.1.jar |  |  | 2
continuity-3.0.0+1.20.1.forge.jar | continuity | continuity | 0
copycats-3.0.10+mc.1.20.1-forge.jar | copycats |  | 1
corpsecurioscompat-1.20.1-Forge-4.2.1.jar | corpsecurioscompat |  | 0
corpse-forge-1.20.1-1.0.23.jar | corpse |  | 0
crafting_conveniences-0.1.2-forge-1.20.1.jar | crafting_conveniences |  | 1
CrashAssistant-forge-1.19-1.20.1-1.11.12.jar | crash_assistant |  | 2
cratedelight-26.07.01-1.20-forge.jar | cratedelight |  | 0
cratedelightcroptopia-24.12.27-1.20-forge.jar | cratedelightcroptopia |  | 0
Create Encased-1.20.1-1.8-ht2.jar | createcasing |  | 0
create_automated_blase_cakes-1.8.0-forge-1.20.1.jar | create_automated_blase_cakes |  | 1
create_cold_sweat-1.1.2.jar | create_cold_sweat |  | 0
create_connected-1.2.3-mc1.20.1-all.jar | create_connected |  | 1
create_easy_structures-0.2-forge-1.20.1.jar | create_easy_structures |  | 0
create_enchantment_industry-1.4.1-for-create-6.0.8.jar | create_enchantment_industry |  | 0
create_heat_js-1.20.1-0.0.6.jar | create_heat_js |  | 0
create_oxidized-0.1.2.jar | create_oxidized |  | 0
create_radar-0.4.6+mc1.20.1.jar | create_radar |  | 0
create_rustic_structures-1.0.0-forge-1.20.1.jar | create_rustic_structures |  | 0
create_snt-0.6.9_forge.jar | create_snt |  | 0
create_sophback_compat-1.0.jar |  |  | 0
create_winery-2.0.3-forge-1.20.1.jar | create_winery |  | 0
create-1.20.1-6.0.8.jar | create |  | 4
createaddition-1.20.1-1.3.3.jar | createaddition |  | 0
createbetterfps-1.20.1-1.1.3.jar | createbetterfps |  | 0
createbigcannons-5.11.4-mc.1.20.1-forge.jar | createbigcannons |  | 1
createdeco-2.0.3-1.20.1-forge.jar | createdeco |  | 0
createdieselgenerators-1.20.1-1.3.12.jar | createdieselgenerators |  | 0
createliquidfuel-2.2.0-1.20.1.jar | createliquidfuel |  | 0
create-new-age-1.2.0+forge-mc1.20.1.jar | create_new_age |  | 2
Create-Structures-Arise-1.20.1-Forge-176.49.49.jar | create_structures_arise |  | 0
create-stuff-additions1.20.1_v2.1.2.jar | create_sa |  | 0
createstuffadditionsfix-forge-1.20.1-0.0.0.1.jar | createstuffadditionsfix |  | 0
createtransmission-1.2.2+forge-create6-1.20.1.jar | createtransmission |  | 1
CreativeCore_FORGE_v2.12.42_mc1.20.1.jar | creativecore |  | 0
cristellib-1.1.6-forge.jar | cristellib |  | 1
croptopia_serene_seasons-1.0.0-1.20.1-forge.jar | croptopia_serene_seasons |  | 0
Croptopia-1.20.1-FORGE-4.0.1.jar | croptopia |  | 0
CroptopiaAdditions-1.20.1-FORGE-2.4.jar | croptopia_additions | croptopia_additions | 0
croptopiadelight-1.3.3.1-forge-1.16.5-1.20.1.jar | croptopiadelight |  | 0
croptopiagrass-1.0.0.jar | croptopiagrass |  | 0
CullLessLeaves-Reforged-1.20.1-1.0.5.jar | culllessleaves |  | 0
cupboard-1.20.1-4.2.jar | cupboard |  | 0
curios-forge-5.14.1+1.20.1.jar | curios |  | 0
dangerousstructures-1.1.0.jar | dangerousstructures |  | 0
distant_horizons_memory_fix-forge-1.20.1-0.1.0.jar | distant_horizons_memory_fix |  | 0
DistantHorizons-forge-2.4.4-b-dev-1.20.1.jar | distanthorizons |  | 0
door_knocker-forge-1.20.1-1.3.jar | door_knocker |  | 0
dreamshift-0.2.2-hotfix-forge.jar | dreamshift |  | 2
ds-more-dreams-1.1.0-forge.jar | ds_experience_installer_forge |  | 0
durabilitytooltip-1.2.0-forge-mc1.20.jar | durabilitytooltip |  | 0
embeddium-0.3.31+mc1.20.1.jar | embeddium,rubidium |  | 1
EnchantmentDescriptions-Forge-1.20.1-17.1.21.jar | enchdesc |  | 0
entityculling-forge-1.12.2-mc1.20.1.jar | entityculling |  | 2
EpheroLib-1.20.1-FORGE-1.2.0.jar | epherolib |  | 0
EuphoriaPatcher-1.11.2-r5.10-forge.jar | euphoria_patcher |  | 0
Explorify-v1.6.6.mod.jar | explorify | explorify | 0
exposure-1.20.1-1.7.16-forge.jar | exposure |  | 0
eyejs-1.0.1.jar | eyejs |  | 0
fabric-api-0.92.6+1.11.15+1.20.1.jar | fabric_api |  | 45
farmers_croptopia-1.20.1-3.2.1.jar | farmers_croptopia |  | 0
FarmersDelight-1.20.1-1.3.4.jar | farmersdelight |  | 1
farmersrespite-1.20.1-2.1.2.jar | farmersrespite |  | 0
fastasyncworldsave-1.20.1-2.6.jar | fastasyncworldsave |  | 0
FastSuite-1.20.1-5.1.2.jar | fastsuite |  | 0
ferritecore-6.0.1-forge.jar | ferritecore |  | 0
firstaid-1.20.1-1.2.2.jar | firstaid |  | 0
Forge-ColorfulSeasons-1.1.0.jar | colorful_seasons |  | 0
Forge-Version-sereneseasonsplus-1.20.1-5.2.4.1.jar | sereneseasonsplus |  | 0
framework-forge-1.20.1-0.8.0.jar | framework |  | 0
fzzy_config-0.7.7+1.20.1+forge.jar | fzzy_config |  | 2
gaboulibs-forge-1.9.jar | gaboulibs |  | 0
gbf-1.0.1.jar | gbf |  | 0
geckolib-forge-1.20.1-4.8.6.jar | geckolib |  | 1
GlitchCore-forge-1.20.1-0.0.1.1.jar | glitchcore |  | 0
gpumemleakfix-1.20.1-1.8.jar | gpumemleakfix |  | 0
guideme-20.1.15.jar | guideme |  | 0
handcrafted-forge-1.20.1-3.0.6.jar | handcrafted |  | 0
hazardous-1.20-1.0.3.jar | hazardous |  | 0
Herobree-TheOtherAlex-1.5.0.jar | alexhorror |  | 0
hourglass-1.20-1.2.1.1.jar | hourglass |  | 0
ImmediatelyFast-Forge-1.5.5+1.20.4.jar | immediatelyfast |  | 2
incontrol-1.20-9.5.1.jar | incontrol |  | 0
interiors-1.20.1-forge-0.6.0.jar | interiors |  | 0
inventoryessentials-forge-1.20.1-8.2.19.jar | inventoryessentials |  | 0
InventoryProfilesNext-forge-1.20-1.10.20.jar | inventoryprofilesnext |  | 0
jamlib-forge-1.3.6+1.20.1-patch.1.jar | jamlib |  | 1
jei-1.20.1-forge-15.56.0.205.jar | jei |  | 0
kotlinforforge-4.13.0-all.jar |  |  | 3
kubejs-create-forge-2001.3.0-build.8.jar | kubejs_create |  | 0
kubejs-forge-2001.6.5-build.26.jar | kubejs |  | 1
letmedespawn-forge-1.20.1-1.26.11.1.jar | letmedespawn |  | 0
libIPN-forge-1.20-4.0.2.jar | libipn |  | 0
lightercitadel-1.0.jar | lightercitadel |  | 0
lithostitched-forge-1.20.1-1.4.12.jar | lithostitched |  | 0
LivingWind-Forge-1.20.1-v1.4.1.jar | livingwind |  | 0
lootintegrations_ctov-1.6.jar | lootintegrations_ctov | lootintegrations_ctov | 0
lootintegrations_yungs-1.6.jar | lootintegrations_yungs | lootintegrations_yungs | 0
lootintegrations-1.20.1-4.9.jar | lootintegrations |  | 0
mcjtylib-1.20-8.0.12.jar | mcjtylib |  | 0
mcr-v2.1.jar | mrc |  | 0
modernfix-forge-5.28.8-mc1.20.1.jar | modernfix |  | 1
moonlight-1.20-2.16.39-forge.jar | moonlight |  | 2
moreoverlays-1.24.1-mc1.20.1-forge.jar | moreoverlays |  | 0
MouseTweaks-forge-mc1.20.1-2.25.1.jar | mousetweaks |  | 0
nydelight-forge-1.20.1-2.0.1.jar | newyearsdelight |  | 0
oculus-mc1.20.1-1.8.0.jar | oculus |  | 1
particle_core-0.3.3+1.20.1+forge.jar | particle_core |  | 2
particlerain-4.0.4-1.20.1-forge.jar | particlerain |  | 1
Patchouli-1.20.1-85-FORGE.jar | patchouli |  | 0
Placebo-1.20.1-8.6.3.jar | placebo |  | 0
Platform-forge-1.20.1-1.4.2.jar | platform |  | 1
player-animation-lib-forge-1.0.2-rc1+1.20.jar | playeranimator |  | 0
PresenceFootsteps-1.20.1-1.9.1-beta.1.jar | presencefootsteps |  | 0
radar-waterline-forge-1.20.1-1.0.1.jar | radar_waterline |  | 0
rch-supplementaries-compat-forge-1.0.1+1.20.1.jar | rch_supplementaries_compat |  | 1
realseasons-1.20.1-1.2.3.jar | realseasons |  | 0
redirected-forge-1.0.0-1.20.1.jar | redirected |  | 1
reggadium-forge-1.20.1-1.3-beta.jar | reggadium |  | 0
resourcefullib-forge-1.20.1-2.1.29.jar | resourcefullib |  | 2
rhino-forge-2001.2.3-build.10.jar | rhino |  | 0
rightclickharvest-forge-4.7.2-1.20.1.jar | rightclickharvest |  | 0
ritchiesprojectilelib-2.1.1-mc.1.20.1-forge.jar | ritchiesprojectilelib |  | 0
scguns_sg-1.2.jar | scguns_sg |  | 0
ScorchedGuns-0.5.5-1.20.1.jar | scguns |  | 0
Searchables-forge-1.20.1-1.0.3.jar | searchables |  | 0
serenebetterwinter-1.4.0+forge-1.20.1.jar | serene_better_winter |  | 0
SereneSeasonsExtended-1.20.1-1.0.1.jar | sereneseasonsextended |  | 0
SereneSeasons-forge-1.20.1-9.1.0.3.jar | sereneseasons |  | 0
sliceanddice-forge-3.6.0.jar | sliceanddice |  | 1
snowundertrees-1.20.1-1.4.12.jar | snowundertrees |  | 0
sodiumdynamiclights-forge-1.0.10-1.20.1.jar | sodiumdynamiclights |  | 2
sodiumextras-forge-1.0.7-1.20.1.jar | sodiumextras |  | 1
sodiumoptionsapi-forge-1.0.10-1.20.1.jar | sodiumoptionsapi |  | 2
sophisticatedbackpacks-1.20.1-3.26.22.2264.jar | sophisticatedbackpacks |  | 0
sophisticatedcore-1.20.1-1.5.41.2500.jar | sophisticatedcore |  | 0
sound-physics-remastered-forge-1.20.1-1.5.1.jar | sound_physics_remastered |  | 0
spark-1.10.56-forge.jar | spark |  | 0
sprfix-1.0.3.jar | sprfix |  | 0
ssdh_backport-0.1.0-ALPHA.jar | ssdh_backport |  | 0
ssp_abandoned_piece_of_art-2.0.0-forge-1.20.1.jar | ssp_abandoned_piece_of_art |  | 0
ssp_watchtowers-2.0.0-forge-1.20.1.jar | ssp_watchtowers |  | 0
Steam_Rails-1.7.3+forge-mc1.20.1.jar | railways |  | 1
structure_generation_improver-1.1.0-forge-1.20.1.jar | structure_generation_improver |  | 0
structurify-forge-2.0.43+mc1.20.1.jar | structurify |  | 1
supermartijn642configlib-1.1.8-forge-mc1.20.jar | supermartijn642configlib |  | 0
supplementaries-1.20-3.1.45-forge.jar | supplementaries |  | 2
suppsquared-1.20-1.1.29.jar | suppsquared |  | 1
tectonic-3.0.17-forge-1.20.1.jar |  |  | 0
TerraBlender-forge-1.20.1-3.0.1.10.jar | terrablender |  | 0
tfmg-1.0.2f.jar | tfmg |  | 0
Thalassophobia-forge-1.20.1-1.8.jar | thalassophobia |  | 0
ThirstWasTaken-1.20.1-1.4.0.jar | thirst |  | 0
toms_storage-1.20-1.7.1.jar | toms_storage |  | 0
Towns-and-Towers-1.12-Fabric+Forge.jar | t_and_t | t_and_t | 0
TreeChop-1.20.1-forge-0.19.0-fixed.jar | treechop |  | 0
TWT-Respite-Boiling-Water.jar | twt_respite |  | 0
txnilib-forge-1.0.24-1.20.1.jar | txnilib |  | 1
UnionLib-1.20.1-12.0.18-Forge-all.jar | unionlib |  | 3
VanillaBackport-forge-1.20.1-1.2.2.jar | vanillabackport |  | 0
VIVI2-Sleep-Deprived-Forge-1.20.1-0.0.1.jar | sleep_deprived |  | 0
voicechat-forge-1.20.1-2.6.22.jar | voicechat,voicechat_api |  | 0
vsclaims-0.0.1.jar | vsclaims |  | 0
WhisperingSpirits-forge-1.20.1-v1.4.0.jar | whispering_spirits |  | 0
wollcrafters_horror_structures-1.7.7-forge-1.20.1.jar | wollcrafters_horror_structures |  | 0
yet_another_config_lib_v3-3.6.6+1.20.1-forge.jar | yet_another_config_lib_v3,forge,minecraft |  | 8
YungsApi-1.20-Forge-4.0.6.jar | yungsapi |  | 0
YungsBetterCaves-1.20.1-Forge-2.0.7.jar | bettercaves |  | 0
YungsBetterDesertTemples-1.20-Forge-3.0.3.jar | betterdeserttemples |  | 0
YungsBetterDungeons-1.20-Forge-4.0.4.jar | betterdungeons |  | 0
YungsBetterEndIsland-1.20-Forge-2.0.6.jar | betterendisland |  | 0
YungsBetterJungleTemples-1.20-Forge-2.0.5.jar | betterjungletemples |  | 0
YungsBetterMineshafts-1.20-Forge-4.0.4.jar | bettermineshafts |  | 0
YungsBetterNetherFortresses-1.20-Forge-2.0.6.jar | betterfortresses |  | 0
YungsBetterOceanMonuments-1.20-Forge-3.0.4.jar | betteroceanmonuments |  | 0
YungsBetterStrongholds-1.20-Forge-4.0.3.jar | betterstrongholds |  | 0
YungsBetterWitchHuts-1.20-Forge-3.0.3.jar | betterwitchhuts |  | 0
YungsBridges-1.20-Forge-4.0.3.jar | yungsbridges |  | 0
YungsCaveBiomes-1.20.1-Forge-2.0.5.jar | yungscavebiomes |  | 0
YungsExtras-1.20-Forge-4.0.3.jar | yungsextras |  | 0
~~~


## Corte incremental de 223 JAR · validación industrial y alimentaria

El corte SSD de 224 pasa a 223 por cinco ausencias y cuatro archivos incorporados a la comparación. Ausentes: Radar, Radar Waterline, Stuff ‘N Additions, CreateStuffAdditionsFix y SNT. Presentes: Central Vintage 1.2.1, Central Kitchen 1.5.1, Vintage Delight 0.1.6 y Delightful Creators 1.1.9, ya instalado según el propietario. Croptopia and Create está ausente. El corte de 224 se conserva como histórico. [Listado físico](E:/Dev/aqm-create-audit-1b2/production-jars-223-food.txt) · [Inventario alimentario](FOOD_INTEGRATION_INVENTORY.csv)


## Implementación controlada de 1B.2

Se verificaron los 223 JAR del corte alimentario. Croptopia and Create y Create Metallurgy se descargaron para perfiles aislados y siguen fuera de la instancia principal. Los ajustes desplegados usan KubeJS y Sound Physics. [Instalación](CREATE_STAGE_1B2_INSTALL.md)


## Actualización 1B.3.A · 28-11-2026

Corte físico vigente 28-11-2026: 239 JAR activos. La referencia anterior de 223 JAR es histórica. Diferencias y metadatos en [inventario incremental](MODPACK_INCREMENTAL_AUDIT.csv).
