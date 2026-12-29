# Testing and Private APK Release

Unit tests: money arithmetic, rounding, currency scale, exchange conversion, budget periods, refunds/transfers, bank parsers, deduplication and review transitions.

Database tests: CRUD, encryption, close/reopen, process recreation, Room migrations, backup/restore, wrong password and corrupt archive handling.

UI tests: onboarding, PIN, biometric cancellation/fallback, transaction create/edit, budgets, review queue, themes and permission-denied flows.

Device tests: API 26 where possible, current Android, SMS background delivery, notification listener enabled/disabled, battery optimisation, airplane mode, low storage and process death.

Release gates:
- [ ] Debug and release builds succeed.
- [ ] Unit/UI tests run and results recorded.
- [ ] Merged manifest reviewed.
- [ ] No INTERNET permission.
- [ ] No backend or telemetry.
- [ ] No sensitive logging.
- [ ] Database encryption verified.
- [ ] PIN/biometric reviewed.
- [ ] Backup/restore tested.
- [ ] Airplane-mode test passed.
- [ ] APK signed with user-controlled release key where supported.
- [ ] Installation and upgrade tested on physical device.

Keep signing keys and passwords out of source control and AI prompts. Do not call app release-ready if a critical gate fails.
