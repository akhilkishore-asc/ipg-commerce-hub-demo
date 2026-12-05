# commerce-hub — target service (Java 21, Spring Boot) — DEMO

Empty on purpose: `OnboardingService.boardMerchant` throws "not built yet".
The Code agent builds it in stage 3. `POST /merchants` replaces CICS transaction ONB1
and the IPGNIGHT batch step.

Checks already in place (`src/test/java/com/demo/commercehub/checks`):

| Test | Deck check | Skips until built? |
|------|-----------|--------------------|
| `TraceCheckTest` | Tests trace to rules | No |
| `ContractTest` | Contracts pass | Yes |
| `ParallelRunTest` | Parallel run matches (old PL/I answers vs new Java) | Yes |

Run: `mvn -B verify`
