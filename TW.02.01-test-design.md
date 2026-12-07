# TW.02.01 – Test design of Problem 2 (Scholarships) – Step 2 – Pair 3 (Denis-Alexandru Ionescu Telibasa, Rodrigo Muñoz Martín, David Calzado Olmo)

| Step | Responsible pair |
|---|---|
| 1. Program | Pair 2 (Adam Gouram El Bouhali, Javier Villanueva Crespo) |
| 2. Test design | Pair 3 (Denis-Alexandru Ionescu Telibasa, Rodrigo Muñoz Martín, David Calzado Olmo) |
| 3. JUnit tests | Pair 1 (Marcos Loro Carrasco, Ignacio Romero Torres) |

**Baseline.** Statement ET.02.03; code and decisions Q1–Q8 of the README on `develop` (`2d50e72`) of ISO2-2026-Grupo3A102-Testing-P2; main repository issue #160. Each test case (TC) is one test method for Pair 1.

## 1. Pseudocode

```text
Student(gpa, income, distance, disability, siblings)
    if gpa is not finite OR gpa < 0 OR gpa > 10: throw "GPA must be between 0 and 10"
    if income is not finite OR income < 0: throw "Family income must be 0 or more"
    if distance is not finite OR distance < 0: throw "Distance must be 0 or more"
    if disability < 0 OR disability > 100: throw "Disability degree must be between 0 and 100"
    if siblings < 0: throw "Number of siblings must be 0 or more"
    store the five values

ScholarshipSelector.select(student)
    if student is null: throw "Student must not be null"
    if gpa >= 8.5 AND income < 30000: return EXCELLENCE
    if gpa >= 6.5 AND gpa < 8.5 AND income < 20000 AND distance > 50: return RESIDENCE
    if gpa >= 5.0 AND income < 15000 AND siblings >= 3: return LARGE_FAMILY
    if disability >= 33 AND gpa >= 5.0: return INCLUSION
    return NONE

ScholarshipConsole.run(in, out)
    try
        repeat
            read gpa, income, distance (repeat each one while it is not a number)
            read disability, siblings (repeat each one while it is not a whole number)
            try: student = Student(...); leave the loop
            catch IllegalArgumentException: print its message
        print "Scholarship: " + select(student)
    catch NoSuchElementException: print "The input ended before all the data were typed."

ScholarshipConsole.main(args)
    run(standard input, standard output)
```

## 2. Test units
| Case-table name | Unit under test | Observation |
|---|---|---|
| Constructor | `Student(double, double, double, int, int)` | Catch the exception, or check the five getters |
| select | `ScholarshipSelector.select(Student)` | Returned `Scholarship` or exception |
| run | `ScholarshipConsole.run(InputStream, PrintStream)` | Captured output; it also exercises the private `readStudent`, `readDouble` and `readInt` |
| main | `ScholarshipConsole.main(String[])` | Captured standard output |

## 3. Variables

| Method | Input or state read | Output |
|---|---|---|
| Constructor | gpa, familyIncome, distance (double); disabilityDegree, siblings (int) | Object with the five values, or IllegalArgumentException |
| Getters | Stored value | The same value |
| select | student (nullable); through it the five stored values | EXCELLENCE, RESIDENCE, LARGE_FAMILY, INCLUSION, NONE or IllegalArgumentException |
| run | Lines of the input stream, end of input | Questions, messages and result printed |
| main | args (not used), standard input | Printed text |

## 4. Test values per variable

**Equivalence** takes a representative of a class. **Boundary** takes the limit and the nearest value of the next class. **Error guessing** takes values that usually cause defects. In the case tables, a row of five values is always written in the order gpa, income, distance, disability, siblings.

