"""IPG merchant onboarding service (DEMO DATA).

Entry point: board_merchant(request) -> response dict.
Callers today: e-commerce sign-up API, partner and ISO feeds, nightly batch.
"""
import merchant_store
import rules
import boarding_file


def board_merchant(req: dict) -> dict:
    # --- validation -------------------------------------------------------
    for f in ("legal_name", "mcc", "country", "monthly_volume", "years_in_business"):
        if f not in req or req[f] in (None, ""):
            return {"status": "REJECTED", "reason": f"MISSING_{f.upper()}"}

    mcc = str(req["mcc"]).zfill(4)
    country = req["country"].upper()

    if mcc in rules.BLOCKED_MCC:
        return {"status": "REJECTED", "reason": "BLOCKED_MCC"}
    if country not in rules.SUPPORTED_COUNTRIES:
        return {"status": "REJECTED", "reason": "UNSUPPORTED_COUNTRY"}
    if merchant_store.exists(req["legal_name"], country):
        return {"status": "REJECTED", "reason": "DUPLICATE_MERCHANT"}

    volume = float(req["monthly_volume"])
    if volume <= 0:
        return {"status": "REJECTED", "reason": "INVALID_VOLUME"}

    # --- decisioning ------------------------------------------------------
    risk = rules.risk_level(mcc, int(req["years_in_business"]))
    tier, pct, fixed = rules.price(volume, risk)
    limit = rules.daily_limit(volume, risk)
    settle = rules.settlement_days(risk, country)

    merchant = {
        "merchant_id": req.get("merchant_id") or merchant_store.next_id(),
        "legal_name": req["legal_name"].strip(),
        "mcc": mcc,
        "country": country,
        "risk": risk,
        "pricing_tier": tier,
        "pct_rate": pct,
        "fixed_fee": fixed,
        "daily_limit": limit,
        "settlement_days": settle,
    }
    # legacy quirk: high-risk merchants go to manual review, not straight to active
    merchant["status"] = "PENDING_REVIEW" if risk == "HIGH" else "APPROVED"
    merchant["boarding_record"] = boarding_file.record(merchant)
    return merchant
