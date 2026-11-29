# Verificación de AQM Core 0.1.0

> **Fecha de verificación:** 2026-11-26, America/Bogota.

## Artefacto y compilación histórica

- Artefacto: build/libs/aqmcore-0.1.0.jar, **4.287 bytes**.
- SHA-256: **FCE2667B5664DDC9F3D68356C7EBA68D040708F4F7A3803994FCC8B3B777AA78**. Coincide con build/reobfJar/output.jar y ambas copias de prueba.
- Registro histórico de Gradle 8.8: BUILD SUCCESSFUL in 4m 44s, con una advertencia. El cierre utilizó el artefacto existente.
- Minecraft 1.20.1, Forge 47.4.10, Temurin 17.0.20+8, mappings oficiales 1.20.1. ID aqmcore, grupo com.aqm.core y entrada com.aqm.core.AQMCore. El JAR incluye la clase Java 17 con @Mod("aqmcore"), mods.toml y pack.mcmeta expandidos y el manifiesto 0.1.0. La base registra FMLCommonSetupEvent en el bus del mod.
- Al verificar el proyecto, D:\Dev\aqmcore carecía de un repositorio Git local. La instancia principal se consultó en lectura.

## Pruebas de carga del JAR distribuible

Entornos separados en %TEMP%\aqm-core-0.1.0-verification\client y \server. Cada carpeta mods contenía exclusivamente el JAR auditado. El cliente usó las librerías y recursos de la instalación Forge existente y un directorio de juego temporal. El servidor se preparó desde el instalador oficial de Forge 47.4.10, con EULA aceptada expresamente por el propietario y escucha en 127.0.0.1:25575.

| Entorno | Resultado | Evidencia |
|---|---|---|
| Cliente | **Carga probada** | Registro Forge con ID y versión, inicialización de AQM Core y carga de recursos del cliente. La verificación se hizo por logs. |
| Servidor dedicado | **Carga probada** | Registro e inicialización, Done, guardado completo del mundo y cierre con código 0. |

Ambos arranques finales registraron cero líneas ERROR/FATAL en latest.log y debug.log, y produjeron stderr vacío. Las pruebas cubren la infraestructura base del mod. La integración con el modpack y el gameplay de Ecology corresponden a fases posteriores.

### Extractos de los arranques finales

~~~text
client/logs/debug.log:91 [26nov.2026 23:49:38.442] [main/DEBUG] [net.minecraftforge.fml.loading.moddiscovery.ModFileInfo/LOADING]: Found valid mod file aqmcore-0.1.0.jar with {aqmcore} mods - versions {0.1.0}
client/logs/latest.log:34 [26nov.2026 23:49:46.268] [Worker-Main-2/INFO] [com.aqm.core.AQMCore/]: A Quiet Machine: Core (aqmcore) initialized.
~~~

~~~text
server/logs/debug.log:88 [26nov.2026 23:54:20.796] [main/DEBUG] [net.minecraftforge.fml.loading.moddiscovery.ModFileInfo/LOADING]: Found valid mod file aqmcore-0.1.0.jar with {aqmcore} mods - versions {0.1.0}
server/logs/latest.log:13 [26nov.2026 23:54:25.548] [modloading-worker-0/INFO] [com.aqm.core.AQMCore/]: A Quiet Machine: Core (aqmcore) initialized.
server/logs/latest.log:42 [26nov.2026 23:54:28.980] [Server thread/INFO] [net.minecraft.server.dedicated.DedicatedServer/]: Done (1.366s)! For help, type "help"
server/logs/latest.log:55 [26nov.2026 23:54:35.707] [Server thread/INFO] [net.minecraft.server.MinecraftServer/]: ThreadedAnvilChunkStorage: All dimensions are saved
~~~

Los logs de Fase 0 se archivaron antes de reutilizar los entornos en Fase 1. Los primeros intentos encontraron un conflicto de módulos entre el JAR vanilla añadido al classpath y el cliente parcheado que carga Forge y una denegación de acceso del sandbox al abrir el mundo en el servidor. Un arranque intermedio del servidor llegó a Done con un error de configuración del generador plano en Minecraft. La pasada final usó un mundo nuevo y capas explícitas.

## Deuda técnica pendiente

| Hallazgo | Evidencia e impacto |
|---|---|
| API de inicialización marcada para eliminación | AQMCore.java:16 invoca FMLJavaModLoadingContext.get(). La anotación de Forge 47.4.10 y el aviso de la compilación histórica coinciden. |
| Rangos de compatibilidad amplios | Los metadatos declaran Minecraft [1.20.1,1.21), Forge [47,) y loader [47,). La verificación cubre la plataforma fijada. |
| Reproducibilidad de compilación | build.gradle resuelve ForgeGradle por [6.0,6.2) y añade una marca de tiempo al manifiesto. El plugin resuelto puede variar y el hash puede cambiar al recompilar. |
| Residuos del MDK y avisos de licencia | README.txt, CREDITS.txt, changelog.txt, comentarios de mods.toml y publicación Maven local de ejemplo. LICENSE.txt identifica la licencia de Forge y los metadatos del artefacto declaran All Rights Reserved para AQM Core. Queda pendiente aclarar la procedencia de los avisos antes de distribuir. |
| Reglas vigentes de InControl | config/incontrol/spawn.json tiene 36 reglas. La línea 38 bloquea minecraft:drowned incondicionalmente. El día interno 2 conserva minlight: 6, y Whispering Spirits conserva maxcount con perchunk. El bloqueo afecta las pruebas integradas del pool de Ecology. |