### Constructor
| Variable | Equivalence classes | Test values and technique |
|---|---|---|
| gpa | [0, 10] valid; below 0; above 10; not finite | 0, 10 (Boundary); -0.1, 10.1 (Boundary); 7 (Equivalence); NaN, +Inf (Error guessing) |
| income | [0, +) valid; below 0; not finite | 0, -0.01 (Boundary); 1000 (Equivalence); NaN, -Inf (Error guessing) |
| distance | [0, +) valid; below 0; not finite | 0, -0.1 (Boundary); 10 (Equivalence); NaN, +Inf (Error guessing) |
| disability | [0, 100] valid; below 0; above 100 | 0, 100, -1, 101 (Boundary) |
| siblings | [0, +) valid; below 0 | 0, -1 (Boundary); 1 (Equivalence) |

7, 1000, 10 and 1 are neutral valid values: they go next to the single invalid value of a case. The constructor checks the values in order and stops at the first invalid one, so a case with two invalid values would hide the second one.

### select
| Variable | Equivalence classes | Test values and technique |
|---|---|---|
| student | Absent; present | null (Error guessing); a valid student (Equivalence) |
| gpa | [0, 5); [5, 6.5); [6.5, 8.5); [8.5, 10] | 0, 4.9, 5.0, 6.4, 6.5, 8.4, 8.5, 10 (Boundary); 8.45 (Error guessing, gap of the statement, Q2) |
| income | [0, 15000); [15000, 20000); [20000, 30000); [30000, +) | 0, 14999.99, 15000, 19999.99, 20000, 29999.99, 30000 (Boundary) |
| distance | [0, 50]; (50, +) | 0, 50, 50.1 (Boundary) |
| disability | [0, 33); [33, 100] | 0, 32, 33 (Boundary) |
| siblings | [0, 3); [3, +) | 2, 3 (Boundary) |

Four more cases (Error guessing) give students who meet several scholarships at once, to check the order of Q1.

### run and main
| Variable | Equivalence classes | Test values and technique |
|---|---|---|
| input of run | All correct; text where a decimal is expected; text where a whole number is expected; data rejected by the domain; empty input; input cut in the middle | One transcript per class, R1 (Equivalence) and R2–R6 (Error guessing) |
| args / input of main | Correct input | One transcript (Equivalence) |

## 5. Maximum number of test cases (combinatorial)

| Method | Product of the number of values | Maximum |
|---|---|---|
| Constructor | 6 × 4 × 4 × 4 × 2 (neutral values not counted) | 768 |
| select | 9 × 7 × 3 × 3 × 2 + 1 (null) | 1135 |
| run | 6 transcripts | 6 |
| main | 1 transcript | 1 |
| **Total** |  | **1910** |

## 6. Each use

Every value of section 4 appears at least once. The minimum is the number of values of the largest variable; in the constructor each invalid value needs its own case.

| Method | Minimum | Cases (TC) |
|---|---|---|
| Constructor | 2 valid + 13 invalid = 15 | 001–015 |
| select | 9 + 1 (null) | 018–027 |
| run | 6 | 109–114 |
| main | 1 | 115 |
| **Total** | **32** |  |

## 7. Pairwise

We used the AETG algorithm (T.04, slide 44): all the pairs start as not covered; each new row starts with the value that is in more uncovered pairs, the other variables are visited in random order and each one takes the value that covers more new pairs. We build 50 candidate rows per step (random seed 160), keep the best one and repeat until no pair is left.

In the constructor, pairwise is applied to the valid values (19 pairs). The 13 invalid values are added one per case, because a pair of two invalid values can never be observed.

| Method | Pairs covered | Rows | Cases (TC) |
|---|---|---|---|
| Constructor | 19 / 19 (valid values) | 4 + 13 | 001–017 |
| select | 212 / 212 | 63 | 024, 028–089 |

The two largest variables of `select` (gpa 9 values, income 7) need at least 63 rows, and AETG needed 63. `run` and `main` have one variable, so they have no pairs. The annex gives the PICT models to check the result.

## 8. Decision coverage

Each decision is true and false at least once.

