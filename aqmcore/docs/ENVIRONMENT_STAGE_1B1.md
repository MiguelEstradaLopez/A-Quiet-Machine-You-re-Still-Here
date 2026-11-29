# AQM · Fase 1B.1 · Consolidación ambiental experimental

28 de noviembre de 2026. **Para aprobación.** Los perfiles, reservas, configuraciones y lotes se conservan en `D:/Dev/aqm-environment-stage1b`. Las copias usan Minecraft 1.20.1, Forge 47.4.10, Create 6.0.8 y los mismos valores aprobados de Structurify. Se conservaron Serene Seasons y Cold Sweat. La instancia principal no participó en los ensayos.

## Reparto aplicado

| Capa | Responsable y cambios comprobables |
| --- | --- |
| Calendario y temperatura | Serene Seasons y Cold Sweat. Ambient: Environment Reimagined quedó fuera de ambas copias, con el JAR intacto en reserva. La sonda de Forge confirmó Ambient ausente y Serene Seasons y Cold Sweat cargados. DS Rebirth registró a Serene Seasons como proveedor. Los metadatos de los JAR activos revisados no declararon una dependencia inversa de Ambient. |
| Precipitación y salpicaduras | Particle Rain. Presupuesto 800, densidad de tormenta 1, distancia 16 y búsqueda de superficies 48. Volúmenes de lluvia, nieve y viento a cero. Se conservaron la supresión de la precipitación vanilla y el bloqueo de tinte con shaders. DS reconoció a Particle Rain como dueño de la lluvia. En el seguimiento hidráulico se desactivaron también sus ondas duplicadas mediante `blockEffects.waterRippleStyle=NONE` en DS. |
| Lluvia audible, pasos y acústica | The Sound of Rain para impactos por material, con radio 10, intervalo 8, un sonido por ciclo y sus truenos y lluvia sobre agua desactivados. AmbientSounds, Presence Footsteps y Sound Physics conservan su configuración. DS desactivó etapas propias de sonidos de bioma, reverberación, pasos, acentos, truenos y cascadas. La comparación subjetiva de mezcla durante tormenta queda pendiente. |
| Niebla y viento | Complementary Unbound con Euphoria Patches y DH conservaron su configuración. DS dejó de intervenir en niebla de DH y el log registró `integration off`. Con el shader activo, el log confirmó que el balanceo de DS estaba deshabilitado. Living Wind conserva su configuración. DS mantuvo auroras, con eventos propios de cielo deshabilitados. |

La retirada de Ambient elimina la segunda simulación ambiental en estos perfiles nuevos. La prueba acredita carga y generación de mundos nuevos. Los guardados que ya puedan contener cultivos, antorchas u otros bloques de Ambient requieren una evaluación aparte si se llega a autorizar su retirada en producción. El criterio de la propuesta es el solapamiento funcional con los sistemas de AQM.

## Immersive Nature e infraestructura

Los dos intentos iniciales con `overgrowth.global_speed=0` fallaron en `OvergrowthChunkTickMixin.overgrowthTickChunk` con `IllegalArgumentException: Bound must be positive`. La implementación llama a `nextInt(global_speed)`. Los reintentos usaron `global_speed=80` y cada transformación numérica de esa sección en cero, incluido el deterioro de costa, cultivos, caminos, barro, telarañas y la aparición de fauna. El JAR no se modificó. Las configuraciones del fallo quedaron guardadas. Desactivar por separado erosión, lluvia física, fluidos finitos, empapamiento, óxido, desgaste de caminos, carbonización y cambios de nieve dejó una base de comparación. [Crash sin Dynamic Waters](D:/Dev/aqm-environment-stage1b/water-off/crash-reports/crash-2026-11-28_12.11.10-server.txt) · [Configuración base corregida](D:/Dev/aqm-environment-stage1b/water-off/config/immersive_nature-common.toml)

En una sonda separada, con estados de Forge verificados en cada etapa, se hicieron 450 rondas directas de ticks sobre donantes por etapa y se dejaron correr ticks del mundo. Se observaron estas transiciones:

