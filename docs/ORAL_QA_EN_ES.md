# My Java Budget Tracker — Oral presentation & technical Q&A (EN / ES)

**Juan Luna Santibanez | COP2800-2267-6627 | Professor Andres Huertas | Miami Dade College**

This first-person preparation guide describes the **learning reference in this repository**. It is not proof that the student personally wrote the code. I must verify each statement against the specific version I demonstrate and follow the professor's rule restricting AI use to conceptual learning.

**Presentation opening (practice, adapt in my own words):**  
"My project topic is a Java Budget Tracker. The purpose is to organize income and expenses, calculate a balance, and save or load records. I will explain the three required classes and demonstrate the seven menu options."

---

### 1. What did Professor Huertas ask me to build?

**Practice answer (EN):** My course objective is a Java Budget Tracker that records income and expenses, lists transactions, calculates a balance, and saves and loads data.

**Clave en español:** Registrar ingresos, gastos, historial, saldo y archivos.

### 2. What are the seven menu options?

**Practice answer (EN):** Add Income, Add Expense, View Transactions, View Balance, Save Data, Load Data, and Exit.

**Clave en español:** Ingreso, gasto, historial, saldo, guardar, cargar, salir.

### 3. Why does the assignment require three classes?

**Practice answer (EN):** I separate the transaction model, financial operations, and user interaction. This follows the responsibilities specified in the brief.

**Clave en español:** Separación de datos, lógica y menú.

### 4. What does Transaction represent?

**Practice answer (EN):** A single income or expense record containing an amount, category, description, date, and transaction type.

**Clave en español:** Una operación financiera con cinco atributos.

### 5. What is a Java object?

**Practice answer (EN):** An object is an instance of a class, with its own data and available methods. Each Transaction instance represents one record.

**Clave en español:** Instancia concreta creada a partir de una clase.

### 6. What does a constructor do?

**Practice answer (EN):** A constructor initializes a new Transaction and checks that its required values are valid.

**Clave en español:** Crea una instancia válida y verifica datos.

### 7. What is encapsulation?

**Practice answer (EN):** I keep fields private and expose controlled getters so other classes cannot freely change transaction state.

**Clave en español:** Atributos privados, acceso controlado.

### 8. Why is an ArrayList appropriate?

**Practice answer (EN):** An ArrayList lets the BudgetManager store a variable number of Transaction objects and iterate over them.

**Clave en español:** Lista dinámica de objetos Transaction.

### 9. What is the difference between a class and a method?

**Practice answer (EN):** A class defines a type of object or responsibility; a method specifies an operation, such as calculating total income.

**Clave en español:** Clase define estructura; método realiza una acción.

### 10. What is the purpose of BudgetManager?

**Practice answer (EN):** It stores the transaction list, computes totals, and handles loading and saving file data.

**Clave en español:** Gestiona registros, sumas y archivos.

### 11. How do I calculate total income?

**Practice answer (EN):** I sum the amounts of entries whose type is INCOME. I do not mix expenses into that total.

**Clave en español:** Suma únicamente transacciones de ingreso.

### 12. How do I calculate total expenses?

**Practice answer (EN):** I sum the amounts of entries whose type is EXPENSE.

**Clave en español:** Suma únicamente transacciones de gasto.

### 13. How do I calculate the balance?

**Practice answer (EN):** Remaining balance equals total income minus total expenses.

**Clave en español:** Saldo = ingresos − gastos.

### 14. Why does the reference use BigDecimal?

**Practice answer (EN):** I use BigDecimal in the reference to avoid common binary floating-point rounding errors when representing currency.

**Clave en español:** Precisión decimal para cantidades monetarias.

### 15. Why must the amount be positive?

**Practice answer (EN):** A positive amount and a separate income/expense type keep the business logic unambiguous. This is an implementation validation choice.

**Clave en español:** Cantidad positiva; el tipo indica si suma o resta.

### 16. What if a user enters letters as an amount?

**Practice answer (EN):** The input validation catches an invalid numeric value and asks again rather than accepting a corrupt transaction.

**Clave en español:** Validación y nuevo intento, sin guardar basura.

### 17. What if a user enters a blank description?

**Practice answer (EN):** The reference rejects blank required text and asks the user for a non-empty description.

**Clave en español:** No se aceptan descripciones vacías.

### 18. What happens if a user omits a date?

**Practice answer (EN):** The reference uses today's system date; a supplied date is parsed in ISO YYYY-MM-DD format.

**Clave en español:** Fecha opcional; hoy por defecto.

### 19. Why use an enum for transaction type?

**Practice answer (EN):** The INCOME and EXPENSE enum values reduce accidental misspellings compared with uncontrolled strings.

**Clave en español:** Solo dos tipos definidos, sin errores de escritura.

### 20. What is the role of Main?

**Practice answer (EN):** Main presents the menu, reads user input with Scanner, and calls BudgetManager methods.

**Clave en español:** Controla menú e interacción, no los cálculos.

### 21. Why is there a menu loop?

**Practice answer (EN):** The user needs to perform multiple operations in one run. The loop continues until Exit is selected or input closes.

**Clave en español:** Repite operaciones hasta salir.

### 22. How does the app display all transactions?