| ID | Decision | True case | False case |
|---|---|---|---|
| C1 | Constructor: GPA not valid | TC-005 | TC-001 |
| C2 | Constructor: income not valid | TC-008 | TC-001 |
| C3 | Constructor: distance not valid | TC-011 | TC-001 |
| C4 | Constructor: disability not valid | TC-013 | TC-001 |
| C5 | Constructor: siblings < 0 | TC-015 | TC-001 |
| S0 | select: student is null | TC-027 | TC-094 |
| S1 | select: Excellence | TC-094 | TC-095 |
| S2 | select: Residence | TC-097 | TC-098 |
| S3 | select: Large family | TC-102 | TC-103 |
| S4 | select: Inclusion | TC-106 | TC-107 |

`run` has no `if`. Its loops and `catch` blocks are covered by 109–114: not a number (R2, R3), rejected data (R4), end of input (R5, R6) and normal flow (R1). `main` is covered by TC-115.

## 9. MC/DC coverage

For each condition there are two cases where only that condition changes and the result of the decision changes with it. In OR decisions the other conditions are false; in AND decisions they are true.

| Decision | Condition | Condition false | Condition true |
|---|---|---|---|
| C1 | A: gpa not finite | TC-001 | TC-005 |
| C1 | B: gpa < 0 | TC-001 | TC-003 |
| C1 | C: gpa > 10 | TC-001 | TC-004 |
| C2 | A: income not finite | TC-001 | TC-008 |
| C2 | B: income < 0 | TC-001 | TC-007 |
| C3 | A: distance not finite | TC-001 | TC-011 |
| C3 | B: distance < 0 | TC-001 | TC-010 |
| C4 | A: disability < 0 | TC-001 | TC-013 |
| C4 | B: disability > 100 | TC-001 | TC-014 |
| S1 | A: gpa >= 8.5 | TC-095 | TC-094 |
| S1 | B: income < 30000 | TC-096 | TC-094 |
| S2 | A: gpa >= 6.5 | TC-098 | TC-097 |
| S2 | B: gpa < 8.5 | Not possible | TC-097 |
| S2 | C: income < 20000 | TC-099 | TC-097 |
| S2 | D: distance > 50 | TC-100 | TC-097 |
| S3 | A: gpa >= 5.0 | TC-103 | TC-102 |
| S3 | B: income < 15000 | TC-104 | TC-102 |
| S3 | C: siblings >= 3 | TC-105 | TC-102 |
| S4 | A: disability >= 33 | TC-107 | TC-106 |
| S4 | B: gpa >= 5.0 | TC-108 | TC-106 |

**S2, condition B cannot be shown.** To make only `gpa < 8.5` false we need gpa >= 8.5 and income < 20000, but then S1 (income < 30000) is already true and S2 is never reached. If income is 30000 or more, S2 is reached but condition C is false too. So B never changes the result of the program: it is redundant after S1. The false value of B is still executed by TC-101 (needed for branch coverage), but it does not give an MC/DC pair.

C5 has a single condition, so section 8 is enough.

## 10. Comments

| Set | Cases |
|---|---|
| Maximum (combinatorial) | 1910 |
| Each use | 32 |
| Pairwise (constructor and select) | 80 |
| Cases that take part in decision coverage | 34 |
| Cases that take part in MC/DC | 24 |
| **Distinct cases of the catalogue** | **115** |

- Pairwise reduces `select` from 1134 combinations to 63 rows and still covers every pair of values.
- Each use is very small, but it does not guarantee that every scholarship is returned. That is why the decision and MC/DC cases were added: they reach the five results and the exception.
- Neither each use nor pairwise guarantees decision coverage: it depends on which values happen to be together in a row.
- The program has simple `if` statements in the order of Q1, so the decisions and the test cases map directly. The same order makes condition `gpa < 8.5` of Residence redundant (section 9).
- The constructor stops at the first invalid value, so invalid values are tested one at a time.
- This is the coverage of the design. The line coverage of JaCoCo (at least 80 %) is measured by Pair 1 in Step 3. The empty constructor of `ScholarshipSelector` and the console classes are executed by these cases.

## Test cases

