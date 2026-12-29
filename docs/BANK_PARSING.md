# Bank SMS and Notification Parsing

Convert supported bank messages into structured candidates without retaining original text.

Transient TransactionInput may contain source type, sender/package identifier, in-memory message text, received timestamp and locale hint. Message text must never be written to disk, logs, analytics, crash reports or persisted WorkManager data.

Parser contract:

```kotlin
interface BankTransactionParser {
    fun canParse(input: TransactionInput): Boolean
    fun parse(input: TransactionInput): ParseResult
}
```

ParseResult variants: Parsed(candidate), NeedsReview(reason, partialCandidate?), NotRecognised, Ignored(reason) for OTP/security or irrelevant content.

Candidate fields: transaction type, amount, currency, date/time, merchant/payee, masked account hint, bank profile and confidence/review reason.

Rules:
- Independent parser per bank.
- Identify sender/package before parsing patterns.
- Support debit, credit, transfer, refund and reversal.
- Support local date formats and decimal separators.
- Handle truncated, reordered and partially translated messages.
- Generic fallback must be conservative.
- Never guess missing currency or direction.
- Ambiguous content goes to review.
- Use synthetic fixtures only, including positive, negative, truncated, malformed, duplicate, ambiguous, refund and transfer cases.
