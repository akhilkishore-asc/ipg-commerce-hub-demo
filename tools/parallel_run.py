"""Parallel run: send recorded traffic to old and new, compare answers (DEMO).

Exit 0 = every answer matches (or new service not built yet).
Exit 1 = differences found; each one is written to reports/parallel_run.json
         so the Release agent can turn it into a regression test.
"""
import json, os, sys
ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
sys.path.insert(0, os.path.join(ROOT, "commerce-hub"))
from onboarding import service  # noqa: E402

IGNORE = set()   # fields the release owner has agreed may differ

rows = [json.loads(l) for l in open(os.path.join(ROOT, "recorded-traffic", "onboarding.jsonl"))]
diffs, matched = [], 0
for i, r in enumerate(rows):
    try:
        new = service.board_merchant(dict(r["request"]))
    except NotImplementedError:
        print("Commerce Hub not built yet — parallel run skipped.")
        sys.exit(0)
    old = r["legacy_response"]
    d = {k: {"old": old.get(k), "new": new.get(k)} for k in set(old) | set(new)
         if k not in IGNORE and old.get(k) != new.get(k)}
    if d:
        diffs.append({"case": i, "request": r["request"], "differences": d})
    else:
        matched += 1

os.makedirs(os.path.join(ROOT, "reports"), exist_ok=True)
json.dump({"total": len(rows), "matched": matched, "differences": diffs},
          open(os.path.join(ROOT, "reports", "parallel_run.json"), "w"), indent=2)
print(f"Parallel run: {matched}/{len(rows)} match")
sys.exit(1 if diffs else 0)