Notation: for the constructor and `select`, the input is gpa, income, distance, disability, siblings. `NaN`, `+Inf` and `-Inf` are `Double.NaN`, `Double.POSITIVE_INFINITY` and `Double.NEGATIVE_INFINITY`. In `select` cases, create the `Student` with those values and call `select`. For `run`, each slash separates input lines.

### Constructor

| ID | Input | Expected result | Technique |
|---|---|---|---|
| TC-001 | 0, 0, 0, 0, 0 | Object created; the five getters return the inputs | Each use; Pairwise; Decision; MC/DC; Boundary |
| TC-002 | 10, 0, 0, 100, 0 | Object created; the five getters return the inputs | Each use; Pairwise; Boundary |
| TC-003 | -0.1, 1000, 10, 0, 1 | IllegalArgumentException: GPA must be between 0 and 10 | Each use; Pairwise; Decision; MC/DC; Boundary |
| TC-004 | 10.1, 1000, 10, 0, 1 | IllegalArgumentException: GPA must be between 0 and 10 | Each use; Pairwise; Decision; MC/DC; Boundary |
| TC-005 | NaN, 1000, 10, 0, 1 | IllegalArgumentException: GPA must be between 0 and 10 | Each use; Pairwise; Decision; MC/DC; Error guessing; Boundary |
| TC-006 | +Inf, 1000, 10, 0, 1 | IllegalArgumentException: GPA must be between 0 and 10 | Each use; Pairwise; Error guessing; Boundary |
| TC-007 | 7, -0.01, 10, 0, 1 | IllegalArgumentException: Family income must be 0 or more | Each use; Pairwise; Decision; MC/DC; Boundary |
| TC-008 | 7, NaN, 10, 0, 1 | IllegalArgumentException: Family income must be 0 or more | Each use; Pairwise; Decision; MC/DC; Error guessing; Boundary |
| TC-009 | 7, -Inf, 10, 0, 1 | IllegalArgumentException: Family income must be 0 or more | Each use; Pairwise; Error guessing; Boundary |
| TC-010 | 7, 1000, -0.1, 0, 1 | IllegalArgumentException: Distance must be 0 or more | Each use; Pairwise; Decision; MC/DC; Boundary |
| TC-011 | 7, 1000, NaN, 0, 1 | IllegalArgumentException: Distance must be 0 or more | Each use; Pairwise; Decision; MC/DC; Error guessing; Boundary |
| TC-012 | 7, 1000, +Inf, 0, 1 | IllegalArgumentException: Distance must be 0 or more | Each use; Pairwise; Error guessing; Boundary |
| TC-013 | 7, 1000, 10, -1, 1 | IllegalArgumentException: Disability degree must be between 0 and 100 | Each use; Pairwise; Decision; MC/DC; Boundary |
| TC-014 | 7, 1000, 10, 101, 1 | IllegalArgumentException: Disability degree must be between 0 and 100 | Each use; Pairwise; Decision; MC/DC; Boundary |
| TC-015 | 7, 1000, 10, 0, -1 | IllegalArgumentException: Number of siblings must be 0 or more | Each use; Pairwise; Decision; Boundary |
| TC-016 | 0, 0, 0, 100, 0 | Object created; the five getters return the inputs | Pairwise; Boundary |
| TC-017 | 10, 0, 0, 0, 0 | Object created; the five getters return the inputs | Pairwise; Boundary |

### select

