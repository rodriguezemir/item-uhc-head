# Releases y versionado

## PaperMC version mapping

| PaperMC | Plugin version |
|---------|----------------|
| 26.2    | 0.1.0+        |

UHCHeads usa Data Components y Lifecycle API de Paper 26.2; no se promete
compatibilidad con versiones anteriores.

## Estrategia de versionado

Las versiones estables usan tags `vX.Y.Z` y un release asociado.

Las versiones de prueba usan tags `vX.Y.Z-RC-N` y pre-releases.

Las versiones de desarrollo se generan desde `main` y no llevan tag.

| Event             | Plugin version        | CI action                      | Release type      |
|-------------------|-----------------------|--------------------------------|-------------------|
| PR                | yyMMdd-HHmm-SNAPSHOT  | Build and test                 | None              |
| Push to `main`    | 0.0.0-RC-1-SNAPSHOT   | Build, upload, and notify      | None              |
| Tag `vX.Y.Z-RC-N` | X.Y.Z-RC-N-SNAPSHOT   | Build, draft, and notify       | Pre-release draft |
| Tag `vX.Y.Z`      | X.Y.Z                 | Build, draft, and notify       | Release draft     |

## Crear un release

1. Crea un tag semantico en `main`, por ejemplo `v0.1.0`.
2. Ejecuta `./gradlew clean build -Pver=v0.1.0`.
3. Publica el JAR generado en `build/libs/`.
