# Integración ambiental y generación de estructuras

## Living Wind 1.4.1 · Forge 1.20.1

**Confirmado por bytecode, configuración y empaquetado.** WindApi.get(ServerLevel) consulta el viento del servidor y getAt(ServerLevel, BlockPos) permite lectura posicional. ClientWindApi ofrece fuerza global, local, altura y vector horizontal, además de estado de sincronización. ParticleWindApi existe en el JAR. Las rutas de cliente son adecuadas para presentación; el servidor debe ser la autoridad de cualquier efecto de supervivencia. No se confirmó un evento público estable para consumo externo. [Archivo oficial Forge 1.20.1](https://www.curseforge.com/minecraft/mc-mods/living-wind/files/9734230) · [Código del autor](https://github.com/MacatMovie/Living_Wind)

| Subsistema | Estado de configuración observado |
|---|---|
| Simulación | Fuerza base 0,04–0,48, máximo efectivo 1,6, multiplicador 1,3, adición de lluvia 0,24 y tormenta 0,44. Rangos separados por clima desactivados. Ráfagas, frentes antes de tormenta, días de calma y periodos ventosos configurados. |
| Exposición | Ajuste por altura 64–192 y multiplicador máximo 1,35. Nether REDUCED_GUSTY y End DISABLED. Lista particular de dimensiones vacía. Influencia estacional y de bioma declaradas en configuración. |
| Frecuencias | Sincronización al cliente cada 40 ticks, integración de molino de Create cada 40 y pequeña navegación cada 5 según sus secciones. El muestreo visual de hojas indica 8 muestras/tick, radio 18 y vida 100–180 ticks. El giro, ráfagas y cálculo local de servidor tienen cadencias propias; no pueden deducirse del intervalo de red. |
| Efectos físicos | Interruptor general de fuerzas en entidades desactivado. Los toggles subordinados de jugadores, criaturas y proyectiles no activan por sí solos esa función. La integración de molino está habilitada, con multiplicador de 0,05 a 2,5, cambios limitados y frecuencia configurada. |
| Presentación | Partículas existentes y emisores propios, hojas, ráfagas, clima, viento direccional y amortiguación acústica en interiores, cadenas y faroles. Revisión de muestras, partículas vivas, shelter y caché en hotspot de CPU; coste medido pendiente. |

### Interacciones

- Particle Rain tiene mixins de motor de partículas/efectos de clima y Living Wind instala su integración de lluvia y nieve. El multiplicador de Particle Rain es 0,55. Particle Core tiene tick asíncrono habilitado en configuración, y comparte ámbitos de partículas y renderer. La posible condición de carrera depende de qué partículas encola, del hilo y del orden de mutaciones. No se observó una traza causal. Medir cada combinación con tormenta breve y medir frame time y cantidad de partículas.
- AmbientSounds tiene integración específica por categoría. Configuración LIVING_WIND y refugio activo; el multiplicador interior es 0,1. Presence Footsteps sigue modelando pasos, y Sound Physics Remastered modela propagación. No se encontró un puente específico hacia estos dos en la lista de mixins revisada. Comparar interiores para identificar duplicación y atenuación sin asumir que se suman linealmente.
- Temporadas habilitadas y ajustes relacionados con partículas estacionales. Cold Sweat aporta un sistema térmico distinto. Una integración futura puede consultar el viento servidor a bajo ritmo y añadir solo un término de exposición al frío, acotado y dependiente de refugio. Evitar recalcular clima/estaciones, preservar aislantes y gracia de Dreamshift, comprobar nado, portal y dimensiones dinámicas. Ninguna integración implementada.
- El log confirma que Euphoria Patcher generó recursos y añadió defines de Oculus. La configuración actual selecciona ComplementaryUnbound_r5.10.zip. Esto acredita instalación y hook, sin acreditar selección del derivado o FPS de la variante. Living Wind tiene autoPatchEuphoriaShaders activo y mixins de uniformes/includes de Oculus. Cotejar primero una escena equivalente y el ZIP efectivo.
- Continuity incorpora texturas conectadas y emisivas si el pack ofrece reglas compatibles. Carga vía Connector y Forgified Fabric API. Auditar usos concretos de packs elegidos, costuras de bloques y modelos con Embeddium. Dynamic Lights puede aportar luz móvil y coste por actualización. Comparar luz del shader en mano y luz dinámica por separado.

## Generación y coherencia de mundo

Los inventarios de abajo provienen de los JARs. Los valores son los selectores declarados. Structurify 2.0.43 tiene prevent_structure_overlap=true, padding 2 y multiplicador global spacing/separation 1,5, sin overrides particulares en el archivo revisado. Se debe leer el registro efectivo para comprobar qué conjuntos modifica y cómo redondea. Los tags de bioma y la etapa de generación restringen aparición. El número de sets no permite convertir directamente a edificios/km².

- Explorify incluye ruinas, puestos, escondites, asentamientos, tabernas, santuarios y naufragio del End. Priorizar su faceta de vestigios dispersos.
- Towns and Towers añade aldeas y puestos de saqueadores, variantes por bioma y exclusivas. CTOV también amplía asentamientos y entrega recursos por loot, comercio y bloques. Son un solapamiento de diseño. Verificar qué variantes regeneran sensación de mundo habitado y qué cofres o aldeanos permiten saltar etapas.
- Tectonic cambia terreno y puede cambiar dónde se encuentran los biomas que satisfacen los sets. Dangerous Structures modifica el riesgo y no debe utilizarse como evidencia de spacing. Las estructuras industriales pueden regalar piezas instaladas aunque el botín de cofre tenga poco valor. Create Easy aporta fábricas, campamentos y ferrocarril, Rustic añade graneros y molinos, Structures Arise amplía ruinas y maquinaria.
- Antes de ajustar densidad, comparar semillas en un muestreo de radio fijo y contar aldeas habitadas, sitios hostiles y ruinas por separado. Revisar cajas de estructura, artefactos visibles, botín, instalaciones desmontables y probabilidad de solapamiento. Mantener intactos el mundo principal y Dangerous Structures.

### Anexo de recursos de estructura, biomas y loot

Cada línea identifica un recurso empaquetado. Los sets conservan spacing, separation, salt y estructuras. Los datos de estructura conservan biomas, tipo y start pool. Las tablas de loot listadas requieren cruzarse con plantillas NBT, alias, modificadores globales y carga final.


~~~text
data/create_easy_structures/loot_tables/blocks/destroyedtrack_1.json | tabla empaquetada | create_easy_structures-0.2-forge-1.20.1.jar
data/create_easy_structures/loot_tables/blocks/destroyedtrack_2.json | tabla empaquetada | create_easy_structures-0.2-forge-1.20.1.jar
data/create_easy_structures/loot_tables/blocks/destroyedtrack_3.json | tabla empaquetada | create_easy_structures-0.2-forge-1.20.1.jar
data/create_easy_structures/loot_tables/chests/common_chest.json | tabla empaquetada | create_easy_structures-0.2-forge-1.20.1.jar
data/create_easy_structures/loot_tables/chests/epic_chest.json | tabla empaquetada | create_easy_structures-0.2-forge-1.20.1.jar
data/create_easy_structures/loot_tables/chests/rare_chest.json | tabla empaquetada | create_easy_structures-0.2-forge-1.20.1.jar
data/create_easy_structures/worldgen/structure/big_1.json | #create_easy_structures:isnotwater | minecraft:jigsaw | create_easy_structures:big_1 | create_easy_structures-0.2-forge-1.20.1.jar
data/create_easy_structures/worldgen/structure/big_2.json | #create_easy_structures:isnotwater | minecraft:jigsaw | create_easy_structures:big_2 | create_easy_structures-0.2-forge-1.20.1.jar
data/create_easy_structures/worldgen/structure/camp_1.json | #create_easy_structures:isnotwater | minecraft:jigsaw | create_easy_structures:camp_1 | create_easy_structures-0.2-forge-1.20.1.jar
data/create_easy_structures/worldgen/structure/camp_2.json | #create_easy_structures:isnotwater | minecraft:jigsaw | create_easy_structures:camp_2 | create_easy_structures-0.2-forge-1.20.1.jar
data/create_easy_structures/worldgen/structure/camp_3.json | #create_easy_structures:isnotwater | minecraft:jigsaw | create_easy_structures:camp_3 | create_easy_structures-0.2-forge-1.20.1.jar
data/create_easy_structures/worldgen/structure/camp_4.json | #create_easy_structures:isnotwater | minecraft:jigsaw | create_easy_structures:camp_4 | create_easy_structures-0.2-forge-1.20.1.jar
data/create_easy_structures/worldgen/structure/camp_5.json | #create_easy_structures:isnotwater | minecraft:jigsaw | create_easy_structures:camp_5 | create_easy_structures-0.2-forge-1.20.1.jar
data/create_easy_structures/worldgen/structure/factory_1.json | #create_easy_structures:isnotwater | minecraft:jigsaw | create_easy_structures:factory_1 | create_easy_structures-0.2-forge-1.20.1.jar
data/create_easy_structures/worldgen/structure/factory_2.json | #create_easy_structures:isnotwater | minecraft:jigsaw | create_easy_structures:factory_2 | create_easy_structures-0.2-forge-1.20.1.jar
data/create_easy_structures/worldgen/structure/foresttracks.json | forest,flower_forest | minecraft:jigsaw | create_easy_structures:foresttracks | create_easy_structures-0.2-forge-1.20.1.jar
data/create_easy_structures/worldgen/structure/freight_station.json | #create_easy_structures:isnotwater | minecraft:jigsaw | create_easy_structures:freight_station | create_easy_structures-0.2-forge-1.20.1.jar
data/create_easy_structures/worldgen/structure/house_2.json | #create_easy_structures:isnotwater | minecraft:jigsaw | create_easy_structures:house_2 | create_easy_structures-0.2-forge-1.20.1.jar
data/create_easy_structures/worldgen/structure/house_3.json | #create_easy_structures:isnotwater | minecraft:jigsaw | create_easy_structures:house_3 | create_easy_structures-0.2-forge-1.20.1.jar
data/create_easy_structures/worldgen/structure/house_4.json | #create_easy_structures:isnotwater | minecraft:jigsaw | create_easy_structures:house_4 | create_easy_structures-0.2-forge-1.20.1.jar
data/create_easy_structures/worldgen/structure/undergroundtrain.json | #minecraft:is_overworld | minecraft:jigsaw | create_easy_structures:undergroundtrain | create_easy_structures-0.2-forge-1.20.1.jar
data/create_easy_structures/worldgen/structure/windmill.json | #create_easy_structures:isnotwater | minecraft:jigsaw | create_easy_structures:windmill | create_easy_structures-0.2-forge-1.20.1.jar
data/create_easy_structures/worldgen/structure_set/big_1.json | minecraft:random_spread | 60 | 25 | 878977526 | create_easy_structures:big_1 | create_easy_structures-0.2-forge-1.20.1.jar
data/create_easy_structures/worldgen/structure_set/big_2.json | minecraft:random_spread | 60 | 25 | 878785151 | create_easy_structures:big_2 | create_easy_structures-0.2-forge-1.20.1.jar
data/create_easy_structures/worldgen/structure_set/camp_1.json | minecraft:random_spread | 60 | 25 | 541139603 | create_easy_structures:camp_1 | create_easy_structures-0.2-forge-1.20.1.jar
data/create_easy_structures/worldgen/structure_set/camp_2.json | minecraft:random_spread | 60 | 25 | 540177731 | create_easy_structures:camp_2 | create_easy_structures-0.2-forge-1.20.1.jar
data/create_easy_structures/worldgen/structure_set/camp_3.json | minecraft:random_spread | 60 | 25 | 539985357 | create_easy_structures:camp_3 | create_easy_structures-0.2-forge-1.20.1.jar
data/create_easy_structures/worldgen/structure_set/camp_4.json | minecraft:random_spread | 60 | 25 | 540562480 | create_easy_structures:camp_4 | create_easy_structures-0.2-forge-1.20.1.jar
data/create_easy_structures/worldgen/structure_set/camp_5.json | minecraft:random_spread | 60 | 25 | 540370106 | create_easy_structures:camp_5 | create_easy_structures-0.2-forge-1.20.1.jar
data/create_easy_structures/worldgen/structure_set/factory_1.json | minecraft:random_spread | 60 | 25 | 991993825 | create_easy_structures:factory_1 | create_easy_structures-0.2-forge-1.20.1.jar
data/create_easy_structures/worldgen/structure_set/factory_2.json | minecraft:random_spread | 60 | 25 | 991801451 | create_easy_structures:factory_2 | create_easy_structures-0.2-forge-1.20.1.jar
data/create_easy_structures/worldgen/structure_set/foresttracks.json | minecraft:random_spread | 60 | 25 | 1204635669 | create_easy_structures:foresttracks | create_easy_structures-0.2-forge-1.20.1.jar
data/create_easy_structures/worldgen/structure_set/freight_station.json | minecraft:random_spread | 50 | 25 | 1354297359 | create_easy_structures:freight_station | create_easy_structures-0.2-forge-1.20.1.jar
data/create_easy_structures/worldgen/structure_set/house_2.json | minecraft:random_spread | 60 | 25 | 1601847478 | create_easy_structures:house_2 | create_easy_structures-0.2-forge-1.20.1.jar
data/create_easy_structures/worldgen/structure_set/house_3.json | minecraft:random_spread | 60 | 25 | 1600885606 | create_easy_structures:house_3 | create_easy_structures-0.2-forge-1.20.1.jar
data/create_easy_structures/worldgen/structure_set/house_4.json | minecraft:random_spread | 60 | 25 | 1600693231 | create_easy_structures:house_4 | create_easy_structures-0.2-forge-1.20.1.jar
data/create_easy_structures/worldgen/structure_set/undergroundtrain.json | minecraft:random_spread | 50 | 15 | 1719461658 | create_easy_structures:undergroundtrain | create_easy_structures-0.2-forge-1.20.1.jar
data/create_easy_structures/worldgen/structure_set/windmill.json | minecraft:random_spread | 60 | 15 | 353987075 | create_easy_structures:windmill | create_easy_structures-0.2-forge-1.20.1.jar
data/create_rustic_structures/worldgen/structure/rustic_barn.json | plains,sunflower_plains,meadow | minecraft:jigsaw | create_rustic_structures:rustic_barn | create_rustic_structures-1.0.0-forge-1.20.1.jar
data/create_rustic_structures/worldgen/structure/rustic_smithy.json | birch_forest,flower_forest,forest,old_growth_birch_forest | minecraft:jigsaw | create_rustic_structures:rustic_smithy | create_rustic_structures-1.0.0-forge-1.20.1.jar
data/create_rustic_structures/worldgen/structure/rustic_well.json | birch_forest,flower_forest,forest,old_growth_birch_forest | minecraft:jigsaw | create_rustic_structures:rustic_well | create_rustic_structures-1.0.0-forge-1.20.1.jar
data/create_rustic_structures/worldgen/structure/rustic_windmill.json | meadow,plains,sunflower_plains | minecraft:jigsaw | create_rustic_structures:rustic_windmill | create_rustic_structures-1.0.0-forge-1.20.1.jar
data/create_rustic_structures/worldgen/structure_set/rustic_barn.json | minecraft:random_spread | 32 | 16 | 1218093568 | create_rustic_structures:rustic_barn | create_rustic_structures-1.0.0-forge-1.20.1.jar
data/create_rustic_structures/worldgen/structure_set/rustic_smithy.json | minecraft:random_spread | 24 | 12 | 703989288 | create_rustic_structures:rustic_smithy | create_rustic_structures-1.0.0-forge-1.20.1.jar
data/create_rustic_structures/worldgen/structure_set/rustic_well.json | minecraft:random_spread | 16 | 8 | 1221516354 | create_rustic_structures:rustic_well | create_rustic_structures-1.0.0-forge-1.20.1.jar
data/create_rustic_structures/worldgen/structure_set/rustic_windmill.json | minecraft:random_spread | 24 | 12 | 1297317345 | create_rustic_structures:rustic_windmill | create_rustic_structures-1.0.0-forge-1.20.1.jar
data/create_structures_arise/worldgen/structure/chocolate_pit.json | #structures_arise:landbiomes | minecraft:jigsaw | create_structures_arise:chocolate_pit | Create-Structures-Arise-1.20.1-Forge-176.49.49.jar
data/create_structures_arise/worldgen/structure/create_bastion.json | #minecraft:is_nether | minecraft:jigsaw | create_structures_arise:create_bastion | Create-Structures-Arise-1.20.1-Forge-176.49.49.jar
data/create_structures_arise/worldgen/structure/create_copper_statue.json | #structures_arise:landbiomes | minecraft:jigsaw | create_structures_arise:create_copper_statue | Create-Structures-Arise-1.20.1-Forge-176.49.49.jar
data/create_structures_arise/worldgen/structure/create_dungeon_base.json | #minecraft:is_overworld | minecraft:jigsaw | create_structures_arise:create_dungeon_base | Create-Structures-Arise-1.20.1-Forge-176.49.49.jar
data/create_structures_arise/worldgen/structure/create_ruined_castle.json | #structures_arise:landbiomes | minecraft:jigsaw | create_structures_arise:create_ruined_castle | Create-Structures-Arise-1.20.1-Forge-176.49.49.jar
data/create_structures_arise/worldgen/structure/createairdrop.json | #minecraft:is_overworld | minecraft:jigsaw | create_structures_arise:createairdrop | Create-Structures-Arise-1.20.1-Forge-176.49.49.jar
data/create_structures_arise/worldgen/structure/createcontainer.json | #structures_arise:landbiomes | minecraft:jigsaw | create_structures_arise:createcontainer | Create-Structures-Arise-1.20.1-Forge-176.49.49.jar
data/create_structures_arise/worldgen/structure/createcushercrane.json | #structures_arise:landbiomes | minecraft:jigsaw | create_structures_arise:createcushercrane | Create-Structures-Arise-1.20.1-Forge-176.49.49.jar
data/create_structures_arise/worldgen/structure/createdesertwell.json | desert,plains | minecraft:jigsaw | create_structures_arise:createdesertwell | Create-Structures-Arise-1.20.1-Forge-176.49.49.jar
data/create_structures_arise/worldgen/structure/createfluidtank.json | #structures_arise:landbiomes | minecraft:jigsaw | create_structures_arise:createfluidtank | Create-Structures-Arise-1.20.1-Forge-176.49.49.jar
data/create_structures_arise/worldgen/structure/createhouse.json | #structures_arise:landbiomes | minecraft:jigsaw | create_structures_arise:createhouse | Create-Structures-Arise-1.20.1-Forge-176.49.49.jar
data/create_structures_arise/worldgen/structure/createlittleman.json | #structures_arise:landbiomes | minecraft:jigsaw | create_structures_arise:createlittleman | Create-Structures-Arise-1.20.1-Forge-176.49.49.jar
data/create_structures_arise/worldgen/structure/createlosttrainstation.json | #structures_arise:landbiomes | minecraft:jigsaw | create_structures_arise:createlosttrainstation | Create-Structures-Arise-1.20.1-Forge-176.49.49.jar
data/create_structures_arise/worldgen/structure/createminiskyvillage.json | #structures_arise:landbiomes | minecraft:jigsaw | create_structures_arise:createminiskyvillage | Create-Structures-Arise-1.20.1-Forge-176.49.49.jar
data/create_structures_arise/worldgen/structure/createmonsterroom.json | #minecraft:is_overworld | minecraft:jigsaw | create_structures_arise:createmonsterroom | Create-Structures-Arise-1.20.1-Forge-176.49.49.jar
data/create_structures_arise/worldgen/structure/createoldruine.json | #structures_arise:landbiomes | minecraft:jigsaw | create_structures_arise:createoldruine | Create-Structures-Arise-1.20.1-Forge-176.49.49.jar
data/create_structures_arise/worldgen/structure/createpickaxestatue.json | #structures_arise:landbiomes | minecraft:jigsaw | create_structures_arise:createpickaxestatue | Create-Structures-Arise-1.20.1-Forge-176.49.49.jar
data/create_structures_arise/worldgen/structure/createwitchhut.json | swamp | minecraft:jigsaw | create_structures_arise:createwitchhut | Create-Structures-Arise-1.20.1-Forge-176.49.49.jar
data/create_structures_arise/worldgen/structure/crimsite_tower.json | #structures_arise:landbiomes | minecraft:jigsaw | create_structures_arise:crimsite_tower | Create-Structures-Arise-1.20.1-Forge-176.49.49.jar
data/create_structures_arise/worldgen/structure/darkcastle.json | #minecraft:is_nether | minecraft:jigsaw | create_structures_arise:darkcastle | Create-Structures-Arise-1.20.1-Forge-176.49.49.jar
data/create_structures_arise/worldgen/structure/deadlordshouse.json | #minecraft:is_nether | minecraft:jigsaw | create_structures_arise:deadlordshouse | Create-Structures-Arise-1.20.1-Forge-176.49.49.jar
data/create_structures_arise/worldgen/structure/honey_pit.json | #structures_arise:landbiomes | minecraft:jigsaw | create_structures_arise:honey_pit | Create-Structures-Arise-1.20.1-Forge-176.49.49.jar
data/create_structures_arise/worldgen/structure/minetrain.json | #structures_arise:landbiomes | minecraft:jigsaw | create_structures_arise:minetrain | Create-Structures-Arise-1.20.1-Forge-176.49.49.jar
data/create_structures_arise/worldgen/structure/obsidiantemple.json | #minecraft:is_nether | minecraft:jigsaw | create_structures_arise:obsidiantemple | Create-Structures-Arise-1.20.1-Forge-176.49.49.jar
data/create_structures_arise/worldgen/structure/pillager_boat.json | #structures_arise:oceans | minecraft:jigsaw | create_structures_arise:pillager_boat | Create-Structures-Arise-1.20.1-Forge-176.49.49.jar
data/create_structures_arise/worldgen/structure/pillagersteampunkairship.json | #minecraft:is_overworld | minecraft:jigsaw | create_structures_arise:pillagersteampunkairship | Create-Structures-Arise-1.20.1-Forge-176.49.49.jar
data/create_structures_arise/worldgen/structure/towerofochrum.json | #structures_arise:landbiomes | minecraft:jigsaw | create_structures_arise:towerofochrum | Create-Structures-Arise-1.20.1-Forge-176.49.49.jar
data/create_structures_arise/worldgen/structure/windmill.json | #structures_arise:landbiomes | minecraft:jigsaw | create_structures_arise:windmill | Create-Structures-Arise-1.20.1-Forge-176.49.49.jar
data/create_structures_arise/worldgen/structure_set/chocolate_pit.json | minecraft:random_spread | 130 | 10 | 1733066955 | create_structures_arise:chocolate_pit | Create-Structures-Arise-1.20.1-Forge-176.49.49.jar
data/create_structures_arise/worldgen/structure_set/create_bastion.json | minecraft:random_spread | 100 | 10 | 1649910749 | create_structures_arise:create_bastion | Create-Structures-Arise-1.20.1-Forge-176.49.49.jar
data/create_structures_arise/worldgen/structure_set/create_copper_statue.json | minecraft:random_spread | 90 | 15 | 1379079822 | create_structures_arise:create_copper_statue | Create-Structures-Arise-1.20.1-Forge-176.49.49.jar
data/create_structures_arise/worldgen/structure_set/create_dungeon_base.json | minecraft:random_spread | 200 | 4 | 1703006974 | create_structures_arise:create_dungeon_base | Create-Structures-Arise-1.20.1-Forge-176.49.49.jar
data/create_structures_arise/worldgen/structure_set/create_ruined_castle.json | minecraft:random_spread | 90 | 15 | 993876778 | create_structures_arise:create_ruined_castle | Create-Structures-Arise-1.20.1-Forge-176.49.49.jar
data/create_structures_arise/worldgen/structure_set/createairdrop.json | minecraft:random_spread | 90 | 30 | 920596172 | create_structures_arise:createairdrop | Create-Structures-Arise-1.20.1-Forge-176.49.49.jar
data/create_structures_arise/worldgen/structure_set/createcontainer.json | minecraft:random_spread | 120 | 30 | 1931948519 | create_structures_arise:createcontainer | Create-Structures-Arise-1.20.1-Forge-176.49.49.jar
data/create_structures_arise/worldgen/structure_set/createcushercrane.json | minecraft:random_spread | 120 | 15 | 1157834922 | create_structures_arise:createcushercrane | Create-Structures-Arise-1.20.1-Forge-176.49.49.jar
data/create_structures_arise/worldgen/structure_set/createdesertwell.json | minecraft:random_spread | 120 | 2 | 1840894041 | create_structures_arise:createdesertwell | Create-Structures-Arise-1.20.1-Forge-176.49.49.jar
data/create_structures_arise/worldgen/structure_set/createfluidtank.json | minecraft:random_spread | 90 | 30 | 575486837 | create_structures_arise:createfluidtank | Create-Structures-Arise-1.20.1-Forge-176.49.49.jar
data/create_structures_arise/worldgen/structure_set/createhouse.json | minecraft:random_spread | 120 | 70 | 705357624 | create_structures_arise:createhouse | Create-Structures-Arise-1.20.1-Forge-176.49.49.jar
data/create_structures_arise/worldgen/structure_set/createlittleman.json | minecraft:random_spread | 120 | 15 | 1853405665 | create_structures_arise:createlittleman | Create-Structures-Arise-1.20.1-Forge-176.49.49.jar
data/create_structures_arise/worldgen/structure_set/createlosttrainstation.json | minecraft:random_spread | 90 | 30 | 1935205570 | create_structures_arise:createlosttrainstation | Create-Structures-Arise-1.20.1-Forge-176.49.49.jar
data/create_structures_arise/worldgen/structure_set/createminiskyvillage.json | minecraft:random_spread | 120 | 22 | 1566926348 | create_structures_arise:createminiskyvillage | Create-Structures-Arise-1.20.1-Forge-176.49.49.jar
data/create_structures_arise/worldgen/structure_set/createmonsterroom.json | minecraft:random_spread | 90 | 2 | 1041100250 | create_structures_arise:createmonsterroom | Create-Structures-Arise-1.20.1-Forge-176.49.49.jar
data/create_structures_arise/worldgen/structure_set/createoldruine.json | minecraft:random_spread | 90 | 15 | 1261574929 | create_structures_arise:createoldruine | Create-Structures-Arise-1.20.1-Forge-176.49.49.jar
data/create_structures_arise/worldgen/structure_set/createpickaxestatue.json | minecraft:random_spread | 90 | 15 | 1466720949 | create_structures_arise:createpickaxestatue | Create-Structures-Arise-1.20.1-Forge-176.49.49.jar
data/create_structures_arise/worldgen/structure_set/createwitchhut.json | minecraft:random_spread | 120 | 2 | 1931372037 | create_structures_arise:createwitchhut | Create-Structures-Arise-1.20.1-Forge-176.49.49.jar
data/create_structures_arise/worldgen/structure_set/crimsite_tower.json | minecraft:random_spread | 150 | 2 | 2079403797 | create_structures_arise:crimsite_tower | Create-Structures-Arise-1.20.1-Forge-176.49.49.jar
data/create_structures_arise/worldgen/structure_set/darkcastle.json | minecraft:random_spread | 100 | 70 | 151039667 | create_structures_arise:darkcastle | Create-Structures-Arise-1.20.1-Forge-176.49.49.jar
data/create_structures_arise/worldgen/structure_set/deadlordshouse.json | minecraft:random_spread | 50 | 15 | 745572558 | create_structures_arise:deadlordshouse | Create-Structures-Arise-1.20.1-Forge-176.49.49.jar
data/create_structures_arise/worldgen/structure_set/honey_pit.json | minecraft:random_spread | 130 | 10 | 144818155 | create_structures_arise:honey_pit | Create-Structures-Arise-1.20.1-Forge-176.49.49.jar
data/create_structures_arise/worldgen/structure_set/minetrain.json | minecraft:random_spread | 100 | 20 | 310505826 | create_structures_arise:minetrain | Create-Structures-Arise-1.20.1-Forge-176.49.49.jar
data/create_structures_arise/worldgen/structure_set/obsidiantemple.json | minecraft:random_spread | 60 | 15 | 1888541296 | create_structures_arise:obsidiantemple | Create-Structures-Arise-1.20.1-Forge-176.49.49.jar
data/create_structures_arise/worldgen/structure_set/pillager_boat.json | minecraft:random_spread | 150 | 70 | 1421414140 | create_structures_arise:pillager_boat | Create-Structures-Arise-1.20.1-Forge-176.49.49.jar
data/create_structures_arise/worldgen/structure_set/pillagersteampunkairship.json | minecraft:random_spread | 150 | 50 | 921203622 | create_structures_arise:pillagersteampunkairship | Create-Structures-Arise-1.20.1-Forge-176.49.49.jar
data/create_structures_arise/worldgen/structure_set/towerofochrum.json | minecraft:random_spread | 180 | 10 | 534593644 | create_structures_arise:towerofochrum | Create-Structures-Arise-1.20.1-Forge-176.49.49.jar
data/create_structures_arise/worldgen/structure_set/windmill.json | minecraft:random_spread | 90 | 10 | 353987075 | create_structures_arise:windmill | Create-Structures-Arise-1.20.1-Forge-176.49.49.jar
data/ctov/loot_tables/chests/village/village_badlands_house.json | tabla empaquetada | [forge]ctov-3.4.14.jar
data/ctov/loot_tables/chests/village/village_bakery.json | tabla empaquetada | [forge]ctov-3.4.14.jar
data/ctov/loot_tables/chests/village/village_beach_house.json | tabla empaquetada | [forge]ctov-3.4.14.jar
data/ctov/loot_tables/chests/village/village_dark_forest_house.json | tabla empaquetada | [forge]ctov-3.4.14.jar
data/ctov/loot_tables/chests/village/village_farm.json | tabla empaquetada | [forge]ctov-3.4.14.jar
data/ctov/loot_tables/chests/village/village_forager.json | tabla empaquetada | [forge]ctov-3.4.14.jar
data/ctov/loot_tables/chests/village/village_jungle_house.json | tabla empaquetada | [forge]ctov-3.4.14.jar
data/ctov/loot_tables/chests/village/village_library.json | tabla empaquetada | [forge]ctov-3.4.14.jar
data/ctov/loot_tables/chests/village/village_mountain_house.json | tabla empaquetada | [forge]ctov-3.4.14.jar
data/ctov/loot_tables/chests/village/village_mushroom_house.json | tabla empaquetada | [forge]ctov-3.4.14.jar
data/ctov/loot_tables/chests/village/village_smith.json | tabla empaquetada | [forge]ctov-3.4.14.jar
data/ctov/loot_tables/chests/village/village_swamp_house.json | tabla empaquetada | [forge]ctov-3.4.14.jar
data/ctov/tags/worldgen/structure/large_village.json |  |  |  | [forge]ctov-3.4.14.jar
data/ctov/tags/worldgen/structure/medium_village.json |  |  |  | [forge]ctov-3.4.14.jar
data/ctov/tags/worldgen/structure/pillager_outpost.json |  |  |  | [forge]ctov-3.4.14.jar
data/ctov/tags/worldgen/structure/small_village.json |  |  |  | [forge]ctov-3.4.14.jar
data/ctov/tags/worldgen/structure/village.json |  |  |  | [forge]ctov-3.4.14.jar
data/ctov/tags/worldgen/structure/village_beach.json |  |  |  | [forge]ctov-3.4.14.jar
data/ctov/tags/worldgen/structure/village_christmas.json |  |  |  | [forge]ctov-3.4.14.jar
data/ctov/tags/worldgen/structure/village_dark_forest.json |  |  |  | [forge]ctov-3.4.14.jar
data/ctov/tags/worldgen/structure/village_desert.json |  |  |  | [forge]ctov-3.4.14.jar
data/ctov/tags/worldgen/structure/village_desert_oasis.json |  |  |  | [forge]ctov-3.4.14.jar
data/ctov/tags/worldgen/structure/village_jungle.json |  |  |  | [forge]ctov-3.4.14.jar
data/ctov/tags/worldgen/structure/village_jungle_tree.json |  |  |  | [forge]ctov-3.4.14.jar
data/ctov/tags/worldgen/structure/village_mesa.json |  |  |  | [forge]ctov-3.4.14.jar
data/ctov/tags/worldgen/structure/village_mesa_fortified.json |  |  |  | [forge]ctov-3.4.14.jar
data/ctov/tags/worldgen/structure/village_mountain.json |  |  |  | [forge]ctov-3.4.14.jar
data/ctov/tags/worldgen/structure/village_mountain_alpine.json |  |  |  | [forge]ctov-3.4.14.jar
data/ctov/tags/worldgen/structure/village_mushroom.json |  |  |  | [forge]ctov-3.4.14.jar
data/ctov/tags/worldgen/structure/village_plains.json |  |  |  | [forge]ctov-3.4.14.jar
data/ctov/tags/worldgen/structure/village_plains_fortified.json |  |  |  | [forge]ctov-3.4.14.jar
data/ctov/tags/worldgen/structure/village_savanna.json |  |  |  | [forge]ctov-3.4.14.jar
data/ctov/tags/worldgen/structure/village_savanna_na.json |  |  |  | [forge]ctov-3.4.14.jar
data/ctov/tags/worldgen/structure/village_snowy.json |  |  |  | [forge]ctov-3.4.14.jar
data/ctov/tags/worldgen/structure/village_swamp.json |  |  |  | [forge]ctov-3.4.14.jar
data/ctov/tags/worldgen/structure/village_swamp_fortified.json |  |  |  | [forge]ctov-3.4.14.jar
data/ctov/tags/worldgen/structure/village_taiga.json |  |  |  | [forge]ctov-3.4.14.jar
data/ctov/tags/worldgen/structure/village_taiga_fortified.json |  |  |  | [forge]ctov-3.4.14.jar
data/ctov/tags/worldgen/structure/village_underground.json |  |  |  | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/large/village_beach.json | #minecraft:is_beach | lithostitched:jigsaw | ctov:village/beach/town_centers | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/large/village_christmas.json | #minecraft:has_structure/village_snowy | lithostitched:jigsaw | ctov:village/christmas/town_centers | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/large/village_dark_forest.json | #minecraft:has_structure/woodland_mansion | lithostitched:jigsaw | ctov:village/halloween/town_centers | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/large/village_desert.json | #minecraft:has_structure/village_desert | lithostitched:jigsaw | ctov:village/desert/town_centers | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/large/village_desert_oasis.json | #minecraft:has_structure/village_desert | lithostitched:jigsaw | ctov:village/desert_oasis/town_centers | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/large/village_jungle.json | #minecraft:is_jungle | lithostitched:jigsaw | ctov:village/jungle/town_centers | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/large/village_jungle_tree.json | #minecraft:is_jungle | lithostitched:jigsaw | ctov:village/jungle_tree/town_centers | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/large/village_mesa.json | #minecraft:is_badlands | lithostitched:jigsaw | ctov:village/mesa/town_centers | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/large/village_mesa_fortified.json | #minecraft:is_badlands | lithostitched:jigsaw | ctov:village/mesa_fortified/town_centers | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/large/village_mountain.json | #minecraft:is_mountain | lithostitched:jigsaw | ctov:village/mountain/town_centers | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/large/village_mountain_alpine.json | #minecraft:is_mountain | lithostitched:jigsaw | ctov:village/mountain_alpine/town_centers | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/large/village_mushroom.json | minecraft:mushroom_fields | lithostitched:jigsaw | ctov:village/mushroom/town_centers | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/large/village_plains.json | #minecraft:has_structure/village_plains | lithostitched:jigsaw | ctov:village/plains/town_centers | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/large/village_plains_fortified.json | #minecraft:has_structure/village_plains | lithostitched:jigsaw | ctov:village/plains_fortified/town_centers | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/large/village_savanna.json | #minecraft:has_structure/village_savanna | lithostitched:jigsaw | ctov:village/savanna/town_centers | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/large/village_savanna_na.json | #minecraft:has_structure/village_savanna | lithostitched:jigsaw | ctov:village/savanna_na/town_centers | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/large/village_snowy_igloo.json | #minecraft:has_structure/village_snowy | lithostitched:jigsaw | ctov:village/snowy_igloo/town_centers | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/large/village_swamp.json | #minecraft:has_structure/ruined_portal_swamp | lithostitched:jigsaw | ctov:village/swamp/town_centers | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/large/village_swamp_fortified.json | #minecraft:has_structure/ruined_portal_swamp | lithostitched:jigsaw | ctov:village/swamp_fortified/town_centers | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/large/village_taiga.json | #minecraft:has_structure/village_taiga | lithostitched:jigsaw | ctov:village/taiga/town_centers | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/large/village_taiga_fortified.json | #minecraft:has_structure/village_taiga | lithostitched:jigsaw | ctov:village/taiga_fortified/town_centers | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/large/village_underground.json | #minecraft:has_structure/village_plains | lithostitched:jigsaw | ctov:village/underground/start | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/medium/village_beach.json | #minecraft:is_beach | lithostitched:jigsaw | ctov:village/beach/town_centers | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/medium/village_christmas.json | #minecraft:has_structure/village_snowy | lithostitched:jigsaw | ctov:village/christmas/town_centers | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/medium/village_dark_forest.json | #minecraft:has_structure/woodland_mansion | lithostitched:jigsaw | ctov:village/halloween/town_centers | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/medium/village_desert.json | #minecraft:has_structure/village_desert | lithostitched:jigsaw | ctov:village/desert/town_centers | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/medium/village_desert_oasis.json | #minecraft:has_structure/village_desert | lithostitched:jigsaw | ctov:village/desert_oasis/town_centers | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/medium/village_jungle.json | #minecraft:is_jungle | lithostitched:jigsaw | ctov:village/jungle/town_centers | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/medium/village_jungle_tree.json | #minecraft:is_jungle | lithostitched:jigsaw | ctov:village/jungle_tree/town_centers | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/medium/village_mesa.json | #minecraft:is_badlands | lithostitched:jigsaw | ctov:village/mesa/town_centers | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/medium/village_mesa_fortified.json | #minecraft:is_badlands | lithostitched:jigsaw | ctov:village/mesa_fortified/town_centers | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/medium/village_mountain.json | #minecraft:is_mountain | lithostitched:jigsaw | ctov:village/mountain/town_centers | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/medium/village_mountain_alpine.json | #minecraft:is_mountain | lithostitched:jigsaw | ctov:village/mountain_alpine/town_centers | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/medium/village_mushroom.json | minecraft:mushroom_fields | lithostitched:jigsaw | ctov:village/mushroom/town_centers | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/medium/village_plains.json | #minecraft:has_structure/village_plains | lithostitched:jigsaw | ctov:village/plains/town_centers | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/medium/village_plains_fortified.json | #minecraft:has_structure/village_plains | lithostitched:jigsaw | ctov:village/plains_fortified/town_centers | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/medium/village_savanna.json | #minecraft:has_structure/village_savanna | lithostitched:jigsaw | ctov:village/savanna/town_centers | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/medium/village_savanna_na.json | #minecraft:has_structure/village_savanna | lithostitched:jigsaw | ctov:village/savanna_na/town_centers | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/medium/village_snowy_igloo.json | #minecraft:has_structure/village_snowy | lithostitched:jigsaw | ctov:village/snowy_igloo/town_centers | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/medium/village_swamp.json | #minecraft:has_structure/ruined_portal_swamp | lithostitched:jigsaw | ctov:village/swamp/town_centers | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/medium/village_swamp_fortified.json | #minecraft:has_structure/ruined_portal_swamp | lithostitched:jigsaw | ctov:village/swamp_fortified/town_centers | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/medium/village_taiga.json | #minecraft:has_structure/village_taiga | lithostitched:jigsaw | ctov:village/taiga/town_centers | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/medium/village_taiga_fortified.json | #minecraft:has_structure/village_taiga | lithostitched:jigsaw | ctov:village/taiga_fortified/town_centers | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/medium/village_underground.json | #minecraft:has_structure/village_plains | lithostitched:jigsaw | ctov:village/underground/start | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/pillager_outpost_badlands.json | #minecraft:is_badlands | minecraft:jigsaw | ctov:pillager_outpost/badlands/base_plates | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/pillager_outpost_beach.json | #minecraft:is_beach | minecraft:jigsaw | ctov:pillager_outpost/beach/base_plates | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/pillager_outpost_dark_forest.json | #minecraft:has_structure/woodland_mansion | minecraft:jigsaw | ctov:pillager_outpost/dark_forest/base_plates | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/pillager_outpost_desert.json | #minecraft:has_structure/village_desert | minecraft:jigsaw | ctov:pillager_outpost/desert/base_plates | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/pillager_outpost_jungle.json | #minecraft:is_jungle | minecraft:jigsaw | ctov:pillager_outpost/jungle/base_plates | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/pillager_outpost_mesa.json | #minecraft:is_badlands | minecraft:jigsaw | ctov:pillager_outpost/badlands/base_plates | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/pillager_outpost_mountain.json | #minecraft:is_mountain | minecraft:jigsaw | ctov:pillager_outpost/mountain/base_plates | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/pillager_outpost_plains.json | #minecraft:has_structure/village_plains | minecraft:jigsaw | ctov:pillager_outpost/plains/base_plates | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/pillager_outpost_savanna.json | #minecraft:has_structure/village_savanna | minecraft:jigsaw | ctov:pillager_outpost/savanna/base_plates | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/pillager_outpost_snowy.json | #minecraft:has_structure/village_snowy | minecraft:jigsaw | ctov:pillager_outpost/snowy/base_plates | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/pillager_outpost_swamp.json | #minecraft:has_structure/ruined_portal_swamp | minecraft:jigsaw | ctov:pillager_outpost/swamp/base_plates | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/pillager_outpost_taiga.json | #minecraft:has_structure/village_taiga | minecraft:jigsaw | ctov:pillager_outpost/taiga/base_plates | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/small/village_beach.json | #minecraft:is_beach | lithostitched:jigsaw | ctov:village/beach/town_centers | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/small/village_christmas.json | #minecraft:has_structure/village_snowy | lithostitched:jigsaw | ctov:village/christmas/town_centers | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/small/village_dark_forest.json | #minecraft:has_structure/woodland_mansion | lithostitched:jigsaw | ctov:village/halloween/town_centers | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/small/village_desert.json | #minecraft:has_structure/village_desert | lithostitched:jigsaw | ctov:village/desert/town_centers | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/small/village_desert_oasis.json | #minecraft:has_structure/village_desert | lithostitched:jigsaw | ctov:village/desert_oasis/town_centers | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/small/village_jungle.json | #minecraft:is_jungle | lithostitched:jigsaw | ctov:village/jungle/town_centers | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/small/village_jungle_tree.json | #minecraft:is_jungle | lithostitched:jigsaw | ctov:village/jungle_tree/town_centers | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/small/village_mesa.json | #minecraft:is_badlands | lithostitched:jigsaw | ctov:village/mesa/town_centers | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/small/village_mesa_fortified.json | #minecraft:is_badlands | lithostitched:jigsaw | ctov:village/mesa_fortified/town_centers | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/small/village_mountain.json | #minecraft:is_mountain | lithostitched:jigsaw | ctov:village/mountain/town_centers | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/small/village_mountain_alpine.json | #minecraft:is_mountain | lithostitched:jigsaw | ctov:village/mountain_alpine/town_centers | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/small/village_mushroom.json | minecraft:mushroom_fields | lithostitched:jigsaw | ctov:village/mushroom/town_centers | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/small/village_plains.json | #minecraft:has_structure/village_plains | lithostitched:jigsaw | ctov:village/plains/town_centers | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/small/village_plains_fortified.json | #minecraft:has_structure/village_plains | lithostitched:jigsaw | ctov:village/plains_fortified/town_centers | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/small/village_savanna.json | #minecraft:has_structure/village_savanna | lithostitched:jigsaw | ctov:village/savanna/town_centers | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/small/village_savanna_na.json | #minecraft:has_structure/village_savanna | lithostitched:jigsaw | ctov:village/savanna_na/town_centers | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/small/village_snowy_igloo.json | #minecraft:has_structure/village_snowy | lithostitched:jigsaw | ctov:village/snowy_igloo/town_centers | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/small/village_swamp.json | #minecraft:has_structure/ruined_portal_swamp | lithostitched:jigsaw | ctov:village/swamp/town_centers | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/small/village_swamp_fortified.json | #minecraft:has_structure/ruined_portal_swamp | lithostitched:jigsaw | ctov:village/swamp_fortified/town_centers | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/small/village_taiga.json | #minecraft:has_structure/village_taiga | lithostitched:jigsaw | ctov:village/taiga/town_centers | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/small/village_taiga_fortified.json | #minecraft:has_structure/village_taiga | lithostitched:jigsaw | ctov:village/taiga_fortified/town_centers | [forge]ctov-3.4.14.jar
data/ctov/worldgen/structure/small/village_underground.json | #minecraft:has_structure/village_plains | lithostitched:jigsaw | ctov:village/underground/start | [forge]ctov-3.4.14.jar
data/explorify/loot_tables/chest/dark_forest_settlement.json | tabla empaquetada | Explorify-v1.6.6.mod.jar
data/explorify/loot_tables/chest/mausoleum_pot.json | tabla empaquetada | Explorify-v1.6.6.mod.jar
data/explorify/loot_tables/chest/supply_cache.json | tabla empaquetada | Explorify-v1.6.6.mod.jar
data/explorify/worldgen/structure/badlands_pyramid.json | #explorify:has_structure/badlands_pyramid | minecraft:jigsaw | explorify:badlands_pyramid | Explorify-v1.6.6.mod.jar
data/explorify/worldgen/structure/black_spiral.json | #explorify:has_structure/black_spiral | minecraft:jigsaw | explorify:bastion_spiral/tower | Explorify-v1.6.6.mod.jar
data/explorify/worldgen/structure/campsite.json | #explorify:has_structure/campsite | minecraft:jigsaw | explorify:campsite/main | Explorify-v1.6.6.mod.jar
data/explorify/worldgen/structure/dark_forest_settlement.json | #explorify:has_structure/dark_forest_settlement | minecraft:jigsaw | explorify:dark_forest_settlement/centre | Explorify-v1.6.6.mod.jar
data/explorify/worldgen/structure/desert_shrine.json | #explorify:has_structure/desert_shrine | minecraft:jigsaw | explorify:desert_shrine | Explorify-v1.6.6.mod.jar
data/explorify/worldgen/structure/end_shipwreck.json | #explorify:has_structure/end_shipwreck | minecraft:jigsaw | explorify:end_shipwreck/base_plate | Explorify-v1.6.6.mod.jar
data/explorify/worldgen/structure/farmstead.json | #explorify:has_structure/farmstead | minecraft:jigsaw | explorify:farmstead/main | Explorify-v1.6.6.mod.jar
data/explorify/worldgen/structure/guide_post_cold.json | #explorify:has_structure/guide_post_cold | minecraft:jigsaw | explorify:guide_post/cold | Explorify-v1.6.6.mod.jar
data/explorify/worldgen/structure/guide_post_warm.json | #explorify:has_structure/guide_post_warm | minecraft:jigsaw | explorify:guide_post/warm | Explorify-v1.6.6.mod.jar
data/explorify/worldgen/structure/mangrove_hut.json | #explorify:has_structure/mangrove_hut | minecraft:jigsaw | explorify:mangrove_hut/main | Explorify-v1.6.6.mod.jar
data/explorify/worldgen/structure/mausoleum.json | #explorify:has_structure/mausoleum | minecraft:jigsaw | explorify:mausoleum | Explorify-v1.6.6.mod.jar
data/explorify/worldgen/structure/ruins.json | #explorify:has_structure/ruins | minecraft:jigsaw | explorify:ruins/square | Explorify-v1.6.6.mod.jar
data/explorify/worldgen/structure/supply_cache/birch.json | #explorify:has_structure/supply_cache/birch | minecraft:jigsaw | explorify:supply_cache/birch | Explorify-v1.6.6.mod.jar
data/explorify/worldgen/structure/supply_cache/dark.json | #explorify:has_structure/supply_cache/dark | minecraft:jigsaw | explorify:supply_cache/dark | Explorify-v1.6.6.mod.jar
data/explorify/worldgen/structure/supply_cache/desert.json | #explorify:has_structure/supply_cache/desert | minecraft:jigsaw | explorify:supply_cache/desert | Explorify-v1.6.6.mod.jar
data/explorify/worldgen/structure/supply_cache/forest.json | #explorify:has_structure/supply_cache/forest | minecraft:jigsaw | explorify:supply_cache/forest | Explorify-v1.6.6.mod.jar
data/explorify/worldgen/structure/supply_cache/jungle.json | #explorify:has_structure/supply_cache/jungle | minecraft:jigsaw | explorify:supply_cache/jungle | Explorify-v1.6.6.mod.jar
data/explorify/worldgen/structure/supply_cache/mangrove.json | #explorify:has_structure/supply_cache/mangrove | minecraft:jigsaw | explorify:supply_cache/mangrove | Explorify-v1.6.6.mod.jar
data/explorify/worldgen/structure/supply_cache/taiga.json | #explorify:has_structure/supply_cache/taiga | minecraft:jigsaw | explorify:supply_cache/taiga | Explorify-v1.6.6.mod.jar
data/explorify/worldgen/structure/tavern.json | #explorify:has_structure/tavern | minecraft:jigsaw | explorify:tavern/main | Explorify-v1.6.6.mod.jar
data/explorify/worldgen/structure/watchtower/plains.json | #explorify:has_structure/watchtower_plains | minecraft:jigsaw | explorify:watchtower/plains | Explorify-v1.6.6.mod.jar
data/explorify/worldgen/structure/watchtower/savanna.json | #explorify:has_structure/watchtower_savanna | minecraft:jigsaw | explorify:watchtower/savanna | Explorify-v1.6.6.mod.jar
data/explorify/worldgen/structure/watchtower/taiga.json | #explorify:has_structure/watchtower_taiga | minecraft:jigsaw | explorify:watchtower/taiga | Explorify-v1.6.6.mod.jar
data/explorify/worldgen/structure_set/badlands_pyramids.json | minecraft:random_spread | 32 | 12 | 63294721 | explorify:badlands_pyramid | Explorify-v1.6.6.mod.jar
data/explorify/worldgen/structure_set/black_spirals.json | minecraft:random_spread | 40 | 18 | 30184232 | explorify:black_spiral | Explorify-v1.6.6.mod.jar
data/explorify/worldgen/structure_set/campsites.json | minecraft:random_spread | 32 | 16 | 51363271 | explorify:campsite | Explorify-v1.6.6.mod.jar
data/explorify/worldgen/structure_set/dark_forest_settlements.json | minecraft:random_spread | 32 | 16 | 10128856 | explorify:dark_forest_settlement | Explorify-v1.6.6.mod.jar
data/explorify/worldgen/structure_set/desert_shrines.json | minecraft:random_spread | 24 | 8 | 89294828 | explorify:desert_shrine | Explorify-v1.6.6.mod.jar
data/explorify/worldgen/structure_set/end_shipwrecks.json | minecraft:random_spread | 24 | 6 | 12394461 | explorify:end_shipwreck | Explorify-v1.6.6.mod.jar
data/explorify/worldgen/structure_set/farmsteads.json | minecraft:random_spread | 38 | 28 | 70128199 | explorify:farmstead | Explorify-v1.6.6.mod.jar
data/explorify/worldgen/structure_set/guide_posts.json | minecraft:random_spread | 32 | 10 | 31205983 | explorify:guide_post_cold,explorify:guide_post_warm | Explorify-v1.6.6.mod.jar
data/explorify/worldgen/structure_set/mangrove_huts.json | minecraft:random_spread | 28 | 12 | 2063493658 | explorify:mangrove_hut | Explorify-v1.6.6.mod.jar
data/explorify/worldgen/structure_set/mausoleums.json | minecraft:random_spread | 48 | 16 | 535694654 | explorify:mausoleum | Explorify-v1.6.6.mod.jar
data/explorify/worldgen/structure_set/ruins.json | minecraft:random_spread | 48 | 24 | 1428017473 | explorify:ruins | Explorify-v1.6.6.mod.jar
data/explorify/worldgen/structure_set/supply_caches.json | minecraft:random_spread | 32 | 20 | 12413523 | explorify:supply_cache/birch,explorify:supply_cache/dark,explorify:supply_cache/desert,explorify:supply_cache/forest,explorify:supply_cache/jungle,explorify:supply_cache/mangrove,explorify:supply_cache/taiga | Explorify-v1.6.6.mod.jar
data/explorify/worldgen/structure_set/taverns.json | minecraft:random_spread | 36 | 18 | 15731481 | explorify:tavern | Explorify-v1.6.6.mod.jar
data/explorify/worldgen/structure_set/watchtowers.json | minecraft:random_spread | 48 | 24 | 17906333 | explorify:watchtower/plains,explorify:watchtower/taiga,explorify:watchtower/savanna | Explorify-v1.6.6.mod.jar
data/kaisyn/loot_tables/outpost/common/armory.json | tabla empaquetada | Towns-and-Towers-1.12-Fabric+Forge.jar
data/kaisyn/loot_tables/outpost/common/food.json | tabla empaquetada | Towns-and-Towers-1.12-Fabric+Forge.jar
data/kaisyn/loot_tables/outpost/exclusives/outpost_beach_barrel.json | tabla empaquetada | Towns-and-Towers-1.12-Fabric+Forge.jar
data/kaisyn/loot_tables/outpost/exclusives/outpost_mediterranean_barrel.json | tabla empaquetada | Towns-and-Towers-1.12-Fabric+Forge.jar
data/kaisyn/loot_tables/outpost/exclusives/outpost_rustic_barrel.json | tabla empaquetada | Towns-and-Towers-1.12-Fabric+Forge.jar
data/kaisyn/loot_tables/village/exclusives/village_classic_blacksmith.json | tabla empaquetada | Towns-and-Towers-1.12-Fabric+Forge.jar
data/kaisyn/loot_tables/village/exclusives/village_mediterranean_house.json | tabla empaquetada | Towns-and-Towers-1.12-Fabric+Forge.jar
data/kaisyn/loot_tables/village/exclusives/village_piglin_barrel.json | tabla empaquetada | Towns-and-Towers-1.12-Fabric+Forge.jar
data/kaisyn/loot_tables/village/exclusives/village_piglin_house.json | tabla empaquetada | Towns-and-Towers-1.12-Fabric+Forge.jar
data/kaisyn/loot_tables/village/exclusives/village_wandering_trader_hut.json | tabla empaquetada | Towns-and-Towers-1.12-Fabric+Forge.jar
data/kaisyn/loot_tables/village/village_badlands_house.json | tabla empaquetada | Towns-and-Towers-1.12-Fabric+Forge.jar
data/kaisyn/loot_tables/village/village_jungle_house.json | tabla empaquetada | Towns-and-Towers-1.12-Fabric+Forge.jar
data/kaisyn/loot_tables/village/village_mushroom_house.json | tabla empaquetada | Towns-and-Towers-1.12-Fabric+Forge.jar
data/kaisyn/loot_tables/village/village_swamp_house.json | tabla empaquetada | Towns-and-Towers-1.12-Fabric+Forge.jar
data/minecraft/tags/worldgen/structure/dolphin_located.json |  |  |  | Towns-and-Towers-1.12-Fabric+Forge.jar
data/minecraft/tags/worldgen/structure/pillager_outpost.json |  |  |  | Towns-and-Towers-1.12-Fabric+Forge.jar
data/minecraft/tags/worldgen/structure/village.json |  |  |  | [forge]ctov-3.4.14.jar
data/minecraft/tags/worldgen/structure/village.json |  |  |  | Create-Structures-Arise-1.20.1-Forge-176.49.49.jar
data/minecraft/tags/worldgen/structure/village.json |  |  |  | Towns-and-Towers-1.12-Fabric+Forge.jar
data/monobank/loot_tables/monobank/village/badlands.json | tabla empaquetada | [forge]ctov-3.4.14.jar
data/monobank/loot_tables/monobank/village/beach.json | tabla empaquetada | [forge]ctov-3.4.14.jar
data/monobank/loot_tables/monobank/village/dark_forest.json | tabla empaquetada | [forge]ctov-3.4.14.jar
data/monobank/loot_tables/monobank/village/jungle.json | tabla empaquetada | [forge]ctov-3.4.14.jar
data/monobank/loot_tables/monobank/village/mountain.json | tabla empaquetada | [forge]ctov-3.4.14.jar
data/monobank/loot_tables/monobank/village/mushroom.json | tabla empaquetada | [forge]ctov-3.4.14.jar
data/monobank/loot_tables/monobank/village/swamp.json | tabla empaquetada | [forge]ctov-3.4.14.jar
data/towns_and_towers/tags/worldgen/structure/town.json |  |  |  | Towns-and-Towers-1.12-Fabric+Forge.jar
data/towns_and_towers/worldgen/structure/exclusives/pillager_outpost_classic.json | #towns_and_towers:has_structure/exclusives/pillager_outpost_classic | minecraft:jigsaw | kaisyn:outpost/forts/exclusives/classic/base_plate | Towns-and-Towers-1.12-Fabric+Forge.jar
data/towns_and_towers/worldgen/structure/exclusives/pillager_outpost_iberian.json | #towns_and_towers:has_structure/exclusives/pillager_outpost_iberian | minecraft:jigsaw | kaisyn:outpost/forts/exclusives/iberian/base_plate | Towns-and-Towers-1.12-Fabric+Forge.jar
data/towns_and_towers/worldgen/structure/exclusives/pillager_outpost_mediterranean.json | #towns_and_towers:has_structure/exclusives/pillager_outpost_mediterranean | minecraft:jigsaw | kaisyn:outpost/forts/exclusives/mediterranean/base_plate | Towns-and-Towers-1.12-Fabric+Forge.jar
data/towns_and_towers/worldgen/structure/exclusives/pillager_outpost_oriental.json | #towns_and_towers:has_structure/exclusives/pillager_outpost_oriental | minecraft:jigsaw | kaisyn:outpost/towers/exclusives/oriental/base_plate | Towns-and-Towers-1.12-Fabric+Forge.jar
data/towns_and_towers/worldgen/structure/exclusives/pillager_outpost_rustic.json | #towns_and_towers:has_structure/exclusives/pillager_outpost_rustic | minecraft:jigsaw | kaisyn:outpost/forts/exclusives/rustic/base_plate | Towns-and-Towers-1.12-Fabric+Forge.jar
data/towns_and_towers/worldgen/structure/exclusives/pillager_outpost_swedish.json | #towns_and_towers:has_structure/exclusives/pillager_outpost_swedish | minecraft:jigsaw | kaisyn:outpost/towers/exclusives/swedish/base_plate | Towns-and-Towers-1.12-Fabric+Forge.jar
data/towns_and_towers/worldgen/structure/exclusives/pillager_outpost_tudor.json | #towns_and_towers:has_structure/exclusives/pillager_outpost_tudor | minecraft:jigsaw | kaisyn:outpost/towers/exclusives/tudor/base_plate | Towns-and-Towers-1.12-Fabric+Forge.jar
data/towns_and_towers/worldgen/structure/exclusives/village_classic.json | #towns_and_towers:has_structure/exclusives/village_classic | minecraft:jigsaw | kaisyn:village/exclusives/classic/town_centers | Towns-and-Towers-1.12-Fabric+Forge.jar
data/towns_and_towers/worldgen/structure/exclusives/village_iberian.json | #towns_and_towers:has_structure/exclusives/village_iberian | minecraft:jigsaw | kaisyn:village/exclusives/iberian/town_centers | Towns-and-Towers-1.12-Fabric+Forge.jar
data/towns_and_towers/worldgen/structure/exclusives/village_mediterranean.json | #towns_and_towers:has_structure/exclusives/village_mediterranean | minecraft:jigsaw | kaisyn:village/exclusives/mediterranean/town_centers | Towns-and-Towers-1.12-Fabric+Forge.jar
data/towns_and_towers/worldgen/structure/exclusives/village_nilotic.json | #towns_and_towers:has_structure/exclusives/village_nilotic | minecraft:jigsaw | kaisyn:village/exclusives/nilotic/base_plate | Towns-and-Towers-1.12-Fabric+Forge.jar
data/towns_and_towers/worldgen/structure/exclusives/village_piglin.json | #towns_and_towers:has_structure/exclusives/village_piglin | minecraft:jigsaw | kaisyn:village/exclusives/piglin/town_centers | Towns-and-Towers-1.12-Fabric+Forge.jar
data/towns_and_towers/worldgen/structure/exclusives/village_rustic.json | #towns_and_towers:has_structure/exclusives/village_rustic | minecraft:jigsaw | kaisyn:village/exclusives/rustic/town_centers | Towns-and-Towers-1.12-Fabric+Forge.jar
data/towns_and_towers/worldgen/structure/exclusives/village_swedish.json | #towns_and_towers:has_structure/exclusives/village_swedish | minecraft:jigsaw | kaisyn:village/exclusives/swedish/town_centers | Towns-and-Towers-1.12-Fabric+Forge.jar
data/towns_and_towers/worldgen/structure/exclusives/village_tudor.json | #towns_and_towers:has_structure/exclusives/village_tudor | minecraft:jigsaw | kaisyn:village/exclusives/tudor/town_centers | Towns-and-Towers-1.12-Fabric+Forge.jar
data/towns_and_towers/worldgen/structure/exclusives/village_wandering_trader_camp.json | #towns_and_towers:has_structure/exclusives/village_oriental | minecraft:jigsaw | kaisyn:village/exclusives/wandering_trader_camp/town_centers | Towns-and-Towers-1.12-Fabric+Forge.jar
data/towns_and_towers/worldgen/structure/mimic_desert.json | #minecraft:has_structure/desert_pyramid | minecraft:jigsaw | kaisyn:other/desert_temple_mimic/pyramid_main | Towns-and-Towers-1.12-Fabric+Forge.jar
data/towns_and_towers/worldgen/structure/pillager_outpost_badlands.json | #towns_and_towers:has_structure/pillager_outpost_badlands | minecraft:jigsaw | kaisyn:outpost/forts/badlands/base_plate | Towns-and-Towers-1.12-Fabric+Forge.jar
data/towns_and_towers/worldgen/structure/pillager_outpost_beach.json | #towns_and_towers:has_structure/pillager_outpost_beach | minecraft:jigsaw | kaisyn:outpost/camps/beach/base_plate | Towns-and-Towers-1.12-Fabric+Forge.jar
data/towns_and_towers/worldgen/structure/pillager_outpost_birch_forest.json | #towns_and_towers:has_structure/pillager_outpost_birch_forest | minecraft:jigsaw | kaisyn:outpost/towers/birch/base_plate | Towns-and-Towers-1.12-Fabric+Forge.jar
data/towns_and_towers/worldgen/structure/pillager_outpost_desert.json | #towns_and_towers:has_structure/pillager_outpost_desert | minecraft:jigsaw | kaisyn:outpost/forts/desert/base_plate | Towns-and-Towers-1.12-Fabric+Forge.jar
data/towns_and_towers/worldgen/structure/pillager_outpost_flower_forest.json | #towns_and_towers:has_structure/pillager_outpost_flower_forest | minecraft:jigsaw | kaisyn:outpost/towers/flower_forest/base_plate | Towns-and-Towers-1.12-Fabric+Forge.jar
data/towns_and_towers/worldgen/structure/pillager_outpost_forest.json | #towns_and_towers:has_structure/pillager_outpost_forest | minecraft:jigsaw | kaisyn:outpost/towers/forest/base_plate | Towns-and-Towers-1.12-Fabric+Forge.jar
data/towns_and_towers/worldgen/structure/pillager_outpost_grove.json | #towns_and_towers:has_structure/pillager_outpost_grove | minecraft:jigsaw | kaisyn:outpost/forts/grove/base_plate | Towns-and-Towers-1.12-Fabric+Forge.jar
data/towns_and_towers/worldgen/structure/pillager_outpost_jungle.json | #towns_and_towers:has_structure/pillager_outpost_jungle | minecraft:jigsaw | kaisyn:outpost/forts/jungle/base_plate | Towns-and-Towers-1.12-Fabric+Forge.jar
data/towns_and_towers/worldgen/structure/pillager_outpost_meadow.json | #towns_and_towers:has_structure/pillager_outpost_meadow | minecraft:jigsaw | kaisyn:outpost/towers/meadow/base_plate | Towns-and-Towers-1.12-Fabric+Forge.jar
data/towns_and_towers/worldgen/structure/pillager_outpost_mushroom_fields.json | #towns_and_towers:has_structure/pillager_outpost_mushroom_fields | minecraft:jigsaw | kaisyn:outpost/towers/mushroom_fields/base_plate | Towns-and-Towers-1.12-Fabric+Forge.jar
data/towns_and_towers/worldgen/structure/pillager_outpost_ocean.json | #towns_and_towers:has_structure/pillager_outpost_deep_oceans | minecraft:jigsaw | kaisyn:ships/pillager_outpost_ocean/base_plate | Towns-and-Towers-1.12-Fabric+Forge.jar
data/towns_and_towers/worldgen/structure/pillager_outpost_old_growth_taiga.json | #towns_and_towers:has_structure/pillager_outpost_old_growth_taiga | minecraft:jigsaw | kaisyn:outpost/forts/old_growth_taiga/base_plate | Towns-and-Towers-1.12-Fabric+Forge.jar
data/towns_and_towers/worldgen/structure/pillager_outpost_savanna.json | #towns_and_towers:has_structure/pillager_outpost_savanna | minecraft:jigsaw | kaisyn:outpost/towers/savanna/base_plate | Towns-and-Towers-1.12-Fabric+Forge.jar
data/towns_and_towers/worldgen/structure/pillager_outpost_savanna_plateau.json | #towns_and_towers:has_structure/pillager_outpost_savanna_plateau | minecraft:jigsaw | kaisyn:outpost/camps/savanna_plateau/base_plate | Towns-and-Towers-1.12-Fabric+Forge.jar
data/towns_and_towers/worldgen/structure/pillager_outpost_snowy_beach.json | #towns_and_towers:has_structure/pillager_outpost_snowy_beach | minecraft:jigsaw | kaisyn:outpost/camps/snowy_beach/base_plate | Towns-and-Towers-1.12-Fabric+Forge.jar
data/towns_and_towers/worldgen/structure/pillager_outpost_snowy_plains.json | #towns_and_towers:has_structure/pillager_outpost_snowy_plains | minecraft:jigsaw | kaisyn:outpost/towers/snowy_plains/base_plate | Towns-and-Towers-1.12-Fabric+Forge.jar
data/towns_and_towers/worldgen/structure/pillager_outpost_snowy_slopes.json | #towns_and_towers:has_structure/pillager_outpost_snowy_slopes | minecraft:jigsaw | kaisyn:outpost/towers/snowy_slopes/base_plate | Towns-and-Towers-1.12-Fabric+Forge.jar
data/towns_and_towers/worldgen/structure/pillager_outpost_snowy_taiga.json | #towns_and_towers:has_structure/pillager_outpost_snowy_taiga | minecraft:jigsaw | kaisyn:outpost/towers/snowy_taiga/base_plate | Towns-and-Towers-1.12-Fabric+Forge.jar
data/towns_and_towers/worldgen/structure/pillager_outpost_sparse_jungle.json | #towns_and_towers:has_structure/pillager_outpost_sparse_jungle | minecraft:jigsaw | kaisyn:outpost/camps/sparse_jungle/base_plate | Towns-and-Towers-1.12-Fabric+Forge.jar
data/towns_and_towers/worldgen/structure/pillager_outpost_sunflower_plains.json | #towns_and_towers:has_structure/pillager_outpost_sunflower_plains | minecraft:jigsaw | kaisyn:outpost/towers/sunflower_plains/base_plate | Towns-and-Towers-1.12-Fabric+Forge.jar
data/towns_and_towers/worldgen/structure/pillager_outpost_swamp.json | #towns_and_towers:has_structure/pillager_outpost_swamp | minecraft:jigsaw | kaisyn:outpost/towers/swamp/base_plate | Towns-and-Towers-1.12-Fabric+Forge.jar
data/towns_and_towers/worldgen/structure/pillager_outpost_taiga.json | #towns_and_towers:has_structure/pillager_outpost_taiga | minecraft:jigsaw | kaisyn:outpost/towers/taiga/base_plate | Towns-and-Towers-1.12-Fabric+Forge.jar
data/towns_and_towers/worldgen/structure/pillager_outpost_wooded_badlands.json | #towns_and_towers:has_structure/pillager_outpost_wooded_badlands | minecraft:jigsaw | kaisyn:outpost/camps/wooded_badlands/base_plate | Towns-and-Towers-1.12-Fabric+Forge.jar
data/towns_and_towers/worldgen/structure/village_badlands.json | #towns_and_towers:has_structure/village_badlands_pueblo | minecraft:jigsaw | kaisyn:village/badlands_pueblo/town_centers | Towns-and-Towers-1.12-Fabric+Forge.jar
data/towns_and_towers/worldgen/structure/village_beach.json | #towns_and_towers:has_structure/village_beach_lighthouse | minecraft:jigsaw | kaisyn:village/beach_lighthouse/town_centers | Towns-and-Towers-1.12-Fabric+Forge.jar
data/towns_and_towers/worldgen/structure/village_birch_forest.json | #towns_and_towers:has_structure/village_birch_forest_romanian | minecraft:jigsaw | kaisyn:village/birch_forest_romanian/town_centers | Towns-and-Towers-1.12-Fabric+Forge.jar
data/towns_and_towers/worldgen/structure/village_flower_forest.json | #towns_and_towers:has_structure/village_flower_forest_japanese | minecraft:jigsaw | kaisyn:village/flower_forest_japanese/town_centers | Towns-and-Towers-1.12-Fabric+Forge.jar
data/towns_and_towers/worldgen/structure/village_forest.json | #towns_and_towers:has_structure/village_forest_ruins | minecraft:jigsaw | kaisyn:village/forest_ruins/town_centers | Towns-and-Towers-1.12-Fabric+Forge.jar
data/towns_and_towers/worldgen/structure/village_grove.json | #towns_and_towers:has_structure/village_grove_villager_outpost | minecraft:jigsaw | kaisyn:village/grove_villager_outpost/town_centers | Towns-and-Towers-1.12-Fabric+Forge.jar
data/towns_and_towers/worldgen/structure/village_jungle.json | #towns_and_towers:has_structure/village_jungle_tribal | minecraft:jigsaw | kaisyn:village/jungle_tribal/town_centers | Towns-and-Towers-1.12-Fabric+Forge.jar
data/towns_and_towers/worldgen/structure/village_meadow.json | #towns_and_towers:has_structure/village_meadow_swiss | minecraft:jigsaw | kaisyn:village/meadow_swiss/town_centers | Towns-and-Towers-1.12-Fabric+Forge.jar
data/towns_and_towers/worldgen/structure/village_mushroom_fields.json | #towns_and_towers:has_structure/village_mushroom_fields_fantasy | minecraft:jigsaw | kaisyn:village/mushroom_fields_fantasy/town_centers | Towns-and-Towers-1.12-Fabric+Forge.jar
data/towns_and_towers/worldgen/structure/village_ocean.json | #towns_and_towers:has_structure/village_deep_oceans_ships | minecraft:jigsaw | kaisyn:ships/village_ocean/base_plate | Towns-and-Towers-1.12-Fabric+Forge.jar
data/towns_and_towers/worldgen/structure/village_old_growth_taiga.json | #towns_and_towers:has_structure/village_old_growth_taiga_polish | minecraft:jigsaw | kaisyn:village/old_growth_taiga_polish/town_centers | Towns-and-Towers-1.12-Fabric+Forge.jar
data/towns_and_towers/worldgen/structure/village_savanna_plateau.json | #towns_and_towers:has_structure/village_savanna_plateau_ramshackled | minecraft:jigsaw | kaisyn:village/savanna_plateau_ramshackled/town_centers | Towns-and-Towers-1.12-Fabric+Forge.jar
data/towns_and_towers/worldgen/structure/village_snowy_slopes.json | #towns_and_towers:has_structure/village_snowy_slopes_inn | minecraft:jigsaw | kaisyn:village/snowy_slopes_inn/town_centers | Towns-and-Towers-1.12-Fabric+Forge.jar
data/towns_and_towers/worldgen/structure/village_snowy_taiga.json | #towns_and_towers:has_structure/village_snowy_taiga_viking | minecraft:jigsaw | kaisyn:village/snowy_taiga_viking/town_centers | Towns-and-Towers-1.12-Fabric+Forge.jar
data/towns_and_towers/worldgen/structure/village_sparse_jungle.json | #towns_and_towers:has_structure/village_sparse_jungle_polynesian | minecraft:jigsaw | kaisyn:village/sparse_jungle_polynesian/town_centers | Towns-and-Towers-1.12-Fabric+Forge.jar
data/towns_and_towers/worldgen/structure/village_sunflower_plains.json | #towns_and_towers:has_structure/village_sunflower_plains_farm | minecraft:jigsaw | kaisyn:village/sunflower_plains_farm/town_centers | Towns-and-Towers-1.12-Fabric+Forge.jar
data/towns_and_towers/worldgen/structure/village_swamp.json | #towns_and_towers:has_structure/village_swamp_boat | minecraft:jigsaw | kaisyn:village/swamp_boat/town_centers | Towns-and-Towers-1.12-Fabric+Forge.jar
data/towns_and_towers/worldgen/structure/village_wooded_badlands.json | #towns_and_towers:has_structure/village_wooded_badlands_tipi | minecraft:jigsaw | kaisyn:village/wooded_badlands_tipi/town_centers | Towns-and-Towers-1.12-Fabric+Forge.jar
data/towns_and_towers/worldgen/structure/wreckage_ocean.json | #towns_and_towers:has_structure/shallow_oceans_wreckage | minecraft:jigsaw | kaisyn:ships/wreckage_ocean/wreckage | Towns-and-Towers-1.12-Fabric+Forge.jar
data/towns_and_towers/worldgen/structure_set/other.json | minecraft:random_spread | 32 | 16 | 30084234 | towns_and_towers:mimic_desert,towns_and_towers:wreckage_ocean | Towns-and-Towers-1.12-Fabric+Forge.jar
data/towns_and_towers/worldgen/structure_set/towers.json | minecraft:random_spread | 48 | 24 | 205745294 | towns_and_towers:pillager_outpost_badlands,towns_and_towers:pillager_outpost_beach,towns_and_towers:pillager_outpost_birch_forest,towns_and_towers:pillager_outpost_desert,towns_and_towers:pillager_outpost_flower_forest,towns_and_towers:pillager_outpost_forest,towns_and_towers:pillager_outpost_grove,towns_and_towers:pillager_outpost_jungle,towns_and_towers:pillager_outpost_meadow,towns_and_towers:pillager_outpost_mushroom_fields,towns_and_towers:pillager_outpost_ocean,towns_and_towers:pillager_outpost_old_growth_taiga,towns_and_towers:pillager_outpost_savanna,towns_and_towers:pillager_outpost_savanna_plateau,towns_and_towers:pillager_outpost_snowy_beach,towns_and_towers:pillager_outpost_snowy_plains,towns_and_towers:pillager_outpost_snowy_slopes,towns_and_towers:pillager_outpost_sparse_jungle,towns_and_towers:pillager_outpost_sunflower_plains,towns_and_towers:pillager_outpost_swamp,towns_and_towers:pillager_outpost_taiga,towns_and_towers:pillager_outpost_snowy_taiga,towns_and_towers:pillager_outpost_wooded_badlands,towns_and_towers:exclusives/pillager_outpost_mediterranean,towns_and_towers:exclusives/pillager_outpost_tudor,towns_and_towers:exclusives/pillager_outpost_classic,towns_and_towers:exclusives/pillager_outpost_oriental,towns_and_towers:exclusives/pillager_outpost_swedish,towns_and_towers:exclusives/pillager_outpost_iberian,towns_and_towers:exclusives/pillager_outpost_rustic | Towns-and-Towers-1.12-Fabric+Forge.jar
data/towns_and_towers/worldgen/structure_set/towns.json | minecraft:random_spread | 48 | 24 | 10587309 | towns_and_towers:village_badlands,towns_and_towers:village_beach,towns_and_towers:village_birch_forest,towns_and_towers:village_flower_forest,towns_and_towers:village_forest,towns_and_towers:village_snowy_slopes,towns_and_towers:village_jungle,towns_and_towers:village_meadow,towns_and_towers:village_mushroom_fields,towns_and_towers:village_ocean,towns_and_towers:village_old_growth_taiga,towns_and_towers:village_grove,towns_and_towers:village_savanna_plateau,towns_and_towers:village_sunflower_plains,towns_and_towers:village_snowy_taiga,towns_and_towers:village_sparse_jungle,towns_and_towers:village_swamp,towns_and_towers:village_wooded_badlands,towns_and_towers:exclusives/village_mediterranean,towns_and_towers:exclusives/village_swedish,towns_and_towers:exclusives/village_tudor,towns_and_towers:exclusives/village_wandering_trader_camp,towns_and_towers:exclusives/village_classic,towns_and_towers:exclusives/village_rustic,towns_and_towers:exclusives/village_iberian,towns_and_towers:exclusives/village_nilotic,towns_and_towers:exclusives/village_piglin | Towns-and-Towers-1.12-Fabric+Forge.jar
data/wares/loot_tables/agreement/village/badlands_payment_buy.json | tabla empaquetada | [forge]ctov-3.4.14.jar
data/wares/loot_tables/agreement/village/badlands_payment_sell.json | tabla empaquetada | [forge]ctov-3.4.14.jar
data/wares/loot_tables/agreement/village/badlands_requested_buy.json | tabla empaquetada | [forge]ctov-3.4.14.jar
data/wares/loot_tables/agreement/village/badlands_requested_sell.json | tabla empaquetada | [forge]ctov-3.4.14.jar
data/wares/loot_tables/agreement/village/beach_payment_buy.json | tabla empaquetada | [forge]ctov-3.4.14.jar
data/wares/loot_tables/agreement/village/beach_payment_sell.json | tabla empaquetada | [forge]ctov-3.4.14.jar
data/wares/loot_tables/agreement/village/beach_requested_buy.json | tabla empaquetada | [forge]ctov-3.4.14.jar
data/wares/loot_tables/agreement/village/beach_requested_sell.json | tabla empaquetada | [forge]ctov-3.4.14.jar
data/wares/loot_tables/agreement/village/dark_forest_payment_buy.json | tabla empaquetada | [forge]ctov-3.4.14.jar
data/wares/loot_tables/agreement/village/dark_forest_payment_sell.json | tabla empaquetada | [forge]ctov-3.4.14.jar
data/wares/loot_tables/agreement/village/dark_forest_requested_buy.json | tabla empaquetada | [forge]ctov-3.4.14.jar
data/wares/loot_tables/agreement/village/dark_forest_requested_sell.json | tabla empaquetada | [forge]ctov-3.4.14.jar
data/wares/loot_tables/agreement/village/jungle_payment_buy.json | tabla empaquetada | [forge]ctov-3.4.14.jar
data/wares/loot_tables/agreement/village/jungle_payment_sell.json | tabla empaquetada | [forge]ctov-3.4.14.jar
data/wares/loot_tables/agreement/village/jungle_requested_buy.json | tabla empaquetada | [forge]ctov-3.4.14.jar
data/wares/loot_tables/agreement/village/jungle_requested_sell.json | tabla empaquetada | [forge]ctov-3.4.14.jar
data/wares/loot_tables/agreement/village/mountain_payment_buy.json | tabla empaquetada | [forge]ctov-3.4.14.jar
data/wares/loot_tables/agreement/village/mountain_payment_sell.json | tabla empaquetada | [forge]ctov-3.4.14.jar
data/wares/loot_tables/agreement/village/mountain_requested_buy.json | tabla empaquetada | [forge]ctov-3.4.14.jar
data/wares/loot_tables/agreement/village/mountain_requested_sell.json | tabla empaquetada | [forge]ctov-3.4.14.jar
data/wares/loot_tables/agreement/village/mushroom_payment_buy.json | tabla empaquetada | [forge]ctov-3.4.14.jar
data/wares/loot_tables/agreement/village/mushroom_payment_sell.json | tabla empaquetada | [forge]ctov-3.4.14.jar
data/wares/loot_tables/agreement/village/mushroom_requested_buy.json | tabla empaquetada | [forge]ctov-3.4.14.jar
data/wares/loot_tables/agreement/village/mushroom_requested_sell.json | tabla empaquetada | [forge]ctov-3.4.14.jar
data/wares/loot_tables/agreement/village/swamp_payment_buy.json | tabla empaquetada | [forge]ctov-3.4.14.jar
data/wares/loot_tables/agreement/village/swamp_payment_sell.json | tabla empaquetada | [forge]ctov-3.4.14.jar
data/wares/loot_tables/agreement/village/swamp_requested_buy.json | tabla empaquetada | [forge]ctov-3.4.14.jar
data/wares/loot_tables/agreement/village/swamp_requested_sell.json | tabla empaquetada | [forge]ctov-3.4.14.jar
data/wares/loot_tables/chests/village/badlands_warehouse.json | tabla empaquetada | [forge]ctov-3.4.14.jar
data/wares/loot_tables/chests/village/beach_warehouse.json | tabla empaquetada | [forge]ctov-3.4.14.jar
data/wares/loot_tables/chests/village/dark_forest_warehouse.json | tabla empaquetada | [forge]ctov-3.4.14.jar
data/wares/loot_tables/chests/village/jungle_warehouse.json | tabla empaquetada | [forge]ctov-3.4.14.jar
data/wares/loot_tables/chests/village/mountain_warehouse.json | tabla empaquetada | [forge]ctov-3.4.14.jar
data/wares/loot_tables/chests/village/mushroom_warehouse.json | tabla empaquetada | [forge]ctov-3.4.14.jar
data/wares/loot_tables/chests/village/swamp_warehouse.json | tabla empaquetada | [forge]ctov-3.4.14.jar
~~~
