# Agent pipeline for this repo (DEMO)

One workflow, six agents, run in order. Each agent gets the previous agent's output
plus read access to this repo. Each stage ends at a check and a human gate.

## 1. Discovery agent
- **Reads:** `ipg-legacy/`, `contracts/consumers.yaml`
- **Writes:** `docs/discovery/` → `interfaces.md`, `dependencies.md`, `business-rules.md` (RULE-01 … RULE-08 in plain words), `coverage.md`
- **Check — estate coverage:** every file in `ipg-legacy/` is listed; every RULE id found in code appears in `business-rules.md`
- **Gate:** architect reviews the map

## 2. Spec agent
- **Reads:** Discovery output, `contracts/`
- **Writes:** `docs/stories.md`, `tests/acceptance/test_*.py`
- **Check — tests trace to rules:** `python tools/trace_check.py` passes
- **Gate:** product owner approves

## 3. Code agent
- **Reads:** stories, acceptance tests, `contracts/`
- **Writes:** `commerce-hub/onboarding/service.py` (and any modules it needs) on branch `feature/commerce-hub-onboarding`, opens a pull request
- **Check — contracts pass:** `pytest tests/contract`
- **Gate:** engineer reviews

## 4. Reviewer agent (second model)
- **Reads:** the pull request diff
- **Writes:** review comments; fixes up to a set limit (for example 2 rounds), then hands back
- **Check:** no release-blocking findings
- **Gate:** automatic

## 5. Test agent
- **Reads:** branch
- **Runs:** `pytest -q` (characterization, contract, acceptance, regression)
- **Writes:** `reports/test-evidence.md`
- **Check:** build and tests pass
- **Gate:** QE accepts evidence

## 6. Release agent
- **Runs:** `python tools/parallel_run.py` on `recorded-traffic/`
- **Writes:** `reports/parallel_run.json`, a cohort plan (which merchants move first), and a regression test for every difference
- **Check:** parallel run matches
- **Gate:** release owner approves the merge

## Audit (runs alongside)
Traceability (story → rule → test → code), equivalence old vs new, security and PCI scan of the diff.
