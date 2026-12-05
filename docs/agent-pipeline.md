# Agent pipeline for this repo (DEMO)

One AAVA workflow, six agents, run in order. Each agent gets the previous agent's
output plus read access to this repo. Each stage ends at a check and a human gate.

## 1. Discovery agent — read the estate
- **Reads:** `ipg-legacy/src/*.pli`, `ipg-legacy/include/*.inc`, `ipg-legacy/jcl/IPGNIGHT.jcl`, `contracts/consumers.yaml`
- **Writes:** `docs/discovery/`
  - `interfaces.md` — inputs/outputs: request and response records, boarding file, CICS ONB1, batch job
  - `dependencies.md` — call graph (IPGONB01 → IPGRULES, IPGMST01, IPGBRD01), files read and written, downstream readers (billing IPGBIL02, settlement IPGSTL04)
  - `business-rules.md` — RULE-01 … RULE-08 in plain words, plus behaviours not labelled as rules (3-digit MCC padding, lower-case country, high risk goes to manual review, duplicate check ignores case and includes suspended merchants)
  - `coverage.md` — every legacy file and every RULE id, marked as mapped
- **Check — estate coverage:** every file in `ipg-legacy/` and every RULE id appears in the map
- **Gate:** architect reviews the map

## 2. Spec agent — define the target
- **Reads:** Discovery output, `contracts/`
- **Writes:** `docs/stories.md`; acceptance tests in `commerce-hub/src/test/java/com/demo/commercehub/acceptance/`, each with `@DisplayName("RULE-xx: …")`
- **Check — tests trace to rules:** `TraceCheckTest` passes and lists every rule as covered
- **Gate:** product owner approves

## 3. Code agent — write the change
- **Reads:** stories, acceptance tests, `contracts/`, `ipg-legacy/include/*.inc`
- **Writes:** `commerce-hub/src/main/java/com/demo/commercehub/onboarding/OnboardingService.java` (and a merchant repository loaded from the migrated merchant master) on branch `feature/commerce-hub-onboarding`; opens a pull request
- **Check — contracts pass:** `ContractTest`
- **Gate:** engineer reviews

## 4. Reviewer agent — second model
- **Reads:** pull request diff, Discovery rules
- **Writes:** review comments; fixes up to 2 rounds, then hands back
- **Check:** no release-blocking findings
- **Gate:** automatic

## 5. Test agent — prove it works
- **Runs:** `mvn -B verify` (trace, contract, acceptance, regression)
- **Writes:** `docs/evidence/test-evidence.md`
- **Check:** build and tests pass
- **Gate:** QE accepts evidence

## 6. Release agent — release and run
- **Runs:** `ParallelRunTest` — all 15 recorded requests, old PL/I answers vs new Java answers
- **Writes:** `target/parallel-run-report.txt`, a merchant cohort plan, and one regression test per difference
- **Check:** parallel run matches
- **Gate:** release owner approves the merge

## Audit (alongside)
Traceability (story → rule → test → code), equivalence old vs new, security and PCI scan of the diff.
