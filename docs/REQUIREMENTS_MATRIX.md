# Requirement-to-evidence matrix — Professor Andres Huertas

**Course:** COP2800-2267-6627 | **Student:** Juan Luna Santibanez | **Project:** Final Project: Java Budget Tracker

The following requirements are derived from the professor's **3-page project brief**. The **6-page Java installation guide** adds the JDK and IDE requirements. The table maps each criterion to source files and a way to check it. Passing a test does not imply an instructor-assigned grade.

| Professor requirement | Evidence to review | Verification |
|---|---|---|
| Add income with amount and description | `Main.addIncome`, `Transaction` | Try positive valid amount and a description |
| Add expenses with amount, category, description | `Main.addExpense`, `Transaction` | Try a category and positive amount |
| Date: optional but encouraged | `Main.readDate`, `Transaction.date` | Enter valid date or blank |
| Show all income and expense entries, details | `Main.showTransactions` | Add both types and inspect history |
| Total income, total expenses, remaining balance | `BudgetManager.getTotalIncome`, `getTotalExpenses`, `getBalance` | Compare with hand calculation |
| Menu: Add Income, Add Expense, View Transactions, View Balance, Save Data, Load Data, Exit | `Main.showMenu`, `switch` | Exercise each of 7 choices |
| Save and load transactions | `BudgetManager.save/load` | Close, restart, reload, compare |
| Minimum 3 classes | `Transaction.java`, `BudgetManager.java`, `Main.java` | Inspect class roles |
| Classes/objects, methods/constructors, ArrayList, loops/conditionals, validation | Classes above | Explain each in oral Q&A |
| Code organization and comments | Three independent source files | Compile using `javac` |
| Source files that compile/run | `.java` files | Run on professor-required JDK 25 |
| README: student, description, instructions, features, known issues | `README.md` | Inspect sections |
| Sample file | `sample-data.csv` | Load and inspect records |

## Official grading rubric (100 points)

| Area | Points |
|---|---:|
| Program Functionality | 50 |
| Use of OOP Concepts | 20 |
| Code Organization & Style | 15 |
| File Input/Output | 10 |
| Documentation & README | 5 |

## Not required by the source documents

The documents do **not** prescribe Maven, Gradle, Spring Boot, GitHub Actions, GitHub Pages, CI/CD, web frontend, database, APIs, authentication, payment rails, or a proprietary design system. Those must not be labeled course specifications. The static visual page and automated local tests in this repository are optional portfolio/study aids and do not change the Java runtime.

## Course rules

The project PDF permits AI tools **for learning concepts only**, not for producing complete solutions. Do not misrepresent this reference as individual student-written work or an official instructor template. Complete and verify permitted coursework under the instructor's requirements.