# AURA Lite

A lite, local-first build of **AURA** — an AI that uses your Android phone the
way you do — with a Liquid Glass UI (light + dark).

## Origin and license

This project is derived from
[Dinesh210805/aura-android-use](https://github.com/Dinesh210805/aura-android-use)
at commit `a46a4b4` (main, checked 2026-12-17). All credit for the original
agent, MCP server, and device tools goes to the upstream authors.

Licensed under the **GNU Affero General Public License v3.0** — see
[LICENSE](LICENSE). Upstream third-party notices are preserved in
[THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md). If you distribute this build
or run a modified version as a network service, AGPL-3.0 obligations apply.

## What AURA Lite keeps

- Accessibility Service agent (reads the screen, taps/types/scrolls)
- Bring-your-own LLM key/providers
- Device tools + on-device MCP server (`:mcp-server`)
- Safety gate for tool calls
- Chat UI
- Push-to-talk voice
- Accessibility tree + ML Kit OCR screen reading

## What was removed or changed vs upstream

- Cut: website, benchmark, desktop bridge (`aura-mcp-connect`), docs/scripts
  bulk, wake-word training files and bundled models
- Cut: Firebase Analytics, Crashlytics, Firestore, Auth, Remote Config —
  no `google-services.json` needed, no analytics/crash reporting
- Cut: Google sign-in (Credential Manager)
- Cut: wake-word engine ("Hey AURA") and sherpa-onnx local STT/TTS
- Cut: on-device YOLO/ONNX vision stack (OmniParser model + ONNX Runtime);
  screen understanding uses the accessibility tree + OCR instead
- Remote kill-switch/device-registry behaviour is disabled locally (the app
  never blocks itself waiting on a server)
- Application ID `com.aura.lite`, app name **AURA Lite** — installs alongside
  full AURA
- Release build: R8 minification + resource shrinking, `arm64-v8a` only,
  no full debug symbols
- UI: Liquid Glass light + dark — MONO black/white identity, blood-red only
  as the live/alarm accent, aurora backdrop, frosted translucent glass,
  floating glass capsule navigation (Home / Agent / Activity / Settings)

## Building

Requirements: JDK 17, Android SDK platform 36 + build-tools 36.

Binary assets (launcher/notification icons, fonts, onboarding logo, and the
Gradle wrapper jar) are unchanged upstream files. If they are absent from a
checkout, fetch the pinned, checksum-verified copies first:

```sh
bash scripts/fetch-binary-assets.sh
cd aura-android
# point local.properties at your SDK:  sdk.dir=/path/to/Android/Sdk
./gradlew :app:assembleDebug     # debug APK (adds x86_64 for emulators)
./gradlew :app:assembleRelease   # release APK (arm64-v8a, R8; unsigned
                                 # unless a keystore is configured in
                                 # local.properties — see local.properties.example)
./gradlew :app:testDebugUnitTest :mcp-server:testDebugUnitTest
```

No Firebase project, `google-services.json`, or configuration-time downloads
are required.
