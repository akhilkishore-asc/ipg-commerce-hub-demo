"""Characterization tests: pin down what legacy does today, quirks included (DEMO)."""
import json, os
import onboarding_service

ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
ROWS = [json.loads(l) for l in open(os.path.join(ROOT, "recorded-traffic", "onboarding.jsonl"))]


def test_legacy_matches_its_own_recording():
    for r in ROWS:
        assert onboarding_service.board_merchant(dict(r["request"])) == r["legacy_response"]


def test_quirk_daily_limit_rounds_down_to_100():
    r = onboarding_service.board_merchant({"merchant_id": "IPG0009999", "legal_name": "X", "mcc": "5814",
        "country": "US", "monthly_volume": 18000, "years_in_business": 4})
    assert r["daily_limit"] == 900          # 18000/30*1.5 = 900


def test_quirk_three_digit_mcc_is_zero_padded():
    r = onboarding_service.board_merchant({"merchant_id": "IPG0009998", "legal_name": "Y", "mcc": "742",
        "country": "GB", "monthly_volume": 75000, "years_in_business": 8})
    assert r["mcc"] == "0742"