Para Ecology, la inspección previa de Forge 47.4.10 confirmó FinalizeSpawn#setSpawnCancelled(boolean). El cierre de la Fase 1 figura a continuación. Véanse [ECOLOGY_SPEC.md](ECOLOGY_SPEC.md) y [ROADMAP.md](ROADMAP.md).


## Fase 1 — AQM Ecology, 2026-11-27

- Minecraft 1.20.1, Forge 47.4.10, Temurin 17.0.20+8 y Gradle Wrapper 8.8. El build sin conexión pasó, incluida la reobfuscación. Se conserva la advertencia histórica de FMLJavaModLoadingContext.get().
- JAR actual: build/libs/aqmcore-0.1.0.jar, **23370 bytes**. SHA-256 **467990B1804BBD5122FF6A657752272E5392C8EC579B4F79B333A33DEDAC215C**. Coincide con build/reobfJar/output.jar y las copias instaladas en los dos entornos aislados.
- Repetir los seis grupos técnicos con .\gradlew.bat --offline ecologyChecks. La tarea forma parte de check y build. Cubre exclusiones por MobSpawnType, límites de clasificación, validación de configuración y overrides, deduplicación y bordes, solapamientos y fallback de estructuras incompletas.
- Cliente y servidor dedicado, reutilizando los entornos locales de la Fase 0: Forge registró la versión 0.1.0 y el listener de Ecology. El cliente completó la carga de recursos. El servidor leyó un override temporal válido, alcanzó Done y guardó todas las dimensiones antes de salir con código 0. Cero líneas ERROR/FATAL y stderr vacío en ambas pruebas.
- Los registros de la Fase 0 se archivaron antes de reutilizar los entornos. Los registros actuales quedan en %TEMP%\aqm-core-0.1.0-verification.

~~~text
client/logs/debug.log:91 [27nov.2026 00:08:01.162] [main/DEBUG] [net.minecraftforge.fml.loading.moddiscovery.ModFileInfo/LOADING]: Found valid mod file aqmcore-0.1.0.jar with {aqmcore} mods - versions {0.1.0}
client/logs/latest.log:22 [27nov.2026 00:08:08.333] [modloading-worker-0/INFO] [com.aqm.core.ecology.ZombieSpawnController/]: AQM Ecology registered the population controller.
client/logs/latest.log:25 [27nov.2026 00:08:09.468] [Worker-Main-7/INFO] [com.aqm.core.AQMCore/]: A Quiet Machine: Core (aqmcore) initialized.
~~~

~~~text
server/logs/debug.log:88 [27nov.2026 00:08:01.169] [main/DEBUG] [net.minecraftforge.fml.loading.moddiscovery.ModFileInfo/LOADING]: Found valid mod file aqmcore-0.1.0.jar with {aqmcore} mods - versions {0.1.0}
server/logs/latest.log:11 [27nov.2026 00:08:08.177] [modloading-worker-0/INFO] [com.aqm.core.ecology.ZombieSpawnController/]: AQM Ecology registered the population controller.
server/logs/latest.log:14 [27nov.2026 00:08:08.491] [modloading-worker-0/INFO] [com.aqm.core.AQMCore/]: A Quiet Machine: Core (aqmcore) initialized.
server/logs/latest.log:28 [27nov.2026 00:08:12.032] [Server thread/INFO] [com.aqm.core.ecology.ZombieSpawnController/]: AQM Ecology loaded 1 structure overrides from %TEMP%\aqm-core-0.1.0-verification\server\config\aqm_ecology\structure_population.json
server/logs/latest.log:36 [27nov.2026 00:08:13.924] [Server thread/INFO] [net.minecraft.server.dedicated.DedicatedServer/]: Done (1.921s)! For help, type "help"
server/logs/latest.log:49 [27nov.2026 00:08:15.313] [Server thread/INFO] [net.minecraft.server.MinecraftServer/]: ThreadedAnvilChunkStorage: All dimensions are saved
~~~

### Pendiente de Fase 2

- Spawn de zombis y ahogados en el Overworld, presupuesto compartido por chunk, dimensiones excluidas y comportamiento de motivos de spawn excluidos.
- Piezas con espacios vacíos, estructuras vanilla y modded, solapamientos, referencias a chunks descargados, fallback incompleto, overrides y avisos de consulta limitados en frecuencia.
- Conversiones, muertes, desplazamientos y descarga/recarga de chunks.
- Validar CTOV y Dangerous Structures 1.1.0 con sus JARs originales. La regla actual de InControl bloquea ahogados en las rutas que controla, por lo que la prueba integrada del pool requiere tener en cuenta esa configuración.

## Gameplay Test 001 — Scorched Guns, 2026-11-27

### Causa del bloqueo

El cliente abortó durante FMLCommonSetupEvent de scguns_cnc 1.6.1. GunTierRegistry.register, de Scorched Guns 0.5.5, modifica TIERS_BY_ID (LinkedHashMap) y ejecuta computeIfAbsent sobre TIERS_BY_LEVEL (HashMap<Integer,List<GunTier>>). El callback de computeIfAbsent solo crea un ArrayList. El registro no sincroniza las escrituras. La excepción indica una modificación estructural del mapa mientras se ejecutaba computeIfAbsent.

