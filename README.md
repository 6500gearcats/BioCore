# BioCore

Team 6500’s Java robot code for SystemCore.

## Required WPILib version

Run `git branch --show-current` and download the release for your branch. Each branch pins its GradleRIO version in `build.gradle`.

| Branch | WPILib installer |
| --- | --- |
| `trogdor/main` or `trogdor/mq/wpi-beta` | [2027 Beta 1 (2027.1-1.0-beta)](https://github.com/wpilibsuite/allwpilib/releases/tag/v2027.1-1.0-beta) |
| `main` | [2027 Alpha 8 (2027.0.0-alpha-8)](https://github.com/wpilibsuite/allwpilib/releases/tag/v2027.0.0-alpha-8) |

## Download and install

1. Open the matching release above. Under **Downloads**, choose your operating system and processor. For Apple Silicon, select **Mac (Arm)**.
2. On macOS, install the Xcode Command Line Tools with `xcode-select --install` if needed.
3. Open the downloaded package and run the WPILib installer. Install the Java development tools, including JDK 25.
4. Open the repository root as a Gradle project. In IntelliJ IDEA, set both **Project SDK** and **Gradle JVM** to the bundled JDK 25, then reload all Gradle projects.

## Verify the build

Run `./gradlew build` from the repository root with `JAVA_HOME` set to the bundled JDK. On Windows, use `gradlew.bat build`.

On macOS, use the command that matches your branch.

```sh
# trogdor/main and trogdor/mq/wpi-beta (Beta 1)
JAVA_HOME="$HOME/wpilib/2027/jdk/25" ./gradlew build

# main (Alpha 8 uses the 2027_alpha7 directory)
JAVA_HOME="$HOME/.wpilib/2027_alpha7/jdk" ./gradlew build
```
