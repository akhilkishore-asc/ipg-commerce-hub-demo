"""Fixed-width boarding record sent to downstream consumers (DEMO DATA).

Layout (62 chars):
  0-9    merchant_id      10
  10-39  legal_name       30, left-justified, upper-case, truncated
  40-43  mcc              4
  44-45  country          2
  46-46  risk             1   S = standard, H = high
  47-51  pct_rate         5   basis points x 100, zero-padded (2.90% -> 00290)
  52-55  fixed_fee        4   cents, zero-padded
  56-61  daily_limit_k    6   daily limit in whole dollars / 100, zero-padded
"""

def record(m: dict) -> str:
    return (
        m["merchant_id"].ljust(10)[:10]
        + m["legal_name"].upper().ljust(30)[:30]
        + m["mcc"]
        + m["country"]
        + ("H" if m["risk"] == "HIGH" else "S")
        + f"{int(round(m['pct_rate'] * 100)):05d}"
        + f"{int(round(m['fixed_fee'] * 100)):04d}"
        + f"{m['daily_limit'] // 100:06d}"
    )
