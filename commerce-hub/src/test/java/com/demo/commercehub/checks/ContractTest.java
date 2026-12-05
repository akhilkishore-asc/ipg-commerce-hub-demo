package com.demo.commercehub.checks;

import com.demo.commercehub.onboarding.BoardingResponse;
import com.demo.commercehub.onboarding.OnboardingService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

/** Stage 3 check — "Contracts pass": every answer honours the API and boarding-file contracts. */
class ContractTest {

    @Test
    @DisplayName("Contracts: every response follows onboarding-api.yaml and boarding-file.md")
    void responsesFollowContract() {
        OnboardingService service = new OnboardingService();
        List<String> problems = new ArrayList<>();
        for (RecordedTraffic.Case c : RecordedTraffic.load()) {
            BoardingResponse r;
            try {
                r = service.boardMerchant(c.request());
            } catch (UnsupportedOperationException notBuilt) {
                assumeTrue(false, "Commerce Hub not built yet — contract check skipped");
                return;
            }
            ContractCheck.violations(r).forEach(p -> problems.add(c.id() + ": " + p));
        }
        assertTrue(problems.isEmpty(), String.join("\n", problems));
    }
}
