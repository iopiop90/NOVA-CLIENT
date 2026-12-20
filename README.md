# NOVA CLIENT Launcher — prototype 0.1.0

A JavaFX desktop UI prototype for a Minecraft 1.21.11 Fabric client launcher.

## Requirements
- Windows 10/11 x64
- JDK 21
- Internet connection on first Gradle build (Gradle downloads JavaFX dependencies)

## Run
Open this folder in IntelliJ IDEA as a Gradle project, or run:

```powershell
gradle run
```

If you use the Gradle wrapper, generate it once with `gradle wrapper`, then run:

```powershell
.\gradlew.bat run
```

## Current prototype features
- NOVA Client home screen and navigation
- Customization page: accent color and light/dark theme
- Settings page: RAM selector and fullscreen preference
- Settings saved to `%APPDATA%\.nova-client\launcher.properties`

## Not connected yet
The Play button is currently a UI placeholder. The next development stage is to connect a legitimate Minecraft launch engine, Fabric 1.21.11 installation, Microsoft OAuth sign-in, and live launch/download progress. The prototype does not bypass Minecraft ownership or authentication.
