# Security and Privacy

Treat transactions, balances, account labels, bank names, categories, budgets, notes and message-derived metadata as sensitive.

## Database
Use a maintained SQLCipher-compatible Room integration. Generate a random database encryption key and protect it with Android Keystore-backed wrapping. Never hardcode or store keys in plaintext. Verify encryption with tests. Review API 26 compatibility and library maintenance.

## PIN and biometrics
Never store plaintext PIN. Use a unique salt and suitable password KDF, benchmark parameters and rate-limit failures. Define reset behaviour without bypassing encryption. Use AndroidX BiometricPrompt, verify API 26 compatibility and define behaviour when biometric enrolment changes or keys are invalidated. PIN fallback follows reviewed key-unwrapping design.

## Message handling
Parse source text in memory only. Do not persist raw SMS or notification body. Ignore OTP, login and security-code messages. Never log source text, extracted financial values or account identifiers. Do not send message text to AI, cloud parser or external API.

## Permissions
RECEIVE_SMS only when live SMS detection is enabled. No READ_SMS for live ingestion. Notification access is enabled manually in Android Settings. Filter to selected bank packages. No Accessibility Service. No INTERNET permission in merged manifest. Inspect merged manifest and dependency permissions.

## Backup
Disable Android Auto Backup for sensitive data. Manual user-initiated encrypted archive only, with separate password, vetted KDF and authenticated integrity. Validate before restore. Document device-bound Keystore limitations and test restore on clean installation.

## Checklist
- [ ] No INTERNET permission in merged manifest.
- [ ] No backend, telemetry, analytics or remote crash uploads.
- [ ] No raw source message persisted.
- [ ] No sensitive logging.
- [ ] Database encryption verified.
- [ ] PIN and biometric flows reviewed.
- [ ] Auto Backup disabled.
- [ ] Encrypted export/import tested.
- [ ] Airplane-mode runtime test passed.
