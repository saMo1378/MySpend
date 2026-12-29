# MySpend Product Specification

## Purpose and platform
Private offline-first personal finance tracker. Native Android, Kotlin and Jetpack Compose, minimum API 26, personal use and private APK installation. Development is centred in a Claude Code hosted workspace. Do not assume local Android Studio or Vibecode.

## Core features
1. Multiple Sri Lankan and international banks.
2. Multiple accounts and currencies.
3. Incoming SMS transaction detection.
4. Selected banking-app notification detection.
5. Manual transaction entry and correction.
6. User-selected base currency.
7. Offline exchange-rate management.
8. Overall monthly spending budget.
9. Category budgets.
10. Dashboard, transaction history and analytics.
11. Light/dark/system themes.
12. PIN and biometric app lock.
13. Encrypted local database.
14. Encrypted manual backup and restore.
15. No runtime internet dependency or external financial-data transmission.

## Out of scope
Bank login, direct banking APIs, initiating payments, cloud sync, live FX feeds, investment advice, analytics, tracking, advertising or public multi-user service.

## Navigation
Dashboard, Transactions, Budgets, Analytics, Settings.

## Transaction data
Local ID, timestamp, type (income/expense/transfer/refund/adjustment), original amount in minor units, ISO currency code, base amount/currency, exchange-rate reference, account, category, optional merchant/payee and note, source type, review status, timestamps. Never store raw SMS or notification bodies.

## Onboarding
Welcome and offline/privacy explanation, base currency, optional overall budget, theme, PIN, optional biometric setup. Ask for SMS and notification permissions later, only when enabling those features.

## Dashboard
Current-month income, eligible spending, remaining overall budget, category progress, recent transactions and pending review count. Never present estimated account totals as bank-confirmed balances.

## Budget rules
One overall monthly spending budget, optional category budgets, configurable period start day, carry-forward off by default, internal transfers excluded, refunds handled by documented rule, income not subtracted from spending budget. Show the calculation behind remaining budget.

## Acceptance
Onboarding works offline; manual transactions can be created/edited/deleted; base currency and budgets persist; data survives restart; PIN/biometric protect access; permissions are optional and contextual; uncertain parsed messages go to review; airplane-mode operation works.
