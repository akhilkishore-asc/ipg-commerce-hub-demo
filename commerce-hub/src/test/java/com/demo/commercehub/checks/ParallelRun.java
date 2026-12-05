package com.demo.commercehub.checks;

import com.demo.commercehub.onboarding.BoardingRequest;
import com.demo.commercehub.onboarding.BoardingResponse;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;

/**
 * Parallel run: send every recorded request to the new service and compare
 * each answer field with what the old PL/I system answered.
 */
public final class ParallelRun {

    /** Fields the release owner has agreed may differ. Empty = everything must match. */
    public static final Set<String> AGREED_DIFFERENCES = Set.of();

    public record Difference(String caseId, String field, String oldValue, String newValue) {}
    public record Report(int total, int matched, List<Difference> differences) {}

    private ParallelRun() {}

    public static Report run(Function<BoardingRequest, BoardingResponse> newService) {
        List<RecordedTraffic.Case> cases = RecordedTraffic.load();
        List<Difference> diffs = new ArrayList<>();
        int matched = 0;
        for (RecordedTraffic.Case c : cases) {
            Map<String, String> now = asFields(newService.apply(c.request()));
            boolean same = true;
            for (Map.Entry<String, String> e : c.old().entrySet()) {
                if (AGREED_DIFFERENCES.contains(e.getKey())) continue;
                String oldV = norm(e.getValue());
                String newV = norm(now.get(e.getKey()));
                if (!oldV.equals(newV)) {
                    diffs.add(new Difference(c.id(), e.getKey(), oldV, newV));
                    same = false;
                }
            }
            if (same) matched++;
        }
        return new Report(cases.size(), matched, diffs);
    }

    static Map<String, String> asFields(BoardingResponse r) {
        Map<String, String> m = new LinkedHashMap<>();
        m.put("status", str(r.status()));
        m.put("reason", str(r.reason()));
        m.put("risk", str(r.risk()));
        m.put("pricing_tier", str(r.pricingTier()));
        m.put("pct_rate", str(r.pctRate()));
        m.put("fixed_fee", str(r.fixedFee()));
        m.put("daily_limit", str(r.dailyLimit()));
        m.put("settlement_days", str(r.settlementDays()));
        m.put("boarding_record", str(r.boardingRecord()));
        return m;
    }

    private static String str(Object o) { return o == null ? "" : o.toString(); }

    /** 2.9 and 2.90 are the same answer. */
    private static String norm(String s) {
        if (s == null) return "";
        try {
            if (s.matches("-?\\d+\\.\\d+")) return new BigDecimal(s).stripTrailingZeros().toPlainString();
        } catch (NumberFormatException ignored) { }
        return s;
    }
}
