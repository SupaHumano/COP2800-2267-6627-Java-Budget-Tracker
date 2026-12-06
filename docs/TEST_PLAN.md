# Test plan — Java Budget Tracker

Test scenarios to run with instructor-required JDK 25:

1. Verify `java -version` and `javac -version` report version 25.
2. Compile three Java sources: `javac -encoding UTF-8 Main.java BudgetManager.java Transaction.java`.
3. Run `java Main`, choose Add Income, and enter a positive amount and description.
4. Add Expense with category, positive amount and description.
5. View Transactions and verify both entries and their details.
6. View Balance and confirm income − expenses = balance.
7. Save Data and confirm that `transactions.csv` exists.
8. Exit and restart; Load Data, verify the saved entries and totals.
9. Load twice and ensure data is not duplicated.
10. Try invalid menu choices, malformed amounts, negative amounts, blank description, and nonexistent save/load path; check messages and program stability.

**Status:** Local pre-publication smoke test passed with JDK 21. Independent JDK 25 validation is still required; passing a local test is not a course grade.
