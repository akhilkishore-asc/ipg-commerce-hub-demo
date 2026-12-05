# IPG to Commerce Hub — agent demo repo

> **DEMO DATA ONLY.** Everything in this repo is a small, made-up sample written for an agent demo.
> It is **not** Fiserv code, data or interfaces. Merchant names, IDs, fees and rules are invented.

This repo gives the AAVA agent workflow something real to read, change, test and release.
It follows the six-stage pipeline in the Ascendion modernization proposal:

| # | Stage | Agent | What it does in this repo | Check | Human gate |
|---|-------|-------|---------------------------|-------|------------|
| 1 | Discover | Discovery agent | Reads `ipg-legacy/`, lists interfaces, dependencies and business rules | Estate coverage | Architect reviews the map |
| 2 | Specify | Spec agent | Writes stories and acceptance tests in `tests/acceptance/` before any code | Tests trace to rules | Product owner approves |
| 3 | Build | Code agent | Fills in `commerce-hub/onboarding/` against `contracts/` | Contracts pass | Engineer reviews |
| 4 | Review | Reviewer agent | Second model reviews the pull request, repairs within a set limit | No release-blocking findings | Automatic |
| 5 | Verify | Test agent | Runs acceptance, contract and regression tests | Build and tests pass | QE accepts evidence |
| 6 | Cut over | Release agent | Runs `tools/parallel_run.py` on recorded traffic, plans merchant cohorts | Parallel run matches | Release owner approves |

Parallel-run differences come back as new tests (`tests/regression/`).

## Layout

```
ipg-legacy/          the "old" IPG onboarding service (source of truth today)
  onboarding_service.py   entry point: board_merchant(request)
  rules.py                business rules buried in code (risk, pricing, limits)
  merchant_store.py       flat-file merchant store
  boarding_file.py        fixed-width boarding file sent to downstream consumers
  data/merchants.csv      sample merchant records
commerce-hub/        the "new" target service (empty — the Code agent builds it)
contracts/           API contract, boarding-file contract, consumer list
recorded-traffic/    real requests sent to the old service, with its answers
tests/               characterization tests on legacy, contract tests on the new service
tools/               parallel_run.py (old vs new), trace_check.py (tests ↔ rules)
docs/                agent-pipeline.md (inputs, outputs, checks and gates per agent)
```

## Run locally

```
pip install -r requirements.txt
pytest -q                         # legacy tests pass; Commerce Hub tests skip until built
python tools/parallel_run.py      # old vs new on recorded traffic
python tools/trace_check.py       # every acceptance test points to a business rule
```
