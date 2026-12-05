package com.demo.commercehub.onboarding;

import java.math.BigDecimal;

/** Onboarding request. Mirrors ipg-legacy/include/ONBREQ.inc and contracts/onboarding-api.yaml. */
public record BoardingRequest(
        String merchantId,
        String legalName,
        String mcc,
        String country,
        BigDecimal monthlyVolume,
        Integer yearsInBusiness) {
}
