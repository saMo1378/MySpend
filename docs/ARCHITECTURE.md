# MySpend Architecture

## Initial structure
One Android app module initially, organised by feature and layer. Split modules only when justified.

```text
app/src/main/java/.../myspend/
  core/common/
  core/database/
  core/security/
  core/design/
  data/local/
  data/repository/
  data/ingestion/
  data/parser/
  domain/model/
  domain/repository/
  domain/usecase/
  domain/calculation/
  feature/onboarding/
  feature/dashboard/
  feature/transactions/
  feature/budgets/
  feature/analytics/
  feature/settings/
  feature/security/
```

## Layers
Presentation: Compose screens, reusable components and ViewModels exposing immutable UI state. No SQL or business calculations in composables.
Domain: finance models, repository interfaces, use cases and pure calculations.
Data: Room entities/DAOs, repository implementations, SMS/notification adapters, parser registry and local settings.
Core: database bootstrap, Keystore integration, design system and shared validation.

## Ingestion flow
SMS receiver / notification listener / manual entry -> source adapter -> transient normalisation -> bank identification -> parser registry -> validation -> duplicate matching -> review or confirmation -> encrypted Room DB -> budget and analytics -> Compose UI.

## Boundaries
Receivers/listeners do minimal work. Never persist raw source text in WorkManager input/output. Parsers are deterministic and independently testable. Use transactions for linked writes. Handle duplicate source events idempotently.

## Hosted workspace
Before coding, identify whether the Claude Code workspace has persistent project files, terminal, JDK, Android SDK, Gradle and emulator/device support. If not, report the exact limitation. Do not claim APK generation is possible without a working Android build environment.
