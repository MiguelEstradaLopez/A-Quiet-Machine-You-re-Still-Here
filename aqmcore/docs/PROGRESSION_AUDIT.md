# Auditoría de progresión industrial y armamento

Corte 27 de noviembre de 2026. Minecraft 1.20.1, Forge 47.4.10. Se analizó la composición actual sin solapar una segunda JVM con el cliente principal.

| Evidencia | Alcance |
|---|---|
| RecipeManager histórico | 14.315 IDs, serializadores y salidas cuando la API las ofrecía. Hubo errores Rhino al extraer ingredientes, atributos y recursos. |
| GunItem y Better Combat históricos | 179 armas y 99 perfiles. 27 armas corresponden al addon CNC desactivado. Las otras 152 quedan por reconciliar en runtime. |
| Log actual de KubeJS | 15.007 recetas al iniciar procesamiento. Después registró 1 añadida, 2 retiradas y 8 fallos. Estos contadores no determinan el total final. |
| CSV reconciliados | 17.410 filas de recetas y sus proveedores, 2.094 candidatos de equipo, 761 de armas/munición/herramientas con uso en combate, 1.993 de materiales. Incluyen recursos estáticos e históricos. |

[Recetas y proveedores](INDUSTRIAL_RECIPES.csv) conserva JSON y salida/cantidad histórica cuando coincide proveedor. El mismo ID puede aparecer en múltiples JARs. Las condiciones Forge, sustituciones por tags y sobrescrituras pueden cambiar la disponibilidad. [Armamento](WEAPON_INVENTORY.csv), [equipo](EQUIPMENT_INVENTORY.csv) y [materiales](MATERIALS_INVENTORY.csv) muestran el dato y su procedencia. Un campo vacío indica evidencia insuficiente. Las referencias de loot y comercio son estáticas, e incluyen usos que deben interpretarse según su campo y tabla. Faltan ofertas registradas por código, pesos efectivos, cadenas de loot anidadas y bloques preinstalados.

## Scorched Guns y rutas alternativas

El banco empaquetado acepta hierro/ hierro tratado, pedernal y tablones. El plano antiguo usa pedernal y papel y el cañón de piedra consume tres piedras. Las recetas de banco de pistola, mosquete y trabuco requieren plano antiguo y componentes de piedra y madera. Hay equivalentes de crafteo mecánico que prescinden del plano pero necesitan crafters de latón. El repetidor añade unidad de disparo y piezas, y su ruta mecánica omite el cargador exigido en el banco. Si se aprueba introducir el pedernal entre II y III, el banco actual exige disponer de hierro, aunque sea saqueado. Comprobar ambas rutas, loot, comercio y coste de munición.

| Arma | Daño nominal | Caída |
|---|---:|---|
| Pistola de pedernal | 10 | 12–30 bloques |
| Mosquete | 12 | 28–65 bloques |
| Trabuco | 17,5 en la definición | 6–18 bloques, 25 proyectiles en JSON |

El daño nominal, número de proyectiles, recarga y headshot no determinan DPS sin medir la aplicación. Las recetas empaquetadas de pólvora y bola y de perdigones producen 6 y 4, respectivamente, a partir de pólvora, dos guijarros y papel o palo. La pólvora primitiva usa guano, carbón vegetal y guijarros. Las variantes mezcladas de Create rinden 8 o 12 según el reactivo y las condiciones. Las tablas de dungeon y mina de Scorched Guns contienen rutas de saqueo de armas o planos. Los manejadores de comercio empaquetados referencian piezas, caja de munición de rifle, cañón y empuñadura. Verificar precios y niveles. Apotheosis agrega equipo de jefes, afijos y comercios. Separar ese equipo de los atributos base.

## Incorporaciones y rutas industriales

