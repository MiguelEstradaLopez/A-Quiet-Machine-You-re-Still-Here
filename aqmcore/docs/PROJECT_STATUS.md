# Estado del Proyecto — A Quiet Machine: Core (`aqmcore`)

> **Última actualización:** 2026-11-27  
> **Objetivo:** Foto exacta y verificable del estado actual del proyecto para transferencia a OpenAI Codex.

---

## 1. Qué existe realmente [CONFIRMADO]

- Proyecto Gradle/Forge inicializado en `D:\Dev\aqmcore\` a partir del MDK oficial `forge-1.20.1-47.4.10-mdk.zip`.
- Archivos fuente y configuración existentes:
  - `D:\Dev\aqmcore\build.gradle` (plantilla oficial MDK 47.4.10)
  - `D:\Dev\aqmcore\gradle.properties` (configurado para `aqmcore`)
  - `D:\Dev\aqmcore\settings.gradle`
  - `D:\Dev\aqmcore\gradlew` y `D:\Dev\aqmcore\gradlew.bat` (Gradle 8.8)
  - `D:\Dev\aqmcore\src\main\java\com\aqm\core\AQMCore.java`
  - `D:\Dev\aqmcore\src\main\resources\META-INF\mods.toml`
  - `D:\Dev\aqmcore\src\main\resources\pack.mcmeta`
- Artefacto compilado existente:
  - `D:\Dev\aqmcore\build\libs\aqmcore-0.1.0.jar` con Ecology. El tamaño y SHA-256 actuales figuran en [VERIFICATION.md](VERIFICATION.md).

---

## 2. Versiones efectivas [CONFIRMADO]

| Elemento | Valor efectivo |
|---|---|
| Mod ID | `aqmcore` |
| Versión del mod | `0.1.0` |
| Minecraft | `1.20.1` |
| Forge | `47.4.10` |
| Java / JDK | `17.0.20` (`Eclipse Adoptium 17.0.20+8`, `amd64`) |
| Gradle | `8.8` (vía `.\gradlew.bat`) |

---

## 3. Qué está implementado, compilado y probado

- **Fase 0, infraestructura base: completada.** La compilación histórica produjo el JAR 0.1.0. El cliente y el servidor Forge aislados registraron el mod e inicializaron AQM Core. El servidor llegó a Done y cerró guardando el mundo. Véase [VERIFICATION.md](VERIFICATION.md).
- **Fase 1, AQM Ecology: completada.** Controlador implementado. La suite técnica pasó y el artefacto cargó en cliente y servidor dedicado aislados.
- **Otros módulos:** Hydration, Environment, Industry, Food Integration y World Integration siguen en estado conceptual.

## 4. Deuda técnica pendiente

La advertencia por el contexto de carga de Forge, los rangos de compatibilidad, la reproducibilidad, los residuos del MDK y la discrepancia de InControl quedan registrados en [VERIFICATION.md](VERIFICATION.md). InControl mantiene un bloqueo incondicional de ahogados que afecta las pruebas de integración del pool compartido.

## 5. Siguiente fase

La Fase 2 requiere autorización. Incluye verificar spawn natural de zombis y ahogados, estructuras y solapamientos, conversiones, fallos de consulta, CTOV y Dangerous Structures en mundos aislados. La numeración y los criterios de salida están en [ROADMAP.md](ROADMAP.md).

## 6. Rutas relevantes

- **Proyecto AQM Core:** `D:\Dev\aqmcore\`
- **JAR compilado:** `D:\Dev\aqmcore\build\libs\aqmcore-0.1.0.jar`
- **Instancia CurseForge (solo referencia, no editar sin permiso):** `E:\CurseForge\Instances\A Quiet Machine - You're Still Here (1)`
- **Backups de configuraciones AQM:** `E:\CurseForge\Instances\A Quiet Machine - You're Still Here (1)\config\_backups_aqm\`
- **Archivos temporales de inspección de bytecode:** `%TEMP%\aqm_inspect\`

## Auditoría en curso · 2026-11-27

Diagnóstico preliminar y anexos guardados. El inventario físico y la inspección estática de rendimiento, ambientación, estructuras y progresión quedan registrados. Pendiente completar extracción efectiva de la composición actual en una única JVM, validar compatibilidad y atribuir causas de estabilidad con telemetría. No hay autorización de implementación en esta fase. Véase [Gameplay Test 002](GAMEPLAY_TEST_002_STABILITY.md) y [punto de continuación](PROGRESSION_GAPS.md).

## Fase 1, balance de estructuras

Muestreo natural de cinco semillas completado, con Tectonic y 51 inicios en 1.39392 km². Plan individual provisional de 342 filas. Pendientes de cierre: verificación de bloques colocados, clasificación arquitectónica de confianza alta, comparación real ×2/×3/×4 y propuesta personalizada evaluada sobre las mismas semillas. Véase WORLD_DISTRIBUTION_PROPOSAL.md.

## Distribución experimental aprobada · 28 de noviembre de 2026

Instalados en la instancia principal el escenario personalizado de Structurify y la configuración preparada de Inventory Profiles Next. Los respaldos y la reversión constan en D:/Dev/aqm-distribution-experiment/IMPLEMENTACION_FASE1.md. La sonda aislada de la composición instalada confirmó los 146 conjuntos activos. La validación manual en un mundo nuevo queda pendiente y la fase 2 sigue sin autorización.


## Fase 1B.1 · Consolidación ambiental instalada

Aplicada en la instancia principal el 28 de noviembre de 2026. El propietario retiró Ambient y desactivó Dynamic Waters. Se conservan Serene Seasons, Cold Sweat y los valores aprobados de Structurify. Ver [implementación y reversión](ENVIRONMENT_STAGE_1B1_INSTALL.md). Las pruebas técnicas usan mundos nuevos aislados. Quedan pendientes hidráulica natural, el control positivo de piscina pequeña, capturas reales, mezcla sonora en tormentas y maquinaria bajo carga. HDD Mode frente a Fast Async World Save queda para 1B.3, Dynamic Waters para una evaluación específica y Ambient para fase 6. La aprobación técnica y la auditoría 1B.2 se registran abajo. La fase 2 sigue pendiente.

## Recuperación 1B.1 y migración al SSD

Instancia activa en `E:\CurseForge\Instances\A Quiet Machine - You're Still Here (1)`. CurseForge usa `E:\CurseForge\Install` para archivos del juego y el proyecto se encuentra en `D:\Dev\aqmcore`. Se completaron arranque y persistencia en una copia en SSD y se recuperaron los ensayos previos de ambos optimizadores por separado. La instancia instalada queda para revisión y partida manual. [Implementación y reversión](ENVIRONMENT_STAGE_1B1_INSTALL.md) · [Gameplay Test 004](GAMEPLAY_TEST_004.md)

