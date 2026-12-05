# Recorded traffic (DEMO DATA)

`onboarding.csv` — 15 onboarding requests sent to the old PL/I service (IPGONB01),
with the answer it gave. `|`-separated. Columns starting `req_` are the request,
columns starting `old_` are the old system's answer.

The cases were chosen to hit every rule and edge case:
blocked MCC, unsupported country, duplicate merchant, zero volume, missing field,
tier boundaries at 25,000 and 250,000, new business, high-risk categories,
a name longer than 30 characters, a 3-digit MCC and a lower-case country code.

The parallel run (`ParallelRunTest`) sends each request to the new Java service
and compares every `old_` column.
