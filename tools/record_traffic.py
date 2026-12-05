"""Re-record legacy answers for the sample requests (DEMO)."""
import json, os, sys
ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
sys.path.insert(0, os.path.join(ROOT, "ipg-legacy"))
import onboarding_service  # noqa: E402

src = os.path.join(ROOT, "recorded-traffic", "requests.json")
out = os.path.join(ROOT, "recorded-traffic", "onboarding.jsonl")
with open(src) as f, open(out, "w") as o:
    for req in json.load(f):
        o.write(json.dumps({"request": req, "legacy_response": onboarding_service.board_merchant(req)}) + "\n")
print("recorded", out)
