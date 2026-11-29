# Auditorías Técnicas Consolidadas (AUDITS)

> **Estado:** Todas las auditorías siguientes fueron realizadas mediante inspección de bytecode (`javap`), lectura de configuraciones y análisis de APIs.

---

## 1. InControl `9.5.1` (`incontrol-1.20-9.5.1.jar`) [AUDITADO / CONFIRMADO]

- **Evidencia:** Bytecode de `RuleKeys.class`, `SpawnRule.class`, `CountInfo.class`, `DataStorage.class`.
- **Campos válidos confirmados:** `mob` (NO `entity`), `mindaycount` / `maxdaycount` (NO `minday` / `maxday`), `minlight` / `maxlight`, `hasstructure`, `maxcount`, `result` (`allow`, `deny`, `deny_with_actions`, `default`).
- **Comportamiento de `daycount`:** `DataStorage.daycounter` inicia en `0` y avanza en cada transición de día. Día 1 real = `0`, Día 2 = `1`, Día 3 = `2`.
- **Comportamiento de `perchunk: true`:** Escala el límite **globalmente** (`amount * validSpawnChunks / 289`), **no** es un límite local por chunk individual.
- **Comportamiento de `allow`:** Interrumpe la cadena de evaluación; reglas posteriores no se ejecutan.
- **Configuración observada el 2026-11-26:** 36 reglas. El día interno 2 mantiene minlight: 6, Whispering Spirits conserva maxcount con perchunk y minecraft:drowned tiene un deny incondicional. Véase [VERIFICATION.md](VERIFICATION.md).

---

## 2. BetterDays (`betterdays-1.20.1-3.3.4.5-FORGE.jar`) [AUDITADO / CONFIRMADO]

- **Evidencia:** `BDServerEventListener.class`, `BDTimeService.class`, `config/betterdays-common.toml`.
- **Hallazgo:** Estaba activo `speedMethod = "RATIO"`, lo que impedía alcanzar el ciclo de 35 minutos.
- **Configuración aplicada:** `speedMethod = "MINUTES"`, `daySpeedMinutes = 20.0`, `nightSpeedMinutes = 15.0`.

---

## 3. Serene Seasons (`SereneSeasons-forge-1.20.1-9.1.0.3.jar`) [AUDITADO / CONFIRMADO]

- **Evidencia:** `SS_SeasonHandler.class`, `SS_SeasonTime.class`, `config/sereneseasons/seasons.toml`.
- **Hallazgo:** Incrementa `seasonCycleTicks` usando el delta de `dayTime` (no `gameTime`). `day_duration = 24000` debe mantenerse intacto.
- **Resultado con BetterDays (35 min/ciclo) y `sub_season_duration = 10`:** 1 sub-estación ≈ 5h 50m reales; 1 estación ≈ 17.5h; 1 año ≈ 70h reales.

---

## 4. Dangerous Structures (`dangerousstructures-1.1.0.jar`) [AUDITADO / CONFIRMADO]

- **Evidencia:** `DS_TickSpawnHandler.class`, `DS_SpawnEventHandler.class`.
- **Hallazgo:** `TickSpawnHandler` genera entidades usando `MobSpawnType.NATURAL` a través de `ForgeEventFactory.onFinalizeSpawn`.
- **Conclusión de la auditoría:** la ruta observada pasa por FinalizeSpawn. La prueba de integración con el controlador corresponde a la Fase 2.

---

## 5. CTOV (`[forge]ctov-3.4.14.jar`) [AUDITADO / CONFIRMADO]

- **Hallazgo:** `0` variantes de aldeas zombi. Todas son aldeas normales. No es posible separar aldeas zombi de aldeas normales en CTOV.

---

## 6. KubeJS (`kubejs-forge-2001.6.5-build.26.jar`) y Forge `47.x` [AUDITADO / CONFIRMADO]

- **Evidencia:** `EntityEvents.class`, `EntitySpawnedEventJS.class`.
- **Hallazgo:** `EntityEvents.spawned` envuelve `EntityJoinLevelEvent`, permite cancelar (`hasResult()`), pero **no expone `MobSpawnType`**.
- **Conclusión:** Descartado para el controlador de población; se usa `MobSpawnEvent.FinalizeSpawn` en Java (`aqmcore`).


La evidencia de compilación, las pruebas de carga y la deuda de infraestructura se registran en [VERIFICATION.md](VERIFICATION.md).

## Advertencias técnicas de Create e hidrología · 28 de noviembre de 2026

Crash Assistant 1.11.12 completó el análisis de Create 6.0.8. El informe archivado en D:/Dev/aqm-technical-warnings-20261128/AUDITORIA.md distingue integraciones opcionales, empaquetado y fallos funcionales. Una prueba aislada confirmó los 146 conjuntos de Structurify del escenario aprobado y la colocación de ambas ruedas. Dynamic Waters activó el paquete de compatibilidad de Tectonic y usó su alternativa de césped al fallar una consulta de reglas de superficie. La instancia principal y la fase 2 quedan fuera de la intervención.


## Actualización 1B.3.A · 28-11-2026

La recuperación mineral está cerrada y la auditoría suspendida. 1B.3.A registra incidencias y evidencia en [plan de estabilidad](STABILITY_STAGE_1B3_PLAN.md) y candidatos de almacenamiento en [CSV](STORAGE_CLEANUP_PLAN.csv).
