# ipg-legacy — IPG merchant onboarding in PL/I (DEMO DATA)

Sample legacy code written for the agent demo. **Not Fiserv code.** The deck does not
name IPG's language; PL/I is used here because it is the legacy language the deck's
proof point mentions.

| File | What it is |
|------|-----------|
| `src/IPGONB01.pli` | Main program: reads requests, validates, decides, writes response + boarding record |
| `src/IPGRULES.pli` | Business rules: risk, pricing, daily limit, settlement (RULE-02 … RULE-08) |
| `src/IPGMST01.pli` | Merchant master lookups: duplicate check, next merchant id |
| `src/IPGBRD01.pli` | Builds the 62-byte boarding record |
| `include/*.inc` | Record layouts (request, response, boarding record, merchant master) |
| `jcl/IPGNIGHT.jcl` | Nightly batch job and its downstream readers (billing, settlement) |
| `data/MERCHANT.MASTER.dat` | Sample merchant master |

There is no PL/I compiler in CI. The old system's answers are kept as recorded
traffic in `recorded-traffic/onboarding.csv`; the new Java service is checked against them.
