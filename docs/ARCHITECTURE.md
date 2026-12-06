# Architecture — COP2800 Java Budget Tracker

**Juan Luna Santibanez · Professor Andres Huertas · Miami Dade College**

This is a standard-library Java console application. No additional framework is required by the course.

## Responsibilities

- `Main.java`: menu, console input, validation and orchestration.
- `Transaction.java`: immutable transaction representation, income/expense type, amount, category, description and date, plus serialization.
- `BudgetManager.java`: stores an `ArrayList<Transaction>`, computes totals and handles file persistence.

## Data flow

`Scanner` → `Main` → `BudgetManager` → `Transaction` → CSV file.

The user can add income, add expenses, view entries, view balance, save, load or exit. Data is not uploaded to any cloud service. This implementation is a learning reference; the course's AI-use rules govern coursework submissions.
