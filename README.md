# ServerHUD

A lightweight, client-side Fabric mod for Minecraft Java Edition **26.2**. ServerHUD displays the address of the server you're currently connected to, aligned to the **top-right side of the screen**.

## Requirements

- Minecraft Java Edition 26.2
- Fabric Loader 0.19.5 or newer
- Fabric API 0.155.2+26.2 or newer
- Java 25

## Install

1. Install Fabric for Minecraft 26.2.
2. Install a matching Fabric API build.
3. Download the `ServerHUD` JAR from the GitHub Actions build artifact.
4. Put the JAR in your Minecraft `mods` folder and launch the Fabric profile.

This is a client-side mod. The server does not need to install it.

## Build

Run `gradle build` with Java 25 and Gradle 9.2.1. The mod JAR is created in `build/libs/`.

Every push to `main`, pull request, or manual workflow run builds the JAR with GitHub Actions and uploads it as the `ServerHUD-Minecraft-26.2` artifact.

## License

MIT
