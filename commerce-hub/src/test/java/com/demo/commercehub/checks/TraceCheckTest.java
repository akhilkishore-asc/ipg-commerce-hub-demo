package com.demo.commercehub.checks;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

/** Stage 2 check — "Tests trace to rules". */
class TraceCheckTest {

    @Test
    @DisplayName("Trace: every acceptance test names a RULE found in the legacy PL/I")
    void testsTraceToRules() {
        TraceCheck.Result r = TraceCheck.run();
        System.out.println("Rules in legacy: " + r.rulesInLegacy().size()
                + " | covered by acceptance tests: " + r.covered().size()
                + " | not covered: " + r.notCovered());
        assertTrue(r.testsWithoutRule().isEmpty(),
                "Acceptance tests without a valid RULE id: " + r.testsWithoutRule());
    }
}
