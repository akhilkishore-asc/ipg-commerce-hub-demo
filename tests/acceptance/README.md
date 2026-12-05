# Acceptance tests

Empty on purpose. The Spec agent writes them in stage 2, **before** any Commerce Hub code.
Each test's docstring must start with the rule it covers, e.g. `"""RULE-02: fuel merchants are high risk."""`.
`tools/trace_check.py` fails the build if a test has no valid rule id.
Tests should import `onboarding.service` (Commerce Hub).
