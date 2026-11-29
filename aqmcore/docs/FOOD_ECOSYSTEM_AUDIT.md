# AQM · Auditoría alimentaria · 1B.2

El corte tiene 223 JAR activos. Frente al corte de 224 aparecen cuatro archivos alimentarios y faltan cinco JAR. Delightful Creators ya estaba instalado según el propietario. Su aparición en la diferencia únicamente indica que el corte de comparación no lo recogía. Croptopia and Create está ausente. Croptopia Delight, Farmer’s Croptopia, Croptopia Additions y Create: Central Kitchen son archivos distintos. [Corte físico](E:/Dev/aqm-create-audit-1b2/production-jars-223-food.txt)

## Paquetes y compatibilidad

| Addon | Evidencia local y compatibilidad |
| --- | --- |
| Delightful Creators 1.1.9 | Forge 47+, MC 1.20.1, Create ≥6.0.0 y Farmer’s Delight ≥1.3.0. JEI opcional en cliente. Mixins RecipeManager y FoodPropertiesFallback. 80 JSON de receta estáticos, con generación adicional en ejecución. Procesa sopas y salsas en mezclador y spout, usa secuencias y añade Mechanical Cutter. |
| Central Kitchen 1.5.1 | Forge [47.4.10,48), MC 1.20.1, Create [6.0.8,6.1.0). End’s Delight ≥2.6.1 opcional según TOML. Carga paquetes internos para Farmer’s Delight y Farmer’s Respite. El plugin CCKMixinPlugin selecciona mixins, y sus cuatro JSON bajo recipes raíz no incluyen todas las integraciones internas. Aporta guías de cocina, estufa, llenado y compactado. |
| Central Vintage 1.2.1 | Puente de Vintage Delight. Exige Forge ≥47.4.10, MC 1.20.1, Create ≥6.0.8, Farmer’s Delight ≥1.2.11, Central Kitchen ≥1.4.3b y Vintage Delight ≥0.1.6. El único JSON de receta añade Pickling Guide. Los mixins requeridos apuntan a bloque, entidad y render del tarro de fermentación. La guía permite automatizar las recetas existentes del tarro con el patrón de estufa de Central Kitchen. El JAR contiene dos modelos y cinco texturas. La fermentación automática completa sigue pendiente. |
| Vintage Delight 0.1.6 | Forge ≥47 y Farmer’s Delight ≥1.2.4 obligatorios. El descriptor no exige Create y el JAR incluye dos recetas Create de corte y 24 JSON de fermentación. Sus mixins KeepLushGrass afectan árboles. Aporta semillas, pepino, cacahuete, avena, quesos y encurtidos. |
| Croptopia and Create | Ausente. Existe publicación Forge 1.20.1 de la rama 2.3.0. Su aceptación para Create 6.0.8 requiere comprobar ese archivo y sus dependencias en una copia. |

