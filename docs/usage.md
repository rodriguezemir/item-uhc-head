# Uso de UHCHeads

## Instalacion

1. Ejecuta `./gradlew clean build`.
2. Copia `build/libs/UHCHeads.jar` al directorio `plugins/` de un servidor
   Paper 26.2.
3. Inicia el servidor una vez para generar `plugins/UHCHeads/config.yml` y
   `plugins/UHCHeads/messagess.yml`.
4. Cambia la textura de la skin en `item.profile.texture-value` y reinicia o
   ejecuta `/uhcheads reload`.

## Comandos

| Comando | Permiso | Funcion |
| --- | --- | --- |
| `/uhcheads give <jugador>` | `uhcheads.give.head` | Entrega una cabeza comestible |
| `/uhcheads reload` | `uhcheads.reload` | Recarga config.yml y messagess.yml |

Los comandos usan la Paper Lifecycle API y no necesitan una seccion `commands:`
en `plugin.yml`.

## Skin personalizada

La opcion `item.item-model` apunta por defecto a `minecraft:item/player_head`.
El perfil se construye con `item.profile.name`, `item.profile.uuid` y la
propiedad `textures`. Para una skin customizada, pega el valor base64 de la
propiedad `textures` en `item.profile.texture-value`; si tienes firma, pega
tambien `item.profile.texture-signature`.

El valor base64 suele obtenerse de un servicio de cabezas o de la propiedad
`textures` de un perfil de jugador. Si `texture-value` esta vacio, el cliente
intentara resolver el nombre configurado, que por defecto es `MHF_Question`.

## Consumo

El material es una botella de miel y conserva su comportamiento comestible.
El componente de consumo usa `minecraft:entity.generic.eat`, el sonido de
comida de la manzana dorada. Al completar el consumo se aplican los efectos
configurados y Paper activa el cooldown de 10 segundos.
