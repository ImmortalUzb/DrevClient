# AVENORA

AVENORA is a Fabric client project targeting **Minecraft 1.21.11** and **Java 21**.

## Build

Install JDK 21 and Gradle, then run:

```bash
gradle build
```

The distributable client JAR is written to `build/libs/`.

## GitHub Actions

Every branch push, pull request, or manual workflow dispatch builds the project. Successful runs publish the JAR as the `AVENORA-Fabric-1.21.11` workflow artifact.

## Project status

This repository currently contains the migrated Grave Client/SVisuals starter implementation. The complete staged AVENORA gameplay-module source must be integrated before this artifact can be described as the full Stage 61 client.