## Fase 1B.1 aprobada y Fase 1B.2 auditada

El propietario aprobó técnicamente 1B.1. Sigue pendiente la validación manual de hidráulica en ríos, piscinas de control, ruedas de estructuras, pesca, tormentas y maquinaria bajo carga. HDD Mode permanece fuera de la instancia y Fast Async World Save se conserva hasta 1B.3.

La auditoría 1B.2 confirmó los 224 JAR por nombre y entregó un inventario con 53 addons e integraciones. La composición industrial propuesta espera aprobación. Los 13 respaldos de temporales se volvieron a verificar, pero el entorno bloqueó el borrado. Siguen sin iniciarse 1B.3 y fase 2.

- [Auditoría de Create](CREATE_ECOSYSTEM_AUDIT.md)
- [Inventario industrial](CREATE_ADDON_INVENTORY.csv)
- [Propuesta de consolidación](CREATE_CONSOLIDATION_PROPOSAL.md)


## Validación industrial y alimentaria de 1B.2

Inventario vigente de 223 JAR. Retiradas del propietario verificadas y composición alimentaria documentada. Se conserva New Age con una función propuesta de magnetismo y calor avanzado. Se generó, guardó y reabrió un mundo aislado con el shader vigente. Quedan por aprobar las correcciones de datos y por ejecutar las pruebas mecánicas y visuales de la matriz de verificación. La fase 1B.2 queda pendiente de revisión. 1B.3 y fase 2 siguen sin iniciarse. [Verificación](CREATE_FUNCTIONAL_VERIFICATION.md) · [Auditoría alimentaria](FOOD_ECOSYSTEM_AUDIT.md)


## Cierre controlado de 1B.2