[Delightful Creators 1.1.9](https://www.curseforge.com/minecraft/mc-mods/delightful-creators-forge/files/8530749) · [Central Kitchen 1.5.1 para 6.0.8](https://www.curseforge.com/minecraft/mc-mods/create-central-kitchen/files/8760859) · [Central Vintage](https://www.curseforge.com/minecraft/mc-mods/central-vintage/files/all) · [Vintage Delight 0.1.6](https://www.curseforge.com/minecraft/mc-mods/vintage-delight/files/5847856) · [Croptopia and Create](https://www.curseforge.com/minecraft/mc-mods/croptopia-and-create/files/all?version=1.20.1) · [Descriptores y mixins](E:/Dev/aqm-create-audit-1b2/food-descriptors.txt)

## Ingredientes y circuitos

| Familia | Hallazgo y efecto |
| --- | --- |
| Cultivos y semillas | Col de Croptopia y Farmer’s Delight aportan a `forge:crops/cabbage`. Croptopia registra pepino, avena y cacahuete, que también tienen equivalentes en Vintage. Las semillas y las reglas de aparición deben cotejarse por ID. Croptopia usa variantes singulares y plurales en avena. La presencia de un tag compartido no asegura que todas las recetas lo usen. |
| Frutas y verduras | Croptopia y Farmer’s Delight tienen tomate y col. Vintage añade gearo berry, encurtidos y otros productos propios. Vintage invalida la aportación a `forge:fruits` por un tag hijo ausente. Cotejar frutas y bayas de cada receta por su ID o etiqueta efectiva. |
| Harinas y masas | Croptopia aporta `croptopia:flour` a `forge:flour`. En `forge:dough` coinciden masa de Croptopia, masa de trigo Farmer’s Delight y masa de avena Vintage Delight. Evaluar panes y pasteles que usen la etiqueta frente a recetas que fijan una masa concreta. |
| Aceites | Croptopia tiene cocina con aceites y TFMG/Diesel manejan fluidos industriales. Reservar aceites comestibles para sus recetas y cotejar tags de fluido antes de permitir conversiones. Farmer’s Croptopia incluye un puente condicional de aceite para Rustic Delight. |
| Leches y quesos | `forge:milks` de Croptopia agrupa botella de leche, soja y cubo vanilla. Farmer’s Croptopia añade el puente a `#forge:milk`. Comprobar cuáles convierten entre bebida vegetal, leche animal y leche fluida. Croptopia usa leche y sal para queso. Vintage incorpora cuajada, queso y fermentación propios. |
| Mermeladas y conservas | Croptopia tiene mermelada de fresa con fresas, azúcar y olla. Farmer’s Croptopia registra una vía de cocción para ese producto. Vintage emplea tarro y fermentación para encurtidos, que Central Vintage automatiza sin abrir otro catálogo. |
| Bebidas y fluidos | Croptopia y Winery ofrecen IDs distintos para zumo de manzana y uva, con tratamiento de hidratación distinto. Central Kitchen integra bebidas y Delightful Creators añade sopas/salsas fluidas. Slice & Dice ya llena chocolate caliente. No consolidar automáticamente un alimento con su fluido. |
| Ingredientes procesados | Delightful Creators puede ofrecer llenado y ensamblado para platos que ya se producen en olla. Ambos métodos pueden ser legítimos si difieren en infraestructura y rendimiento. Comparar costes, retornos de envase, cortes y extracción de líquidos para impedir ciclos de recursos. |

[Inventario de recetas y tags estáticos](E:/Dev/aqm-create-audit-1b2/food-recipes-static.csv)

## Hallazgos del arranque aislado

- **Fallo funcional de datos.** Vintage Delight declara `#forge:fruits/gearo_berry` y `#forge:protein/peanut` como hijos obligatorios. TagLoader no pudo resolverlos y rechazó las aportaciones a `forge:fruits` y `forge:protein`. Validar los ingredientes concretos antes de proponer corregir ambos tags vía datapack.
- **Incompatibilidad parcial.** El generador de recetas de Delightful Creators produjo una secuencia de sopa de ciempiés con `miners_delight:cave_carrot` ausente. También se registró un fallback de shakshouka con ítem de transición vacío. Validar los IDs finales y excluir entradas inválidas en la capa de integración o solicitar un filtro de ingredientes al autor.
- **Problemas visuales.** Falló el horneado de `delightfulcreators:cooked_rice_block` para los niveles 0 a 15 y del inventario de `vintagedelight:vinegar_jar`. Verificar representaciones en juego. Un resource pack específico puede suplir un modelo o blockstate una vez comprobados los recursos existentes.
- La inspección de modelos, texturas y mixins se limitó a los addons examinados. [Verificación funcional](CREATE_FUNCTIONAL_VERIFICATION.md)

## Supervivencia y retirada de SNT

La configuración de sed conserva 248 IDs únicos y ninguno pertenece a los cinco mods retirados. Priorizar hidratación de zumos, conservas y sopas nuevas, contrastar variantes de botella y fluido y revisar la estacionalidad de semillas Vintage. Comprobar que pepino, avena y cacahuete no se vuelvan accesibles por rutas duplicadas de drops o cosecha sin temporada. Quedan pendientes nutrición, loot, obtención de semillas, producción por lote y coste de los ciclos. Au Naturel sigue siendo la fuente de pescado con balance 1B.1. Tom’s y Sophisticated Backpacks sirven para almacén físico y transporte portátil, respectivamente.

SNT 0.6.9 fue retirado físicamente por el propietario. Se pierden el jarabe de manzana, sus circuitos de compactado/llenado, moldes de muffin, donut y tarta, y productos como cinderbread. Las nuevas líneas sustituyen mezclado, envasado, corte y preparación de alimentos. La fermentación y el envasado pasan por las cadenas de Vintage y Central Kitchen. El identificador de fluido vacío de SNT era un fallo observado en el corte anterior y desaparece con el proveedor retirado. No se halló una referencia SNT en los descriptores o datos activos revisados. Los mundos existentes quedaron fuera de la auditoría.

## Cotejo de tags efectivos

La comparación tras reabrir contó cuatro masas en `forge:dough` (Create, Croptopia, Farmer’s Delight y Vintage) y dos harinas en `forge:flour` (Create y Croptopia). `forge:milks` tuvo seis miembros, incluidas soja de Croptopia y leche de nuez de Vintage. `forge:cheeses` tuvo tres miembros. En cambio, en los tags concretos `forge:crops/cucumber`, `forge:crops/oats` y `forge:crops/peanut` solo figuró Croptopia. El puente automático entre estos cultivos no queda validado. El reactor industrial y la colada quedan fuera del cotejo de recetas alimentarias. [Captura efectiva](E:/Dev/aqm-create-audit-1b2/food-validation/audit/reopen-17/installation.json)


## Correcciones desplegadas y nueva evidencia de 1B.2

Los dos tags Vintage resolvieron `forge:fruits` y `forge:protein` en una copia previa al arreglo y en un mundo nuevo. Se aplicó el modelo de inventario de vinagre a partir de su textura original. Las dos secuencias problemáticas siguen pendientes de un filtro temprano del generador. Croptopia and Create amplió recetas de agricultura en la copia, con fallos de referencia en fritura y una reducción de 13 secuencias de Delightful Creators. [Manifiesto](COMPATIBILITY_FIXES_MANIFEST.md) · [Evaluación](CREATE_FINAL_CANDIDATES_EVALUATION.md)
