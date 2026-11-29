# AGENTS.md — Punto de entrada para agentes de desarrollo

> **Proyecto:** A Quiet Machine: Core (`aqmcore`)  
> **Propósito:** Infraestructura Java central del modpack *A Quiet Machine - You're Still Here* (Minecraft 1.20.1, Forge 47.4.10).  
> **Última actualización:** 2026-11-26

---

## 1. Identidad y propósito del proyecto

- **Nombre del mod:** A Quiet Machine: Core
- **Mod ID:** `aqmcore`
- **Paquete base:** `com.aqm.core`
- **Versión actual del mod:** `0.1.0`
- **Ubicación del código fuente:** `D:\Dev\aqmcore\` (fuera de la instancia CurseForge)
- **Instancia CurseForge de referencia:** `E:\CurseForge\Instances\A Quiet Machine - You're Still Here (1)`

`aqmcore` es un mod propio desarrollado para centralizar sistemas personalizados del modpack **A Quiet Machine** que no pueden resolverse limpiamente mediante datapacks, InControl o KubeJS (por ejemplo, control espacial de población de zombis/ahogados por piezas reales de estructuras).

---

## 2. Stack tecnológico y versiones [CONFIRMADO]

| Componente | Versión efectiva | Notas |
|---|---|---|
| Minecraft | `1.20.1` | Fijada por el modpack |
| Minecraft Forge | `47.4.10` | MDK oficial `forge-1.20.1-47.4.10-mdk.zip` |
| Java / JDK | `17.0.20` (Eclipse Adoptium Temurin `17.0.20+8`, `amd64`) | Target `JavaLanguageVersion.of(17)` |
| Gradle | `8.8` (vía Gradle Wrapper `./gradlew.bat`) | No hay Gradle global en `PATH` |
| Mappings | `official` `1.20.1` | Mojang official mappings |

---

## 3. Reglas permanentes de desarrollo

1. **No modificar JARs de terceros:** Nunca alterar, reempaquetar ni parchear JARs de mods instalados en la instancia.
2. **Separación estricta de repositorios:** El código fuente de `aqmcore` vive exclusivamente en `D:\Dev\aqmcore\`. Nunca desarrollar dentro de la carpeta de la instancia CurseForge.
3. **Respetar versiones fijadas:** Mantener exactamente Forge `47.4.10`, Minecraft `1.20.1`, Java `17` y Gradle Wrapper `8.8`. No actualizar dependencias ni el MDK sin autorización explícita.
4. **No conectar GitHub ni publicar:** No inicializar/conectar repositorios remotos ni publicar en CurseForge sin autorización explícita.
5. **No modificar la instancia principal sin autorización:** Cualquier cambio en `E:\CurseForge\Instances\A Quiet Machine - You're Still Here (1)\config\` requiere autorización explícita y backup previo en `config/_backups_aqm\`.
6. **Pruebas en instancia separada:** Antes de dar por validado cualquier cambio en juego, probar el JAR compilado en una instancia de pruebas separada de Minecraft `1.20.1` Forge `47.4.10` y verificar `latest.log`.
7. **Integridad técnica:** Nunca inventar datos, métodos, clases o resultados de pruebas. Clasificar siempre la información según su estado real (`CONFIRMADO`, `IMPLEMENTADO`, `COMPILADO`, `PROBADO`, `AUDITADO`, `PROPUESTO`, `PENDIENTE`, `DESCARTADO`, `NO VERIFICADO`).

---

## 4. Responsabilidades de cada agente

- **OpenAI Codex (agente principal de desarrollo):**
  - Implementar módulos Java de `aqmcore` siguiendo las especificaciones aprobadas en `docs/`.
  - Compilar con `.\gradlew.bat build` y verificar ausencia de errores.
  - Mantener actualizada la documentación (`docs/PROJECT_STATUS.md`, `CHANGELOG.md`, `docs/DECISIONS.md`, etc.) tras cada cambio relevante.
