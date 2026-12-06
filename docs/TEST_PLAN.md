# Test plan and verification evidence

**Student:** Juan Luna Santibanez  
**Course:** COP2800-2267-6627 — Java Programming  
**Instructor:** Professor Andres Huertas, Miami Dade College

## Official evidence

- **JDK 25 validation:** [GitHub Actions successful run #47677905367](https://github.com/SupaHumano/COP2800-2267-6627-Java-Budget-Tracker/actions/runs/47677905367). The job installed Temurin JDK 25, verified `java` and `javac`, compiled the three Java classes and executed test scripts successfully.
- **GitHub Pages deployment:** [successful deployment run #47677903545](https://github.com/SupaHumano/COP2800-2267-6627-Java-Budget-Tracker/actions/runs/47677903545).
- **Live-site HTTPS check:** automated through `.github/workflows/java-25-validation.yml`, which fetches the public page and validates its text. Review the latest workflow run for its result.

## Test scenarios

| ID | Scenario | Expected result |
|---|---|---|
| T01 | Start without saved data | Empty history, zero totals |
| T02 | Add income $1800 | Income total increases by $1800 |
| T03 | Add expense $650 | Expenses increase by $650 |
| T04 | Show transaction history | Entries and attributes displayed |
| T05 | Show balance | Income $1800, expenses $650, balance $1150 |
| T06 | Invalid/negative/zero or overprecise amount | Rejected or re-prompted |
| T07 | Empty description | Input validation |
| T08 | Optional blank date | System date |
| T09 | Save, exit, restart and load | Transactions and totals preserved |
| T10 | Load twice | No duplicated records |
| T11 | Load malformed CSV | Error with existing data preserved |
| T12 | Use sample-data.csv | Income $2700, expenses $815.74, balance $1884.26 |
| T13 | Exit | Program exits normally |

## How to rerun

```bash
java -version
javac -version
bash tests/smoke_test.sh
```

The `smoke_test.sh` test uses only standard Java and Bash: it compiles, asserts financial calculations, tests CSV round trips and runs the interactive program from predefined input.

## Current evidence versus remaining classroom steps

- [x] GitHub repository published on `main`.
- [x] Temurin JDK 25 installed on a GitHub-hosted runner; `java` and `javac` version 25 checks passed.
- [x] Three course Java files compiled under JDK 25 in GitHub Actions.
- [x] Automated tests for totals, persistence and input validation passed under JDK 25.
- [x] Documentation and sample data checked on the runner.
- [x] GitHub Pages deployment jobs succeeded.
- [ ] Independently verify browser rendering on the student's device.
- [ ] Confirm JDK 25 and IntelliJ or VS Code are installed on the student's own device.
- [ ] Run the instructor's HelloWorld check on that device.
- [ ] Complete any instructor-required individual demonstration and academic-integrity requirements.

**Boundaries:** CI results are technical evidence and do not mean the instructor has graded the project. The course prohibits presenting AI-generated full solutions as original submitted work.
