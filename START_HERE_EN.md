# START HERE — Java Budget Tracker

[English](START_HERE_EN.md) | [Versión en español](START_HERE_ES.md)

**Student:** Juan Luna Santibanez  
**Course:** COP2800-2267-6627 — Java Programming  
**Instructor:** Andres Huertas  
**Institution:** Miami Dade College

## What's included

- **Required by the assignment:** `Main.java`, `BudgetManager.java`, `Transaction.java`, `README.md`, and `sample-data.csv`.
- **Optional study resources:** `docs/ORAL_QA_EN_ES.md` (42 questions), `docs/REQUIREMENTS_MATRIX.md`, `docs/ARCHITECTURE.md`, `docs/TEST_PLAN.md`, and the `tests/` directory.
- **Optional portfolio presentation:** `docs/index.html`. This page illustrates the Java application; it does not run the console program.

## Prepare your environment

The instructor's installation guide requires JDK 25 and recommends IntelliJ IDEA. Install JDK 25 and check both commands in the terminal:

```bash
java -version
javac -version
```

Also complete the `HelloWorld.java` test described in the installation guide.

## Compile and run

```bash
javac -encoding UTF-8 Main.java BudgetManager.java Transaction.java
java Main
```

## Try the sample data

If you don't have your own records yet, copy `sample-data.csv` to `transactions.csv`. If `transactions.csv` already exists, back it up first so you do not lose your records. Expected totals: **$2,700.00** in income, **$815.74** in expenses, and a **$1,884.26** remaining balance. Use the menu to explore all seven options. Remember to choose **Save Data** before exiting to keep your changes.

## Prepare the presentation

Read `docs/ORAL_QA_EN_ES.md`, practice explaining each answer in your own words, and make sure you can demonstrate the behavior live. These are **study materials**; the course permits AI assistance for learning concepts but does not allow AI-written solutions to be presented as personal coursework.

## Repository and portfolio website

- [COP2800 GitHub repository](https://github.com/SupaHumano/COP2800-2267-6627-Java-Budget-Tracker)
- [Portfolio website](https://supahumano.github.io/COP2800-2267-6627-Java-Budget-Tracker/)
- [Java 25 validation](https://github.com/SupaHumano/COP2800-2267-6627-Java-Budget-Tracker/actions/workflows/java-25-validation.yml)

Technical details are documented in `docs/GITHUB_SETUP.md`.