El bytecode de SCGunsCnC.commonSetup y ScrapGuns.commonSetup (scguns_sg 1.2) muestra llamadas directas al mismo registro. Forge ejecuta estos callbacks en paralelo y el registro del mod base se difiere con enqueueWork. En los JARs de la instancia, los únicos consumidores externos directos del registro encontrados fueron esos dos addons. Ambos insertan entradas de nivel 6. El stack trace solo identifica a Caverns & Chasms Compat como el callback que detectó la carrera. ModernFix suministra el ejecutor de recarga donde ocurrió la excepción. El reporte no muestra mixins aplicados a las dos clases del registro implicadas en la traza.

Los rangos declarados por scguns_cnc aceptan Scorched Guns [0.5.3,0.6), Caverns & Chasms [2.1.0,2.2), Minecraft 1.20.1 y Forge 47. El conjunto instalado supera las comprobaciones declaradas de dependencias. Los logs históricos 2026-11-27-1 y 2026-11-26-5/6 registran el mismo scguns_cnc 1.6.1 y carga de mundos sin esta excepción. El debug.log de la instancia principal no estaba presente. Se usaron latest.log, el crash report del 27 a las 09:42:19 y los debug.log de las copias aisladas.

~~~text
java.util.ConcurrentModificationException
	at java.base/java.util.HashMap.computeIfAbsent(HashMap.java:1221)
	at TRANSFORMER/scguns@0.5.5/top.ribs.scguns.entity.player.GunTierRegistry.register(GunTierRegistry.java:29)
	at TRANSFORMER/scguns_cnc@1.6.1/net.atobaazul.scguns_cnc.SCGunsCnC.commonSetup(SCGunsCnC.java:88)
	at MC-BOOTSTRAP/net.minecraftforge.eventbus/net.minecraftforge.eventbus.EventBus.doCastFilter(EventBus.java:260)
	at MC-BOOTSTRAP/net.minecraftforge.eventbus/net.minecraftforge.eventbus.EventBus.lambda$addListener$11(EventBus.java:252)
	at MC-BOOTSTRAP/net.minecraftforge.eventbus/net.minecraftforge.eventbus.EventBus.post(EventBus.java:315)
	at MC-BOOTSTRAP/net.minecraftforge.eventbus/net.minecraftforge.eventbus.EventBus.post(EventBus.java:296)
	at LAYER PLUGIN/javafmllanguage@1.20.1-47.4.10/net.minecraftforge.fml.javafmlmod.FMLModContainer.acceptEvent(FMLModContainer.java:121)
	at LAYER PLUGIN/fmlcore@1.20.1-47.4.10/net.minecraftforge.fml.ModContainer.lambda$buildTransitionHandler$5(ModContainer.java:127)
	at java.base/java.util.concurrent.CompletableFuture$AsyncRun.run(CompletableFuture.java:1804)
	at java.base/java.util.concurrent.CompletableFuture$AsyncRun.exec(CompletableFuture.java:1796)
	at java.base/java.util.concurrent.ForkJoinTask.doExec(ForkJoinTask.java:373)
	at java.base/java.util.concurrent.ForkJoinPool$WorkQueue.topLevelExec(ForkJoinPool.java:1182)
	at java.base/java.util.concurrent.ForkJoinPool.scan(ForkJoinPool.java:1655)
	at java.base/java.util.concurrent.ForkJoinPool.runWorker(ForkJoinPool.java:1622)
	at java.base/java.util.concurrent.ForkJoinWorkerThread.run(ForkJoinWorkerThread.java:165)
~~~

### Mitigación de configuración

El common_setup del cliente se despacha mediante el ejecutor de recarga. ModernFix crea ese ForkJoinPool con getCommonPoolParallelism(). El ajuste maxThreads de config/fml.toml cambia el ejecutor de FML, y por sí solo deja activo el ejecutor de recarga de varios hilos. El parámetro JVM -Djava.util.concurrent.ForkJoinPool.common.parallelism=1 limita el paralelismo que ModernFix toma del pool común. La mitigación conserva todos los mods y puede alargar la carga. La corrección de origen corresponde al registro compartido o al orden de ejecución de los addons.

### Pruebas aisladas

| Intento | Hilos distintos de recarga observados | Línea de COMMON_SETUP en debug.log | Línea de recursos cargados en latest.log |
|---|---:|---:|---:|
| baseline | 11 | 26995 | 11107 |
| single-1 | 11 | 27009 | 11116 |
| single-2 | 11 | 26966 | 11134 |
| single-3 | 11 | 26980 | 11121 |
| jvm-1 | 2 | 27006 | 11106 |
| jvm-2 | 2 | 26966 | 11117 |
| jvm-3 | 2 | 27028 | 11123 |

Configuración original: 1/1. Con maxThreads = 1: 3/3, con el mismo número de hilos de recarga observado que en el control. Con el argumento JVM: 3/3 consecutivos. Todos conservaron Scorched Guns, Caverns & Chasms, scguns_cnc y scguns_sg. El argumento reduce el paralelismo objetivo, pero se observaron hilos adicionales durante la recarga. El control también pasó, por lo que la serie no demuestra que el riesgo se haya eliminado. El fallo original y los arranques históricos confirman que es intermitente.

Registros locales: %TEMP%/aqm-scguns-test-20261127-095150/results y %TEMP%/aqm-scguns-test-20261127-095601/results. El alcance de las pruebas fue inicialización y carga de recursos del cliente.

