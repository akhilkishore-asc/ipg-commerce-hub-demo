"""Contract tests: old and new must both honour contracts/ (DEMO)."""
import json, os, importlib, pytest, yaml

ROOT = os.path.dirname(os.path.dirname(os.path.dirname(os.path.abspath(__file__))))
SPEC = yaml.safe_load(open(os.path.join(ROOT, "contracts", "onboarding-api.yaml")))
RESP = SPEC["components"]["schemas"]["BoardingResponse"]
ROWS = [json.loads(l) for l in open(os.path.join(ROOT, "recorded-traffic", "onboarding.jsonl"))]


def impls():
    yield "legacy", importlib.import_module("onboarding_service").board_merchant
    yield "commerce-hub", importlib.import_module("onboarding.service").board_merchant


def check(resp):
    for f in RESP["required"]:
        assert f in resp
    for k, v in resp.items():
        p = RESP["properties"].get(k)
        assert p is not None, f"field not in contract: {k}"
        if "enum" in p:
            assert v in p["enum"], f"{k}={v}"
        if k == "boarding_record":
            assert len(v) == 62


@pytest.mark.parametrize("name,fn", list(impls()))
def test_responses_follow_contract(name, fn):
    for r in ROWS:
        try:
            resp = fn(dict(r["request"]))
        except NotImplementedError:
            pytest.skip(f"{name} not built yet")
        check(resp)
