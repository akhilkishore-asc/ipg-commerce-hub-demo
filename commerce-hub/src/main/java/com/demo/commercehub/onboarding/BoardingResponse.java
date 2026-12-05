package com.demo.commercehub.onboarding;

import java.math.BigDecimal;

/** Onboarding response. Mirrors ipg-legacy/include/ONBRESP.inc and contracts/onboarding-api.yaml. */
public record BoardingResponse(
        String status,          // APPROVED | PENDING_REVIEW | REJECTED
        String reason,          // set only when REJECTED
        String merchantId,
        String risk,            // STANDARD | HIGH
        String pricingTier,     // SMALL | MID | LARGE
        BigDecimal pctRate,
        BigDecimal fixedFee,
        Integer dailyLimit,
        Integer settlementDays,
        String boardingRecord)  // 62 chars, see contracts/boarding-file.md
{
    public static BoardingResponse rejected(String reason) {
        return new BoardingResponse("REJECTED", reason, null, null, null, null, null, null, null, null);
    }
}
