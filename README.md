# IPG to Commerce Hub — agent modernization demo

> **DEMO DATA ONLY.** Everything here is a small, made-up sample written for an agent demo.
> It is **not** Fiserv code, data or interfaces. The proposal deck does not name IPG's language;
> **PL/I** is used for the legacy side because it is the legacy language the deck's proof point mentions
> (700K lines of PL/I reverse engineered in 3 weeks at a digital bank). Java Spring Boot is the demo's chosen target.

## The story

`ipg-legacy/` is an old PL/I merchant-onboarding system: programs, include files, a nightly JCL batch
and fixed-width data. Its business rules live only in the code.

`commerce-hub/` is an empty Java Spring Boot service. AAVA agents read the PL/I, write the specs and
tests, build the Java, review it, test it, and prove it gives the **same answers** as the old system
on recorded traffic — with a person approving each stage.

| # | Stage | Agent | What it does in this repo | Check | Human gate |
|---|-------|-------|---------------------------|-------|------------|
| 1 | Discover | Discovery agent | Reads `ipg-legacy/`: interfaces, dependencies, business rules RULE-01 … RULE-08 | Estate coverage | Architect reviews the map |
| 2 | Specify | Spec agent | Writes stories and acceptance tests before any code | Tests trace to rules (`TraceCheckTest`) | Product owner approves |
| 3 | Build | Code agent | Builds `OnboardingService.java` against `contracts/` | Contracts pass (`ContractTest`) | Engineer reviews |
| 4 | Review | Reviewer agent | Second model reviews the pull request, repairs within a set limit | No release-blocking findings | Automatic |
| 5 | Verify | Test agent | Runs every test, writes the evidence | Build and tests pass | QE accepts evidence |
| 6 | Cut over | Release agent | Parallel run on recorded traffic, merchant cohort plan | Parallel run matches (`ParallelRunTest`) | Release owner approves |

Parallel-run differences come back as new regression tests.

## Layout

```
ipg-legacy/                 OLD — PL/I (read-only for the agents)
  src/IPGONB01.pli            main program: validate, decide, respond
  src/IPGRULES.pli            business rules: risk, pricing, daily limit, settlement
  src/IPGMST01.pli            merchant master lookups: duplicate check, next id
  src/IPGBRD01.pli            builds the 62-byte boarding record
  include/*.inc               record layouts
  jcl/IPGNIGHT.jcl            nightly batch + downstream readers (billing, settlement)
  data/MERCHANT.MASTER.dat    sample merchant master
commerce-hub/               NEW — Java 21, Spring Boot (built by the agents)
  src/main/java/.../onboarding/OnboardingService.java   empty: "not built yet"
  src/test/java/.../checks/   TraceCheckTest, ContractTest, ParallelRunTest
  src/test/java/.../acceptance/  empty — Spec agent writes these
contracts/                  API contract, boarding-file layout, consumer list
recorded-traffic/           15 requests sent to the old system, with its answers
docs/agent-pipeline.md      inputs, outputs, check and gate for each agent
```

## Run

```
cd commerce-hub
mvn -B verify
```
Before the agents run: `TraceCheckTest` passes, `ContractTest` and `ParallelRunTest` are skipped
("not built yet"). After the agents run, all three must pass.
