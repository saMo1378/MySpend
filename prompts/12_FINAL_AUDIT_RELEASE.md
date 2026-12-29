# Prompt 12 | Final audit and release

Do not add features. Audit merged manifest, INTERNET permission, network-capable dependencies, backend/analytics/telemetry, SMS and notification handling, raw message retention, sensitive logs, database encryption, key management, PIN/biometric, money precision, budgets, migrations, backup/restore, API 26 compatibility and airplane-mode behaviour.

For every item mark PASS, FAIL or NOT VERIFIED and provide evidence. Fix clear defects that do not require a new security design decision. If a critical requirement fails, do not call the app release-ready.

Only if this Claude Code workspace actually has Android build/signing/artifact support, produce a private signed APK. Otherwise provide the verified source state and clearly state what hosted build capability is still required. Never expose signing secrets.