| ID | Input | Expected result | Technique |
|---|---|---|---|
| TC-018 | 0, 0, 0, 0, 2 | NONE | Each use; Boundary |
| TC-019 | 4.9, 14999.99, 50, 32, 3 | NONE | Each use; Boundary |
| TC-020 | 5.0, 15000, 50.1, 33, 2 | INCLUSION | Each use; Boundary |
| TC-021 | 6.4, 19999.99, 0, 0, 3 | NONE | Each use; Boundary |
| TC-022 | 6.5, 20000, 50, 32, 2 | NONE | Each use; Boundary |
| TC-023 | 8.4, 29999.99, 50.1, 33, 3 | INCLUSION | Each use; Boundary |
| TC-024 | 8.45, 30000, 0, 0, 2 | NONE | Each use; Pairwise; Error guessing; Boundary |
| TC-025 | 8.5, 0, 50, 32, 3 | EXCELLENCE | Each use; Boundary |
| TC-026 | 10, 14999.99, 50.1, 33, 2 | EXCELLENCE | Each use; Boundary |
| TC-027 | student = null | IllegalArgumentException: Student must not be null | Each use; Error guessing; Decision |
| TC-028 | 8.4, 29999.99, 50.1, 33, 2 | INCLUSION | Pairwise; Boundary |
| TC-029 | 4.9, 14999.99, 50.1, 0, 3 | NONE | Pairwise; Boundary |
| TC-030 | 5.0, 15000, 50, 33, 3 | INCLUSION | Pairwise; Boundary |
| TC-031 | 8.45, 15000, 0, 32, 2 | NONE | Pairwise; Error guessing; Boundary |
| TC-032 | 6.4, 0, 50, 0, 2 | NONE | Pairwise; Boundary |
| TC-033 | 10, 20000, 0, 0, 3 | EXCELLENCE | Pairwise; Boundary |
| TC-034 | 6.5, 19999.99, 50.1, 32, 3 | RESIDENCE | Pairwise; Boundary |
| TC-035 | 4.9, 30000, 50, 32, 2 | NONE | Pairwise; Boundary |
| TC-036 | 0, 14999.99, 0, 33, 2 | NONE | Pairwise; Boundary |
| TC-037 | 8.5, 20000, 50, 33, 2 | EXCELLENCE | Pairwise; Boundary |
| TC-038 | 6.4, 30000, 50.1, 33, 3 | INCLUSION | Pairwise; Boundary |
| TC-039 | 8.5, 29999.99, 0, 0, 3 | EXCELLENCE | Pairwise; Boundary |
| TC-040 | 8.4, 0, 0, 32, 3 | LARGE_FAMILY | Pairwise; Boundary |
| TC-041 | 10, 19999.99, 50, 33, 2 | EXCELLENCE | Pairwise; Boundary |
| TC-042 | 6.5, 30000, 0, 0, 2 | NONE | Pairwise; Boundary |
| TC-043 | 5.0, 19999.99, 0, 0, 2 | NONE | Pairwise; Boundary |
| TC-044 | 8.45, 0, 50.1, 33, 3 | RESIDENCE | Pairwise; Error guessing; Boundary |
| TC-045 | 0, 20000, 50.1, 32, 3 | NONE | Pairwise; Boundary |
| TC-046 | 10, 14999.99, 50, 32, 2 | EXCELLENCE | Pairwise; Boundary |
| TC-047 | 6.5, 29999.99, 50, 32, 2 | NONE | Pairwise; Boundary |
| TC-048 | 8.5, 15000, 50.1, 0, 3 | EXCELLENCE | Pairwise; Boundary |
| TC-049 | 8.4, 15000, 50, 0, 2 | NONE | Pairwise; Boundary |
| TC-050 | 8.45, 29999.99, 50, 0, 2 | NONE | Pairwise; Error guessing; Boundary |
| TC-051 | 4.9, 0, 0, 33, 2 | NONE | Pairwise; Boundary |
| TC-052 | 6.4, 19999.99, 0, 32, 3 | NONE | Pairwise; Boundary |
| TC-053 | 5.0, 0, 50.1, 32, 2 | NONE | Pairwise; Boundary |
| TC-054 | 0, 29999.99, 50, 0, 3 | NONE | Pairwise; Boundary |
| TC-055 | 6.5, 14999.99, 0, 33, 2 | INCLUSION | Pairwise; Boundary |
| TC-056 | 10, 30000, 50.1, 0, 3 | NONE | Pairwise; Boundary |
| TC-057 | 6.4, 20000, 50.1, 0, 3 | NONE | Pairwise; Boundary |
| TC-058 | 8.5, 30000, 0, 32, 2 | NONE | Pairwise; Boundary |
| TC-059 | 8.4, 14999.99, 0, 33, 2 | INCLUSION | Pairwise; Boundary |
| TC-060 | 5.0, 20000, 50, 0, 3 | NONE | Pairwise; Boundary |
| TC-061 | 10, 15000, 50.1, 0, 3 | EXCELLENCE | Pairwise; Boundary |
| TC-062 | 8.5, 19999.99, 50.1, 0, 2 | EXCELLENCE | Pairwise; Boundary |
| TC-063 | 4.9, 20000, 50.1, 33, 2 | NONE | Pairwise; Boundary |
| TC-064 | 8.45, 19999.99, 50.1, 33, 2 | RESIDENCE | Pairwise; Error guessing; Boundary |
| TC-065 | 6.5, 0, 50.1, 32, 2 | RESIDENCE | Pairwise; Boundary |
| TC-066 | 6.4, 29999.99, 0, 32, 2 | NONE | Pairwise; Boundary |
| TC-067 | 0, 15000, 0, 0, 2 | NONE | Pairwise; Boundary |
| TC-068 | 6.4, 14999.99, 50, 0, 2 | NONE | Pairwise; Boundary |
| TC-069 | 8.4, 30000, 0, 33, 3 | INCLUSION | Pairwise; Boundary |
| TC-070 | 4.9, 29999.99, 50, 33, 3 | NONE | Pairwise; Boundary |
| TC-071 | 4.9, 19999.99, 50.1, 0, 2 | NONE | Pairwise; Boundary |
| TC-072 | 8.45, 14999.99, 50, 33, 3 | LARGE_FAMILY | Pairwise; Error guessing; Boundary |
| TC-073 | 6.5, 15000, 50, 32, 3 | NONE | Pairwise; Boundary |
| TC-074 | 8.45, 20000, 0, 33, 3 | INCLUSION | Pairwise; Error guessing; Boundary |
| TC-075 | 0, 30000, 0, 32, 2 | NONE | Pairwise; Boundary |
| TC-076 | 0, 0, 50, 32, 2 | NONE | Pairwise; Boundary |
| TC-077 | 5.0, 30000, 50.1, 0, 2 | NONE | Pairwise; Boundary |
| TC-078 | 10, 0, 50.1, 32, 2 | EXCELLENCE | Pairwise; Boundary |
| TC-079 | 10, 29999.99, 0, 32, 3 | EXCELLENCE | Pairwise; Boundary |
| TC-080 | 8.4, 20000, 0, 0, 3 | NONE | Pairwise; Boundary |
| TC-081 | 8.4, 19999.99, 50, 33, 2 | INCLUSION | Pairwise; Boundary |
| TC-082 | 8.5, 0, 50, 33, 3 | EXCELLENCE | Pairwise; Boundary |
| TC-083 | 8.5, 14999.99, 50, 0, 3 | EXCELLENCE | Pairwise; Boundary |
| TC-084 | 5.0, 29999.99, 0, 33, 2 | INCLUSION | Pairwise; Boundary |
| TC-085 | 6.4, 15000, 50, 33, 3 | INCLUSION | Pairwise; Boundary |
| TC-086 | 0, 19999.99, 50.1, 0, 3 | NONE | Pairwise; Boundary |
| TC-087 | 5.0, 14999.99, 50, 0, 2 | NONE | Pairwise; Boundary |
| TC-088 | 6.5, 20000, 50.1, 0, 2 | NONE | Pairwise; Boundary |
| TC-089 | 4.9, 15000, 50, 0, 2 | NONE | Pairwise; Boundary |
| TC-090 | 9, 1000, 60, 40, 4 | EXCELLENCE | Error guessing |
| TC-091 | 7, 1000, 60, 40, 4 | RESIDENCE | Error guessing |
| TC-092 | 6, 1000, 60, 40, 4 | LARGE_FAMILY | Error guessing |
| TC-093 | 9, 40000, 60, 40, 4 | INCLUSION | Error guessing |
| TC-094 | 9, 1000, 0, 0, 0 | EXCELLENCE | Decision; MC/DC; Boundary |
| TC-095 | 8.4, 1000, 0, 0, 0 | NONE | Decision; MC/DC; Boundary |
| TC-096 | 9, 30000, 0, 0, 0 | NONE | Decision; MC/DC; Boundary |
| TC-097 | 7, 1000, 60, 0, 0 | RESIDENCE | Decision; MC/DC; Boundary |
| TC-098 | 6.4, 1000, 60, 0, 0 | NONE | Decision; MC/DC; Boundary |
| TC-099 | 7, 20000, 60, 0, 0 | NONE | Decision; MC/DC; Boundary |
| TC-100 | 7, 1000, 50, 0, 0 | NONE | Decision; MC/DC; Boundary |
| TC-101 | 8.5, 30000, 60, 0, 0 | NONE | Decision; Boundary |
| TC-102 | 5.0, 1000, 0, 0, 3 | LARGE_FAMILY | Decision; MC/DC; Boundary |
| TC-103 | 4.9, 1000, 0, 0, 3 | NONE | Decision; MC/DC; Boundary |
| TC-104 | 5.0, 15000, 0, 0, 3 | NONE | Decision; MC/DC; Boundary |
| TC-105 | 5.0, 1000, 0, 0, 2 | NONE | Decision; MC/DC; Boundary |
| TC-106 | 5.0, 40000, 0, 33, 0 | INCLUSION | Decision; MC/DC; Boundary |
| TC-107 | 5.0, 40000, 0, 32, 0 | NONE | Decision; MC/DC; Boundary |
| TC-108 | 4.9, 40000, 0, 33, 0 | NONE | Decision; MC/DC; Boundary |

