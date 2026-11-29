# Dependencias tecnológicas

Las cadenas se basan en archivos y en el RecipeManager histórico cuando se identifica el mismo recurso. La matriz es una propuesta sin plazos artificiales.

## Cadena de Create y minerales

- Andesita y pepitas de zinc o hierro → aleación → ejes y carcasa de andesita → cinética. Mezclar mejora el rendimiento de la aleación. Prensa con eje, carcasa y bloque de hierro → láminas.
- Batidor, engranaje y carcasa → mezclador. Cuenca + calor + cobre y zinc → latón. Tubo de electrones + carcasa de latón + mesa → tres crafters. Las ruedas de trituración tienen patrón mecánico 5×5. Recuperar un crafter o una rueda preinstalada elude el coste de fabricación.
- Lámina de oro + cinco secuencias de engranaje pequeño, grande y pepita de hierro → mecanismo de precisión y salidas ponderadas. Comparar su rareza con saqueo. Crafts & Additions, New Age, TFMG y Diesel ofrecen distintas conversiones de energía y costes de inversión. Mantener roles diferentes donde se solapan.
- Fundición vanilla y de mods permite metal de primera producción. El procesamiento aporta rendimientos, subproductos y automatización. Los tags compartidos pueden sustituir materiales sin intención. Las recetas bloque/lingote/pepita son reciclaje mientras no haya ganancia neta. Consultar [materiales](MATERIALS_INVENTORY.csv) y [recetas](INDUSTRIAL_RECIPES.csv) antes de ajustar.
- Zinc Create Y −63 a 70 según placed feature principal. TFMG plomo −15 a 80, níquel −63 a 20 y litio −63 a −5. New Age torio 20 a 120. C&C estaño −16 a 48, plata y oro con variantes enterradas y filtros. Scorched Guns anthralite −64 a 55, y salitre/azufre sujetos a cueva o dimensión. Rangos empaquetados, sin medición de densidad. Dar seguimiento a tags de extracción y biomas.
- Red de Tom’s Storage después del acceso a diamante/perla/comparador. Tratar Carry On, mochilas y transporte Create como alternativas con capacidades diferentes. Reservar automatización de experiencia y defensas fuertes hasta comprobar que maquinaria y coste exigen una inversión proporcionada.

## Matriz propuesta

| Etapa | Materiales | Herramientas y armadura | Armas | Requisitos |
|---|---|---|---|---|
| I · Madera | Madera y fibras | Pico y hacha básicos | Garrote de madera; hacha en emergencia | Tala, recolección y mesa. Retirar espada de madera de las rutas jugables al aprobar. |
| II · Piedra | Piedra, pedernal, carbón vegetal; cuero como insumo | Herramientas de piedra, cuchillo de pedernal; defensa física inicial por decidir | Garrote reforzado con piedra, lanza defensiva, hacha lenta en emergencia | Mesa, corte de alimentos e insumos recuperables. Retirar espada de piedra de las rutas jugables al aprobar. |
| II → III · Pedernal | Piedra, papel, primera pieza metálica | Banco, plano y cañones de piedra | Pistola, mosquete y trabuco | El banco actual pide hierro o hierro tratado. Evaluar mantener ese coste o proponer dependencia de cobre. Revisar loot, comercio y las dos rutas de fabricación. |
| III · Cobre | Cobre, zinc y andesita | Equipo existente de cobre, cinética y carcasas | Primera espada metálica, lanza defensiva, cuchillo | Fundición y Create básico. Revisar casco y cota de malla como representación de cobre. |
| IV · Hierro y latón | Hierro, cobre, zinc, oro | Prensa, láminas, mezcla caliente, soporte ferroviario y protección | Espada de hierro, lanzas, armas industrializadas | Hierro y calor; latón habilita crafters, mecanismos y automatización. |
| V · Acero y energía | Acero, combustibles, piezas de precisión | Logística sostenida y alternativas de equipo | Armas de repetición y munición industrial | Electricidad/cinética, procesos especializados y mantenimiento. |
| VI · Especialización | Diamante, netherita y aleaciones avanzadas | Propuesta de mejora de hierro por herrería, plantilla hallada y bloque de diamante; netherita posterior | Especialización y armamento pesado | Componentes raros, infraestructura y reposición. |

Los cuchillos deben favorecer rapidez, corto alcance y uso de corte. Las lanzas favorecen distancia defensiva y menor cobertura. Las hachas conservan su función de herramienta y emergencia. No introducir martillos como categoría de armamento. Revisar defensa térmica en ranuras separadas según Cold Sweat y Curios. [Compatibilidad de equipamiento](EQUIPMENT_COMPATIBILITY.md)

En una futura implementación, conservar compatibilidad de ítems ya guardados y rastrear todas las vías antes de retirar recetas o alterar loot. Un equipo saqueado puede ser una recompensa ocasional si munición, mantenimiento y sustitución todavía dependen de la industria. [Auditoría industrial](PROGRESSION_AUDIT.md)