| Mod | JSON de recetas | Dependencia o posible salto |
|---|---:|---|
| Tom’s Simple Storage | 20 | Conector con diamante, perla, comparador, cofres y tablones. Terminal de fabricación con cuatro diamantes, cuatro mesas y terminal base. Terminal superior inalámbrico con plantilla y netherita. Medir acceso remoto y extracción automática antes de fijar etapa. |
| Create Enchantment Industry | 27 | Desencantador con carcasa de cobre y lija, impresora con carcasa, alga seca y placa de hierro. Rastrear fluidos de experiencia y almacenamiento. Puede adelantar acceso a recursos de encantamiento. |
| SecurityCraft | 778 | Separar materiales reforzados, sensores, control de acceso y defensa de las variantes cosméticas. Revisar resistencia y contramedidas de mobs y loot de bloques. |
| Sophisticated Backpacks/Core | 84 + 4 | Verificar rango, filtros, apilado, alimentación, automatización, anidación y botín de mochilas. |
| Carry On | 0 en su namespace | La interacción con contenedores o block entities cargados puede sustituir inversión logística. Requiere pruebas de límites y listas. |
| Create Copycats+ | 68 | Límite entre ahorro cosmético y soluciones de contraption. Comparar coste/capacidad de cada forma con Create. |
| Handcrafted | 285 | Identificar muebles con inventario o interacción y separar de decoración. Comparar madera y otros tags alternativos. |
| GuideME | 0 en su namespace | Manual técnico navegable como complemento. La guía actual es un libro Patchouli y el diario narrativo se diseña aparte. |

Create sigue siendo el tronco. Connected, Encased y Transmission amplían transmisión y carcasas; Steam ’n’ Rails, Deco, Interiors y Bells & Whistles, logística ferroviaria y construcción. Crafts & Additions, New Age, TFMG y Diesel Generators se solapan en energía, cinética y combustibles. Liquid Fuel, Automated Blaze Cakes, Heat JS y Enchantment Industry hacen relevantes las fuentes alternativas de calor y fluidos. Radar, Waterline, SNT, Winery, Slice & Dice y Oxidized abren automatización y transformaciones específicas. Stuff & Additions y Backpack Compat se auditan por dispositivos portátiles y almacenamiento. Create Big Cannons es rama pesada separada. Las estructuras Easy, Rustic y Arise pueden entregar instalaciones desmontables. Antes de balancear, revisar independencia y rendimientos por consumo de mineral, combustible, calor, estrés y tiempo.

KubeJS actual señaló `scguns:create/mechanical_crafting/jr_wristbreaker` por C no usada y `create_snt:smashing/apple_syrup` por fluido inválido. La receta histórica dinámica de Atlas está marcada. El ReferenceError del cooldown de Dreamshift es un hecho separado. Consultar [estabilidad](GAMEPLAY_TEST_002_STABILITY.md) y [dependencias](TECHNOLOGY_DEPENDENCIES.md).

## Cobre y propuestas

Caverns & Chasms empaqueta recetas de espada, pico y pechera de cobre. Vanilla Backport aporta nombres y tags, perfiles históricos para `minecraft:copper_sword` y lanzas como `minecraft:wooden_spear` e `minecraft:iron_spear`. Falta confirmar recetas efectivas para varios IDs. Reutilizar uno de los proveedores antes de instalar otro. Copper Age Equipment Backport y Copper Tools & Armor Backport publican versiones Forge 1.20.1; su coexistencia exacta con los dos proveedores y Better Combat queda sin verificar. Copper Age Backport declara IDs vanilla, con posible colisión. [Copper Age Equipment Backport](https://www.curseforge.com/minecraft/mc-mods/copper-age-equipment-backport) · [Copper Tools & Armor Backport](https://www.curseforge.com/minecraft/mc-mods/copper-tools-armor-backport) · [Copper Age Backport](https://www.curseforge.com/minecraft/mc-mods/copper-age-backport)

KubeJS puede registrar dos garrotes y aplicar recetas, tags y perfiles. Los cuchillos de Farmer’s Delight ya cubren la tabla de corte. Los tags bastan para consumidores declarativos; que un cuchillo equivalga a tijeras requiere comprobar ToolActions y comportamiento de drops por bloque/entidad. [Registro KubeJS](https://kubejs.com/wiki/tutorials/item-registry) · [Recetas KubeJS](https://kubejs.com/wiki/tutorials/recipes/) · [Better Combat](https://github.com/ZsoltMolnarrr/BetterCombat)


La captura Java de AQM Inspector aporta [recetas efectivas](EFFECTIVE_RECIPES_INSPECTOR.csv) e [ítems candidatos con atributos base](EFFECTIVE_EQUIPMENT_INSPECTOR.csv). La clasificación por nombre sigue siendo preliminar y el inventario histórico conserva perfiles y referencias estáticas. El inspector no capturó ofertas ni modificadores globales de loot. Ver [verificación](VERIFICATION.md).
