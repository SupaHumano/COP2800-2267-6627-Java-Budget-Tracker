<div align="center">

# JAVA BUDGET TRACKER
### COP2800-2267-6627 | Java Programming

**Juan Luna Santibanez**  
**Miami Dade College** | **Professor Andres Huertas**  
**Final Project | Fall 2026**

![Java](https://img.shields.io/badge/Java-JDK%2025-1769AA)
![Paradigm](https://img.shields.io/badge/Paradigm-OOP-0B8170)
![Dependencies](https://img.shields.io/badge/Dependencies-None-243447)
![Course](https://img.shields.io/badge/COP2800-Final%20Project-6D5CA4)
[![Java 25 validation](https://github.com/SupaHumano/COP2800-2267-6627-Java-Budget-Tracker/actions/workflows/java-25-validation.yml/badge.svg)](https://github.com/SupaHumano/COP2800-2267-6627-Java-Budget-Tracker/actions/workflows/java-25-validation.yml)

**[Live portfolio](https://supahumano.github.io/COP2800-2267-6627-Java-Budget-Tracker/) · [Java 25 CI evidence](https://github.com/SupaHumano/COP2800-2267-6627-Java-Budget-Tracker/actions/runs/47677905367) · [Course requirements](docs/REQUIREMENTS_MATRIX.md) · [Architecture](docs/ARCHITECTURE.md) · [Oral Q&A EN/ES](docs/ORAL_QA_EN_ES.md) · [Testing](docs/TEST_PLAN.md) · [Visual showcase](docs/index.html)**

</div>

---

## Project overview

My learning objective is to understand and explain how a Java application can manage income, expenses, transaction history, balances, and local file storage using object-oriented programming. This repository includes a **reference implementation for study**, plus a presentation and verification materials. The course rules restrict AI assistance to understanding concepts; this reference must not be misrepresented as independently authored coursework or submitted without following the instructor's rules.

## The professor's requirements

| Required functionality | Implemented behavior in the reference |
|---|---|
| Add Income | Validated positive amount, description, optional date |
| Add Expense | Amount, category, description, optional date |
| View Transactions | Full list of income and expense records |
| View Balance | Total income, total expenses, remaining balance |
| Save Data | UTF-8 CSV in `transactions.csv` |
| Load Data | Read saved transactions at startup or from menu |
| Exit | End the session |
| Three Java classes | `Transaction`, `BudgetManager`, `Main` |

The dates are optional at the input prompt and default to today. Amounts use `BigDecimal` to avoid binary floating-point rounding for currency. Loading a file replaces the in-memory list rather than duplicating it. These are **implementation choices**, not separate professor requirements.

## Course-mandated environment

- **JDK 25**, verified with `java -version` and `javac -version`.
- **One IDE:** IntelliJ IDEA (instructor recommendation) or Visual Studio Code.
- Standard Java library only. **No Maven, Gradle, Spring Boot, external database, or third-party framework.**

```bash
java -version
javac -version
javac -encoding UTF-8 Main.java BudgetManager.java Transaction.java
java Main
```

The instructor's guide calls for a `HelloWorld.java` test before beginning the application. If `transactions.csv` does not exist, the application begins with an empty budget. Copy `sample-data.csv` to `transactions.csv` to explore example records.

## Source layout

```text
COP2800-2267-6627-Java-Budget-Tracker/
├── Main.java                    # Menu and user input
├── Transaction.java             # Transaction data model
├── BudgetManager.java           # Records, totals, save/load
├── sample-data.csv              # Sample records for verification
├── README.md                    # Project and setup documentation
├── .gitignore                   # Excludes personal transaction data and compiled classes
├── .github/workflows/java-25-validation.yml # Automated JDK 25 check
├── docs/
│   ├── REQUIREMENTS_MATRIX.md   # Rubric and source traceability
│   ├── ARCHITECTURE.md          # OOP responsibilities and data flow
│   ├── ORAL_QA_EN_ES.md         # Bilingual first-person study Q&A
│   ├── TEST_PLAN.md             # Acceptance scenarios and verification status
│   ├── PRIOR_WORK_REVIEW.md     # Review of 7 prior machine learning repos
│   ├── GITHUB_SETUP.md          # Deployed repository and Pages setup
│   └── index.html               # Optional static visual portfolio (not the Java app)
└── tests/                       # Optional verification helpers, not submitted by default
    ├── BudgetManagerTest.java
    └── smoke_test.sh
```

## Sample data results

| Income | Expenses | Balance |
|---:|---:|---:|
| $2,700.00 | $815.74 | $1,884.26 |

Data is artificial and only demonstrates the application behavior. The website is **not an alternate Java program**, and is not required by the professor.

## Testing and reproducibility

From macOS/Linux or Git Bash, run:

```bash
bash tests/smoke_test.sh
```

The helper tests balances, input validation, CSV save/load, reloading without duplicates, and restart behavior. Local tests passed with JDK 21; the **GitHub Actions [JDK 25 validation run #47677905367](https://github.com/SupaHumano/COP2800-2267-6627-Java-Budget-Tracker/actions/runs/47677905367) also passed**, including Temurin 25 setup, `java`/`javac` checks, compile, unit checks and the console smoke test. This verifies the repository on a hosted JDK 25 runner; it does **not** demonstrate the JDK is installed on the student’s computer or that the instructor has graded or approved the project. The separate optional [GitHub Pages showcase](https://supahumano.github.io/COP2800-2267-6627-Java-Budget-Tracker/) has a successful deployment job.

## Known limitations

- Single-user, local CSV storage only; no network/cloud sync.
- The app does not edit/delete individual transactions because the assignment does not request those features.
- Optional dates use the system date when omitted; displayed amounts are USD.
- No automatic save on exit: use menu option 5 to preserve changes.
- Decorative terminal Unicode may render differently across consoles.

## Academic integrity and presentation

The instructor's **Final Project: Java Budget Tracker** states: *AI tools may only be used for learning concepts, not writing full solutions*. Accordingly, treat this as a clearly disclosed **learning reference**. Complete and explain your own permitted coursework; verify any submission constraints with the instructor. The oral Q&A is a study guide and does not establish personal authorship.

**Project context:** Juan Luna Santibanez · Miami Dade College · COP2800-2267-6627 · Professor Andres Huertas · Fall 2026.