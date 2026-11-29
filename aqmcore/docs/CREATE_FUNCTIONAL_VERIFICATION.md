# AQM · Verificación funcional de Create y alimentación

## Ensayo aislado

Perfil `E:\Dev\aqm-create-audit-1b2\food-validation`. Se copiaron los 223 JAR activos y se añadió temporalmente AQM Inspector a la copia. Forge 47.4.10, Create 6.0.8, Java 17. Se generó el mundo `food-validation-17`, se guardó, se cerró su servidor integrado y se reabrió. El Inspector comparó los 150 conjuntos previstos y verificó el bloque testigo en la reapertura. Oculus registró `ComplementaryUnbound_r5.10 + EuphoriaPatches_1.11.2`. Esta evidencia confirma el arranque de la combinación gráfica y el render de un mundo. La segunda ejecución incorpora una sonda de recetas y etiquetas. [Log inicial](E:/Dev/aqm-create-audit-1b2/food-validation/audit-initial/stdout.log) · [Fuente de la sonda](E:/Dev/aqm-create-audit-1b2/probe/src/main/java/com/aqm/inspector/InstallProbe.java)

## Matriz técnica y pruebas restantes

| Comprobación | Evidencia conseguida | Paso reproducible pendiente |
| --- | --- | --- |
| TFMG, cubos de ácido | El JSON `data/forge/tags/items/buckets/sulfuric_acid.json` del JAR tiene cero bytes y TagLoader lo rechaza. | Probar un datapack aprobado con el ID del cubo verificado en ejecución. Cotejar las recetas que consulten el tag. |
| TFMG, colada y moldes | El log aislado registra fallos en `block_mold` y `mold_base`. Esto identifica dos modelos, no el resultado de la máquina. | En mundo nuevo creativo, montar un Casting Basin y el molde requerido, alimentar metal fundido mediante tanque, bomba y tubería, y comprobar volumen consumido, pieza producida, retorno del molde y aspecto colocado. |
| Connected | Aviso de inyección `Shift.BY=2` en `updateParamsOfRow`. Arrancó la composición con el addon. | Con un cambio de marchas secuencial, editar dos filas con parámetros distintos, confirmar, reabrir la interfaz y disparar el ciclo. Registrar giro y recorrido antes y después del guardado. |
| Connected y Copycats+ | Existen los objetivos de Slab y Board según inspección previa. Cargó el conjunto. | Colocar losa y panel, aplicar materiales diferentes, incluirlos en una contraption y reabrir para comprobar geometría y materiales. |
| Reggadium y CreateBetterFPS | Referencias históricas de Catnip y Flywheel en Reggadium. Pasó el arranque con ambos presentes y shader activo. | Misma contraption sobre el mismo trayecto y cámara. Comparar baseline, cada optimizador aislado y ambos. Verificar geometría y persistencia visual al cerrar y volver. |
| Dreamshift, Immersive Portals y shaders | Siguen las tres rutas antiguas de Flywheel descritas en la auditoría. Oculus carga Complementary Unbound con Euphoria. | Observar la contraption moviéndose a través de un portal en ambos sentidos y repetir con la cámara cruzando el portal. Registrar fallos de geometría, modo de compatibilidad y shader. |
| Alimentos | Arranque y carga de datapacks internos. Se registraron errores definidos de etiquetas, modelos y recetas generadas. | Ejecutar una secuencia base de sopa/llenado, un corte con cada cortador y una salmuera con guía y estufa. Capturar entradas y salidas, contenedores devueltos, persistencia y render. |

Radar, Waterline y Stuff ‘N Additions salen de la matriz según decisión del propietario. Se usaron mundos nuevos. Las celdas de interacción mecánica y visual requieren un montaje controlado y quedan pendientes. [Auditoría alimentaria](FOOD_ECOSYSTEM_AUDIT.md)


## Registro efectivo tras el segundo arranque

