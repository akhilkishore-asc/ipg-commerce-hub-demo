package com.demo.commercehub.checks;

import com.demo.commercehub.onboarding.BoardingRequest;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Loads recorded-traffic/onboarding.csv: each request with the old PL/I system's answer. */
public final class RecordedTraffic {

    public record Case(String id, BoardingRequest request, Map<String, String> old) {}

    private RecordedTraffic() {}

    public static List<Case> load() {
        try {
            List<String> lines = Files.readAllLines(RepoPaths.root().resolve("recorded-traffic/onboarding.csv"));
            String[] head = lines.get(0).split("\\|", -1);
            List<Case> cases = new ArrayList<>();
            for (String line : lines.subList(1, lines.size())) {
                if (line.isBlank()) continue;
                String[] v = line.split("\\|", -1);
                Map<String, String> row = new LinkedHashMap<>();
                for (int i = 0; i < head.length; i++) row.put(head[i], v[i]);
                Map<String, String> old = new LinkedHashMap<>();
                row.forEach((k, x) -> { if (k.startsWith("old_")) old.put(k.substring(4), x); });
                BoardingRequest req = new BoardingRequest(
                        blankToNull(row.get("req_merchant_id")),
                        blankToNull(row.get("req_legal_name")),
                        blankToNull(row.get("req_mcc")),
                        blankToNull(row.get("req_country")),
                        row.get("req_monthly_volume").isBlank() ? null : new BigDecimal(row.get("req_monthly_volume")),
                        row.get("req_years_in_business").isBlank() ? null : Integer.valueOf(row.get("req_years_in_business")));
                cases.add(new Case(row.get("case"), req, old));
            }
            return cases;
        } catch (IOException e) {
            throw new IllegalStateException(e);
        }
    }

    private static String blankToNull(String s) {
        return s == null || s.isBlank() ? null : s;
    }
}
