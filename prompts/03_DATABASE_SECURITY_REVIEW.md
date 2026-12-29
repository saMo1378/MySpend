# Prompt 03 | Database and cryptographic design review

Read CLAUDE.md, SECURITY_PRIVACY.md, DATA_MODEL.md and ARCHITECTURE.md. Do not implement encryption yet.

Evaluate maintained SQLCipher-compatible Room integration and verify API 26/toolchain compatibility based on dependencies and build environment actually available. Review database key generation, Android Keystore wrapping, PIN KDF, biometric unlock, key invalidation, forgotten PIN, reinstall, lost-key behaviour, migrations and encrypted backup implications.

Do not invent cryptography or claim security is complete. Provide design, dependencies, threat assumptions, test plan and risks. Wait for approval.
