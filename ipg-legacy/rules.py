"""Business rules for IPG merchant onboarding (DEMO DATA).

Written years ago, changed many times, never documented outside this file.
The Discovery agent's job is to pull these rules out into plain language.
"""

# --- RULE-01: blocked merchant categories --------------------------------
BLOCKED_MCC = {"7995", "5967"}          # gambling, inbound telemarketing

# --- RULE-02: high-risk merchant categories -------------------------------
HIGH_RISK_MCC = {"5541", "5542", "4829", "5993"}   # fuel, money transfer, tobacco

# --- RULE-03: country support --------------------------------------------
SUPPORTED_COUNTRIES = {"US", "CA", "GB", "IE", "DE"}

# --- RULE-04: pricing tiers by expected monthly card volume (USD) ----------
PRICING_TIERS = [
    (0,        25_000,    "SMALL",  2.90, 0.30),
    (25_000,   250_000,   "MID",    2.50, 0.25),
    (250_000,  None,      "LARGE",  2.10, 0.20),
]

# --- RULE-05: high-risk surcharge on the percentage rate ------------------
HIGH_RISK_SURCHARGE_PCT = 0.75

# --- RULE-06: daily authorization limit -----------------------------------
def daily_limit(monthly_volume: float, risk: str) -> int:
    base = monthly_volume / 30 * 1.5
    if risk == "HIGH":
        base = base * 0.5
    # legacy quirk: limits are rounded DOWN to the nearest 100, minimum 500
    return max(500, int(base // 100) * 100)

# --- RULE-07: settlement delay in days -------------------------------------
def settlement_days(risk: str, country: str) -> int:
    if risk == "HIGH":
        return 3
    if country != "US":
        return 2
    return 1


def risk_level(mcc: str, years_in_business: int) -> str:
    """RULE-08: new businesses (< 1 year) are always HIGH risk."""
    if mcc in HIGH_RISK_MCC or years_in_business < 1:
        return "HIGH"
    return "STANDARD"


def price(monthly_volume: float, risk: str):
    for low, high, tier, pct, fixed in PRICING_TIERS:
        if monthly_volume >= low and (high is None or monthly_volume < high):
            if risk == "HIGH":
                pct = round(pct + HIGH_RISK_SURCHARGE_PCT, 2)
            return tier, pct, fixed
    raise ValueError("volume out of range")