La sonda terminó los dos lotes del mundo `food-registry-17`. En la reapertura conservó el bloque testigo, los 150 conjuntos de estructuras y los mismos IDs de recetas en los siete namespaces muestreados. Contó 1 receta de Central Vintage, 51 de Central Kitchen, 258 de Delightful Creators, 217 de Vintage Delight, 620 de Slice & Dice, 28 de Winery y 627 de TFMG. Estos conteos corresponden al RecipeManager y no predicen producción por lote. Se confirmaron Pickling Guide, fermentación de pepino y vinagre y secuencias para sopa de cebolla y sopa de encurtidos. Las dos secuencias problemáticas de sopa de ciempiés y shakshouka quedaron ausentes del registro muestreado. Los tags `forge:fruits`, `forge:protein` y `forge:buckets/sulfuric_acid` no aportaron miembros. [Creación](E:/Dev/aqm-create-audit-1b2/food-validation/audit/create-17/installation.json) · [Reapertura](E:/Dev/aqm-create-audit-1b2/food-validation/audit/reopen-17/installation.json) · [Log](E:/Dev/aqm-create-audit-1b2/food-validation/audit/stdout.log)


### Controles concretos para repetir

- Colada de acero. La receta efectiva `tfmg:casting/steel` declara 144 mB de `tfmg:molten_steel`, 200 ticks de procesamiento y un `tfmg:steel_ingot`. Usar ese caso para registrar consumo, salida y aspecto de los modelos de molde.
- Conservas. La guía usa `create_central_kitchen:cooking_guide` y `vintagedelight:fermenting_jar`. Seleccionar `vintagedelight:fermenting/pickle_from_fermenting` como control. Comparar el tarro independiente con guía y estufa en el mismo mundo nuevo.
- Advertencias de retirada. Sound Physics informa cuatro sonidos de Create Radar y Stuff como desconocidos. Cold Sweat omite explícitamente el insulador de Stuff por no cumplirse el requisito. No aparecieron las etiquetas ni recetas problemáticas de Radar y SNT en el registro muestreado.


## Fase 1B.2 · Cierre controlado

Las dos versiones candidatas recibieron pruebas individuales de arranque, registro y persistencia. El perfil de correcciones cotejó también un mundo creado antes de aplicar los archivos. Se usa una segunda copia con la selección definitiva sin el tag experimental de ácido para los montajes funcionales. La validación se limita a los resultados registrados en las salidas de cada sonda. [Correcciones](COMPATIBILITY_FIXES_MANIFEST.md) · [Candidatos](CREATE_FINAL_CANDIDATES_EVALUATION.md)


### Colada de acero de TFMG · ejecutada

La sonda colocó una cuenca de colada de TFMG en un mundo nuevo y suministró 144 mB de acero fundido al tanque de la entidad. La máquina se procesó con ticks normales del servidor. La receta declara 200 ticks y el muestreo en la llamada 206 encontró 0 mB residuales y un `tfmg:steel_ingot`. El lingote y el tanque vacío persistieron tras guardar y reabrir. La prueba valida la cuenca y su receta. Quedan aparte la alimentación mediante una línea montada de bombas y el aspecto de los dos modelos parciales que siguen ausentes. [Creación](E:/Dev/aqm-create-audit-1b2/functional-casting/audit/create-17/casting.json) · [Reapertura](E:/Dev/aqm-create-audit-1b2/functional-casting/audit/reopen-17/casting.json)


### Fermentación y Pickling Guide · ejecutadas

La sonda colocó el tarro de Vintage Delight, cargó cinco pepinos y una sal, y ejecutó 2.400 llamadas directas al tick de su entidad. Al terminar encontró cinco encurtidos, sin envase requerido ni producto secundario para esa receta. Pickling Guide, con los mismos seis insumos, resolvió en ejecución los cinco encurtidos. El resultado del tarro persistió al guardar y reabrir. Las llamadas directas prueban la lógica del tarro y la resolución de la guía. La estufa, transferencia automática, el circuito de sopa y ambos cortadores siguen pendientes como montajes físicos. [Fermentación inicial](E:/Dev/aqm-create-audit-1b2/functional-fermentation/audit/create-17/fermentation.json) · [Reapertura](E:/Dev/aqm-create-audit-1b2/functional-fermentation/audit/reopen-17/fermentation.json)