Los intentos usaron Forge 47.4.10, Temurin Java 17.0.20+8 (el cierre original usó Oracle Java 17.0.12), los JARs de la instancia y directorios temporales sin mundos. Se comprobaron los logs después de common_setup y durante la carga de recursos. Los avisos ResourcePackInfo y otros avisos de los paquetes se investigan por separado. Se conservaron los JARs originales y la configuración de la instancia principal.

## Gameplay Test 001 — Ajustes de la instancia, 2026-11-27

### Cambios y respaldo

- CurseForge registró el retiro de The Man From The Fog a las 09:36:13 America/Bogota antes de esta intervención. El JAR ya no estaba en mods al iniciar. Se recuperó el mismo archivo de CurseForge (proyecto 890565, archivo 5947084) para respaldo. SHA-1 A6F5B667E10BC5AC24230B541F1F356DAE1A42B1 y 3769386 bytes coinciden con la caché histórica. El respaldo está fuera de mods.
- config/bbetter_seasons-client.toml, sección hud: esquina TOP_LEFT → TOP_RIGHT. First Aid permanece en TOP_LEFT. BetterDays y Hourglass declaran su reloj de cama arriba a la derecha, por lo que falta verificar la interfaz durante el sueño.
- options.txt: simulationDistance 10 → 8 y entityDistanceScaling 2.0 → 1.5. Se conservaron renderDistance 10, maxFps 90, partículas All, CPU Render-Ahead 4, hilos de chunks Default, Complementary Unbound y Distant Horizons.
- config/thirst/item_settings.toml: 65 entradas nuevas sin reserva adicional. Se conservaron las 183 entradas previas y se verificaron 248 IDs únicos. Las uvas tintas y blancas de Create Winery y la uva de Croptopia tienen 2 puntos de hidratación.
- Copias previas de los tres archivos editados y JAR retirado: config/_backups_aqm/gameplay001-20261127-100149.
- AQM Core, InControl, Dangerous Structures, mundos guardados, datapacks y resource packs conservaron su estado. Los addons de Scorched Guns y el paralelismo principal de Forge y Java conservaron su configuración.

### Hidratación

Una sonda temporal de KubeJS en la copia aislada consultó los 9716 IDs del registro Forge en postInit mediante las propiedades de alimento del ItemStack por defecto y la animación de uso. Detectó 905 entradas candidatas y cero excepciones. Se revisaron frente a los overrides de Thirst Was Taken. Una animación DRINK también aparece en pinturas, combustible, conservas y pociones arrojadizas. El CSV documenta qué entradas se conservaron, cuáles recibieron una regla y cuáles quedan sin asignación. Los campos vacíos indican ausencia de override en esa lista, y no descartan efectos propios de un mod o de un stack con NBT. Los consumos por bloques colocados y variantes dependientes de NBT necesitan prueba aparte.

El bytecode de Thirst Was Taken 1.4.0 verifica un medidor entero de 0–20. Las columnas de configuración son puntos de hidratación y reserva por separado. Criterio: 1–2 para fruta, 1 en platos húmedos seleccionados, 2 para raciones pequeñas de sopa, 3 para sopas/guisos nuevos, 4 para jugos/infusiones/bebidas de leche nuevas y 2 para la sidra y la bebida energética. Se conservan valores previos de caldos, bebidas y frutas. Sigue vigente la incompatibilidad conocida de la integración Cold Sweat–Thirst Was Taken. [Inventario y cambios por ID](GAMEPLAY_TEST_001_FOODS.csv)

### Dreamshift: dimensiones, temperatura y respawn

Archivos de dimensión de base: dreamshift:dreamspace y dreamshift:deep_dreamspace. Tipos de dimensión declarados: dreamshift:dreamspace y dreamshift:pocket_horizon. El registro dinámico también crea claves para plantillas de sueños y claves dreamshift:instances/<namespace>/<ruta>/<UUID>. DreamspaceDimensions.isDreamspaceDimension es el predicado del mod para reconocerlas. Incluye los sueños del namespace dreamshiftcustom. En los JARs se identificaron 51 plantillas de base y 5 instaladas por More Dreams. Los IDs de instancia concretos dependen de la sesión.

Plantillas de base (51):

dreamshift:along_the_way, dreamshift:and_you_were_here_for_me, dreamshift:angelic_station, dreamshift:bloomed_gap, dreamshift:delphic_horize, dreamshift:dystopian_studio, dreamshift:dystopic_ruins, dreamshift:dystopic_upbring, dreamshift:enxir, dreamshift:esuoh_enol_knip, dreamshift:familiar_backrooms, dreamshift:familiar_eye_exam, dreamshift:floating_barn_house, dreamshift:forgotten_home, dreamshift:frutigo_aero, dreamshift:instant_ln, dreamshift:it_was_cold, dreamshift:journeys_station, dreamshift:level_7_flooded, dreamshift:lone_theatre, dreamshift:lost_homes, dreamshift:mosaic_meters, dreamshift:mossy_rooms, dreamshift:motel_treats, dreamshift:offices_neighborhood, dreamshift:opacitic_fruin, dreamshift:opacitic_lunic, dreamshift:overgrowth, dreamshift:paragraph_aisle, dreamshift:pastel_longevity, dreamshift:pink_lone_house, dreamshift:pocket_horizon, dreamshift:remembered_home, dreamshift:residence_of_the_clouds, dreamshift:retired_wish, dreamshift:rhythm_valley, dreamshift:road_to_serenity, dreamshift:route_66, dreamshift:silk_circus, dreamshift:skiezone, dreamshift:skiezone_funzone, dreamshift:static_ave, dreamshift:sundew_ln, dreamshift:tanger_ring, dreamshift:the_ungate, dreamshift:timezones, dreamshift:unauthorized_chime, dreamshift:unauthorized_church, dreamshift:unified_oblivion, dreamshift:whats_above_is_blue, dreamshift:whirl_gap

