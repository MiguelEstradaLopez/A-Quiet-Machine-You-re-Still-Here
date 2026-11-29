# Auditoría de rendimiento y compatibilidad interna

**Base.** JARs, metadatos Forge/Fabric, JSON de mixins, bytecode seleccionado, configuraciones vigentes y arranque existente. El registro de ocurrencias de un mixin acredita carga o intento según el evento. Un objetivo compartido indica un punto de observación. Las cifras de mejora y los efectos en sesiones largas están pendientes.

| Mod | Intervención y dependencias | Cruce relevante |
|---|---|---|
| ImmediatelyFast 1.5.5+1.20.4 | Batch de HUD/texto y pantallas, BufferBuilder, atlas y vertex upload. Plugin decide inyecciones. El JAR declara Minecraft de 1.20 a 1.20.4 inclusive y Forge 46+. El log 14:33:50 confirma inicialización GPU en 1.20.1. | Complementa render de chunks de Embeddium. Vigilar HUD de First Aid y estaciones, fuentes, menús y shader sobre buffers. Compatibilidad de arranque confirmada. [Código y documentación del autor](https://github.com/RaphiMC/ImmediatelyFast) |
| FastSuite | `IngredientMixin`, `ItemStackMixin`, `ServerResourcesMixin` y recepción cliente. Requiere Placebo ≥8.2.0. | Receta/ingrediente y carga, punto cercano a KubeJS y ModernFix. Revisar invalidación tras /reload y tags. El error Rhino de sonda no demuestra conflicto por caché. |
| AI Improvements | Forge 46+ y Minecraft 1.20 a <1.21. Auditar beneficio CPU con perfiles de entidades y objetivos de IA activos. | Despawn reduce cantidad de entidades y la optimización de IA reduce coste por entidad. Controlar cambios visibles en criaturas especiales mediante prueba comparativa. |
| Particle Core | Config/plugin selecciona cachés de posición y luz, límites y render, con ruta async condicionada. Forge 47, Fzzy Config y Kotlin for Forge. | Coincide en ParticleEngine/partículas con Living Wind y Particle Rain. Analizar mutaciones de velocidad, caché y hilos según opciones. |
| CullLessLeaves | BlockMixin y cache/LeavesBlock/página de opciones de Sodium. | Culling de caras de hojas, separado del culling de entidades. Comparar transparencias con Embeddium, Oculus y Continuity. |
| Better Fps Render Distance | Cupboard. Mixins EntityRenderDist, LevelRenderer y páginas Sodium. | Puede cruzar con controles de distancia de Sodium Extras y render/Oculus. Comprobar qué distancia se aplica a entidades frente al terreno. |
| GPU Memory Leak Fix | `RenderTargetMixin` y eventos de cliente. | Recursos GL y ciclo de superficies. Evaluar creación/destrucción de framebuffers con Oculus, DH y cambios de shader. Su presencia no acredita eliminación de pérdidas de VRAM. |
| Fast Async World Save | Cupboard. `DimensionDataStorageMixin` y `LevelStorageSourceMixin`, prioridad de mixin 200 y `defaultRequire=0`. | Solapa objetivos de storage con ModernFix y componentes de mundos dinámicos. Véase análisis de cierre. |
| Let Me Despawn | Almanac, DungeonConfig. Interviene `Mob`, spawners, Enderman y ArmorItem. El Mixin de Mob declara prioridad 1010. | Cambia persistencia y retorno de equipo, y con ello población estable y botín. Véase apartado de Ecology. |
| Sodium Extras | Pagina de opciones, distancia de entidades y block entities, ventana, niebla, luz ambiental y fuente. | Distancia compartida con Better Fps y ventana con BorderlessWindow. Verificar prioridades por comportamiento y comparar mano, luna, niebla y oscuridad. |
| Sodium Options API | Gui de opciones, páginas y grupos. | Embeddium avisó a las 14:33:51 que Options API y Oculus modifican `SodiumOptionsGUI`. Revisar UI y reapertura de ajustes. |
| Sodium Dynamic Lights | Pipeline de luz de Embeddium y orígenes de luz de entidades/bloques. | Separar luz visual de mob spawning. Verificar interpolación, caché/recompilación de chunks y posible doble luz de mano del shader. |
| Connectivity | Cupboard. Config/plugin red/Netty, buffers, compresión, cambios de protocolo, NBT y estadísticas. Prioridad de config 200 y `defaultRequire=0`. | Capa de red distinta al renderer. Probar login, custom payload, sincronización de inventarios y transiciones. Evitar confundir ausencia de disconnect con ausencia de problemas en servidor dedicado. |
| AttributeFix | Accesor a `RangedAttribute` y límites de atributos. | Puede servir a equipo con afijos y otros modificadores. Revisar valores de protección y vida con Apotheosis/First Aid. Alterar límites no reduce el coste de IA ni render. |
| Connector y Forgified Fabric API | Ver cruce de dependencias abajo. | Arranque y recursos. Coste de transformación y registro distinto de coste de juego. |
| ModernFix y FerriteCore | Optimizaciones de carga, memoria, datos, arreglos y mixins de modelos/estado. | Complementan render y guardado. Un mixin de storage compartido se comprueba por punto de inyección, no por nombre de clase. |
| Embeddium y Reggadium | Render y compatibilidades del pipeline. | Oculus, Distant Horizons, luces, Continuity y EntityCulling deben comprobarse con el mismo shader y mundo. EntityCulling se centra en visibilidad de entidades/block entities. Los avisos de taint incluyen Oculus e Immersive Portals. |

### Connector y API de Fabric

`continuity-3.0.0+1.20.1.forge.jar` declara obligatorios `connectormod` y `fabric_api` en su `META-INF/mods.toml`. También lleva metadato Fabric con fabricloader y fabric-api. El JAR puente empaqueta un loader; el log detecta ese JAR interno como biblioteca. El arranque muestra Indigo registrado. Del examen de dependencias superiores, Continuity es el consumidor externo directo identificado que declara ambos. Explorify, Towns and Towers y otros JARs de distribución dual pueden llevar metadato Fabric que no se activa por sí mismo como requisito en Forge. Confirmar imports o descubrimiento Connector para posibles consumidores indirectos antes de retirar cualquiera. [Proyecto Connector](https://github.com/Sinytra/Connector)

### Fast Async World Save

El bytecode redirige guardado en `DimensionDataStorage` y envía tareas al `ExecutorService` desde la ruta `saveDataTag` de `LevelStorageSource`. La clase principal crea `newSingleThreadExecutor`. Una cola serializa las tareas dentro de ese executor y puede acumular demoras. No garantiza orden frente a otros ejecutores, persistencia al cerrar ni coherencia entre chunks, `level.dat`, datos de dimensión y bases de LOD. Cotejar snapshots/copias de NBT, cierres con trabajos pendientes, manejo de errores y casos de unload/reload de dimensiones dinámicas antes de validar integridad. El cierre de 88 s terminó, sin prueba de que esta cola fuera el cuello de botella. No atribuir el congelamiento anterior a incorporaciones posteriores.

### Let Me Despawn y Ecology

Los mixins observados interceptan `setItemSlotAndDropWhenKilled`, `equipItemIfPossible`, `checkDespawn`, persistencia y NBT. La configuración exceptúa `corpse:corpse`, deja vacía la lista de objetos que conservan persistencia y habilita la política de despawn de spawners. Un zombi que se equipa a partir del suelo puede despawnear y devolver equipo según el modo de obtención. La persistencia por nombre o por mecanismos propios de otra entidad requiere pruebas separadas. Un recuento instantáneo de Ecology seguirá contando lo que esté cargado y cumpla sus filtros; la renovación de plazas puede acelerarse y su efecto sobre loot debe medirse. Efectuar una matriz por zombi, ahogado, equipo natural/recogido, nombre, estructura, spawner y entidad especial. [Fuente del autor](https://github.com/frikinjay/let-me-despawn)

El [informe de estabilidad](GAMEPLAY_TEST_002_STABILITY.md) conserva incidentes y protocolo de medición. No se ejecutó un benchmark mientras la instancia de juego estaba abierta.

