# Carencias y decisiones de progresión

- **Reutilizar.** Cuchillos Farmer’s Delight, lanzas de Vanilla Backport, equipo de cobre existente y Create cinético. Verificar activación y recetas en el registro actual. Elegir entre equipamiento de cobre y reinterpretación de cota de malla.
- **Diseño con KubeJS.** Dos garrotes, recetas, tags y perfiles. Retirar espadas de madera y piedra de obtención solo tras revisar comercio, loot y equipo de criaturas. Tratar la ampliación a tijeras como prueba independiente.
- **Diseño por aprobar.** Requisitos de diamante y netherita, lugar del acero, umbral de logística automática, alcance de defensas y acceso a armas de pedernal antes o después del primer hierro. Diferenciar accesorios térmicos y armadura antes de excluir cuero de la progresión.
- **Guía y diario.** Patchouli entrega el libro mediante un flag KubeJS persistente. GuideME puede servir como consulta técnica. El diario del superviviente de siete días seguirá siendo una obra narrativa. Verificar entrega única, muerte, reconexión e inventario lleno antes de su diseño final.

## Punto exacto para retomar

La copia histórica `%TEMP%/aqm-progression-audit-20261127` conserva RecipeManager y combate; la exportación de items e ingredientes falló con adaptadores Rhino. La última ejecución de aquella copia rechazó la clase StandardCharsets en el filtro de KubeJS. Probar la sobrecarga de IOUtils con String y los selectores de método explícitos, o un exportador mínimo en la copia. La carpeta `%TEMP%/aqm-integral-audit` conserva metadatos, recursos, bytecode y documentos. Cuando el cliente principal esté cerrado, capturar Forge ModList, RecipeManager, registro y tags, loot prioritario y ofertas. Comparar composición y packs, resolver namespaces y completar celdas, sin reemplazar evidencia histórica por estimaciones. No se midió combate, ni se certificó estabilidad o spawn.


La captura aislada actual guardó registry.json y combat.json en %TEMP%/aqm-effective-20261127/audit. Contiene 15.593 IDs de recetas y 152 armas, pero conserva errores de acceso Rhino en ítems, ingredientes y streams. Un nuevo exportador debe usar llamadas compatibles con mappings runtime o una sonda Java aislada para completar los campos. No reemplazar los CSV por esta captura incompleta.

AQM Inspector sustituyó con éxito la parte de Rhino que extrae RecipeManager, ítems, atributos por ranura y recursos de loot. Las salidas están en %TEMP%/aqm-effective-20261127/audit/inspector. Quedan estructuras serializadas y NBT, comercio, entidades vivas y atributos, reglas de spawn, modifiers globales, simulación por semilla y reconciliación de inventarios. El proceso de muestra usa mundo plano, por lo que los recursos prioritarios y tipos registrados no prueban generación ni oferta al jugar.
