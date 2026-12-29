# Prompt 02 | Domain and exact money engine

Read CLAUDE.md, PRODUCT_SPEC.md and DATA_MODEL.md. Implement transaction types, currency value object using ISO 4217 codes and correct minor-unit scales, exact amount representation, conversion functions, budget-period calculation and refund/transfer rules.

Never use Float or Double for money. Define rounding and overflow behaviour. Add tests for zero-decimal currencies, three-decimal currencies, rounding, overflow, conversion and budget periods.

No live FX, networking or bank parsing. Run available tests and report results.
