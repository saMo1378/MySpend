# Prompt 08 | Banking notification detection

Implement optional NotificationListenerService. User must enable notification access in Android Settings and choose allowed banking-app package names. Filter strictly to the allowlist, ignore OTP/security/unrelated notifications, never persist raw text, and route candidates through the same parser, validation, review and dedup pipeline as SMS.

Do not use Accessibility Service. Use synthetic fixtures. Test disabled/revoked access, unselected apps, malformed notifications and duplicate SMS/notification pairs. No networking.
