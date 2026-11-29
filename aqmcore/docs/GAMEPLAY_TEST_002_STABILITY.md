# Gameplay Test 002 · Estabilidad

## Incidentes del 27 de noviembre de 2026

| Evidencia local | Estado | Conclusión |
|---|---|---|
| `crash-reports/crash-2026-11-27_12.11.12-server.txt` | Confirmado | Excepción de tick de servidor en Scorched Guns base 0.5.5. La traza llega a `HashMap$HashIterator.remove`, `GuanoItemEventHandler.onServerTick` línea 51 y `ForgeEventFactory.onPostServerTick`. La colección fue modificada durante la iteración. La traza por sí sola no identifica al escritor concurrente ni implica un fallo de Windows. |
| FML 09:42 y 11:26 y auditoría previa | Incidente separado | El historial de `GunTierRegistry` en el addon CNC corresponde a `common_setup`. El propietario dejó `scguns_cnc-1.6.1.jar.disabled`. El fallo del guano pertenece al mod base. La mitigación JVM histórica queda como referencia documental. |
| `logs/latest.log` 14:36:08, 14:36:31 y 14:37:04 | Confirmado | `aqm_dreamshift_cooldown.js#8: ReferenceError: "ForgeEvents" is not defined.` Falla durante evaluación de `server_scripts`. Ese registro de eventos de cooldown queda interrumpido. El script térmico está en `startup_scripts` y llama `cold_sweat:grace` con 6000 ticks. Los avisos de parsers de recetas pertenecen a otro bloque. |
| `logs/latest.log` 14:54:53 a 14:56:21 | Confirmado | Pasaron 88 segundos desde el mensaje de guardado de Overworld al de The End. A las 14:56:21 terminó con `All dimensions are saved`. Es una demora observada, sin atribución a un ejecutor, almacenamiento o mod específico. |
| Congelamiento de todo el equipo | Causa indeterminada | Sin telemetría coincidente de RAM comprometida, VRAM, latencia de disco, GC, hilos o GPU. Los eventos System accesibles no arrojaron una coincidencia concluyente de proveedor gráfico, almacenamiento, WHEA o agotamiento. Las consultas CIM de paginación y volumen devolvieron acceso denegado. Sin `hs_err_pid` en la raíz. No se usó la fecha de escritura de un log como hora del incidente. |

El crash de las 12:11 informa Oracle Java 17.0.12 y heap máximo 8192 MiB. En la captura antigua aislada se usó Temurin 17.0.20 con 8 GiB, y no debe confundirse con la JVM del launcher. El cliente observado usa GPU RX 6700 XT y OpenGL AMD. Juego principal sobre HDD según el propietario. Ajustes en disco: simulación 8, render 10, escala de entidades 1,5 y Complementary Unbound r5.10. Distant Horizons tiene seis hilos, ratio 1, prioridad 5 y generación de servidor habilitada en su archivo. El plugin de Distant Horizons Memory Fix omitió la intervención porque esperaba 3.3.3; el JAR de DH instalado es 2.4.4-b-dev. Véase [rendimiento y compatibilidad](PERFORMANCE_MODS_AUDIT.md).

## Spawn y ajustes previos

- Dos spawns en océano y dificultad al crear otro mundo son observaciones del propietario. La distribución continental de Tectonic, la selección inicial del servidor y los registros efectivos de biomas son capas distintas. Una estructura de océano de Towns and Towers no demuestra que haya detenido o redirigido el spawn. Faltan semilla, preset y coordinates por intento para reproducir. Proponer validación en copia de superficie firme, biomas de océano y hongos excluidos, sin lava ni caída inmediata y con búsqueda de radio limitado. Registrar preset y posición antes de retocar la generación.
- BBetter Seasons expone `TOP_LEFT`, `TOP_RIGHT`, `BOTTOM_LEFT` y `BOTTOM_RIGHT`. El valor de disco es `TOP_RIGHT`. El centro superior necesitaría un consumidor del HUD o soporte posterior. El prototipo debería desplazar verticalmente respecto de notificaciones, bossbars y overlays.
- La hidratación tiene un [CSV previo](GAMEPLAY_TEST_001_FOODS.csv). Su total requiere reconciliar ítems de la composición actual. Identificación del derrumbe y confirmación de sustitución de herramientas requieren cotejo de configuración y prueba de comportamiento. Conservar ambos.
- La guía se entrega en `kubejs/server_scripts/give_survival_guide.js` como libro Patchouli `patchouli:survival_guide`. El script usa `aquietmachine:patchouli_guide_v2_given` en datos persistentes. Antes de reemplazarla, verificar copia tras muerte, reconexión, entrega única e inventario lleno.

## Protocolo propuesto de baja carga

Una sola JVM de juego a la vez, mundo desechable y salida limpia. Conservar versiones y cambiar una variable autorizada por prueba. Registrar marcas de tiempo de carga, unión y cierre, métricas de Spark durante recorridos cortos y durante el cierre, MSPT p50/p95/p99 y TPS, uso y compromiso de memoria, pausas GC, memoria dedicada de GPU, colas y latencia de disco y errores de controlador. Tomar perfil de render y del servidor por separado. Interrumpir al primer síntoma de bloqueo anormal. Correlacionar hilos de servidor, I/O de regiones, ejecución de mods, Distant Horizons y executor de escritura. Evitar pruebas de estrés. Confirmar recuperación mediante reapertura, lecturas de chunks y persistencia de inventarios y dimensiones en una copia.

Primero corregir en una fase autorizada el mecanismo de registro del cooldown y verificar la carga. Luego aislar la excepción del guano con su traza y versión exactas. Reservar ajustes de GPU, Java o instalación para cuando haya una correlación y aprobación.


### Comprobaciones puntuales del corte

Caverns & Chasms tiene activada la regla Fragile stone collapses ores. Es un candidato concreto para los derrumbes observados; confirmar ID del bloque roto y caída en la misma estructura. El JSON local de Inventory Profiles Next solo contiene ajustes de primer arranque y crafteo continuo. No determina si se aplicó un reemplazo: probar con dos herramientas del mismo tipo y vida baja.
