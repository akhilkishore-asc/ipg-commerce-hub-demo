# Boarding record contract (DEMO DATA)

Fixed width, 62 characters. Downstream consumers parse by position, so **no field may move**.

| Pos | Field | Len | Format |
|-----|-------|-----|--------|
| 0–9 | merchant_id | 10 | left-justified |
| 10–39 | legal_name | 30 | upper-case, left-justified, truncated |
| 40–43 | mcc | 4 | zero-padded |
| 44–45 | country | 2 | ISO-2 |
| 46 | risk | 1 | S or H |
| 47–51 | pct_rate | 5 | rate × 100, zero-padded (2.90 → 00290) |
| 52–55 | fixed_fee | 4 | cents, zero-padded |
| 56–61 | daily_limit | 6 | dollars ÷ 100, zero-padded |
