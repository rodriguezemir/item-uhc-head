# UHCHeads

Plugin Paper 26.2 que entrega una botella de miel renderizada como una cabeza
de jugador con skin configurable.

## Funciones

- `/uhcheads give <jugador>` entrega el item con el permiso
  `uhcheads.give.head`.
- `/uhcheads reload` recarga configuracion y mensajes con el permiso
  `uhcheads.reload`.
- Regeneration III durante 5 segundos.
- Absorption I durante 2 minutos.
- Cooldown nativo de 10 segundos.
- Sonido de consumo de comida (`minecraft:entity.generic.eat`).
- Mensajes MiniMessage con gradientes, sin `ChatColor`.

## Documentacion

- [Uso](docs/usage.md)
- [Configuracion](docs/configuration.md)
- [Personalizacion](docs/customization.md)
- [Versiones y releases](docs/releases.md)

## Build

Ejecuta:

```text
./gradlew clean build
```

El JAR se genera en `build/libs/`.
