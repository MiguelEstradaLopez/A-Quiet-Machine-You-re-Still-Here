# Migración de almacenamiento · 28-11-2026

## Resultado

Copia de `E:\Dev` a `D:\Dev` completada. Robocopy registró 93.857 archivos, 13.674 directorios y ningún error. SHA-256 secuencial confirmó 93.857 archivos, 78.307.462.888 bytes, sin discrepancias. Los conjuntos de archivos y directorios coincidieron antes de la actualización de rutas. El [manifiesto](STORAGE_MIGRATION_MANIFEST.csv) contiene los hashes previos a la actualización deliberada de rutas. [Rutas modificadas](STORAGE_MIGRATION_PATHS.csv). Los registros están en `D:\aqm-storage-migration-robocopy.log` y `D:\aqm-migration-hash.log`.

No existía `D:\Dev` antes de iniciar. No se detectaron enlaces ni procesos Java, Gradle, Robocopy o Python en la comprobación inicial. El espacio libre previo era 359.257.055.232 bytes en D: y 4.388.188.160 bytes en E:.

Las rutas operativas de AGENTS, estado, scripts y 20 archivos de argumentos fueron actualizadas en destino. La comprobación `run.ps1 -ValidateInputsOnly` resolvió el perfil, 151 conjuntos, 79 bibliotecas y cinco semillas. Los logs históricos conservan sus rutas originales. Los CSV y manifiestos históricos pueden conservar referencias anteriores, por lo que requieren cotejo individual antes de utilizarse como instrucciones operativas.

## Pendiente de retiro

La revisión automática de permisos bloqueó la ejecución de `Remove-Item -LiteralPath E:\Dev -Recurse -Force` pese a la autorización del propietario. No se retiraron originales. Debe mantenerse `E:\Dev` hasta que se resuelva el bloqueo y se vuelva a verificar que el origen no haya cambiado. No se ha recuperado espacio en E: en esta ejecución.

Los archivos actualizados después del cotejo tienen hashes distintos deliberadamente. El listado de rutas modificadas identifica esas diferencias. Los nuevos archivos de informe y manifiesto existen solo en destino. La migración de almacenamiento queda pendiente del retiro seguro del origen y de validar cualquier índice histórico antes de su uso. No se ha iniciado 1B.3.B.
