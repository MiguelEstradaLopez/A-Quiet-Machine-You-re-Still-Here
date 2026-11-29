# Registro de Decisiones (DECISIONS)

> Clasificación: `APROBADO` / `IMPLEMENTADO` / `PROPUESTO` / `DESCARTADO`

---

## Decisiones aprobadas e implementadas

| ID | Fecha | Decisión | Justificación | Alternativas descartadas | Estado |
|---|---|---|---|---|---|
| DEC-01 | 2026-11-26 | Crear mod Java propio `aqmcore` fuera de la instancia CurseForge (`D:\Dev\aqmcore\`) | `InControl` y `KubeJS` no permiten control espacial preciso por piezas de estructura ni acceso limpio a `MobSpawnType` en `EntityEvents.spawned` | Scripts KubeJS complejos o parches a JARs | `IMPLEMENTADO` (base compilada) |
| DEC-02 | 2026-11-26 | Usar Forge `47.4.10`, MC `1.20.1`, Java `17`, Gradle `8.8` | Coincide exactamente con el modpack en CurseForge | Actualizar Forge o usar otros mappings | `IMPLEMENTADO` |
| DEC-03 | 2026-11-26 | `BetterDays` con `speedMethod = "MINUTES"` (`20.0` día / `15.0` noche) | Logra el ciclo real de 35 minutos | `RATIO` (estaba activo por error) | `IMPLEMENTADO` |
| DEC-04 | 2026-11-26 | `Serene Seasons` con `sub_season_duration = 10` y `day_duration = 24000` | `Serene Seasons` usa delta de `dayTime`; cambiar `day_duration` rompería el cálculo | Cambiar `day_duration` | `IMPLEMENTADO` |

---

## Decisiones de configuración e implementación de Ecology

| ID | Fecha | Decisión | Justificación | Alternativas descartadas | Estado |
|---|---|---|---|---|---|
| DEC-05 | 2026-11-26 | Delegar el límite espacial de zombis y ahogados a AQM Ecology | perchunk escala globalmente | Usar perchunk para el límite local | APROBADO. El archivo vigente conserva maxcount con perchunk para Whispering Spirits y un bloqueo incondicional de ahogados. |
| DEC-06 | 2026-11-26 | Pool compartido `minecraft:zombie` + `minecraft:drowned` por `EntityType` | Evita saturación combinada y no captura variantes no deseadas | `instanceof Zombie` | `IMPLEMENTADO` (pruebas de gameplay en Fase 2) |
| DEC-07 | 2026-11-26 | Estrategia A: conteo en vivo sin `SavedData` | Evita contadores corruptos por chunks descargados/muertes/conversiones | `SavedData` persistente | `IMPLEMENTADO` (pruebas de gameplay en Fase 2) |
| DEC-08 | 2026-11-26 | Límites: abierto `2`, pequeña `2`, mediana `4`, grande `6`, excepcional `8` (solo override con `reason`) | Equilibrio entre tensión y rendimiento | Límite plano único | `IMPLEMENTADO` (pruebas de gameplay en Fase 2) |


## Consolidación ambiental de la instancia · 28 de noviembre de 2026

| ID | Estado | Decisión |
| --- | --- | --- |
| DEC-09 | Implementada | Serene Seasons y Cold Sweat conservan la autoridad de estaciones y temperatura. Aplicar un solo proveedor por capa ambiental según la prueba 1B.1. |
| DEC-10 | Implementada | Umbral de 512 fuentes para ruedas colocadas, fallback desactivado, pesca con agotamiento y musgo de Immersive Nature con `global_speed=80` y transformaciones restantes desactivadas. |
| DEC-11 | Aprobada para evaluación futura | Dynamic Waters queda desactivado y reservado. Ambient queda fuera del perfil activo y se considera para fase 6 por oxígeno, ventilación e invernaderos. |
| DEC-12 | Pendiente de 1B.3 | Priorizar HDD Mode frente a Fast Async World Save. La inspección indica objetivos directos diferentes y un ciclo de guardado compartido. Aislarlos al probar. |

[Implementación y reversión](ENVIRONMENT_STAGE_1B1_INSTALL.md)

## Gameplay Test 004 y SSD

- Usar el SSD E: como referencia para las próximas pruebas. Mantener los datos de la partida en HDD como evidencia histórica.
- Desactivar la entrega inicial del Animal Dictionary mediante la opción de Alex's Mobs.
- Usar Tom's Simple Storage para almacenamiento físico mediante cofres, conexiones y terminal. Revisar las recetas en progresión tecnológica.
- Mantener la comparación de optimizadores en 1B.3 y la limpieza de mensajes de inicio en 1B.4.



## Consolidación industrial y alimentaria de 1B.2

- Conservar el núcleo industrial aprobado. Mantener New Age provisionalmente para bobinas, magnetismo y etapa térmica avanzada. Conservar Liquid Fuel, Heat JS, Reggadium y CreateBetterFPS de forma provisional. Metallurgy queda fuera.
- Radar y Waterline quedan reservados para reconquista si existe un par corregido. Stuff, su fix y SNT ya están retirados por el propietario.
- Integrar Farmer’s Delight, Croptopia y Vintage Delight mediante la automatización ya instalada. Mantener pendientes Croptopia and Create y la unificación de ingredientes. Preservar las 248 reglas de hidratación.


## Cierre controlado de 1B.2

Conservar la distribución funcional aprobada. Create mecaniza y transmite. Crafts & Additions convierte cinética y electricidad. Diesel Generators abastece generación con combustible. TFMG se ocupa de petróleo, química y metalurgia pesada. New Age aporta magnetismo, bobinas, calor solar y energía nuclear avanzada. Se mantiene Automated Blaze Cakes provisionalmente junto a Liquid Fuel, Heat JS, Reggadium y CreateBetterFPS. El balance energético se reserva para progresión.


## Actualización 1B.3.A · 28-11-2026

Las directrices preliminares de geología, bronce, ecología y loot están registradas en [plan de estabilidad](STABILITY_STAGE_1B3_PLAN.md). Continúan sujetas a diseño y aprobación.
