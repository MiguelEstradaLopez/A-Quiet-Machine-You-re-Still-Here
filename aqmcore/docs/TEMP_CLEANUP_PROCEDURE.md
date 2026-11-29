# AQM · Archivo permanente y limpieza manual propuesta

La limpieza automatizada fue rechazada. Este procedimiento queda para ejecución manual después de autorizar el archivo adicional. Se conservan los 20,77 GiB lógicos identificados en `%TEMP%`. Las rutas exactas y tamaños por carpeta están en el manifiesto de esta etapa. [Manifiesto](E:/Dev/aqm-create-audit-1b2/temp-manual-targets.csv)

## Prioridad de archivo

1. **Perfil de distribución, 4,0 GiB.** Crear, previa autorización, `E:\Dev\aqm-distribution-experiment\inputs\baseline-20261127`. Guardar el registro `audit\inspector\sets-effective.json`, configuraciones, scripts, recursos, versiones de Java y Forge, parámetros de lanzamiento e inventario con SHA-256. Copiar los JAR únicos a una sola ubicación permanente y reconstruir el perfil con materialización del manifiesto hacia un directorio experimental. No usar `mods` de producción como fuente mutable. Probar primero resolución de argumentos y registro esperado. `run.ps1`, `plan.ps1` y `registry.ps1` deben aceptar la nueva ruta de entrada y resolverla por defecto en E:. Conservar el perfil de Temp hasta comprobar el reemplazo.
2. **Cinco copias grandes, aproximadamente 15,4 GiB.** Progression Audit, Grace Integration, Gameplay 001 y las dos pruebas Scorched Guns. Sus copias parciales en E: guardan logs, resultados, configuraciones y crashes. Comparar JAR por SHA-256 y guardar únicamente los binarios sin copia idéntica. Archivar mundos con evidencia única. Para CNC, conservar los dos logs de fallo y las configuraciones y argumentos exactos que diferenciaron los ensayos.
3. **Saves históricos.** Los mundos desechables de hidráulica, instalación ambiental, distribución y advertencias son candidatos una vez comprobado qué resultados se reproducen a partir de sus CSV, JSON, configuraciones y semillas. Conservar las regiones de muestras donde se verificaron bloques o fallos que dependan del save. Cotejar directorios físicos y uniones antes de separar un mundo de un perfil.
4. **Lotes pequeños.** Las 13 carpetas verificadas, 70,3 MiB, ya tienen respaldo cotejado. Conservar el Inspector histórico y sus artefactos hasta validar una ejecución desde el código y el Wrapper en E:. [Acta de los 13 respaldos](E:/Dev/aqm-environment-install-1b1/cleanup-1b2-receipt.csv)

## Eliminación manual

Con el juego y los ensayos cerrados, cotejar por SHA-256 cada archivo que se deba conservar con su destino permanente. Verificar el inventario y señalar cualquier archivo sin copia, y cotejarlo contra evidencias o regenerarlo antes de continuar. Comprobar que la fila esté autorizada y que sea una carpeta física bajo Temp, con especial cuidado si el Explorador muestra un enlace. En el Explorador, abrir la ruta exacta de la fila y eliminar solo esa carpeta. Validar su ausencia y el espacio recuperado antes de seguir con otra fila. No seleccionar la raíz de Temp.

**Espacio.** 70,3 MiB respaldados y comprobados para el primer lote. Aproximadamente 19,4 GiB corresponden al perfil base y las cinco copias grandes. Ese segundo valor es un techo de recuperación en Temp y depende del cotejo de mundos, recursos y binarios. El ahorro neto entre unidades dependerá de cuánto material único haya que archivar. No se borró ni se trasladó ninguna carpeta en esta etapa.


## Archivo permanente verificado

Se creó `E:\Dev\aqm-distribution-experiment\inputs\baseline-20261127`. El manifiesto cotejó 3.942 archivos por SHA-256 desde el original, incluidos mundos, configuraciones, binarios e insumos de la auditoría. El registro permanente conserva 151 conjuntos del perfil histórico. El perfil actual de producción tiene otra composición y utiliza 150 como referencia. `run.ps1 -ValidateInputsOnly` resolvió el perfil permanente, 79 referencias a bibliotecas y cinco semillas. Los tres scripts de distribución cargan el perfil en E:. Los argumentos históricos se conservan en el archivo y se traducen al directorio de la copia al lanzar.

Los cinco perfiles voluminosos restantes se archivaron en un almacén direccionado por SHA-256. Los manifiestos enlazan archivos de JAR idénticos al perfil permanente o al mismo blob. El almacén adicional ocupa 1.429.936.865 bytes e incluye configuraciones y mundos únicos. Se excluyeron cachés regenerables. El cotejo posterior comprobó que los seis orígenes no tenían archivos de evidencia sin destino ni puntos de reanálisis.

**Lotes para borrado manual.** Los 13 candidatos iniciales suman 70,3 MiB. Los seis perfiles grandes suman **19,39 GiB lógicos** recuperables de C: con el archivo verificado. Revisar que el tamaño y las rutas sigan coincidiendo antes de una eliminación manual. Las demás carpetas conservan el estado de la matriz anterior. Se preservaron todos los originales. [Lista de perfiles grandes](E:/Dev/aqm-create-audit-1b2/large-archive-review.csv) · [Lote inicial](E:/Dev/aqm-environment-install-1b1/cleanup-1b2-receipt.csv) · [Manifiesto base](E:/Dev/aqm-distribution-experiment/inputs/baseline-20261127-manifest.csv)


La [lista manual final](E:/Dev/aqm-create-audit-1b2/manual-safe-final.csv) reúne las 19 rutas, su tamaño, destino o manifiesto y estado. Se volvió a cotejar por SHA-256 el primer lote en esta ejecución.