Plantillas instaladas por More Dreams (5):

dreamshiftcustom:endless_field, dreamshiftcustom:joy_amidst_the_clouds, dreamshiftcustom:level_188, dreamshiftcustom:lone_blossom, dreamshiftcustom:nine_to_infinity

DreamspaceEnvironmentManager resuelve el dayTime y el clima por sueño y aplica los bloqueos lockTime y lockWeather de su entorno. El cooldown del script AQM usa ticks; no representa por sí mismo el tiempo visual de un sueño.

**Neutralidad no aplicada.** En Cold Sweat 2.4.5, Dimension Temperatures afecta al cálculo ambiental de bioma/elevación. El sistema aplica otros modificadores y la configuración de daño térmico es global. Un valor fijo en world.toml no garantiza neutralidad corporal, inmunidad térmica ni cobertura de dimensiones creadas dinámicamente.

**Propuesta sujeta a aprobación para AQM Core.** Crear una integración opcional para estas versiones de Dreamshift y Cold Sweat. Filtrar por jugador del servidor y DreamspaceDimensions.isDreamspaceDimension. Usar las APIs de Cold Sweat para mantener CORE y BASE neutrales y del lado servidor, y verificar la temperatura ambiental con getNeutralWorldTemp. Proteger la transición cancelando únicamente los DamageTypes cold_sweat:cold, cold_sweat:cold_scaling, cold_sweat:hot y cold_sweat:hot_scaling dentro del sueño. Al salir, detener la intervención y pedir un recálculo a Cold Sweat. Probar entrada con cuerpo caliente/frío, equipo y estaciones extremos, sueño estático y dinámico, retorno al Overworld y daño propio del sueño. Verificar el orden de eventos y la actualización de temperaturas antes de elegir listeners definitivos.

**Respawn sin reproducción.** El registro anterior conserva una muerte causada por The Man From The Fog y no permite atribuir a hipotermia el episodio descrito. Dreamshift contiene restricciones intencionales: StaticAveFlow activa Adventure en el encuentro y guarda el modo anterior en PREVIOUS_GAME_MODES, un mapa en memoria. También existe el retorno tras respawn en RealitySlipManager. La pérdida de estado por reinicio o una salida que no invoque la restauración son hipótesis. No hay prueba de que alguna ocurriera en la sesión reportada. No se cambió el modo global. Reproducir en mundo desechable registrando dimensión y modo antes de entrar, al morir, al reaparecer, al salir normalmente y al reconectar. Una corrección deberá restaurar el modo anterior solo al terminar el sueño.

### Terror

| Mod | Condiciones y ritmo observado en configuración o código | Agresividad y ajuste propuesto |
|---|---|---|
| Click | Tirada de clic cada 200 ticks con probabilidad 1,5 %, umbral aleatorio de 2–6 clics. Seguidores separados con chequeos cada 600 ticks. No se observó un calendario de gracia en su config. | La entidad principal tiene daño habilitado con valor 10. El seguidor posado puede atacar con probabilidad 25 % según su condición de aproximación. Medir ambos por separado y ajustar primero el ataque del posado si los encuentros siguen demasiado agresivos. |
| Door Knocker | Intervalos configurados de 24000–48000 ticks diurnos y 12000–24000 nocturnos. Distancias 0–32 y 0–48, sin línea de visión obligatoria. | Probabilidad de abrir 10 %. El mecanismo aporta señales ambientales. Probar si la ausencia de distancia mínima causa sustos demasiado cercanos antes de ajustarla. |
| The Other Alex | Preset NIGHTMARE, señales cada 10 minutos, avistamientos activos y lista disabled_events vacía. Los eventos tienen sus propias condiciones y cooldowns. | Combina miradas, apariciones lejanas y eventos agresivos. Auditar eventos letales como NECK_SNAP por separado y conservar los avistamientos. |
| Whispering Spirits | Aparición mediante modificador de biomas e InControl. El mod añade objetivos LookAtPlayer. El alcance de atención de esos objetivos no es la distancia de aparición. | El comportamiento observado en el registro de objetivos es de vigilancia. El maxcount con perchunk de InControl no garantiza un límite local. Medir observaciones y cualquier contacto hostil en juego antes de tocar la frecuencia. |
| Dreamshift | Config de elegibilidad 2 días internos, cooldown 400 ticks, probabilidad base aleatoria 0,0025 y de dormir 0,15. El script AQM añade una espera de 126000 ticks y filtra el prefijo dreamshift:. | Las amenazas y distancias son específicas del sueño. El filtro del script no cubre dreamshiftcustom: directo. La neutralidad térmica debe conservar los encuentros propios del mod. |
| Wollcrafters Horror Structures | La aparición se estudia como contenido de worldgen y por estructura. | Separar criaturas de estructura de eventos de persecución y spawns naturales durante la fase 2. |

Las cifras de configuración son intervalos o probabilidades de una condición, no frecuencias observadas en juego. No se modificaron los mods de terror restantes.

