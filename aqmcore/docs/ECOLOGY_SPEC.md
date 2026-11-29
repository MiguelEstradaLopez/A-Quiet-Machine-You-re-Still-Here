# Especificación Técnica — AQM Ecology (`aqmcore`)

> **Estado:** `AUDITADO` / `APROBADO` e implementado en Fase 1. Las pruebas de gameplay corresponden a la Fase 2.  
> **Módulo:** `com.aqm.core.ecology`  
> **Archivo de configuración externo previsto:** `config/aqm_ecology/structure_population.json`

---

## 1. Objetivo y alcance

Controlar la población de **`minecraft:zombie`** y **`minecraft:drowned`** en **`minecraft:overworld`** mediante `MobSpawnEvent.FinalizeSpawn`, regulando tanto spawns naturales como los generados por estructuras (incluido `Dangerous Structures 1.1.0`), sin modificar ningún JAR de terceros.

---

## 2. Entidades controladas y pool compartido

- **Entidades:** `EntityType.ZOMBIE` y `EntityType.DROWNED`.
- **Filtro obligatorio:** Comprobación explícita de `EntityType` (`type == EntityType.ZOMBIE || type == EntityType.DROWNED`). **Prohibido** usar `instanceof Zombie` (atraparía variantes como `Husk`, `ZombieVillager` u otros mobs modded que hereden de `Zombie`).
- **Pool compartido:** Ambas entidades comparten exactamente el mismo cupo. Ejemplo: una estructura con límite `4` puede tener `3` zombis + `1` ahogado, pero nunca `4` de cada uno.
- **Conversiones (`MobSpawnType.CONVERSION`):** Las conversiones entre zombi y ahogado quedan **excluidas** del bloqueo para no romper mecánicas vanilla ni generar contadores residuales (al usarse conteo en vivo, no hay duplicación).
- **Tipos de spawn excluidos:** SPAWNER, COMMAND, EVENT, SPAWN_EGG, MOB_SUMMONED, CONVERSION y CHUNK_GENERATION.

---

## 3. Límites de población aprobados

| Contexto | Límite (pool `zombie` + `drowned`) | Notas |
|---|---|---|
| Mundo abierto confirmado | **2** por chunk | Conteo en el chunk actual |
| Estructura pequeña | **2** | Por estructura |
| Estructura mediana (referencia por defecto) | **4** | Por estructura |
| Estructura grande | **6** | Por estructura |
| Estructura excepcional | **8** | **Exclusivamente** mediante override manual con campo `reason` |
| Estructura incompleta con `BoundingBox` válido | **4** | Fallback seguro |
| Contexto indeterminado | **Cancelar spawn** | Medida de seguridad si hay evidencia positiva de estructura sin piezas utilizables |

---

## 4. Estados de detección espacial (4 resultados)

1. **`ESTRUCTURA_RECONOCIDA`:** Se identifica `StructureStart` válido y sus piezas (`StructurePiece`). Se aplica su clasificación (`small`/`medium`/`large`/`exceptional`) o su override manual.
2. **ESTRUCTURA_INCOMPLETA_O_NO_CLASIFICADA:** Con piezas disponibles y sin clase específica, se usa la categoría mediana. Si faltan piezas, se aplica el límite 4 únicamente con un BoundingBox fiable.
3. **CONTEXTO_INDETERMINADO:** Si hay indicios de estructura y no se pueden resolver piezas utilizables ni un BoundingBox fiable, se cancela el spawn. Ante un fallo de consulta se cancela y se registra el error con frecuencia limitada. Las consultas no deben forzar la carga de chunks.
4. **`MUNDO_ABIERTO_CONFIRMADO`:** No hay estructura en la posición. Se aplica el límite de **2** por chunk.

---

## 5. Identidad de estructura, piezas y solapamientos

