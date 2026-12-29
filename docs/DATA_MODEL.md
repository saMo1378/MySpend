# Data Model

Use Room entities and explicit migrations.

- BankProfile: id, bankCode, displayName, countryCode, enabled, createdAt.
- Account: id, bankProfileId, displayName, accountType, currencyCode, user-entered masked label, isActive. Never store full account number without separate approval.
- FinanceTransaction: id, accountId, timestamp, type, originalAmountMinor, originalCurrencyCode, baseAmountMinor, baseCurrencyCode, exchangeRateId, categoryId, merchant/payee, userNote, reviewStatus, createdAt, updatedAt.
- Category: id, name, iconKey, transactionDirection, isUserDefined, isArchived.
- Budget: id, periodStartDay, amountMinor, currencyCode, isEnabled.
- CategoryBudget: id, categoryId, amountMinor, currencyCode, periodStartDay.
- ExchangeRate: id, fromCurrencyCode, toCurrencyCode, exact rate representation, effectiveDate, source (manual/import), createdAt.
- TransactionSource: id, transactionId, sourceType, minimal source identifier, receivedAt, keyedFingerprint. Never include raw message body.
- MerchantRule: id, matchingRule, categoryId, enabled.
- AppSettings: baseCurrencyCode, themeMode, budgetStartDay, autoLockDuration, feature toggles.
- SecurityMetadata: key version, KDF salt/parameters, wrapped-key metadata, schema/security version. Never plaintext PIN or raw key.

Money uses Long minor units plus ISO currency code, with currency-specific scale. Use exact decimal/rational conversion, explicit rounding and overflow checks. Never Float or Double.

Deduplication uses keyed HMAC, not plain hashes of predictable text. Do not use amount/date alone as unique key. If uncertain, ask user to review.

Every schema change needs Room migration and upgrade tests. Never delete user data to make a migration pass.
