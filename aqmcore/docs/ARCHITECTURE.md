# Arquitectura Técnica — AQM Core (`aqmcore`)

> **Mod ID:** `aqmcore`  
> **Paquete base:** `com.aqm.core`  
> **Target:** Minecraft `1.20.1`, Forge `47.4.10`, Java `17`

---

## 1. Arquitectura actual [IMPLEMENTADO / COMPILADO]

El JAR contiene el núcleo y el controlador de AQM Ecology:
- `com.aqm.core.AQMCore`: clase principal anotada con `@Mod(AQMCore.MODID)`, registra `commonSetup(FMLCommonSetupEvent)` en el bus de eventos del mod.
- Sin dependencias externas adicionales más allá de Minecraft `1.20.1` y Forge `47.4.10`.
- Sin dependencia de `KubeJS` ni modificación de JARs externos.

---

## 2. Arquitectura prevista por módulos [PROPUESTO]

`aqmcore` está diseñado como un único JAR modularizado por paquetes internos según responsabilidad:

| Módulo / Paquete | Responsabilidad prevista | Estado |
|---|---|---|
| `com.aqm.core` | Punto de entrada (`AQMCore`), registro de eventos y ciclo de vida | `IMPLEMENTADO` |
| `com.aqm.core.ecology` | Controlador espacial de población (`ZombieSpawnController`, `SpatialPopulationCounter`, `StructureClassifier` y `EcologyConfig`) | `IMPLEMENTADO` |
| `com.aqm.core.hydration` | Integración futura con sistema de sed | `PROPUESTO` |
| `com.aqm.core.environment` | Integración futura térmica/estacional | `PROPUESTO` |
| `com.aqm.core.industry` | Integración futura con `Create` | `PROPUESTO` |

---

## 3. APIs y eventos Forge clave

- **Inicialización:** `FMLCommonSetupEvent` en el `ModEventBus`.
- **Control de spawns (AQM Ecology):** `MobSpawnEvent.FinalizeSpawn` en el `MinecraftForge.EVENT_BUS` (`EventPriority` estándar o `LOW` según necesidad, cancelando con `event.setSpawnCancelled(true)`).
- **Detección de estructuras:** ServerChunkCache.getChunkNow, getAllReferences y getStartForStructure sobre chunks ya cargados. Los accesos de StructureManager que reciben BlockPos pueden solicitar carga de chunks y se evitan.

---

## 4. Restricciones técnicas obligatorias

1. **No depender de KubeJS** para la lógica de `aqmcore`.
2. **Solo Overworld** para el controlador de población inicial (`Level.OVERWORLD`).
3. **No usar `SavedData`** para contadores de población de estructuras (evita desincronización con chunks descargados, muertes o conversiones).
4. **No usar `instanceof Zombie`** como filtro de entidades en Ecology; comprobar explícitamente `EntityType.ZOMBIE` y `EntityType.DROWNED`.