| Etapa | Adoquines con musgo | Ladrillos agrietados | Brotes en aire |
| --- | ---: | ---: | ---: |
| Base | 0/5 | 0/5 | 0/5 |
| Solo musgo | 2/5 | 0/5 | 0/5 |
| Solo agrietamiento | 0/5 | 5/5 | 0/5 |
| Solo crecimiento configurado | 0/5 | 0/5 | 0/5 |

En las cuatro etapas, ambas mitades de puerta de hierro, vía vanilla, vía Create, eje y caja de engranajes conservaron sus estados. La tubería conservó su ID y recalculó conexiones al estabilizarse los vecinos, con el mismo cambio en la base. Las pruebas acreditan los ensamblajes pequeños y el tiempo muestreado. No ejercitaron un tren circulando, transferencia de fluido ni una red cinética bajo carga. El candidato más conservador para aprobación es reactivar solo `mossy_blocks.enabled`. El agrietamiento también produjo transformaciones de mampostería, con una decisión separada sobre qué construcciones pueden cambiar de variante estética. El brote en aire sigue pendiente de una muestra positiva. Las etapas restauraron los tres toggles experimentales a falso al terminar. [Sonda de etapas](D:/Dev/aqm-environment-stage1b/water-off/audit/nature-17/nature.json)

## Pesca

Se instalaron en ambas copias la tolerancia de altura de 4, pantano deshabilitado, radio de agotamiento de 64, ventana de 180 minutos reales, puntuación 10 y probabilidad residual 0. La sonda llamó al contador de agotamiento del servidor en una zona fresca. La probabilidad atribuible al agotamiento fue 1,0 al inicio, 0,0 tras registrar 16 capturas y 1,0 en un punto de control a 200 bloques. El ensayo no convirtió esas llamadas en capturas ni midió alimento por hora. El lugar puede recuperarse con el tiempo y el criterio de bioma y altura de una piscina requiere su propia validación. [Configuración de pesca](D:/Dev/aqm-environment-stage1b/water-off/config/dafishingmod-common.toml) · [Resultados de agotamiento](D:/Dev/aqm-environment-stage1b/water-off/audit/nature-17/nature.json)

## Dynamic Waters activo e inactivo

Se mantuvo `disableTectonicUndergroundRivers=false` en el tratamiento activo para evitar que el mod reescribiera ese ajuste de Tectonic. La sonda validó el mismo registro de 150 conjuntos en los dos perfiles. Comprende los 146 aprobados de Structurify y cuatro conjuntos ya presentes de Scorched Guns C&C. El recorte fue la semilla 17 y **los mismos 1.089 chunks absolutos**, X 3–35 y Z −18–14. Las 25 solicitudes FULL fueron un subconjunto fijo.

| Medida | Sin Dynamic Waters | Con Dynamic Waters |
| --- | ---: | ---: |
| Inicios válidos | 9 | 10 |
| Tiempo de la sonda hasta terminar STRUCTURE_STARTS | 11,05 s | 77,60 s |
| Tiempo de las 25 solicitudes FULL | 21,75 s | 62,81 s |
| Heap usado al cierre de las solicitudes FULL | 4,23 GB | 6,05 GB |
| Columnas superficiales con fluido en la cuadrícula FULL | 903 | 711 |
| Spawn del mundo | 304, 64, −32 | 272, 64, 96 |

