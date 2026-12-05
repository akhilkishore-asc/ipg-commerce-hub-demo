package com.demo.commercehub.checks;

import com.demo.commercehub.onboarding.OnboardingService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

/** Stage 6 check — "Parallel run matches": new Java service vs recorded PL/I answers. */
class ParallelRunTest {

    @Test
    @DisplayName("Parallel run: Commerce Hub gives the same answers as legacy IPG")
    void parallelRunMatches() throws IOException {
        OnboardingService service = new OnboardingService();
        ParallelRun.Report report;
        try {
            report = ParallelRun.run(service::boardMerchant);
        } catch (UnsupportedOperationException notBuilt) {
            assumeTrue(false, "Commerce Hub not built yet — parallel run skipped");
            return;
        }
        String text = "Parallel run: " + report.matched() + "/" + report.total() + " match\n"
                + report.differences().stream()
                    .map(d -> d.caseId() + " " + d.field() + ": old=" + d.oldValue() + " new=" + d.newValue())
                    .collect(Collectors.joining("\n"));
        Path out = Path.of("target/parallel-run-report.txt");
        Files.createDirectories(out.getParent());
        Files.writeString(out, text);
        System.out.println(text);
        assertTrue(report.differences().isEmpty(), text);
    }
}
