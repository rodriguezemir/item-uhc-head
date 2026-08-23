# Referencia de configuracion

## `config.yml`

| Ruta | Valor por defecto | Uso |
| --- | --- | --- |
| `permissions.give` | `uhcheads.give.head` | Permiso para entregar |
| `permissions.reload` | `uhcheads.reload` | Permiso para recargar |
| `commands.description` | `Comandos de UHC Heads` | Texto de ayuda del comando |
| `item.material` | `HONEY_BOTTLE` | Material del item |
| `item.item-model` | `minecraft:item/player_head` | Modelo visible |
| `item.consume-sound` | `minecraft:entity.generic.eat` | Sonido de consumo |
| `item.cooldown-seconds` | `10` | Duracion del cooldown |
| `effects.regeneration.duration-seconds` | `5` | Duracion de regeneracion |
| `effects.regeneration.level` | `3` | Nivel de regeneracion |
| `effects.absorption.duration-seconds` | `120` | Duracion de absorcion |
| `effects.absorption.level` | `1` | Nivel de absorcion |

Los niveles son humanos: `level: 3` produce Regeneration III, no amplifier 3.
Las duraciones se expresan en segundos.

## `messagess.yml`

Las rutas actuales son:

- `no-permission`
- `give.sender`
- `give.target`
- `reload.success`

Los placeholders `<target>` y `<sender>` se insertan como texto sin volver a
interpretar sus tags. Todos los valores se deserializan con MiniMessage y
admiten gradientes.