Las cifras son observaciones de dos procesos solapados, con arranque, carga de chunks y spawns distintos. No estiman un multiplicador de rendimiento universal ni FPS. Coincidieron ocho inicios por ID y chunk. Las tres diferencias fueron tesoros enterrados: dos solo con Dynamic Waters y uno solo sin él. Las tres forjas, la mazmorra y la ruina oceánica se conservaron en sus coordenadas. La prueba activa volvió a usar el recubrimiento de césped tras fallar `SurfaceRules$Context.updateXZ`. No se encontró agua Dynamic Waters natural en las columnas FULL muestreadas. La lectura por paletas del guardado encontró 600 celdas de ese fluido, que coinciden con la posición, cota y volumen del depósito sintético de la sonda. [Inicios por coordenada](D:/Dev/aqm-environment-stage1b/INICIOS_SEMILLA_17.csv) · [Métricas sin Dynamic Waters](D:/Dev/aqm-environment-stage1b/water-off/audit/env-17/environment.json) · [Métricas con Dynamic Waters](D:/Dev/aqm-environment-stage1b/water-on/audit/env-17/environment.json)

## Hidráulica

Se aplicaron `waterwheelsPorqueNoLosDos=false`, 512 fuentes, radio 64, `waterwheelsAcceptsFlowing=false` y el requisito en ruedas colocadas. Ambas copias midieron 0 RPM en el depósito pequeño de nueve bloques y 9 RPM con 20 unidades de capacidad declarada en el depósito de 600 bloques de agua vanilla. En la copia activa, el depósito sintético con 600 fuentes Dynamic Waters y estado `flow=e` también produjo 9 RPM y 20 unidades. Esto verifica que Picky Wheels puede aprovechar ese fluido en el montaje. El dato no acredita todas las riberas naturales ni elimina la posibilidad de un depósito artificial grande. [Configuración de ruedas](D:/Dev/aqm-environment-stage1b/water-on/config/createpickywheels-common.toml)

El seguimiento confirmó 0 RPM y `infinite=false` en la rueda pequeña y 9 RPM en la rueda vanilla de 600 fuentes. El control de piscina pequeña con columna de burbujas tampoco produjo RPM al permitir temporalmente el fallback. La comprobación de umbral del código respalda la configuración estricta. La prueba de piscina pequeña con un flujo dirigido que produzca RPM en el control sigue pendiente. En el segundo montaje Dynamic Waters, añadir una celda sobre la rueda dejó vectores no nulos, pero se midieron 0 RPM y `hasValidSource=false`. No se aisló qué comprobación falló en esa geometría. El fallback se restauró a falso. [Control sin Dynamic Waters](D:/Dev/aqm-environment-stage1b/water-off/audit/flow-17/environment.json) · [Control con Dynamic Waters](D:/Dev/aqm-environment-stage1b/water-on/audit/flow-17/environment.json) · [Celdas sintéticas constatadas](D:/Dev/aqm-environment-stage1b/water-on/audit/river-source-cells.txt)

## Recomendación para aprobación

- Aprobar para una prueba manual el reparto de audio y ambiente y la propuesta de pesca. Conservar el escenario de estructuras y preferir el perfil **sin Dynamic Waters** como referencia mientras se revisan sus efectos. Mantener el activo como comparación experimental.
- Conservar el límite estricto de Picky Wheels para ruedas colocadas. Revisar aparte las que vienen de plantillas. Mantener desactivada la física paralela de Immersive Nature.
- Usar la base de Immersive Nature corregida. Considerar primero el musgo como reintroducción. Separar el agrietamiento y los brotes, y conservar apagadas las mecánicas que alteran redes de agua, soporte e infraestructura.
- Antes de incorporar Dynamic Waters a la referencia, comprobar un cauce natural con RPM sostenidas, recuentos en los mismos recortes de más semillas y una comparación secuencial de tiempos. Si se autoriza una retirada de Ambient en producción, revisar el contenido de los mundos afectados.

El corte de producción utilizado para copiar los perfiles tenía **226 JAR físicos activos**. Al cierre se observaron 227 en producción. La única incorporación identificada frente a ese corte es `hddmode-1.0.0-forge1.20.1.jar`, ausente en los perfiles ensayados. Las copias experimentales tienen 225 con Dynamic Waters y 224 sin él, excluyendo el Inspector de los conteos. Los JAR apartados son reservas de prueba y su evaluación responde a su función o impacto. Los cortes históricos conservan sus números. La consolidación general de Create y la fase 2 siguen pendientes.
