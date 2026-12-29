# Prompt 00 | Inspect Claude Code hosted workspace

You are working on MySpend inside the current Claude Code workspace. This is NOT a Vibecode project and I do NOT want a local Android Studio setup.

Read CLAUDE.md and all files in docs/.

Before changing anything, inspect and report:
1. What hosted workspace/runtime is this?
2. Is there a persistent project filesystem?
3. Are shell/terminal commands available?
4. Is a JDK installed?
5. Is Android SDK installed and configured?
6. Are Gradle and Android build tools available?
7. Is an Android emulator or device test facility available?
8. Can this workspace produce and expose an APK artifact?
9. What network access does the build environment have, and can the resulting app remain offline at runtime?
10. Are there existing project files or conflicting instructions?

Do not create a local-project workflow, do not use Vibecode, and do not start implementation.

If this workspace cannot build Android apps, distinguish what can be authored here from what cannot be compiled/tested here. Propose the smallest compatible hosted build workflow that keeps development centred in Claude Code. Wait for my approval.
