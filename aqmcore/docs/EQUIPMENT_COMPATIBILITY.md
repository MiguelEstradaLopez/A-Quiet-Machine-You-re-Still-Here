# Compatibilidad de equipamiento

| Sistema | Evidencia y prueba |
|---|---|
| Better Combat | 99 perfiles del runtime histórico con alcance, secuencia y multiplicadores. Confirmar fallback, arco y preparación de espada, lanza, hacha y cuchillo. |
| First Aid | En la configuración de partida, salud de cabeza 4 y torso 6, cálculo AVERAGE_ALL, escalado y encantamientos de armadura local. Probar daño por zona con y sin armadura. |
| Apotheosis / AttributeFix | Afijos, encantamientos y límites de atributos pueden alterar daño, salud, velocidad y defensa. Medir base y NBT final por separado. |
| Cold Sweat / Curios | Auditar aislamiento base, accesorios, cosido, slots y gracia por dimensión. Probar con protección previa y con ropa térmica independiente. |
| Farmer’s Delight | Cuchillos existentes con corte; comprobar esquila, telarañas, drops y durabilidad si se amplían usos. |
| Scorched Guns | Disparo, melee propio y perfiles de arma no usan necesariamente los atributos del ataque genérico. No inferir daño real multiplicando daño nominal por proyectiles. |
| Create y addons | Comprobar herramientas de mano, respiración, contraptions, mochila, reparaciones y efectos equipados en sus rutas propias. |

Los [candidatos de equipamiento](EQUIPMENT_INVENTORY.csv) se detectaron por recursos, recetas, tags y coincidencias históricas de registro. Aún falta extraer durabilidad, atributos base y NBT, nivel y velocidad de minado, protección, dureza, aislamiento, ranuras, compatibilidad con encantamientos, efectos, reparación y ofertas efectivas. Las referencias de loot y comercio no acreditan pesos. Las propuestas declarativas admiten recetas y tags. Un perfil explícito de Better Combat puede evitar el fallback; una acción de uso requiere verificar servidor y cliente.

