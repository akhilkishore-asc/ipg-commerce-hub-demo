"""Every acceptance test must name the business rule it covers (DEMO).

Convention: each test function in tests/acceptance/ has a docstring starting
with the rule id, e.g.  \"\"\"RULE-02: fuel merchants are high risk.\"\"\"
"""
import ast, glob, os, re, sys
ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
rules_src = open(os.path.join(ROOT, "ipg-legacy", "rules.py")).read()
known = set(re.findall(r"RULE-\d\d", rules_src))
covered, bad = set(), []
for path in glob.glob(os.path.join(ROOT, "tests", "acceptance", "test_*.py")):
    for node in ast.walk(ast.parse(open(path).read())):
        if isinstance(node, ast.FunctionDef) and node.name.startswith("test_"):
            doc = ast.get_docstring(node) or ""
            m = re.match(r"(RULE-\d\d)", doc)
            if not m or m.group(1) not in known:
                bad.append(f"{os.path.basename(path)}::{node.name}")
            else:
                covered.add(m.group(1))
print(f"Rules in code: {len(known)} | covered by acceptance tests: {len(covered)}")
for r in sorted(known - covered):
    print("  not covered:", r)
for b in bad:
    print("  test without a valid rule id:", b)
sys.exit(1 if bad else 0)
