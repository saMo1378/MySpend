# UX Flows

Visual direction: polished, calm personal-finance interface using Material 3, clear hierarchy, accessible contrast and restrained colour.

Bottom navigation: Home, Transactions, Budgets, Insights, Settings.

Onboarding: welcome, offline privacy explanation, base currency, optional overall budget, theme, PIN, optional biometric. Do not request SMS or notification access during onboarding.

Dashboard: month selector, income, eligible spending, remaining budget, overall progress, category highlights, recent transactions and pending review count. Provide useful empty state.

Transactions: search, filters, date grouping, transaction type distinction, add/edit/delete/review, original currency and converted base value.

Budgets: overall monthly budget, category budgets, used/remaining/percentage, explanation of eligible spending and period start day.

Insights: category spending, trends, income versus spending and currency-aware totals. Never aggregate incomparable currencies without conversion.

Settings: base currency, accounts/banks, SMS setting, selected banking apps for notification access, theme, PIN/biometrics/auto-lock, exchange rates, encrypted backup/restore, privacy and permissions.

Every button must work. Show loading, empty, validation and error states. Confirm destructive actions. Use accessible labels and touch targets. Never show demo financial activity as actual user data.
