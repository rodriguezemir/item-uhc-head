# UHCHeads

Plugin de Paper para entregar una botella de miel que se renderiza como una
cabeza de jugador con skin configurable.

## Arquitectura

- `UHCHeads` es la entrada de `JavaPlugin` y registra el listener de consumo.
- Los comandos se registran exclusivamente con `getLifecycleManager()` y
  `LifecycleEvents.COMMANDS`. No se usa `plugin.yml` para registrar comandos ni
  la API de comandos de Bukkit/Spigot.
- El item usa `HONEY_BOTTLE` como material, `ITEM_MODEL` con
  `minecraft:item/player_head`, `PROFILE` para la skin, `USE_COOLDOWN` para el
  cooldown nativo y un PDC para identificarlo de forma segura.
- El sonido de consumo se cambia en el componente `CONSUMABLE` a
  `minecraft:entity.generic.eat`, el sonido de comida usado por la manzana
  dorada.
- Los efectos se aplican en `PlayerItemConsumeEvent`: Regeneration III durante
  5 segundos y Absorption I durante 120 segundos por defecto. Los niveles de
  config usan numeracion humana, por lo que nivel I se convierte en amplifier
  0 internamente.

## Configuracion

- `src/main/resources/config.yml` contiene permisos, material, modelo, nombre,
  lore, perfil de skin, sonido, cooldown, descripcion del comando y efectos.
- `src/main/resources/messagess.yml` contiene todos los mensajes enviados a
  jugadores. El nombre con doble `s` es intencional y forma parte del contrato
  solicitado.
- Todos los textos se parsean con Adventure MiniMessage. No usar `ChatColor`.
- `/uhcheads reload` vuelve a cargar ambos archivos sin reiniciar el plugin.

## Comandos y permisos

- `/uhcheads give <jugador>` requiere `uhcheads.give.head`.
- `/uhcheads reload` requiere `uhcheads.reload`.
- Las declaraciones de permisos viven en `plugin.yml`; las rutas usadas por el
  codigo tambien pueden cambiarse en `config.yml`.

## Build

- Paper API: `26.2.build.112-stable`.
- Java toolchain: 25.
- El JAR final es el `shadowJar` sin classifier y aparece en `build/libs/`.
- Verificacion local: `./gradlew clean build`.

## Registro de trabajo

1. Se reviso la plantilla, se inicializo CodeGraph con el CLI disponible y se
   confirmo que el wrapper `gentle-ai` no esta instalado.
2. Se elimino el scaffolding de ejemplo y se creo la implementacion de UHCHeads.
3. Se implementaron los componentes de item de Paper, el listener de efectos,
   los comandos Lifecycle API, MiniMessage y los dos archivos YAML.
4. Se eliminaron tests de `cw-commons` que pertenecian al ejemplo y no tenian
   clases fuente correspondientes.
5. Se corrigio la asignacion `ver` invalida de `settings.gradle.kts`.
6. Se fijo Checkstyle 10.24.0 y se sustituyo la configuracion heredada invalida
   por un perfil compatible con el proyecto.
7. `./gradlew clean build` pasa con Checkstyle y SpotBugs.

## Restricciones para futuros cambios

- Mantener los comandos en Paper Lifecycle API.
- Mantener mensajes configurables y procesados con MiniMessage.
- No editar `CLAUDE.md` ni `.claude/skills/`, que son espejos generados.
- No editar archivos generados dentro de `build/`.
