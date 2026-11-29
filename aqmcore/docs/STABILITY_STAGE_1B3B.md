# Fase 1B.3.B · Investigación inicial

## TFMG

El `latest.log` de la instancia registra `ClassCastException` desde `EntityHitResult` a `BlockHitResult` en `GoggleOverlayRenderer.handler...tfmg`. La inspección con javap del JAR instalado `tfmg-1.0.2f.jar` confirma que `com.drmangotea.tfmg.mixin.GoggleOverlayRendererMixin.renderOverlay` obtiene el resultado de apuntado y ejecuta `checkcast BlockHitResult` antes de las comprobaciones de gafas o multímetro. La traza pasa por el overlay de Forge durante el renderizado. El método también genera información de entidades eléctricas con el multímetro. El incidente de upstream documenta una condición semejante y una comprobación de tipo en otra rama: https://github.com/DrMango14/Create-The_Factory_Must_Grow/issues/207.

Pendiente comprobar condiciones completas, configuración, corrección oficial para esta versión, mecanismo de parche y pruebas funcionales. El recuento de 2.094 corresponde a coincidencias de línea en el log, no necesariamente a causas distintas.

## Serene Better Winter

El crash anterior identifica `LeafHiderBakedModel`, `CustomRenderedItemModel` y `create_new_age:basic_energiser`. La configuración de cliente contiene `general.enabled` para el efecto estacional y no presenta una exclusión individual visible. Está pendiente localizar la selección y envoltura de modelos, investigar solución oficial y verificar las estaciones y los renderizados. La versión en producción permanece desactivada.

## Entorno y límites

`E:\Dev` ya no existe y E: dispone de 82.773.872.640 bytes libres. El perfil `D:\Dev\aqm-create-audit-1b2\functional-casting` contiene 224 JAR frente a 239 en producción, por lo que necesita reconciliación antes de reutilizarse como perfil experimental. No se ha creado un perfil en SSD, modificado AQM Core ni iniciado Minecraft. No hay parche ni resultado funcional. Continúan pendientes la reproducción, desarrollo si procede, validación, instalación propuesta y reversión.
