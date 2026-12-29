# Prompt 07 | SMS detection

Implement opt-in live SMS detection using RECEIVE_SMS only. Do not request READ_SMS or historical messages.

Parse text in memory, ignore OTP/security/login messages, never log or persist raw message bodies, and send eligible content to the shared parser pipeline. Store only structured candidates and minimal source metadata. Ambiguous candidates go to review. Handle duplicate delivery idempotently.

Use synthetic fixtures only. Test permission denial, irrelevant/truncated/ambiguous messages and duplicate events. Explain Android background delivery limitations. Do not claim universal bank support.
