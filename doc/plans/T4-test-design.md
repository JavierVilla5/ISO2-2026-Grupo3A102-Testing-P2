# Plan – T4 – Test design (#12, #13, #14)

| | |
|---|---|
| **Issues** | #12, #13, #14 · branch `feature/test-design` |
| **Step** | Step 2 – Test design (Pair 3) · issue #160 of the main repository |
| **Specification** | statement ET.02.03 and table Q of the [README](../../README.md) |
| **Decisions** | D-001, D-002, D-006, D-007, D-010 |
| **Plan approved by** | David, 29/11/2026 |

## Questions and answers
- **Q:** One branch and pull request for the three section issues, or one each? **A:** One, because the sections are one document and one PDF.

## Files
| File | Action | What |
|---|---|---|
| `TW.02.01-test-design.md` | create | The 10 sections of TW.02.01 and the test cases |
| `ISO2-2026-Grupo3A102-Testing-P2.pdf` | create | The same design as PDF |

No production code and no test is changed.

## Steps
Tick each step with the hash of its commit (green `mvn -B verify`).
- [x] 1. Sections 1–4 and the rest of the design in `TW.02.01-test-design.md`. `898464f`
- [x] 2. PDF `ISO2-2026-Grupo3A102-Testing-P2.pdf`. `0339af6`

## Verification
- [x] Every point of the issues is checked.
- [x] The expected results of the constructor and `select` cases match the program on `develop` (`2d50e72`).
- [x] Pairwise checked with PICT 3.7.4.
- [x] `mvn -B verify` is green.

## Status
- **In progress:** nothing
- **Next step:** review and approval of the pull request to `develop`
- **Open questions:** none
- **Last update:** 29/11/2026, David
