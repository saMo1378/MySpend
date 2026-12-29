# Prompt 11 | Encrypted backup and restore

Design then implement user-initiated encrypted export through Android document picker. Use a separate backup password, vetted KDF, authenticated encryption, schema metadata and validation before restore.

Handle wrong password, corrupt archive, unsupported version and insufficient storage. Do not enable Android Auto Backup or cloud sync. Explain device-bound Keystore limitations. Do not claim restore works without a clean-install test.
