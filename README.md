![PearlPulse](banner.svg)

# PearlPulse

Track pearl cooldown with a shrinking bar.

![Animated illustration](preview.gif)

## Installation
Download [PearlPulse-1.0.0.jar](https://github.com/worldw1/PearlPulse/releases/latest) and place it alongside Fabric API in your mods folder. Requires Minecraft Java 1.21.11, Fabric Loader 0.18.4+ and Java 21.

## New in 1.1.0
Fill the cooldown bar as the pearl recovers. Existing installations can add the line below manually. Use true or false for switches, decimal numbers for counts and 0xRRGGBB for colours.

    refill=0

## Settings
After the first launch close Minecraft and edit config/pearlpulse.properties. Restart to apply. Switches use 1 for on and 0 for off. HUD coordinates use scaled pixels from the upper left.

    width=90
    hideReady=1
    x=8
    y=52
    color=0x89EBDA
## Build
Open settings.gradle in IntelliJ with Java 21 and Gradle 9.2.1. Run gradle clean build and find the remapped JAR under build/libs. Preview is illustrative. Gameplay testing pending.

© 2026 [worldw1](https://github.com/worldw1) · All rights reserved.
