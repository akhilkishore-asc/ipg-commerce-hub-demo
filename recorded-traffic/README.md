# Recorded traffic (DEMO DATA)

`requests.json` — 15 sample onboarding requests, chosen to hit every rule and edge case
(blocked MCC, unsupported country, duplicate merchant, zero volume, missing field,
tier boundaries at 25,000 and 250,000, new business, long name, 3-digit MCC, lower-case country).

`onboarding.jsonl` — each request with the answer the legacy service gave.
`tools/parallel_run.py` replays these against Commerce Hub and compares.
Re-record with `python tools/record_traffic.py`.
