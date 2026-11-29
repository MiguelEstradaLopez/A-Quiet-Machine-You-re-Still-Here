# AQM · Implementación de Fase 1B.1

28 de noviembre de 2026. Se aplicó la consolidación ambiental en la instancia principal. La configuración instalada deriva del [ensayo aprobado](ENVIRONMENT_STAGE_1B1.md). Los mundos usados en la verificación son nuevos y pertenecen a copias aisladas.

| Archivo bajo `config` | Cambio |
| --- | --- |
| `immersive_nature-common.toml` | Creado. `overgrowth.global_speed=80` con las transformaciones individuales a cero. Se activó `mossy_blocks.enabled` y se mantuvieron apagados agrietamiento, crecimientos, erosión, lluvia física, empapamiento, óxido, fluidos finitos, desgaste, carbonización y cambios físicos adicionales de nieve, hielo y hollín. |
| `createpickywheels-common.toml` | Creado. 512 fuentes conectadas, radio 64, alternativa de potencia para fuentes pequeñas deshabilitada. El requisito se aplica a ruedas colocadas. |
| `dafishingmod-common.toml` | Creado. Ventana de 180 minutos reales, radio 64, puntuación 10, residual 0, tolerancia sobre nivel del mar de 4 y pantano deshabilitado. |
| `soundofrain-client.toml` | Existente y respaldado. Impactos por material con radio 10, intervalo 8 y un sonido por ciclo. Truenos y lluvia sobre agua desactivados en esta capa. |
| `particlerain/config.json` | Existente y respaldado. Precipitación visual con 800 partículas, densidad 1 y rango de superficies 48. Tres volúmenes a cero y supresión de precipitación y salpicaduras vanilla. |
| `dsrebirth/dsrebirth.json` | Creado. Se aplicaron las exclusiones aprobadas de sonidos, pasos, procesamiento acústico, partículas duplicadas, niebla de DH y balanceo. Se desactivaron las ondas propias y se conservaron las auroras. |

Se conservaron la configuración de Structurify y el shader seleccionado. El SHA-256 de Structurify es `7550A0E0089B8490E1D2AF6055D51445DB73A43AA788FAC71BAF3682D62CAC13`. Los JAR de la instancia principal se dejaron como los dispuso el propietario. Ambient está fuera de `mods`, Dynamic Waters conserva su archivo `.jar.disabled` y HDD Mode 1.0.0 figura activo junto a Fast Async World Save 2.6.

## Guardado e integración

HDD Mode inyecta en `IOWorker`, `RegionFile` y `ServerLevel.save`. Su estrategia puede cancelar el guardado original de nivel. Fast Async World Save desplaza las escrituras de `SavedData` y `level.dat` mediante `DimensionDataStorageMixin` y `LevelStorageSourceMixin`. Son objetivos directos distintos con posible solapamiento en el ciclo de guardado y su orden de cierre. Las pruebas de esta implementación usan un solo mod de guardado por copia. La comparativa de rendimiento y comportamiento conjunto pertenece a Fase 1B.3.

## Reversión

El respaldo es `config/_backups_aqm/fase1b1-20261128-123919`. Contiene ambos archivos preexistentes y el manifiesto de los seis destinos con presencia anterior y hashes SHA-256. Los cuatro archivos que se crearon durante la instalación se pueden apartar al revertir. Serene Seasons, Cold Sweat, Structurify y los JAR quedan fuera de esta reversión.

Con Minecraft cerrado, ejecutar desde la carpeta de la instancia principal. El bloque comprueba los seis destinos y los respaldos antes de escribir. Si el juego o una edición posterior cambió alguno de los archivos, se detiene para conservar esa revisión.

~~~powershell
$backup = Join-Path (Get-Location) 'config/_backups_aqm/fase1b1-20261128-123919'
$rows = Import-Csv (Join-Path $backup 'manifest.csv')
foreach ($row in $rows) {
    $dest = Join-Path 'config' $row.file
    if ((Get-FileHash -LiteralPath $dest).Hash -ne $row.installed) {
        throw "El archivo instalado cambió: $dest"
    }
    if ($row.previously_present -eq 'True') {
        if ((Get-FileHash -LiteralPath (Join-Path $backup $row.file)).Hash -ne $row.before) {
            throw "Respaldo inválido: $($row.file)"
        }
    }
}
$archive = Join-Path $backup ('archivados-' + (Get-Date -Format 'yyyyMMdd-HHmmss'))
foreach ($row in $rows) {
    $dest = Join-Path 'config' $row.file
    if ($row.previously_present -eq 'True') {
        Copy-Item -LiteralPath (Join-Path $backup $row.file) -Destination $dest -Force
        if ((Get-FileHash -LiteralPath $dest).Hash -ne $row.before) {
            throw "Reversión inválida: $dest"
        }
    } else {
        $target = Join-Path $archive $row.file
        New-Item -ItemType Directory -Path (Split-Path -Parent $target) -Force | Out-Null
        Move-Item -LiteralPath $dest -Destination $target
    }
}
~~~

## Pendientes para revisión

Hidráulica en ríos naturales, control positivo de piscinas pequeñas, capturas reales de pesca, mezcla sonora durante tormentas e Immersive Nature con maquinaria bajo carga. Dynamic Waters queda reservado para rendimiento e integración. Ambient queda como candidato de fase 6 por oxígeno, ventilación e invernaderos. HDD Mode es prioritario en fase 1B.3, con Fast Async World Save como comparación. La Fase 1B.2 y la Fase 2 quedan pendientes.