- **Identidad única de estructura:** Tupla `(ResourceKey<Level>, ResourceLocation desde Registries.STRUCTURE, ChunkPos de StructureStart)`. Es determinista y estable entre reinicios.
- **Conteo por piezas reales:** Contar por StructurePiece.getBoundingBox() y deduplicar por UUID en cada estructura. Reservar el BoundingBox global fiable para el fallback de estructuras incompletas.
- **Precisión de `getEntitiesOfClass`:** `Level.getEntitiesOfClass(..., AABB)` devuelve entidades cuya *hitbox* intersecta el AABB, aunque su centro esté fuera. Se debe filtrar adicionalmente comprobando `piece.getBoundingBox().isInside(entity.blockPosition())`.
- **Solapamiento de estructuras:** Si varias estructuras contienen la misma posición, aplicar el límite **más restrictivo** (el menor).

---

## 6. Conteo en vivo vs `SavedData`

- **Estrategia A aprobada:** Conteo en vivo de entidades cargadas en el mundo, **sin `SavedData`**.
- **Justificación:** Evita desincronizaciones al descargar chunks, muertes fuera de vista, conversiones o reinicios de servidor.

---

## 7. Clasificación, overrides externos y clases implementadas

- **Heurística propuesta (Documento Maestro §7.5):** pequeña, hasta 4 piezas y volumen inferior a 4000. Mediana, 5–15 piezas o categoría predeterminada. Grande, 16 piezas o más, o extensión superior a 48. Los umbrales son propuestas ajustables.
- **Overrides externos:** el límite excepcional 8 solo se habilita mediante un override externo con reason obligatorio. Véase el formato de configuración al final de este documento.
- **Clases implementadas:**
  - `EcologyConfig`
  - `StructureClassifier`
  - `SpatialPopulationCounter`
  - `ZombieSpawnController`

---

## 8. Criterios de aceptación de las fases 1 y 2

1. **Fase 1:** Revisión técnica de los eventos y el conteo. Compila sin errores con `.\gradlew.bat build`.
2. **Fase 2:** Mundo abierto no supera 2 (`zombie` + `drowned`) por chunk.
3. Estructuras vanilla, CTOV y `Dangerous Structures 1.1.0` respetan el límite de su tier/override.
4. Conversiones zombi ↔ ahogado no quedan bloqueadas ni duplican conteo.


## 9. Configuración operativa

El servidor lee config/aqm_ecology/structure_population.json al arrancar, también en un servidor integrado. Si el archivo falta o es inválido, se usan los valores predeterminados y una lista de overrides vacía. Un archivo inválido se registra en el log. Reiniciar el servidor aplica los cambios.

~~~json
{
  "classification": {
    "smallMaxPieces": 4,
    "smallVolumeExclusive": 4000,
    "largeMinPieces": 16,
    "largeExtentExclusive": 48
  },
  "overrides": {
    "minecraft:woodland_mansion": {
      "limit": 8,
      "reason": "Ejemplo de un override excepcional"
    }
  }
}
~~~

Cada clave de override es el ID registrado de un tipo de estructura (namespace:path). Los límites admitidos son 2, 4, 6 y 8. El límite 8 exige reason con texto no vacío. Las estructuras incompletas conservan el límite fijo 4 cuando tienen una caja fiable. La clasificación evalúa primero el criterio grande, calcula la extensión sobre la envolvente de las piezas reales y suma los volúmenes inclusivos de las piezas para el umbral de estructura pequeña. Cada estructura coincidente se cuenta por separado aplicando el menor límite de las estructuras solapadas.

Las referencias de la posición y los inicios se consultan mediante getChunkNow. Si falta un chunk referenciado, faltan datos fiables del inicio o falla el conteo, se cancela el intento. El log de fallos de consulta se limita a un aviso por minuto. En el conteo solo entran entidades vivas en secciones cargadas. Entidades descargadas, spawns excluidos y movimientos posteriores pueden alterar la población observada durante el juego.
