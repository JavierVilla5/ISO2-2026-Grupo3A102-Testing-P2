# Plan – T5 – JUnit tests of Step 3 (#15, #16)

| | |
|---|---|
| **Issues** | #15, #16 · branch `hotfix/short-description` created from `develop` by a member (rule 7) |
| **Step** | Step 3 – JUnit tests (Pair 1) · issue #161 of the main repository |
| **Specification** | the 115 cases of [TW.02.01-test-design.md](../../TW.02.01-test-design.md), statement ET.02.03 and table Q of the [README](../../README.md) |
| **Decisions** | D-001 (branches), D-002 (Pair 1 writes Step 3), D-004 (coverage), D-005 (JUnit 6, one method per case), D-006 (process), D-010 (English), D-011 (issues in progress) |
| **Plan approved by** | Ignacio, 29/11/2026 |

## Questions and answers
Asked and answered while fixing the review of pull request #30 (Marcos, 29/11/2026).
- **Q:** One plan and one branch for #15 and #16, or one each? **A:** One of each, as T4 did with #12–#14: both issues are the same JUnit suite of one catalogue, written on the same `hotfix` branch.
- **Q:** May the production code change? **A:** No. The program is frozen (D-007) and Step 3 only adds tests, the JaCoCo check and its reports.
- **Q:** What happens when a case of the PDF and the program disagree? **A:** The test keeps the expected result of the PDF and the case is reported to Pair 3 and Pair 2; no expected value is changed to make a test pass (rule 17). The 108 cases of the constructor and `select` were checked row by row against the program of `develop` and they agree.
- **Q:** Why is the `@DisplayName` of the cases of `run` an exact text and not only a result? **A:** `run` prints questions, messages and the result, and its unit is the printed output (section 2 of the design), so the whole text is the expected result of the case.

## Files
| File | Action | What |
|---|---|---|
| `src/test/java/es/uclm/iso2/scholarships/domain/StudentTest.java` | change | TC-001 to TC-017: the constructor and the five getters (17 methods) |
| `src/test/java/es/uclm/iso2/scholarships/domain/ScholarshipSelectorTest.java` | change | TC-018 to TC-108: `select`, the pairwise rows, the Q1 conflicts and the decision and MC/DC cases (91 methods) |
| `src/test/java/es/uclm/iso2/scholarships/ui/ScholarshipConsoleTest.java` | create | TC-109 to TC-115: `run` and `main` (7 methods) |
| `pom.xml` | change | `<haltOnFailure>true</haltOnFailure>` (D-004) |
| `README.md` | change | the note of the section *Build and test*: the coverage check now fails the build below 80 % |
| `doc/plans/T5-junit-tests.md` | create | this plan |

No production code is changed.

## Steps
Tick each step with the hash of its commit (green `mvn -B verify`).
- [x] 1. `StudentTest`: TC-001 to TC-017. `6e06a33`
- [x] 2. `ScholarshipSelectorTest`: TC-018 to TC-108. `6fbaa4c`
- [x] 3. `ScholarshipConsoleTest`: TC-109 to TC-115. `50f51d1`
- [x] 4. `pom.xml` with `haltOnFailure` `true`, the note of the README and `mvn -B verify` green with at least 80 % of lines. `9208f27`, `0de77e8`
- [x] 5. This plan with the hashes and the Status (this commit)

## Verification
- [x] The 115 cases of the PDF have one method each, with an English `@DisplayName` and arrange, act, assert (rule 17).
- [x] The expected results of the 108 cases of the constructor and `select` match the program of `develop`.
- [x] `mvn -B verify` is green with at least 80 % of lines: 115 tests, 0 failures, and 78 of 78 lines covered (100 %), so the JaCoCo check passes with `haltOnFailure` set to `true` (Maven 3.9.16 and JDK 21).
- [x] Every point of #15, #16 and #8 is checked.
- [x] The wiki page *Test reports* has the Surefire and JaCoCo results: 115 tests, 0 failures, 100 % of lines and of branches.

## Status
- **In progress:** nothing
- **Next step:** approve and merge the pull request (Marcos); after the merge, move #15, #16 and #8 to *Done* and tick issue #161 of the main repository (rules 8 and 23, D-013)
- **Open questions:** none
- **Last update:** 29/11/2026, Ignacio's agent
