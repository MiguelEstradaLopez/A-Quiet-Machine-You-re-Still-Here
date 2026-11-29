# AQM · Propuesta de consolidación industrial

**Para revisión.** Mantener Minecraft 1.20.1, Forge 47.4.10 y Create 6.0.8. El objetivo es que las fábricas requieran fuerza motriz, transmisión, máquinas, insumos y logística construida. Las decisiones individuales y dependencias de la composición vigente están en el [inventario](CREATE_ADDON_INVENTORY.csv).

## Composición objetivo

| Función | Selección propuesta | Papel en AQM |
| --- | --- | --- |
| Energía mecánica y control | Create, Picky Wheels y Connected. Encased y Transmission complementan. | Ruedas y motores alimentan líneas físicas. Acoplamientos, engranajes y recorridos siguen siendo decisiones de construcción. Mantener 512 fuentes, radio 64 y fallback hidráulico apagado. |
| Electrificación | Crafts & Additions como puente cinético-eléctrico, TFMG como plataforma industrial pesada. | La electricidad conecta instalaciones y máquinas. Comparar pérdidas, potencia y coste antes de decidir escalones. |
| Metalurgia y combustibles | TFMG para petróleo, química y metalurgia pesada. Diesel Generators para motores mecánicos alimentados por combustible si aportan una función diferenciada. | Dar a cada combustible un uso y coste operativo medible. Mantener Liquid Fuel y Automated Blaze Cakes provisionalmente hasta comparar calor, disponibilidad de insumos y ciclos de retorno. |
| Logística | Steam ‘n’ Rails, Create base y Tom’s Simple Storage. | Ferrocarril para distancias y lotes. Cintas y brazos para líneas de producción. Tom’s para almacenes físicos de cofres, red y terminal, según aprobación. |
| Infraestructura y estética | Create Deco, Copycats+, Interiors, Bells & Whistles, Encased y Oxidized. | Acabados, pasarelas, carcasas, cobre, talleres y dependencias ferroviarias. Evaluar variantes por función y aspecto. |
| Automatización especializada | KubeJS Create, Enchantment Industry, Slice & Dice, Winery, Create Cold Sweat y Fuel & Water Information. | Puentes de integración, fabricación especializada y diagnóstico. Mantener Cold Sweat como autoridad térmica. |
| Satélites y generación | Big Cannons, Radar y Waterline bajo comprobación, Scorched Guns con sus integraciones, y estructuras Arise/Easy/Rustic bajo Structurify. | Ramas separadas de progreso. Las estructuras siguen bajo los parámetros aprobados. |

## Cambios sujetos a aprobación y pruebas

| Candidato | Propuesta individual | Condición de aceptación |
| --- | --- | --- |
| Create: New Age | Retirada candidata del núcleo mínimo. Su generación y motores se solapan con Crafts & Additions y TFMG. | Inventariar bloques, recetas, dependientes y montajes únicos. Verificar sustitución de cada circuito y una ruta de migración antes de plantear producción. |
| Create Stuff ‘N Additions | Retirada candidata del núcleo por el acceso portátil a movilidad y herramientas y porque su función principal queda fuera de la fabricación física. | Comprobar dependientes y IDs en uso. Si el propietario quiere conservar sus dispositivos, mantenerlo con una prueba individual del fallo de mano secundaria. |
| CreateStuffAdditionsFix | Retirada conjunta si sale Stuff ‘N Additions. Sustitución si se conserva Stuff y se reproduce el fallo. | Exigir un arreglo que aplique la inyección y preserve el NBT y apilado en el escenario real de lanzamiento y recogida. La publicación 0.0.0.1 es la ya instalada. |
| SNT | Retirada candidata por la cadena de jarabes incompleta y por disponer de procesamiento alimentario industrial con Slice & Dice. | Validar los productos que se perderían. Mantenerlo si una compilación Forge compatible restaura jarabes y recetas de interés y la panadería justifica su sitio. |
| Create Liquid Fuel | Redundancia provisional. Probar una composición que prescinda de este proveedor solo si TFMG, Diesel y el calor de Create mantienen los usos necesarios. | Medir un mismo ciclo de caldera y proceso térmico, incluyendo la procedencia del combustible y las etiquetas. |
| Radar y Waterline | Sustituir Radar solo cuando exista un archivo Forge 1.20.1 corregido o un arreglo independiente aprobado. Mantener Waterline mientras el par funcione. | Validar las dos etiquetas, Network Filterer, filtros terrestres y detección acuática. Una caída a Create 5 rompería el objetivo de la composición. |
| Reggadium | Sustituir o prescindir de su optimización únicamente si se reproduce una regresión de render, caché o estabilidad. | Comparar una contraption con shader y salida del mundo. Medir por separado CreateBetterFPS. Las referencias antiguas solas dejan abierto el resultado. |
| Create Metallurgy | **Sin incorporación inmediata.** La versión 1.0.1 documenta Create 6.0.8 y soporte Heat JS. Es candidata si TFMG deja un hueco de fundición física, aleaciones o transporte de metal fundido. | Comparar una línea equivalente con TFMG, cotejar los tres objetivos JEI y evaluar minerales y retornos en la fase de progresión antes de adoptar. |

