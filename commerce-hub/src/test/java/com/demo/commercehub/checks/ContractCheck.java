package com.demo.commercehub.checks;

import com.demo.commercehub.onboarding.BoardingResponse;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/** Checks a response against contracts/onboarding-api.yaml and contracts/boarding-file.md. */
public final class ContractCheck {
    private ContractCheck() {}

    public static List<String> violations(BoardingResponse r) {
        List<String> v = new ArrayList<>();
        if (r.status() == null) { v.add("status is required"); return v; }
        if (!Set.of("APPROVED", "PENDING_REVIEW", "REJECTED").contains(r.status())) v.add("status not allowed: " + r.status());
        if ("REJECTED".equals(r.status())) {
            if (r.reason() == null || r.reason().isBlank()) v.add("REJECTED needs a reason");
            return v;
        }
        if (r.merchantId() == null || !r.merchantId().matches("IPG\\d{7}")) v.add("merchant_id must be IPG + 7 digits");
        if (!Set.of("STANDARD", "HIGH").contains(String.valueOf(r.risk()))) v.add("risk not allowed: " + r.risk());
        if (!Set.of("SMALL", "MID", "LARGE").contains(String.valueOf(r.pricingTier()))) v.add("pricing_tier not allowed: " + r.pricingTier());
        if (r.pctRate() == null || r.fixedFee() == null) v.add("pct_rate and fixed_fee are required");
        if (r.dailyLimit() == null || r.dailyLimit() < 500 || r.dailyLimit() % 100 != 0) v.add("daily_limit must be >= 500 and a multiple of 100");
        String b = r.boardingRecord();
        if (b == null || b.length() != 62) { v.add("boarding_record must be 62 characters"); return v; }
        if (!b.substring(0, 10).trim().equals(r.merchantId())) v.add("boarding_record 0-9 must be merchant_id");
        if (!b.substring(10, 40).equals(b.substring(10, 40).toUpperCase())) v.add("boarding_record 10-39 must be upper case");
        if (!b.substring(40, 44).matches("\\d{4}")) v.add("boarding_record 40-43 must be a 4-digit MCC");
        if (!b.substring(46, 47).equals("HIGH".equals(r.risk()) ? "H" : "S")) v.add("boarding_record 46 must be H or S matching risk");
        if (!b.substring(47, 62).matches("\\d{15}")) v.add("boarding_record 47-61 must be digits");
        return v;
    }
}
