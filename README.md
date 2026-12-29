# MySpend | Claude Code Workspace Pack

This pack is for building MySpend with Claude Code in a hosted workspace. It is not a Vibecode project and does not assume a locally installed Android Studio.

## Workspace requirement
Claude Code needs a persistent project filesystem and a hosted execution environment with JDK, Android SDK, Gradle and preferably emulator/device test support to compile and test a native Android app. An ordinary chat-only workspace may not provide these capabilities.

Start with `prompts/00_WORKSPACE_DISCOVERY.md`. Claude must inspect the actual workspace before creating code. If Android build tools are unavailable, it must report that limitation and propose a compatible hosted build environment. Do not silently switch to local development or Vibecode.

## Usage
1. Open your Claude Code hosted workspace.
2. Create/open a project called MySpend.
3. Add `CLAUDE.md`, `docs/` and `prompts/` to the workspace.
4. Run prompts sequentially, one milestone at a time.
5. Use synthetic bank SMS and notification examples only.

Never upload real bank SMS, account details, balances, card details, passwords, PINs, OTPs or financial screenshots to a hosted AI workspace.

## Product
Native Kotlin Android app, API 26+, offline at runtime, encrypted local storage, PIN and biometric security, bank SMS and selected banking-app notification detection, multiple currencies, budgets, analytics, encrypted manual backup and private APK installation.
