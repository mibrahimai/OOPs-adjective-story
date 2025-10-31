Java 21 upgrade notes
======================

Automated Copilot upgrade tools are not available in this environment (requires a paid Copilot plan). The files added here provide a minimal, manual path to run and test the project using Java 21.

What was added
- `scripts/check-java.sh` — checks the installed `java` version and warns if it's older than 21.
- `scripts/build-and-run.sh` — compiles `OOPs-adjective-story/src/Main.java` with `--release 21` and runs it. Assumes no package declaration.

Quick steps
1. Install a Java 21 JDK on your machine. Recommended providers: Eclipse Adoptium / Temurin or BellSoft Liberica.
   - On Debian/Ubuntu you can use an appropriate package or download from https://adoptium.net
   - Or use SDKMAN: `sdk install java 21.0.xx-tem`
2. Make the scripts executable:
   chmod +x scripts/*.sh
3. Verify java:
   ./scripts/check-java.sh
4. Build and run the example:
   ./scripts/build-and-run.sh

Notes
- The project currently does not use Maven or Gradle; it's a small standalone Java file at `OOPs-adjective-story/src/Main.java`.
- The compile step uses `javac --release 21` to ensure the bytecode and APIs target Java 21.
- If you prefer a build tool (Maven/Gradle), I can add a `pom.xml` or `build.gradle` and project layout next.

If you'd like, I can create a Maven pom and move the sources into a standard `src/main/java` layout so CI/build tools can target Java 21 more easily.