### Avisos de arranque

- Los avisos de clases ausentes revisados corresponden a compatibilidades opcionales: Create Heat JS con Create Metallurgy, Create Connected con Copycats+, Create Radar con los autocañones de CBCAT, Create Big Cannons con FramedBlocks y Create con una clase de interfaz de Xaero. Persisten en el arranque completo. Las funciones de cada integración requieren su prueba específica.
- Los tres JARs sin pack.mcmeta tampoco tienen archivos bajo assets/ o data/. El aviso de metadata es de empaquetado. Radar Waterline inicializó su integración y More Dreams confirmó sus cinco plantillas ya instaladas. Distant Horizons Memory Fix, de forma independiente, registró que omite su mixin porque espera DH 3.3.3. El aviso de metadata no demuestra que el fix se aplique.
- Inventory Profiles Next y libIPN inicializaron en el cliente. Falta comprobar la colocación de botones en cofres e inventario.

### Verificación

Arranque de cliente en una copia sin mundos del modpack. Forge 47.4.10 y Temurin 17.0.20. Se usó la mitigación JVM provisional documentada arriba solo en la copia. El arranque final superó common_setup y creó el atlas de recursos. Forge registró la carga de bbetter_seasons-client.toml y thirst/item_settings.toml sin fallos de lectura. Los logs completos están en %TEMP%/aqm-gameplay001-isolated/audit/final-debug.log y final-latest.log.

Casos manuales en mundo nuevo: revisar el calendario y First Aid de pie y en cama; comprobar botones de Inventory Profiles Next; consumir las dos uvas con sed baja y medir +2 sin reserva; comprobar sopas y bebidas nuevas; registrar modo de juego y muerte en Dreamshift; medir latencia y FPS con Spark en chunks nuevos y existentes antes de culpar a generación, HDD, GC, simulación, Cold Sweat, Thirst Was Taken o Distant Horizons.

## Dreamshift — Auditoría de Grace, 2026-11-27

**Resultado: insuficiente para la integración mínima condicionada.** Grace protege contra el frío y calor de Cold Sweat, pero Minecraft fusiona las concesiones del mismo efecto. Una aplicación de 6000 ticks puede sobrescribir la duración legítima, y la eliminación por ID no distingue el origen.

### Registro, alcance y condiciones

- Efecto cold_sweat:grace (Cold Sweat 2.4.5). EffectInit lo registra como grace. GraceEffect es beneficioso y no registra atributos ni lógica de inmunidad general.
- ApplyPotionEffects.onSpawn escucha EntityJoinLevelEvent del lado servidor. Con Grace Period Enabled, concede un MobEffectInstance de amplificador 0 con Grace Period Length si el jugador carece de la marca GivenGracePeriod. Usa la marca para distinguir altas de entidad; una reconexión con la marca persistida no es otra concesión. Configuración local: true y 6000 ticks (cinco minutos a 20 TPS).
- En AbstractTempCap.tickHurting la comprobación de Grace salta ambas ramas de daño térmico antes de crear las fuentes COLD y HOT. EntityTempManager.isImmuneToTemperature también hace que TempEffect.getEffectFactor devuelva cero, por lo que se suspenden penalizaciones térmicas además del daño. Grace no fija la temperatura corporal o ambiental. No se observó en estas rutas protección frente a ataques de criaturas, lava, caídas ni peligros ajenos a Cold Sweat. La sonda confirma que la leche figura como curativo.
- DreamspaceDimensions.isDreamspaceDimension está disponible en el JAR instalado y reconoce la familia de dimensiones pertinente. El bloqueo es la propiedad del efecto, independiente del tipo de sueño.

### Sonda aislada

Minecraft 1.20.1, Forge 47.4.10, Java 17 y los JARs instalados de Cold Sweat, KubeJS, Rhino y Architectury. Una sonda postInit resolvió el ID desde ForgeRegistries.MOB_EFFECTS y llamó al update y a la serialización NBT de MobEffectInstance.

| Caso | Resultado |
|---|---|
| Grace legítima de 1200 ticks y aplicación de 6000 del mismo nivel | Instancia resultante de 6000, sin HiddenEffect ni historial de la duración legítima |
| Aplicación adicional de 1000 y serialización seguida de lectura | Permanece una instancia de 6000 sin distinguir cuál concesión corresponde a cada fuente |
| Concesión de 6000 con amplificador 1 sobre la legítima de 1200 del nivel anterior | Tampoco se conserva la anterior como HiddenEffect |

Registro de evidencia en %TEMP%/aqm-grace-audit-20261127-103634/logs/latest.log, línea 257. El script temporal aqm_grace_probe.js queda en el mismo perfil aislado. La sonda probó el comportamiento real de fusión y persistencia del efecto. El alcance de la inmunidad se verificó en el bytecode instalado. La sonda no ejecutó combate ni una sesión en Dreamshift.

### Decisión

La configuración global no resuelve la propiedad. Una bandera de KubeJS o un cambio de amplificador no recupera los ticks legítimos descartados por la fusión y, tras una reconexión, la instancia restaurada sigue careciendo de una fuente serializada. Una solución que compartiera este ID tendría que interceptar las concesiones y mantener un estado de duración y procedencia independiente durante salida, muerte y reconexión. No se aplicó la integración condicionada ni el controlador alternativo. Ecology y la instancia principal se conservaron.

## Dreamshift — Gracia térmica al entrar, 2026-11-27