### run

| ID | Input | Expected result | Technique |
|---|---|---|---|
| TC-109 | 9 / 1000 / 0 / 0 / 0 | The five questions and "Scholarship: EXCELLENCE" | Each use; Equivalence; Decision |
| TC-110 | abc / 9 / 1000 / 0 / 0 / 0 | "\"abc\" is not a number" message, GPA asked again, "Scholarship: EXCELLENCE" | Each use; Error guessing; Decision |
| TC-111 | 9 / 1000 / 0 / x / 0 / 0 | "\"x\" is not a whole number" message, disability asked again, "Scholarship: EXCELLENCE" | Each use; Error guessing; Decision |
| TC-112 | 11 / 1000 / 0 / 0 / 0 / 9 / 1000 / 0 / 0 / 0 | "GPA must be between 0 and 10", the five questions again, "Scholarship: EXCELLENCE" | Each use; Error guessing; Decision |
| TC-113 | (empty input) | "GPA: " and "The input ended before all the data were typed." | Each use; Error guessing; Decision |
| TC-114 | 9 / 1000 (input ends) | Three questions and "The input ended before all the data were typed." | Each use; Error guessing; Decision |

### main

| ID | Input | Expected result | Technique |
|---|---|---|---|
| TC-115 | empty args; standard input = 9 / 1000 / 0 / 0 / 0 | Prints "Scholarship: EXCELLENCE"; restore System.in and System.out | Each use; Equivalence; Decision |

## Annex – PICT models

Save each model as a text file and run `pict model.txt /o:2`. Result with Microsoft PICT 3.7.4 (29/11/2026), comparing the pairs of its output with all the pairs of the model:

| Model | PICT rows | AETG rows | Pairs covered by PICT |
|---|---|---|---|
| select | 63 | 63 | 212 / 212 |
| Constructor (valid values) | 4 | 4 | 19 / 19 |

### select

```text
gpa: 0, 4.9, 5.0, 6.4, 6.5, 8.4, 8.45, 8.5, 10
income: 0, 14999.99, 15000, 19999.99, 20000, 29999.99, 30000
distance: 0, 50, 50.1
disability: 0, 32, 33
siblings: 2, 3
```

### Constructor (valid values)

```text
gpa: 0, 10
income: 0
distance: 0
disability: 0, 100
siblings: 0
```
