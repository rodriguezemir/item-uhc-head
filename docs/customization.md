# Personalizacion

## Identidad

- El proyecto se llama `UHCHeads` en `settings.gradle.kts`.
- El paquete Java es `dev.zvolcan.uhcheads` y la clase principal es
  `dev.zvolcan.uhcheads.UHCHeads`.
- El grupo, el nombre y la version se insertan en `plugin.yml` durante
  `processResources`.

## Skin y item

Edita `config.yml` para cambiar:

- `item.material`: material base, normalmente `HONEY_BOTTLE`.
- `item.item-model`: modelo de item que se renderiza, por defecto el modelo de
  cabeza de jugador de Minecraft.
- `item.profile.*`: nombre, UUID, valor base64 y firma de la skin.
- `item.cooldown-seconds` y `item.cooldown-group`: cooldown nativo de Paper.
- `effects.*`: duracion en segundos y nivel visible del efecto.

## Textos

Edita `messagess.yml` para cambiar mensajes. Usa tags MiniMessage, por ejemplo:

```yaml
give:
  sender: "<gradient:#f6c945:#ff8c42>Entregado a <target></gradient>"
```

No uses codigos `&`, `§` ni `ChatColor`.

## Permisos

Los permisos declarados en `plugin.yml` son `uhcheads.give.head` y
`uhcheads.reload`. Las rutas `permissions.give` y `permissions.reload` de
`config.yml` controlan la comprobacion en codigo.