Implementación mínima autorizada tras aceptar la fusión de efectos y la duración restante fuera del sueño. Instalado kubejs/startup_scripts/aqm_dreamshift_thermal_grace.js. KubeJS registra el listener al arrancar cuando Dreamshift y Cold Sweat están presentes. Se requiere un reinicio completo de la instancia para cargarlo.

El listener consume PlayerChangedDimensionEvent de Forge tras el viaje y usa DreamspaceDimensions.isDreamspaceDimension sobre la clave de destino. La ruta vanilla de la versión instalada y la de Immersive Portals que usa Dreamshift publican el evento de Forge. Cada transición real entre claves distintas con destino onírico concede una instancia de cold_sweat:grace de nivel 0 y 6000 ticks. Se acepta la fusión vanilla con una gracia existente. El temporizador sigue al jugador al salir y expira normalmente. No hay listeners de tick, inicio de sesión ni respawn. KubeJS 2001.6.5 registra los listeners ForgeEvents solo en la primera carga de startup scripts, por lo que una recarga de datos no los agrega de nuevo. Se verificaron estas rutas por inspección de KubeJS y Forge. No se reprodujo una reconexión real en esta prueba.

En un mundo plano desechable de Minecraft 1.20.1 y Forge 47.4.10 se usaron teletransportes reales de Dreamshift. Se verificaron:

- Llegada desde el Overworld a dreamshift:dreamspace con 6000 ticks exactos y un solo evento de aplicación.
- Evento controlado con origen y destino idénticos sin aplicación adicional.
- Regreso al Overworld con el efecto todavía presente y sin aplicación adicional.
- Llegada a una instancia dinámica de dreamshiftcustom:endless_field (More Dreams), creada mediante Immersive Portals, con 6000 ticks y una sola aplicación.
- Las fuentes de daño minecraft:fall y minecraft:mob_attack redujeron salud mientras Grace estaba activo en el sueño estático. Un intento separado con selector de atacante justo después del teletransporte dinámico devolvió 0 y no permite concluir sobre un ataque real en esa escena.

Evidencia: %TEMP%/aqm-grace-integration-20261127-104058/logs/latest.log, línea 534. En la copia aislada se conservan los scripts de la sonda y sus logs. La instalación coincide por SHA-256 con el script de la prueba. El único archivo de producción nuevo es el script de inicio. No se requiere dependencia nueva ni cambio en AQM Core.

## Corte de auditoría integral · 2026-11-27

Lectura de la instancia principal y análisis de una captura histórica. Se observaron 218 JARs activos, tres desactivados, 80 dependencias seleccionadas por Forge en el arranque actual y diferencias respecto del recuento declarado de 219. Los CSV combinan 14.315 recetas del RecipeManager anterior con recursos de la composición vigente. El registro efectivo actual de ítems, atributos, ingredientes, loot, comercio y módulos queda pendiente. Véase [inventario](MODPACK_INVENTORY.md) y [progresión](PROGRESSION_AUDIT.md).

El [Gameplay Test 002](GAMEPLAY_TEST_002_STABILITY.md) acredita un crash en GuanoItemEventHandler, un error de cooldown de Dreamshift y una demora de guardado con cierre registrado. La causa del congelamiento de Windows sigue indeterminada. En esta auditoría no se cambiaron configuraciones, mundos, JARs ni Ecology.

## Extracción aislada de la composición actual · 2026-11-27

La copia temporal aqm-effective-20261127 cargó los 218 JARs activos y creó un mundo plano desechable. RecipeManager enumeró 15.593 recetas. El exportador de Scorched Guns y Better Combat capturó 152 armas de fuego y 99 perfiles, sin ofertas de comercio. La extracción de ítems falló en 10.728 entradas por resolución de sobrecargas Rhino, la de ingredientes en 51.600 campos y la lectura de recursos de recetas en 14.653. La extracción de loot también falló por acceso reflexivo al stream. No se consideran completos los ingredientes, ítems ni loot. Los archivos originales de salida se conservan en la carpeta audit de la copia temporal. El resultado no modifica los CSV históricos.

## AQM Inspector · captura aislada de 2026-11-27

Se compiló un mod temporal independiente con Forge 47.4.10 mediante assemble --offline y se ejecutó solo en una copia. Capturó 10.728 ítems con durabilidad y modificadores por ranura, 15.593 recetas con ingredientes expandidos, 279 módulos incluyendo el propio inspector, 624 tipos de entidad, 342 estructuras, 151 conjuntos, 75 biomas, 10 tipos de dimensión y 8.352 recursos prioritarios de loot. En 615 recetas no se localizó un JSON de recurso con el mismo ID; la receta efectiva y su salida siguen en RecipeManager.

Los CSV suplementarios EFFECTIVE_RECIPES_INSPECTOR, EFFECTIVE_EQUIPMENT_INSPECTOR y EFFECTIVE_WEAPONS_INSPECTOR contienen la extracción directa y conservan los inventarios históricos para cotejo. Las categorías de equipamiento son candidatas por nombre, durabilidad o atributos. La captura de loot documenta recursos prioritarios; falta resolver modificadores, condiciones y conexión con NBT de estructuras. Entidades son tipos registrados, incluidos proyectiles y otras clases. Falta extraer atributos de entidades, comercio, spawn efectivo, serialización de conjuntos y reglas dependientes de bioma. Forge ModList incluye dependencias internas y el inspector y no equivale a JARs físicos. Datos y código temporal en %TEMP%/aqm-inspector y %TEMP%/aqm-effective-20261127/audit/inspector.