La instancia principal conserva 223 JAR. Se instalaron cuatro archivos validados para las etiquetas Vintage, el modelo de inventario de vinagre y los sonidos retirados. El archivo permanente de distribución y cinco perfiles grandes quedó verificado. El cierre técnico completo depende de los pendientes del manifiesto y de la revisión del propietario. [Instalación](CREATE_STAGE_1B2_INSTALL.md) · [Candidatos](CREATE_FINAL_CANDIDATES_EVALUATION.md) · [Archivo permanente](TEMP_CLEANUP_PROCEDURE.md)

## Aprobación técnica de 1B.2 y auditoría mineral anticipada

El propietario aprobó la composición de 223 JAR y las correcciones de 1B.2. New Age se conserva, Croptopia and Create queda en reserva y Metallurgy permanece como candidato. Las incidencias residuales y las pruebas funcionales pendientes permanecen registradas en VERIFICATION.md. La auditoría mineral de fase 4 se adelanta para revisión. Las fases 1B.3 a 1B.6, 2 y 3 continúan pendientes.
## Auditoría mineral anticipada · avance

Se clasificaron los 166 recursos recuperados y se extrajeron los estados de mena declarados por features de tipo mineral. Se cruzaron 18 términos con recetas históricas. Los CSV son parciales, pendientes de enlazar colocaciones, biomas, registros vanilla y generación programática, y de verificar duplicidades y dependencias reales.
## Recuperación de la ejecución mineral aislada

La ejecución histórica con 223 JAR más AQM Inspector concluyó con el marcador `complete` y cierre de Minecraft. El PID 14268 ya no existe. Los cinco registros `configured.json`, `placed.json`, `biomes.json`, `tags.json` y `dimensions.json` están en `D:/Dev/aqm-mineral-audit/profile/audit/geology`. Se recuperaron 453 configured features, 485 placed features y 74 biomas. El perfil corresponde a la composición histórica, no a las incorporaciones posteriores del propietario.

La columna `inspector_reglas_223_historico` de los CSV minerales conserva las relaciones por identificador y bioma recuperadas cuando existe correspondencia con las filas anteriores. En el registro `minecraft:ore_gold` y `minecraft:ore_gold_lower` tienen cero biomas, mientras `minecraft:ore_gold_extra` conserva tres. Las reglas de Caverns & Chasms `ore_gold_and_silver_lower`, `ore_gold_buried_with_silver` y `ore_silver_buried_with_gold` aparecen respectivamente en 58, 39 y 19 biomas. Estos recuentos describen asignaciones del registro, no bloques físicamente generados.

Continuación exacta: integrar como filas propias las reglas vanilla y programáticas que no tengan correspondencia en los CSV previos, revisar los 179 enlaces candidatos de `D:/Dev/aqm-mineral-audit/resolve.py`, completar selectores anidados, etiquetas, condiciones y reglas de reemplazo, verificar las incorporaciones posteriores a la copia histórica, y normalizar recursos y falsos positivos. Los datos físicos, el alcance real de filtros y las dimensiones asociadas a biomas compartidos siguen pendientes. El script de recuperación no completa el inventario ni demuestra generación física. La auditoría queda detenida en este punto.


## Actualización 1B.3.A · 28-11-2026

1B.2 técnicamente cerrada. 1B.3.A documentada, mineral suspendida. La composición actual contiene 239 JAR activos, frente a 223 históricos. Véanse [inventario incremental](MODPACK_INCREMENTAL_AUDIT.csv), [almacenamiento](STORAGE_CLEANUP_PLAN.csv) y [plan de estabilidad](STABILITY_STAGE_1B3_PLAN.md).

## Migración de almacenamiento

1B.3.A finalizada. 1B.3.B permanece pendiente de autorización. Proyecto y archivos históricos en D:/Dev; instancia y CurseForge permanecen en E:/CurseForge. Las auditorías están suspendidas.

**Migración pendiente de cierre.** La copia a D: pasó SHA-256, pero la revisión automática de permisos bloqueó el retiro de E:\Dev. El informe contiene el estado y las rutas. Las dos copias permanecen; D: es la ubicación documentada para trabajo futuro.

## Fase 1B.3.B · avance

Iniciada la investigación de TFMG y Serene Better Winter. La conversión insegura en TFMG está confirmada por bytecode y log. Faltan implementación y validación experimental de ambos casos. Véase STABILITY_STAGE_1B3B.md. E:\Dev fue retirado por el propietario y D:\Dev es la ubicación activa.
