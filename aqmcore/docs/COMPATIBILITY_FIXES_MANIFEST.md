# AQM · Manifiesto de compatibilidad 1B.2

## Correcciones preparadas y alcance

| Recurso | Causa y corrección ensayada |
| --- | --- |
| `kubejs/data/forge/tags/items/fruits/gearo_berry.json` | Vintage Delight aporta un hijo requerido inexistente. Añadir `vintagedelight:gearo_berry` con `replace:false`. |
| `kubejs/data/forge/tags/items/protein/peanut.json` | Vintage Delight aporta un hijo requerido inexistente. Añadir `vintagedelight:peanut` con `replace:false`. |
| `kubejs/data/forge/tags/items/buckets/sulfuric_acid.json` | TFMG distribuye un JSON de cero bytes. Ensayo aditivo con `tfmg:sulfuric_acid_bucket`. TagLoader puede leer también el recurso inferior, por lo que la membresía y la desaparición del error se validan por separado. |
| `kubejs/assets/vintagedelight/models/item/vinegar_jar.json` | Añadir el modelo de inventario con el patrón de tarro original y su textura `vintagedelight:item/vinegar_jar`. Los estados y modelos colocados ya existen. |
| `config/sound_physics_remastered/sound_rates.properties` | Quitar solo `create_sa:cogs_sound`, `create_sa:steam_noise`, `create_radar:rwr.in_range` y `create_radar:rwr.lock`. Se conservan el resto de propiedades y el puente opcional condicionado de Cold Sweat. |

## Pendientes

- **Recetas generadas.** `RecipeManagerMixin.delightfulcreators$injectFallbacks` aplica `CookingPotFallbackRecipes.withFallbacks` mediante `@ModifyVariable` en `HEAD` de `RecipeManager.apply`. La sopa proviene de Alex’s Mobs Delight y su entrada de compatibilidad `miners_delight:cave_carrot` no existe en el perfil. La shakshouka deriva de compatibilidad Veggies Delight/Vintage Delight y falla por su ítem de transición vacío. La configuración nativa revisada solo controla el procesamiento del cortador en cuenca. Un filtro tardío de recetas por KubeJS no acredita que desaparezca el fallo de generación. Conservación de ambos proveedores y validación de un filtro temprano quedan pendientes.
- **Arroz cocido, problema visual.** El JAR incluye texturas de fluido y modelo de cubo. Los niveles 0 a 15 carecen de una definición de bloque válida. La textura animada por sí sola no define cómo debe representarse cada estado. Se conserva como pendiente.
- **Moldes TFMG, problema visual.** Los estados `block_mold` y `mold_base` carecen de los modelos solicitados. La textura de ítem del molde no permite reconstruir la geometría. No se encontró un arreglo visual acreditado para 1.0.2f Forge 1.20.1. El parche público hallado para colada aborda lógica de fluido de otra versión. [TFMG Casting Fluid Fix](https://www.curseforge.com/minecraft/mc-mods/tfmg-casting-fluid-fix)
- **Otras referencias.** Los textos de Apotheosis, orden de JEI y listado de Zombie Awareness se documentan. Las integraciones internas de otros JAR se preservan. La configuración de criaturas queda fuera del alcance.


## Resultado de la validación

Aprobados e instalados los dos hijos de Vintage, el modelo de inventario de vinagre y las cuatro bajas de Sound Physics. Los tags padres pasaron de cero a 43 frutas y una proteína en los tres lotes. Los nuevos tags usan `replace:false`. El modelo reutiliza la textura de vinagre del JAR. Se comprobó sin el error de horneado y sin cambiar los modelos originales de los estados colocados.

Ácido en reserva. El ensayo aditivo incorporó el cubo a la etiqueta pero no impidió que Minecraft leyera el JSON vacío del JAR original. Queda pendiente encontrar una capa prioritaria con filtrado de esa ruta concreta y activación automática. No se aplicó un reemplazo del tag a producción. [Instalación y reversión](CREATE_STAGE_1B2_INSTALL.md)


## Advertencias residuales por tipo

| Tipo | Hallazgo |
| --- | --- |
| Crítico | No se observó uno nuevo en la selección final aislada. |
| Fallo funcional de datos | TFMG todavía distribuye inválida la etiqueta del cubo de ácido. Delightful Creators genera dos secuencias cuyos recursos no se resuelven. |
| Incompatibilidad parcial | Croptopia and Create afecta recetas de fritura y el conjunto de secuencias generadas de Delightful Creators en su copia experimental. |
| Problema visual | Arroz fluido de Delightful Creators y dos parciales de molde de TFMG continúan sin sus modelos resueltos. |
| Advertencia opcional | Heat JS conserva los avisos de categorías JEI cuando Metallurgy está ausente. Reggadium e Immersive Portals conservan rutas antiguas de render documentadas. |
| Pendiente de reproducción | Editor de Connected, operación de Copycats+ en contraptions, Mechanical Cutter, tabla de Slice & Dice y circuito alimentario completo. |
