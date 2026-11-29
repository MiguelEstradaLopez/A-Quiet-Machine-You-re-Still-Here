# AQM · Instalación controlada de 1B.2

Corte de 223 JAR activos. Se aplicaron cuatro archivos en producción tras validar las correcciones en una copia que creó un mundo nuevo y reabrió ese mundo y uno anterior a los cambios. Se conservan los cinco retiros del propietario y la composición industrial y alimentaria aprobada. Los candidatos se prueban fuera de producción.

## Archivos instalados y reversión

| Archivo bajo la instancia | Operación |
| --- | --- |
| `kubejs/data/forge/tags/items/fruits/gearo_berry.json` | Nuevo. Proporciona el tag hijo de Vintage Delight. |
| `kubejs/data/forge/tags/items/protein/peanut.json` | Nuevo. Proporciona el tag hijo de Vintage Delight. |
| `kubejs/assets/vintagedelight/models/item/vinegar_jar.json` | Nuevo. Usa la textura original de inventario. |
| `config/sound_physics_remastered/sound_rates.properties` | Editado. Se quitaron cuatro eventos de sonido huérfanos de Radar y Stuff. |

Respaldo bajo `config/_backups_aqm/fase1b2-20261128-173320`. Contiene el archivo anterior de Sound Physics y un manifiesto con los hashes anterior e instalado de cada entrada. Un hash anterior vacío indica que el archivo se creó en esta etapa. El respaldo de producción se comprobó antes de copiar los archivos definitivos. [Manifiesto](E:/Dev/aqm-create-audit-1b2/final-production-installed.csv)

Para revertir, cerrar Minecraft, cotejar los cuatro hashes instalados con el manifiesto y preservar cualquier cambio posterior. Copiar el respaldo de `sound_rates.properties` sobre su destino y verificar el SHA-256 anterior. Mover los tres JSON nuevos fuera de `kubejs/data` y `kubejs/assets` a una carpeta de revisión. Volver a arrancar para recargar datos y recursos. No tocar mundos ni JAR. [Detalle de compatibilidad](COMPATIBILITY_FIXES_MANIFEST.md)

## Evidencia de la selección

Los tags padres cargaron automáticamente con 43 frutas y un miembro de proteína. Se verificaron gearo berry y cacahuete y se conservaron las aportaciones previas de otros mods al resolver el tag. El modelo de inventario de vinagre se horneó sin el error registrado antes. Se mantuvieron los modelos colocados originales. Desaparecieron los cuatro mensajes de sonido huérfano. El registro permaneció en 150 conjuntos. Se reutiliza una partida aislada previa a la corrección para acreditar adopción automática, aparte del mundo nuevo de semilla 17. [Log de validación](E:/Dev/aqm-create-audit-1b2/fix-validation/audit/stdout.log)

El parche de ácido sulfúrico queda en pruebas. El cubo pasó a pertenecer al tag, pero TagLoader siguió leyendo el JSON vacío inferior de TFMG y registró el error. La selección instalada excluye ese archivo. Las dos recetas generadas de Delightful Creators, los modelos de arroz y los dos parciales de TFMG permanecen pendientes. Los primeros dos intentos aislados se invalidaron por un directorio de juego mal resuelto. Se detuvieron, se conservaron sus logs y se corrigió el lanzador para verificar `--gameDir` antes de cada arranque.

La fase 1B.3 y la fase 2 continúan pendientes.


## Comprobación de la selección exacta

Una segunda copia, con los mismos cuatro archivos instalados y sin el tag de ácido de pruebas, completó arranque, generación, guardado y reapertura con 150 conjuntos de estructuras. Produjo un lingote en la prueba controlada de colada de acero. Se verificaron los cuatro archivos de producción por hash y se conservaron las 248 reglas de hidratación, el SHA-256 aprobado de Structurify y los 223 JAR. La revisión de logs no encontró dependencias obligatorias ausentes ni errores críticos nuevos en este perfil. Quedan los errores de datos y visuales enumerados en el manifiesto. [Verificación de archivos](E:/Dev/aqm-create-audit-1b2/final-production-verification.json) · [Log de selección](E:/Dev/aqm-create-audit-1b2/functional-casting/audit/stdout.log)


La prueba adicional de cocina produjo cinco encurtidos con cinco pepinos y una sal. Pickling Guide resolvió esa receta. El tarro conservó el resultado tras reapertura. La prueba llamó directamente al tick del tarro y dejó pendiente el montaje de estufa. [Pruebas funcionales](CREATE_FUNCTIONAL_VERIFICATION.md) · [Paridad por hash con producción](E:/Dev/aqm-create-audit-1b2/final-production-isolate-comparison.csv)