**Practice answer (EN):** It iterates over the collection, showing the type, date, amount, category, and description of each record.

**Clave en español:** Recorre la lista e imprime los detalles.

### 23. How is save implemented?

**Practice answer (EN):** The reference writes a UTF-8 CSV file with a header and one row per transaction.

**Clave en español:** CSV UTF-8, encabezado y una fila por transacción.

### 24. How is load implemented?

**Practice answer (EN):** The reference reads and validates CSV records, then replaces the current in-memory list if the file was read successfully.

**Clave en español:** Lee, valida y reemplaza datos si todo es válido.

### 25. What if I load the same file twice?

**Practice answer (EN):** I expect the number of transactions to remain the same because the reference replaces the list rather than appending duplicates.

**Clave en español:** Dos cargas no duplican registros.

### 26. What happens if the data file is malformed?

**Practice answer (EN):** The load method reports an error and preserves the existing transactions instead of partially replacing them.

**Clave en español:** Archivo inválido no borra datos existentes.

### 27. What if no saved file exists at startup?

**Practice answer (EN):** The reference starts with an empty budget, and I can still use the menu to add entries.

**Clave en español:** Comienza vacío sin fallar.

### 28. What if a CSV description contains a comma?

**Practice answer (EN):** The reference quotes and escapes text fields so a comma in a description does not create a new column.

**Clave en español:** Escapado CSV para comas y comillas.

### 29. Does Exit automatically save recent changes?

**Practice answer (EN):** No. In the reference, I must choose Save Data before Exit. The README documents this limitation.

**Clave en español:** El usuario debe elegir guardar antes de salir.

### 30. Why does the professor require JDK 25?

**Practice answer (EN):** The separate installation guide specifies JDK 25 as the course runtime and compiler version, which I must verify locally.

**Clave en español:** JDK 25 es exigencia del documento.

### 31. Which IDE should I use?

**Practice answer (EN):** The guide recommends IntelliJ IDEA and permits Visual Studio Code. Only one is required.

**Clave en español:** IntelliJ recomendado; VS Code permitido.

### 32. How do I verify the compiler?

**Practice answer (EN):** I run java -version and javac -version and check that both report version 25.

**Clave en español:** Comprobar Java y javac versión 25.

### 33. How do I compile the three classes without a framework?

**Practice answer (EN):** I run javac -encoding UTF-8 Main.java BudgetManager.java Transaction.java, then java Main.

**Clave en español:** javac compila, java ejecuta.

### 34. Does the professor require Maven or Spring Boot?

**Practice answer (EN):** No. Neither the final-project brief nor the installation guide mandates a Java framework or Maven/Gradle build tool.

**Clave en español:** No son requisitos del profesor.

### 35. Does the professor require GitHub Actions?

**Practice answer (EN):** No. The installation instructions include installing the JDK and IDE, configuring Java, and running a HelloWorld test, not a CI/CD pipeline.

**Clave en español:** No hay pipeline CI/CD exigido.

### 36. What tests should I run?

**Practice answer (EN):** I test valid and invalid inputs, both transaction types, exact totals, save/load, malformed CSV, and a restart after saving.

**Clave en español:** Validación, cálculos, persistencia y reinicio.

### 37. What totals should the included sample file produce?

**Practice answer (EN):** With the provided artificial CSV data, the expected income is $2,700.00, expenses are $815.74, and balance is $1,884.26.

**Clave en español:** Ingresos 2700; gastos 815.74; saldo 1884.26.

### 38. What are the known limitations?

**Practice answer (EN):** The reference is a local single-user console application with CSV storage; it has no cloud sync, no edit/delete screen, and no automatic save on exit.

**Clave en español:** Aplicación local, sin nube ni edición individual.

### 39. Is the portfolio webpage the Java application?

**Practice answer (EN):** No. The HTML page is a static educational showcase; the graded Java program runs in the console or IDE.

**Clave en español:** HTML es presentación, Java es el programa.

### 40. What files does the professor require me to deliver?

**Practice answer (EN):** Compilable .java source files, a README with setup and known issues, and a sample data file demonstrating save/load.

**Clave en español:** Código Java, README y muestra de datos.

### 41. Can I submit AI-generated source code as my own work?

**Practice answer (EN):** No. The project's written rule limits AI use to learning concepts, not writing a complete final solution. I must follow that rule and be transparent about any reference material.

**Clave en español:** La IA es apoyo conceptual; no atribuirse código ajeno.

### 42. How would I demonstrate the project live?

**Practice answer (EN):** I would add an income, add an expense, inspect both entries, verify the balance, save, restart, reload, and compare the balances.

**Clave en español:** Ingreso→gasto→historial→saldo→guardar→reiniciar→cargar.

## Live demonstration checklist

1. State the project goal and source-code organization.
2. Run `java -version` and `javac -version` on a machine with JDK 25.
3. Compile the three Java files and run `java Main`.
4. Add an income and an expense; inspect the history and balance.
5. Save to `transactions.csv`; exit, restart, and verify the same records.
6. Explain why this is a console Java app rather than a web or machine-learning application.
7. Explain the difference between required work and optional portfolio presentation.

**Academic-integrity note:** The professor's final-project document permits AI for learning concepts, **not** for writing the final program solution. Do not present this reference as student-authored code.