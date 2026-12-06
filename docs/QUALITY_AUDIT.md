# Quality audit — Java Budget Tracker

**Juan Luna Santibanez · COP2800-2267-6627 · Professor Andres Huertas**  
**Scope:** Java source, CSV persistence, unit assertions, end-to-end console run, README, GitHub Pages and course requirements.

## Define

The assigned product is a Java console application with seven menu options, at least three classes, transactions and balances, local save/load, a README and sample data. JDK 25 is mandatory. Additional tests and the portfolio webpage support verification but are not specified as grading requirements.

## Measure

- Build: compile the three source files using Eclipse Temurin JDK 25.
- Behavior: verify income, expenses, balance, transaction history, save, load and exit.
- Data integrity: round-trip descriptions containing commas and quotation marks.
- Validation: reject invalid values and blank required fields.
- Deployment: confirm GitHub Pages is accessible over HTTPS.

This audit uses deterministic checks, not a statistical Six Sigma capability study. No defect rate, DPMO, process sigma level or grading outcome is claimed.

## Analyze — failure modes and controls

| Failure mode | Effect | Control |
|---|---|---|
| More than two decimal digits accepted (e.g. `1.000`) | Unexpected currency precision | Reject amount scale greater than two, including trailing zero digits |
| Saving directly over the existing CSV | Previously saved file could be partially truncated after an interrupted write | Write a temporary CSV first and then replace the target, requesting an atomic move where supported |
| Malformed CSV rows | Incorrect historical data | Reject invalid rows and keep the existing in-memory transactions |
| Load repeated twice | Duplicate transactions | Replace the list after a successful load rather than append |
| Empty description | Incomplete record | Prompt again |
| Invalid numeric/date input | Application may accept an invalid record | Validate and prompt again |
| Portfolio confused with Java app | Misleading demonstration | Label GitHub Pages as a separate static presentation |
| Java version mismatch | Incompatibility with installation instructions | CI provisions JDK 25 and verifies `java`/`javac` |

## Improve

The validation and file-write changes use Java standard-library classes only. No Spring Boot, Maven, Gradle or external dependency was introduced.

## Control

- [Java 25 build and console validation](../.github/workflows/java-25-validation.yml)
- [Test methods](../tests/BudgetManagerTest.java)
- [Console smoke scenarios](../tests/smoke_test.sh)
- [Course requirement matrix](REQUIREMENTS_MATRIX.md)
- [Public portfolio](https://supahumano.github.io/COP2800-2267-6627-Java-Budget-Tracker/)

**Verification interpretation:** a passing CI workflow verifies the tests that actually ran. It does not certify the absence of all defects, a Six Sigma level, or a grade from the professor.

## Academic integrity

The instructor's brief permits AI-assisted learning of concepts but does not permit AI-written full solutions as original submitted coursework. The repository contains assisted reference material; any academic submission must follow that rule.
