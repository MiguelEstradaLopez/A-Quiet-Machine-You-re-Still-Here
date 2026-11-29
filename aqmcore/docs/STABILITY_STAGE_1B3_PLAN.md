# Fase 1B.3 · Plan de estabilidad

1B.3.A registra el inventario, almacenamiento y evidencias. 1B.2 está técnicamente cerrada y conserva pruebas manuales pendientes.

- **B · TFMG y Serene Better Winter.** Analizar la traza de GoggleOverlayRenderer y recuperar la compatibilidad de modelos en una copia aislada.
- **C · Dreamshift e Immersive Portals.** Conservar las rendijas como accesos y estudiar su renderizado. Dimensional Doors es una alternativa pendiente de aprobación. La accesibilidad de mundos debe verificarse antes de alterar accesos.
- **D · Optimizadores.** Examinar cambios, interacciones y perfiles medibles.
- **E · Optimización interna.** Revisar carga legítima alrededor del jugador y parámetros del juego.
- **F · Validación.** Medir latencia de ticks, cuadros, guardado, reapertura y estabilidad en perfiles aislados.

## Incidencias y evidencia

- `crash-reports/crash-2026-11-28_20.56.27-client.txt` acredita ClassCastException entre `LeafHiderBakedModel` de Serene Better Winter 1.4.0 y `CustomRenderedItemModel` de Create 6.0.8. El objeto señalado es `create_new_age:basic_energiser`. El JAR de Serene Better Winter está físicamente desactivado.
- `logs/latest.log` contiene trazas de `GoggleOverlayRenderer` con intervención de TFMG. El log actual contiene 2.094 líneas de la traza `GoggleOverlayRenderer.handler...tfmg`, recuento de coincidencias de esa línea, sin determinar que correspondan a 2.094 causas distintas.
- El error `ForgeEvents is not defined` está acreditado en [Gameplay Test 002](GAMEPLAY_TEST_002_STABILITY.md). La incidencia de rendimiento cerca de rendijas, el bloqueo ocasional al crear un segundo mundo y tirones de ticks son observaciones pendientes de correlación. No se ha establecido la causa del cierre.
- El exceso de hierro, equipo y componentes en un molino es una observación de gameplay pendiente de identificación de estructura y tabla de loot.
- `latest.log` líneas 17570–17573 registra intentos de añadir `horror_day_light_cycle:day` ya eliminada. También registra 45 ticks de retraso en la línea 17569, sin demostrar una relación causal.

## Menú de dificultad

La frase «Choose how relentlessly it hunts this world» aparece en `dev/theunseen/client/DifficultyScreen.class` del JAR `theunseenentity-2.1.jar`, cuyo mod ID es `theunseen` y metadato de versión `1.8.13`. Existen `config/theunseen-common.toml` y `config/theunseen-client.toml`. La relación de cada opción con la elección del menú queda pendiente de inspección.

## Directrices de diseño pendientes

Depósitos grandes poco frecuentes, cobre al 50 % de abundancia vanilla como objetivo preliminar, hierro superficial al 5 % en depósitos pequeños con exclusión de tres chunks, carbón en depósitos de unos cuatro stacks, estaño estratégico superficial, bronce como primera etapa y aleación preliminar de tres cobre más un estaño para tres bronce. Protección respiratoria bajo Y=1, mayor lava y calor en profundidad, infectados escasos, variados y territoriales con presupuesto compartido y sin destrucción indiscriminada. Auditar cobre y zinc renovables, restringir loot de hierro, armaduras y maquinaria y permitir recuperación de infraestructura abandonada sin saltar etapas.

## Almacenamiento mineral

El perfil aislado mineral ocupa 3.592.085.530 bytes. La evidencia de `audit/geology`, scripts de `E:/Dev/aqm-mineral-audit`, logs, configuraciones y metadatos debe preservarse. Una reducción posterior a archivo ligero requiere cotejar contenido, versiones, parámetros de lanzamiento y capacidad de reanudar antes de retirar el perfil. Los cinco registros efectivos permanecen en su ubicación original.
