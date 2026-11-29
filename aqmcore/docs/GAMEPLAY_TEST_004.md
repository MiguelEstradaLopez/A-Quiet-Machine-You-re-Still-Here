# AQM · Gameplay Test 004

Partida manual del propietario anterior a la migración a SSD, registrada el 28 de noviembre de 2026. Referencia histórica en HDD D:.

## Rendimiento observado

| Situación | Observación |
| --- | --- |
| Inicio del mundo | Tirones de ticks. |
| Combate con uno o dos zombis | Congelaciones breves. |
| Entrada y salida de Dreamshift | Tirones al cambiar de dimensión. |
| Reaparición | Carga lenta de chunks. |
| Construcción de base | Degradación notable al aparecer un portal. |
| Capturas de sistema | HDD D: al 98% de actividad, CPU 36–54%, GPU 63–69%, RAM 21 de 31,1 GB (~68%). SSD secundario prácticamente inactivo. Navegador reproduciendo vídeo. |

Equipo del propietario: Ryzen 5 7600, Radeon RX 6700 XT de 12 GB, 32 GB de RAM, HDD SATA anterior y SSD SATA secundario actual. La actividad del HDD coincidió con los problemas. La contribución del almacenamiento, HDD Mode, GC, Dreamshift y portales a cada tirón sigue por medir. Esta sesión carece de una captura sincronizada de MSPT, latencia de disco y pausas de GC.

## Advertencias observadas

- Crash Assistant avisó de referencias a clases antiguas de Create y de posibles incompatibilidades entre Create 5 y 6. Los casos individuales permanecen en la auditoría técnica previa.
- Radar Waterline y DS More Dreams emitieron avisos `ResourcePackInfo`.
- Immersive Nature anunció fluidos realistas y ajuste automático de rendimiento durante la partida histórica. La configuración 1B.1 conserva la física paralela de fluidos apagada.
- Immersive Portals avisó sobre shaders, número de mods, versión preliminar, memoria y GC. El cambio a renderizado compatible se observó en juego. Los avisos de compatibilidad y de presión de memoria no identifican por sí solos una causa de congelación o crash.

## Decisiones

- Alex's Mobs admite `giveBookOnStartup`. Se configuró en `false` en el SSD y se respaldó el TOML original. La comprobación de la entrega al ingresar por primera vez queda para la partida manual.
- En 1B.4 se revisarán los mensajes iniciales, conservando visibles los avisos técnicos con valor de diagnóstico.
- Tom's Simple Storage queda aprobado para almacenes de cofres conectados por infraestructura y gestionados desde una terminal. Su balance de recetas queda para progresión tecnológica.
- El propietario probará una base pequeña con maquinaria básica de Create. Recetas, minerales, armas, herramientas, armaduras, criaturas, progresión y economía quedan fuera de esta iteración.

## Referencia futura en SSD

En 1B.3 comparar tres perfiles separados: SSD sin ambos optimizadores, SSD con Fast Async World Save y SSD con HDD Mode. Registrar TPS, MSPT, picos de latencia, generación de chunks, guardados, actividad y latencia del almacenamiento, memoria, pausas de GC e integridad de los mundos. Perfilar Dreamshift y los portales por separado. [Recuperación 1B.1](ENVIRONMENT_STAGE_1B1_INSTALL.md)