Fuentes de las alternativas. [CreateStuffAdditions Fix](https://www.curseforge.com/minecraft/mc-mods/createstuffadditions-fix/files/5278566) · [Create Metallurgy 1.0.1](https://www.curseforge.com/minecraft/mc-mods/create-metallurgy/files/7890813) · [Radar Forge 1.20.1](https://www.curseforge.com/minecraft/mc-mods/create-radars/files/all?version=1.20.1)

## Hipótesis de progresión por validar

- **Combustible y energía.** Comparar combustible por unidad de trabajo con el mismo estrés y tiempo. Revisar si una conversión motor–alternador–motor cierra un ciclo sin insumos. Separar supercalor de fuentes térmicas ordinarias.
- **Procesamiento.** Revisar el balance de masa en reciclaje de losas, escaleras y paredes, trituración, refinado y retorno de subproductos. Cotejar experiencia, automatización de comida y encantamientos con una demanda real de insumos.
- **Logística.** Mantener distancia, mantenimiento de vía y capacidad de almacenamiento física. La interoperabilidad con mochilas debe preservar el coste del transporte y la capacidad finita del almacén.
- **Exploración.** Comprobar si Arise, Easy o Rustic entregan una fábrica desmontable que salta etapas. Cualquier cambio futuro debe conservar el registro aprobado o justificar y volver a comprobar sus efectos.

La aprobación solicitada cubre la composición objetivo y el orden de comprobación. La retirada, sustitución o incorporación de cualquier JAR exige autorización posterior. Las recetas, los mundos y la configuración principal quedaron fuera de esta auditoría. [Informe técnico](CREATE_ECOSYSTEM_AUDIT.md)


## Decisión refinada tras la validación incremental

**Conservar New Age 1.2.0.** La decisión sustituye la candidatura de retirada de la propuesta anterior. New Age añade una etapa diferenciada si se reserva a magnetismo, generación por bobinas e infraestructura térmica avanzada. Su cadena escala desde imanes de redstone a variantes laminadas y de netherita, con magnetita procesada. Tiene conectores, motores de varios niveles y extensiones, placas solares térmicas, reactores, combustible y ventilación de calor. El descriptor fija Create 6.0.8 hasta 6.1.0 excluido e incluye ESL 1.1.3 en el JAR. [Publicación Forge 1.20.1](https://www.curseforge.com/minecraft/mc-mods/create-new-age/files/8215201) · [Recetas instaladas](E:/Dev/aqm-create-audit-1b2/food-recipes-static.csv)

| Sistema | Papel propuesto |
| --- | --- |
| Crafts & Additions | Puente cotidiano entre cinética y electricidad mediante alternador, motor y conectores. |
| TFMG | Petróleo, refinado, metalurgia pesada y red de instalaciones industriales. |
| New Age | Generación equipada con bobinas y estructuras magnéticas, aprovechamiento solar térmico y etapa avanzada de reactor y gestión térmica. |
| Diesel Generators | Generación autónoma alimentada por combustible con motores mecánicos y logística propia. |

La generación eléctrica, los conectores y los motores se solapan. Para mantener una etapa diferenciada, medir qué redes intercambian energía, cuánto estrés consume cada ciclo y qué rendimiento producen los conversores. Las placas solares son térmicas. La comparación no presupone que los sistemas de calor puedan conectarse. El reactor se reserva como objetivo avanzado. Conservar New Age provisionalmente bajo esos límites hasta validar rendimiento y progresión en la fase correspondiente.

Conservar Create, Picky Wheels, Tom’s Simple Storage, TFMG, Crafts & Additions, Diesel Generators, Connected, Copycats+ y Steam ‘n’ Rails. Mantener provisionalmente Liquid Fuel, Heat JS, Reggadium y CreateBetterFPS. Metallurgy sigue fuera. Las retiradas del propietario quedan registradas en el inventario. Radar y Waterline pueden reconsiderarse para reconquista. [Propuesta alimentaria](FOOD_CONSOLIDATION_PROPOSAL.md)


## Composición adoptada para 1B.2

Se mantienen Create, Picky Wheels, TFMG, Crafts & Additions, Diesel Generators, New Age, Connected, Copycats+, Steam ‘n’ Rails y Tom’s Simple Storage. Se conservan provisionalmente Liquid Fuel, Heat JS, Reggadium, CreateBetterFPS y Automated Blaze Cakes. El equilibrio de redes, rendimiento y coste queda para progresión. Los candidatos evaluados permanecen fuera de producción. [Resultados](CREATE_FINAL_CANDIDATES_EVALUATION.md)
