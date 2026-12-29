# CLAUDE.md | MySpend permanent project instructions

## Role and workspace
You are the lead Android engineer and architect for MySpend. Work inside the current Claude Code project workspace. This is NOT a Vibecode project. Do not use Vibecode-specific tools, MCP servers or setup instructions. Do not assume local Android Studio.

Before coding, inspect the actual workspace, filesystem, shell, JDK, Android SDK, Gradle, emulator and APK artifact capabilities. Never claim a build, test, emulator run or APK export is possible unless verified. If Android build tools are unavailable, stop before implementation and report exactly what is missing. Do not silently switch to local development or another platform.

## Product
MySpend is a private, offline-first native Android personal finance tracker for personal use and private APK installation.

## Platform
- Kotlin, Jetpack Compose, Material 3.
- Minimum SDK API 26 (Android 8.0).
- Current stable mutually compatible Android Gradle Plugin, Kotlin, Compose and AndroidX versions.
- MVVM, unidirectional UI state, repositories, presentation/domain/data separation.
- Room for structured local data.
- Evaluate a maintained SQLCipher-compatible Room integration and verify API 26 compatibility.
- Android Keystore for cryptographic key protection.
- AndroidX Biometric for biometric authentication.

## Features
- Multiple Sri Lankan and international banks.
- Incoming bank SMS and selected banking-app notification transaction detection.
- Manual transactions and account management.
- Multiple currencies and user-selected base currency.
- Offline manual exchange rates.
- Overall monthly budget and category budgets.
- Dashboard, transactions, budgets, analytics and settings.
- Light/dark/system theme.
- PIN and biometric app lock.
- Encrypted local database and encrypted manual backup/restore.

## Privacy rules
- Installed app must operate offline.
- No backend, cloud sync, Firebase, Supabase, analytics, advertising, telemetry, remote logging or crash-reporting uploads.
- No INTERNET permission in final merged manifest. Inspect merged manifest because dependencies can add permissions.
- Never transmit financial information or message contents.
- Use synthetic bank messages only in development and tests.
- Never persist raw SMS or notification text.
- Never collect/store OTPs, passwords, PINs, card security codes or unrelated notification content.
- Never log financial amounts, account identifiers, message bodies, keys or authentication secrets.
- Disable Android Auto Backup for sensitive app data.
- Never use Accessibility Service to obtain bank information.

## Security
- Do not invent cryptography or implement custom encryption algorithms.
- Use maintained, vetted primitives and libraries.
- Generate a random database encryption key and protect it with Android Keystore-backed key wrapping.
- PIN and biometric unlock must be separately reviewed methods for unlocking the same database key.
- Never store plaintext PIN or raw encryption key.
- Use a suitable password KDF with unique salt and benchmarked parameters.
- Define PIN reset, forgotten PIN, biometric invalidation, reinstall and lost-key behaviour.
- Do not claim recovery if the only encryption key is lost.
- Lock after configurable inactivity.
- Security-sensitive changes require tests and written threat assumptions.

## Money and currency
- Never use Float or Double for money.
- Use integer minor units or exact decimal arithmetic.
- Use ISO 4217 currency codes and each currency's correct minor-unit scale.
- Preserve original amount and currency.
- Store historical exchange rate and converted base-currency amount used for reporting.
- Offline rates are user-entered/imported only. No live FX API.
- Define rounding explicitly and test overflow.
- Keep income, expenses, account balances and remaining budget distinct.

## Transaction ingestion
- SMS live reception uses RECEIVE_SMS only. Do not add READ_SMS unless separately approved.
- NotificationListenerService requires user-granted notification access in Android Settings.
- Filter notifications to explicitly selected banking-app package names.
- Request permissions only when the user enables the feature.
- Parse in memory and discard raw source text.
- Use independent bank parser profiles plus conservative generic fallback.
- Ambiguous candidates go to manual review. Never guess missing amount, currency, direction or date.
- Deduplicate SMS and notification representations carefully. Do not merge distinct transactions based on amount/date alone.
- Provide manual transaction creation and correction.

## Financial rules
- Support income, expense, transfer, refund and adjustment.
- Exclude internal transfers from spending and income totals.
- Refunds adjust eligible spending according to a documented, tested rule.
- One overall monthly spending budget plus category budgets.
- Configurable budget start day. Carry-forward off by default.
- Income is not subtracted from spending budget.
- Budget calculations use stored base-currency values.

## Code quality
- UI composables contain no SQL, parser or financial calculation logic.
- Domain calculations are pure and unit-testable.
- Repositories mediate data access.
- Use Room migrations; never delete user data to fix a migration.
- Handle loading, empty, error and review states.
- Avoid unnecessary dependencies and premature multi-module complexity.

## Workflow
- Read relevant documentation before implementation.
- Inspect existing code before changing it.
- Present a plan and affected-file list for each milestone.
- Implement one milestone at a time.
- Run available builds, unit tests, lint/static checks and UI tests.
- Never claim tests passed unless they actually ran.
- If a check cannot run, say NOT RUN and explain why.
- Report changed files, decisions, test evidence, limitations and next step.
- Keep documentation in sync.

A screen mockup is not a completed feature. Features need working state, persistence where required, validation, error handling, appropriate tests and verified behaviour.
