/**
 * Acceptance tests — EMPTY ON PURPOSE.
 *
 * The Spec agent writes them in stage 2, BEFORE any Commerce Hub code.
 * Each test names the legacy rule it covers:
 *
 *   @Test
 *   @DisplayName("RULE-02: fuel merchants are high risk")
 *   void fuelMerchantIsHighRisk() { ... }
 *
 * TraceCheckTest fails the build if a test here has no valid RULE id.
 */
package com.demo.commercehub.acceptance;
