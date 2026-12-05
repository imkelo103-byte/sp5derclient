# Sp5der Click GUI

Client-side Fabric GUI scaffold for Minecraft 1.21.11. The menu opens with **Right Shift** and follows the supplied dark, translucent reference with the provided Sp5der holiday logo as its watermark.

The category navigation, search field, scrolling, and visual switches are implemented. Module switches are placeholders only; this project does not include gameplay automation or combat functions.

## Build

Use JDK 21 and Gradle, then run `gradle build` from this folder. The remapped mod jar is emitted in `build/libs/`.

Dependencies are declared in `gradle.properties` and use Fabric's official 1.21.11 mappings and Fabric API.
