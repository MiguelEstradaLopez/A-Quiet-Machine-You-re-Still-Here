# Hoja de ruta de AQM Core

La numeración sigue la sección 14 del Documento Maestro de Continuidad. Cada fase requiere autorización para ejecutarse.

| Fase | Trabajo | Estado y criterio de salida |
|---|---|---|
| 0 | Infraestructura base | **Completada.** JAR compilado y cargado en cliente Forge aislado y servidor dedicado. Véase [VERIFICATION.md](VERIFICATION.md). |
| 1 | Implementación de AQM Ecology | **Completada.** Implementación según [ECOLOGY_SPEC.md](ECOLOGY_SPEC.md), suite técnica y carga del JAR en los entornos aislados. Véase [VERIFICATION.md](VERIFICATION.md). |
| 2 | Pruebas de Ecology en mundo nuevo | **Pendiente.** Verificar límites compartidos en mundo abierto, estructuras y solapamientos, conversiones y fallos de consulta. Incluir estructuras vanilla y pruebas de integración con CTOV y Dangerous Structures. |
| 3 | Clasificación y balance de estructuras | **Propuesta.** Validar densidad, separación, adaptación al terreno y población. |
| 4 | Auditoría de fauna marina | **Propuesta.** Verificar spawns y comportamiento territorial de Thalassophobia antes de ajustar la población. |
| 5 | Supervivencia, economía y ambiente | **Propuesta.** Validar cada subsistema y su autoridad. Hydration, Environment, Industry, Food Integration y World Integration siguen como módulos conceptuales. |
| 6 | Integración global | **Propuesta.** Revisar regresiones, rendimiento y estabilidad en un mundo nuevo. |
| 7 | GitHub y CurseForge | **Pendiente de autorización.** Revisar licencias, metadatos, dependencias y versión publicable. |


## Validaciones ambientales del modpack

| Etapa | Estado y alcance |
| --- | --- |
| 1B.1 | Configuración principal instalada y entregada para revisión. Pendientes en gameplay: hidráulica natural y control positivo de piscina pequeña, capturas de pesca, mezcla de tormentas y maquinaria bajo carga. |
| 1B.2 | Pendiente de autorización. |
| 1B.3 | Pendiente. Prioridad de estabilidad: HDD Mode frente a Fast Async World Save en pruebas separadas e instrumentadas. Evaluar rendimiento e integración de Dynamic Waters antes de considerar su retorno. |
| 6 | Candidato: Ambient para oxígeno, ventilación e invernaderos, con Serene Seasons y Cold Sweat como autoridades de referencia. |

[Informe de Fase 1B.1](ENVIRONMENT_STAGE_1B1_INSTALL.md)

## Deuda de Gameplay Test 004

- 1B.3: fijar la referencia sobre SSD con tres perfiles independientes, base sin ambos optimizadores, Fast Async World Save y HDD Mode. Medir ticks, generación, guardado, I/O, memoria, GC e integridad y perfilar las transiciones de Dreamshift y los portales.
- 1B.4: revisar mensajes iniciales y distinguir los avisos técnicos de los mensajes prescindibles.
- Validación 1B.1: añadir ruedas generadas dentro de estructuras a las comprobaciones hidráulicas pendientes. Sigue pendiente la validación manual de distribución en mundo nuevo y la consolidación de Create.
- Progresión: ajustar recetas de Tom's Simple Storage al coste de construir almacenes. [Gameplay Test 004](GAMEPLAY_TEST_004.md)


## Continuidad de 1B.2

Cerrar primero correcciones alimentarias aprobadas y pruebas de colada, Connected, Copycats+, contraptions y fermentación automática. Mantener 1B.3 pendiente. Reservar Radar y Waterline para reconquista, sujetos a compatibilidad. Revisar nutrición, rendimientos, semillas e industria alimentaria en la fase de progresión correspondiente. La propuesta de archivo de temporales queda pendiente de aprobación. [Procedimiento](TEMP_CLEANUP_PROCEDURE.md)


## Cierre de 1B.2 y siguientes aprobaciones

Mantener en revisión el filtro temprano de recetas generadas, la etiqueta de ácido sulfúrico y la representación de arroz y moldes. Completar las pruebas manuales de cocina, Connected y Copycats+ antes de dar por cerrada su validación. Los candidatos requieren aprobación separada. Las comparativas de optimización gráfica y portales se reservan para 1B.3. Las fases posteriores siguen pendientes.


## Actualización 1B.3.A · 28-11-2026

1B.3 se organiza en A inventario y almacenamiento, B TFMG y Serene Better Winter, C Dreamshift e Immersive Portals, D optimizadores, E optimización interna y F validación. Véase [plan](STABILITY_STAGE_1B3_PLAN.md).

Ubicación operativa del proyecto y la evidencia: `D:/Dev`. Los registros históricos pueden conservar rutas anteriores.