- **Agentes de auditoría / diseño (si intervienen):**
  - Inspeccionar bytecode o configuraciones en modo solo lectura.
  - Documentar hallazgos en `docs/AUDITS.md` antes de autorizar implementaciones.
- **Usuario (propietario del proyecto):**
  - Aprueba especificaciones, autoriza fases de implementación, confirma pruebas en juego y autoriza cambios en la instancia CurseForge.

---

## 5. Mapa de documentación obligatoria

Antes de implementar cualquier cambio, leer los documentos relevantes en `docs/`:

- [`docs/PROJECT_STATUS.md`](docs/PROJECT_STATUS.md): Qué existe, qué está compilado, qué falta probar y cuál es la próxima tarea autorizada.
- [`docs/AQM_MASTER.md`](docs/AQM_MASTER.md): Visión creativa, filosofía del modpack, sistemas, problemas históricos y contexto general.
- [`docs/ARCHITECTURE.md`](docs/ARCHITECTURE.md): Arquitectura de `aqmcore`, módulos previstos, eventos Forge y restricciones técnicas.
- [`docs/ECOLOGY_SPEC.md`](docs/ECOLOGY_SPEC.md): Especificación técnica aprobada del controlador de población de `minecraft:zombie` y `minecraft:drowned`.
- [`docs/AUDITS.md`](docs/AUDITS.md): Consolidación de todas las auditorías técnicas (InControl, BetterDays, Serene Seasons, CTOV, Dangerous Structures, KubeJS, Forge).
- [`docs/MODPACK_INVENTORY.md`](docs/MODPACK_INVENTORY.md): Inventario real de mods de la instancia actual, versiones y configuraciones relevantes.
- [`docs/DECISIONS.md`](docs/DECISIONS.md): Registro de decisiones aprobadas, propuestas y descartadas.
- [`docs/ROADMAP.md`](docs/ROADMAP.md): Hoja de ruta por fases y criterios de finalización.
- [docs/VERIFICATION.md](docs/VERIFICATION.md) registra el artefacto auditado, las pruebas de carga y la deuda técnica.
- [CHANGELOG.md](CHANGELOG.md) contiene el historial cronológico de cambios del proyecto.

---

## 6. Procedimiento obligatorio antes de implementar cambios

1. Leer `docs/PROJECT_STATUS.md` para confirmar qué está autorizado actualmente.
2. Leer la especificación del módulo correspondiente (por ejemplo, `docs/ECOLOGY_SPEC.md`).
3. Verificar que no se violan las restricciones de la sección 3.
4. Implementar los cambios en `D:\Dev\aqmcore\src\`.
5. Compilar con `.\gradlew.bat build` y confirmar `BUILD SUCCESSFUL`.
6. Actualizar `docs/PROJECT_STATUS.md` y `CHANGELOG.md` reflejando únicamente hechos verificados.


## Actualización 1B.3.A · 28-11-2026

## Revisión de almacenamiento al finalizar cada tarea

Informar archivos nuevos y modificados, documentación sustituida, evidencia histórica agrupable, perfiles experimentales terminados, tamaño ocupado y recuperable, y rutas exactas para eliminación manual. Verificar respaldos antes de recomendar limpieza. Reutilizar perfiles compatibles y evitar copias completas innecesarias. Conservar documentación y evidencia reproducible accesibles. No eliminar archivos sin autorización expresa.

## Política de almacenamiento

D: aloja código, documentación, auditorías, evidencias históricas, respaldos, mundos experimentales finalizados y herramientas. E: aloja CurseForge, la instancia principal y un único perfil experimental activo y reutilizable cuando se autorice. Las pruebas intensivas de generación, carga, rendimiento y persistencia utilizan SSD. Tras cada prueba conservar evidencia, archivarla en HDD, reutilizar perfiles compatibles, identificar archivos prescindibles e informar espacio ocupado y recuperable.