## Recuperación y migración a SSD · 2026-11-28

Windows identifica E: como SSD SATA KINGSTON SA400S37240G. En E: están `CurseForge\Install`, la instancia AQM y `Dev` con AQM Core, los perfiles de distribución, las pruebas ambientales y sus evidencias. Las rutas antiguas `D:\CurseForge` y `D:\Dev` ya no existen en D:. En esta recuperación se conservaron los registros históricos y se actualizaron AGENTS.md, cinco scripts operativos y doce archivos de argumentos de lanzamiento. Los scripts actualizados pasaron el analizador de PowerShell. El distribuidor todavía usa el perfil histórico `%TEMP%\aqm-effective-20261127` como origen de entrada. Gradle Wrapper 8.8 arrancó sin red con Java 17.0.20 y el Inspector se compiló y reofuscó desde E:.

Los seis archivos se habían aplicado antes de la interrupción. Cinco coincidían por SHA-256 con el manifiesto original. En Dynamic Surroundings Rebirth había una única diferencia semántica respecto a la configuración validada: `heatHaze.enableHeatHaze=true`. Se respaldó el archivo y se restauró `false`. Los seis archivos coinciden ahora con los hashes instalados y el SHA-256 de Structurify sigue intacto. Se respaldó también `alexsmobs.toml` antes de cambiar únicamente `giveBookOnStartup=false`. [Gameplay Test 004](GAMEPLAY_TEST_004.md)

Ambient está ausente y Dynamic Waters desactivado. El análisis de dependencias recuperado cubre los 225 JAR del corte anterior y no encontró referencias declaradas a ambos mods. El corte actual difiere por la ausencia de HDD Mode, con 224 JAR activos y Fast Async World Save 2.6 presente. HDD Mode 1.0.0 se probó desde su copia experimental existente. Windows detecta correctamente E: como SSD. HDD Mode consulta todos los discos con `Get-PhysicalDisk` y da prioridad a HDD o tipo sin especificar. En el equipo hay un Toshiba HDD, de modo que registró `Hardware detection result: HDD` incluso con el juego y el guardado ubicados en E:. El resultado describe su detección, sin medir su beneficio o perjuicio.

### Reversión de esta recuperación

Con Minecraft cerrado, copiar `config/_backups_aqm/gameplay004-alexsmobs/alexsmobs.toml` sobre `config/alexsmobs.toml` para revertir el diccionario. Para revertir únicamente el ajuste de distorsión térmica, copiar `config/_backups_aqm/fase1b1-ssd-dsrebirth/dsrebirth.json` sobre `config/dsrebirth/dsrebirth.json`. Para revertir toda la instalación desde su estado final, usar directamente el procedimiento con manifiesto de este informe. Si ya se restauró el archivo intermedio de DS, su hash diferirá del instalado y habrá que conservarlo y revisar ese archivo antes de ejecutar la reversión completa.

### Archivos temporales

Se inventariaron 29 carpetas de AQM con 20,77 GiB lógicos. Se respaldaron 25 conjuntos en E:. Para perfiles voluminosos se copiaron código, configuraciones, auditorías, resultados, logs y crashes, conservando las carpetas originales para cotejar mundos y otros recursos. Se identificaron 13 candidatos que suman 73.723.580 bytes (70,3 MiB): cuatro carpetas con clases regenerables y nueve con copia permanente cotejada archivo por archivo mediante SHA-256. [Lista para aprobación](E:/Dev/aqm-environment-install-1b1/temp-deletion-candidates.csv) La lista incluye el potencial de recuperación por carpeta y las dependencias que bloquean su borrado. Los mundos aislados y los respaldos originales se conservaron. El Inspector histórico quedó respaldado con `src`, Gradle Wrapper y JAR. El Inspector usado para la instalación se compila desde su propio directorio permanente en E:. [Clasificación y tamaños](E:/Dev/aqm-environment-install-1b1/temp-cleanup-review.csv)


### Resultado de la verificación

Se recuperaron los dos ensayos originales y se hizo una sola prueba adicional para verificar el SSD. Los tres perfiles arrancaron, generaron un mundo nuevo con semilla 17, completaron el guardado y cierre del servidor integrado, reabrieron el mundo y recuperaron la magnetita de control en `325, 99, -43`. Los seis lotes coincidieron con el registro esperado de **150 conjuntos de estructuras**. En el perfil SSD, HDD Mode activó `LOCAL_AGGRESSIVE`. Su aviso `RegionFile.file field not found` deshabilitó la protección de reversión interna; el mensaje de inicio de la estrategia seguía mostrando `rollback=true`. Esto se observó también en el ensayo anterior de HDD Mode.

La copia SSD se preparó mientras se cotejaba la diferencia de DS Rebirth y conservó `enableHeatHaze=true` durante el arranque. El valor aprobado `false` se verificó por SHA-256 en la instancia y está cubierto por los perfiles anteriores. La reapertura se hizo en el mismo cliente con un servidor integrado nuevo. Se revisaron los logs sin encontrar una dependencia obligatoria ausente, un fallo crítico nuevo de arranque o guardado, o una discrepancia en el registro. Quedan pendientes la partida manual y la referencia de rendimiento. [Resultados por lote](E:/Dev/aqm-environment-install-1b1/verification-batches.csv) · [Log de SSD](E:/Dev/aqm-environment-install-1b1/ssd-hdd-probe/audit/stdout.log)