## Fase 1, muestreo real de cinco semillas

Se completaron cinco regiones de 33 × 33 chunks con preset normal, Tectonic y estructuras habilitadas en copias de prueba. Los 51 inicios y sus piezas preliminares se guardan en STRUCTURE_REAL_SAMPLES_FIVE_SEEDS.csv. La síntesis por semilla se encuentra en STRUCTURE_DISTRIBUTION_REAL_SUMMARY.csv. La clasificación y el plan individual cubren los 342 IDs con confianza explícita, mayormente baja. No se midieron bloques finales ni escenarios de spacing alternativo. La fase no cumple aún el criterio de cierre basado en comparación real y clasificación de arquitectura completa.


## Fase 1B.1 · Recuperación y SSD · 2026-11-28

- Las copias anteriores de Fast Async World Save y HDD Mode completaron por separado el arranque, generación de un mundo semilla 17, guardado, cierre del servidor integrado y reapertura. Los cuatro lotes conservaron el registro esperado de 150 conjuntos efectivos (146 aprobados y 4 de Scorched Guns CNC presentes en el entorno de instalación). La reapertura recuperó una magnetita colocada en `325, 99, -43`.
- En ejecución se verificaron los IDs de los mods, el proveedor Serene Seasons de Dynamic Surroundings Rebirth, Cold Sweat cargado, el musgo activo con velocidad 80, la erosión y otras transformaciones comprobadas desactivadas, el umbral hidráulico de 512 con radio 64 y fallback fuera, y el agotamiento de pesca 180/64/10/0. Las restricciones adicionales y el reparto ambiental se cotejaron en los archivos instalados, con seis hashes de configuración verificados en E: y el SHA-256 aprobado de Structurify intacto.
- Se confirmó que Ambient está ausente, Dynamic Waters no carga y Fast Async World Save es el único optimizador de los dos presente en los 224 JAR de la instancia trasladada. La inspección previa de los 225 JAR no produjo dependencias declaradas sobre Ambient o Dynamic Waters.
- Advertencias preexistentes observadas en los logs: integración de Cold Sweat con Thirst deshabilitada por versión, entradas de biomas ausentes en Cold Sweat, `ForgeEvents` sin definir en el script de Dreamshift y avisos de shader de Immersive Portals. Se conservaron los registros completos. [Informe y rutas de evidencia](ENVIRONMENT_STAGE_1B1_INSTALL.md)
- El perfil nuevo en E: completó el mismo ciclo con la carpeta `saves` física en E:, HDD Mode aislado y un mundo nuevo. Comparación exacta de 150 conjuntos y magnetita persistente. Windows identificó el SSD. El detector del mod consultó todos los discos y seleccionó HDD y `LOCAL_AGGRESSIVE`. Su advertencia sobre `RegionFile.file` deshabilitó la protección de reversión y ya aparecía en el ensayo anterior de HDD Mode. El perfil SSD conservó la distorsión térmica previa durante ese arranque. El valor definitivo se confirmó por hash en la instancia y coincide con lo ensayado anteriormente. [Lotes verificados](E:/Dev/aqm-environment-install-1b1/verification-batches.csv)


## Fase 1B.2 · Corte industrial y alimentario

Arranque, generación y persistencia confirmados en una copia de 223 JAR con Inspector, usando la semilla 17 y el shader vigente. La inspección estática y el arranque revelaron dos etiquetas inválidas de Vintage Delight, errores de modelos y dos rutas de recetas generadas de Delightful Creators con problemas de entradas. Las pruebas de máquinas activas, secuencias editadas y contraptions en portales permanecen pendientes. [Matriz y evidencia](CREATE_FUNCTIONAL_VERIFICATION.md)


En la segunda ejecución se cotejaron los IDs efectivos de recetas de siete proveedores y el registro de 150 conjuntos tras reabrir. Confirmados Pickling Guide y recetas de fermentación. Los tres tags con fallos documentados continuaron sin miembros. [Resultados efectivos](CREATE_FUNCTIONAL_VERIFICATION.md)


## Fase 1B.2 · Instalación controlada

Los ensayos cotejaron los 150 conjuntos efectivos y la adopción automática de dos tags y un modelo en copia de un mundo anterior y mundo nuevo. Se verificaron en producción los hashes del respaldo y de cuatro archivos instalados. El inventario físico conserva los 223 JAR. El archivo de hidratación conserva sus 248 IDs y SHA-256 `FF7DE67A32373B72B97D2130E60013F0B02D87C7AB808541F304AEFEF2FBC510`. Structurify conserva `7550A0E0089B8490E1D2AF6055D51445DB73A43AA788FAC71BAF3682D62CAC13`. La comprobación de juego se hizo con copias aisladas. [Verificación de archivos](E:/Dev/aqm-create-audit-1b2/final-production-verification.json) · [Informe](CREATE_STAGE_1B2_INSTALL.md)


La selección final conservó exactamente los IDs muestreados de receta en los siete proveedores comparados. Se verificó la colada de 144 mB a un lingote y su persistencia. La prueba de tarro produjo cinco encurtidos y Pickling Guide resolvió la misma salida. La estufa y la automatización de los otros montajes siguen pendientes. [Pruebas funcionales](CREATE_FUNCTIONAL_VERIFICATION.md)
