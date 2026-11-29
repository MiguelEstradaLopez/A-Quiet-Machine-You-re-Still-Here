# CHANGELOG — A Quiet Machine: Core (`aqmcore`)

> Registro cronológico exclusivo de cambios reales ejecutados y verificados en disco.  
> Las propuestas y especificaciones no implementadas se documentan en `docs/DECISIONS.md` y `docs/ECOLOGY_SPEC.md`, no aquí.

---

## 2026-11-28 · Recuperación en SSD y Gameplay Test 004

- Verificadas las rutas en E: y actualizados los lanzadores y scripts operativos.
- Desactivadas la entrega inicial del Animal Dictionary y la distorsión térmica de Dynamic Surroundings Rebirth, con respaldos individuales. Recuperada la evidencia técnica de la instalación anterior.

## 2026-11-28 · Configuración de instancia, Fase 1B.1

- Aplicados el reparto de sonido y precipitación, el umbral de 512 fuentes conectadas para ruedas colocadas, la pesquería provisional y el musgo de Immersive Nature con `global_speed=80`.
- Respaldados los dos archivos de configuración preexistentes y registrada la creación de otros cuatro con manifiesto y reversión. La configuración aprobada de Structurify conservó su hash.
- Registrados los cambios realizados por el propietario en Ambient, Dynamic Waters y HDD Mode. [Informe de implementación](docs/ENVIRONMENT_STAGE_1B1_INSTALL.md)

## [0.1.0] - 2026-11-27

### Fase 1, AQM Ecology [IMPLEMENTADO / COMPILADO]

- Añadido el controlador Forge de población compartida de zombis y ahogados en el Overworld, con clasificación, conteo en vivo, configuración externa y gestión de FinalizeSpawn.
- Añadida una suite técnica reproducible con Gradle, incluida en check y build.
- Verificada la carga del JAR distribuible en cliente y servidor dedicado aislados. Los casos de gameplay quedan para la Fase 2. Véase [docs/VERIFICATION.md](docs/VERIFICATION.md).

### Gameplay Test 001, ajustes de instancia [CONFIGURADO / ARRANQUE PROBADO]

- Respaldo verificado de The Man From The Fog, retirado previamente desde CurseForge.
- Calendario estacional arriba a la derecha, distancia de simulación de 8 chunks y entidades al 150 %.
- Añadidas 65 reglas de hidratación y publicado el inventario auditado de 905 consumibles dentro de la documentación local.
- Arranque verificado en una copia aislada. Evidencia, hallazgos y propuesta Dreamshift–Cold Sweat en [docs/VERIFICATION.md](docs/VERIFICATION.md).

## [0.1.0] - 2026-11-26

### Cierre de la Fase 0, infraestructura base [PROBADO]

- Verificada la carga de aqmcore-0.1.0.jar en cliente y servidor dedicado aislados con Forge 47.4.10. Forge registró el mod y se observó el mensaje de inicialización en ambos casos. El servidor llegó a Done y cerró guardando el mundo.
- Consolidado el inventario de 169 JARs de la instancia de referencia y alineada la numeración con el Documento Maestro de Continuidad.
- Registrados el SHA-256, los resultados de carga y la deuda técnica pendiente en [docs/VERIFICATION.md](docs/VERIFICATION.md).

### Inicialización del proyecto base (`aqmcore`) [IMPLEMENTADO / COMPILADO]
- Creado directorio del proyecto en `D:\Dev\aqmcore\` (fuera de la instancia CurseForge).
- Descargado y extraído el MDK oficial de Forge `1.20.1-47.4.10` (`forge-1.20.1-47.4.10-mdk.zip`).
- Configurado `gradle.properties` con:
  - `mod_id=aqmcore`
  - `mod_name=A Quiet Machine: Core`
  - `mod_version=0.1.0`
  - `mod_group_id=com.aqm.core`
  - `mod_authors=AQM Team`
- Eliminado paquete de ejemplo `com.example.examplemod`.
- Creada clase principal mínima `src/main/java/com/aqm/core/AQMCore.java` con `@Mod(AQMCore.MODID)` y listener en `FMLCommonSetupEvent`.
- Compilado exitosamente con `.\gradlew.bat build` (Gradle `8.8`, Java `17.0.20`).
- Generado artefacto `build/libs/aqmcore-0.1.0.jar` (`4287` bytes).

### Cambios previos en configuraciones de la instancia CurseForge (2026-11-26) [IMPLEMENTADO]
*(Realizados antes de crear el proyecto Java `aqmcore`, con backups en `config/_backups_aqm/`)*
- `config/betterdays-common.toml`: `speedMethod` cambiado a `"MINUTES"`, `daySpeedMinutes = 20.0`, `nightSpeedMinutes = 15.0`.
- `config/sereneseasons/seasons.toml`: `sub_season_duration = 10`, `day_duration = 24000`.
- config/incontrol/spawn.json se reescribió con las claves de día vigentes. La revisión posterior constató que persisten el bloqueo incondicional de ahogados y maxcount con perchunk para Whispering Spirits.


## 2026-11-28 · Validación incremental industrial y alimentaria

- Registrado el corte de 223 JAR tras cinco retiradas del propietario y cuatro diferencias de archivos alimentarios.
- Verificada la generación y persistencia de un mundo nuevo aislado. Documentadas las incidencias de etiquetas, recetas y modelos y la propuesta de archivo de temporales.


## 2026-11-28 · Instalación controlada de 1B.2

- Instalados dos tags hijos para Vintage Delight, el modelo de inventario de vinagre y la limpieza de cuatro entradas de Sound Physics con respaldo SHA-256.
- Archivado el perfil histórico en E: y actualizadas las rutas de distribución. Archivados cinco perfiles adicionales con deduplicación SHA-256. [Informe](docs/CREATE_STAGE_1B2_INSTALL.md)
