# AQM · Evaluación de los candidatos finales de Create

Los artefactos se obtuvieron desde la CDN de CurseForge y se abrieron en lectura para confirmar descriptor, loader y contenido antes de probarlos. El corte de producción continúa en 223 JAR.

| Artefacto | SHA-256 | Dependencias declaradas |
| --- | --- | --- |
| Croptopia and Create 2.3.0, Forge 1.20.1, archivo 8440345 | `F2E8D944EB6D2A9114B0F9C261C82A451F8F9FB51D73E581513D361B0A968E2D` | Forge loader ≥47, Minecraft exacto 1.20.1, Create y Croptopia sin límite de versión útil. |
| Create Metallurgy 1.0.1, Forge 1.20.1, archivo 7890813 | `1F0507F5C42E3C19A4D331BE86EADA7BA5264D39922969769ED9B11D09100258` | Forge ≥47, Minecraft [1.20,1.21), Create [6.0.8,6.1.0). El archivo incluye las clases JEI requeridas por Heat JS. |

[Croptopia and Create 8440345](https://www.curseforge.com/minecraft/mc-mods/croptopia-and-create/files/8440345) · [Metallurgy 7890813](https://www.curseforge.com/minecraft/mc-mods/create-metallurgy/files/7890813) · [Artefactos y datos](E:/Dev/aqm-create-audit-1b2/candidates)

## Croptopia and Create

268 archivos JSON de recetas, 188 de mezclado, 24 secuencias, 21 despliegues, 16 llenados, 8 compactados, 6 prensados, 2 moliendas y 2 cortes. La automatización directa de Croptopia es su diferencia. Prensa café (250 mB) y aceite de oliva (125 mB), muele `croptopia:flourable` a harina, y tiene rutas para chile, masa, cerdo y canela. Los fluidos `croptopiaandcreate:coffee` y `croptopiaandcreate:olive_oil` precisan cotejo con las bebidas y aceites existentes. El archivo anuncia el catálogo de Croptopia salvo semillas y árboles. La cobertura efectiva debe medirse por recetas cargadas y entradas resolubles.

Comparte estaciones con Central Kitchen y Delightful Creators, corte con Slice & Dice, y catálogo de bebidas con Winery y Croptopia. En AQM tendría sentido por cultivos que pasan de una preparación manual a una línea física. Cotejar retornos de envases y coste de molienda. El archivo no contiene recursos de worldgen en la inspección.

## Create Metallurgy

El JAR contiene 587 JSON de receta. Incluye 230 de fundición, 44 de fundición por lote, 111 de colada en mesa, 26 de colada en cuenca, 70 de molienda y 10 de aleación. Añade wolframita, tungsteno, metales fundidos y acero del vacío. Una aleación de ejemplo consume perla y 90 mB de netherita fundida para 90 mB de acero del vacío con supercalor. Los crisoles, moldes y cucharones abren una línea de fundición y transporte físico. TFMG sigue especializado en petróleo, química y metalurgia pesada. Existe solapamiento de colada y refinado que justifica medir el coste de las rutas antes de adoptar.

Incluye las clases JEI `FoundryBasinCategory`, `AlloyingCategory` y `MeltingCategory`. La compatibilidad funcional Heat JS exige comprobar tanto la ausencia de advertencias de objetivo como las categorías resultantes. Se identificó un modificador Forge que añade wolframita a biomas Nether en la etapa `underground_ores`, con tamaño de veta 9 y siete intentos en un rango de 0 a 60 sobre el fondo. Constituye un cambio de generación al instalarlo. Conservar la decisión de minerales hasta una autorización independiente.

Los ciclos de trituración, fundición de chatarra, recast y retorno de moldes requieren un balance de unidades metálicas, retornos y consumos antes de aceptar la equivalencia con TFMG.


## Resultado efectivo de Croptopia and Create

Arrancó con Create 6.0.8. Generó, guardó y reabrió un mundo. Registró 244 recetas del candidato, incluidas molienda de harina, café prensado y aceite de oliva prensado. Varias clases de procesos siguen ampliando el valor agrícola incluso con los errores detectados. Siete recetas de fritura registraron `Invalid empty fluid 'croptopiaandcreate:olive'`. El prensado usa `croptopiaandcreate:olive_oil`. Aros de cebolla y patatas fritas no aparecieron en el registro efectivo. Frente al mismo perfil de referencia, desaparecieron 13 recetas generadas de Delightful Creators. El cotejo identifica las 13 recetas, sin establecer todavía qué rama del generador tomó la decisión. No se ensayó el rendimiento de las máquinas.

**Recomendación: conservar en reserva.** Aporta una ampliación real, pero esta rama requiere corregir la referencia de aceite y revisar la pérdida de secuencias antes de aprobar su instalación. Como no superó el criterio individual de compatibilidad, la prueba conjunta no es un requisito cumplido por ambos. [Registro](E:/Dev/aqm-create-audit-1b2/candidate-cac/audit/reopen-17/installation.json) · [Diferencia de Delightful Creators](E:/Dev/aqm-create-audit-1b2/candidates/cac-delightfulcreators-delta.csv)


## Resultado efectivo de Create Metallurgy

Con Create 6.0.8 y TFMG cargados, el inspector registró 373 recetas de Metallurgy y 627 de TFMG. Registró fundición y colada de lingotes y aleaciones como bronce, netherita y acero del vacío. El Overworld de prueba conservó exactamente los 150 conjuntos del corte de referencia. No aparecieron los tres avisos de objetivo JEI de Heat JS y su `HeatManager` inicializó. La prueba no acredita el comportamiento de todas las categorías en pantalla ni una línea de fundición montada.

El circuito estático de cobre es 1 lingote → 90 mB → 1 lingote, con 40 ticks de fundición y 60 ticks de colada, además de calor y molde. Este ejemplo no muestra ganancia de metal. No se certificaron todos los retornos de chatarra o los cruces de tags con TFMG. El modificador de wolframita en Nether es una diferencia de generación declarada aunque el registro Overworld de estructuras siga idéntico. La generación física de esa veta queda pendiente.

**Recomendación: conservar en reserva.** Puede coexistir por función con TFMG y coexistió al cargar datos, pero una adopción debe justificar metal fundido a escala, moldes y aleaciones frente a la duplicación de colada. Aprobar por separado la generación de wolframita y revisar conversiones, retornos y costes antes de incorporarlo. [Registro en ejecución](E:/Dev/aqm-create-audit-1b2/candidate-metallurgy/audit/create-17/installation.json) · [Comparación de estructuras](E:/Dev/aqm-create-audit-1b2/final-structure-comparison.csv)


La copia individual de Metallurgy guardó y reabrió correctamente. Ambos lotes de cada candidato conservaron el registro exacto de 150 conjuntos. La coexistencia de ambos candidatos no se ensayó tras los fallos de datos y la pérdida de secuencias en Croptopia and Create. [Reapertura de Metallurgy](E:/Dev/aqm-create-audit-1b2/candidate-metallurgy/audit/reopen-17/installation.json)
