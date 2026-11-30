# PeakRide — Architecture & Development

## Build Commands
- `./gradlew :core-common:jvmTest` — run JVM unit tests locally
- `./gradlew androidDependencies` — resolve Android dependencies
- `./gradlew :android-app:assembleDebug` — build Android debug APK
- `./gradlew :windows-app:installDist` — build Windows distribution

## Test Commands
- JVM tests: `./gradlew :core-common:jvmTest`
- Android tests: `./gradlew :android-app:test`
- Lint: `./gradlew :android-app:lint`

## Git Workflow
- Commit in small, verified increments
- Push after each phase
- CI must be green before moving to next phase
- Never leave repo in broken build state

## Capability Detection Rules
- Every feature must be detected as SUPPORTED, LIMITED, UNAVAILABLE, or REQUIRE_SHIZUKU/REQUIRES_ROOT
- Never assume a feature exists; always check capability state first
- Fallback levels: Level 0 (normal) → Level 1 (standard APIs) → Level 2 (special permissions) → Level 3 (Shizuku) → Level 4 (root)

## Safety Rules
- All optimizations are transactions: snapshot → apply → verify → monitor → keep/rollback
- Hardware safety is never overridden for benchmark numbers
- Thermal protection is never disabled
- Root/Shizuku features are optional and gated

## Performance Rules
- UI must remain smooth (60 FPS minimum); effects auto-reduce under load
- PeakRide must not become the performance problem
- Telemetry sampling is adaptive: high during gaming, reduced when idle

## No-Fake-Feature Rule
- Unsupported capabilities display "Unavailable"; never invent data or percentages
- No fake RAM boosters, fake FPS multipliers, or placebo optimizations
- All performance claims must come from actual measured telemetry