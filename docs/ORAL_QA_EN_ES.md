# My Java Budget Tracker — Oral presentation & technical Q&A (EN / ES)

**Juan Luna Santibanez | COP2800-2267-6627 | Professor Andres Huertas | Miami Dade College**

These questions cover the Java concepts behind the Budget Tracker, the decisions visible in the source code, and the checks used to verify the results. The explanations should match the version demonstrated in class.

**Opening:**  
"The Java Budget Tracker keeps income and expenses organized in one place. It stores each transaction, calculates the balance, and saves or restores the data from a file. I’ll walk through the three Java classes and demonstrate how the seven menu options work."

---

### 1. What did Professor Huertas ask me to build?

**Answer:** My course objective is a Java Budget Tracker that records income and expenses, lists transactions, calculates a balance, and saves and loads data.

**En español:** Registrar ingresos, gastos, historial, saldo y archivos.

### 2. What are the seven menu options?

**Answer:** Add Income, Add Expense, View Transactions, View Balance, Save Data, Load Data, and Exit.

**En español:** Ingreso, gasto, historial, saldo, guardar, cargar, salir.

### 3. Why does the assignment require three classes?

**Answer:** I separate the transaction model, financial operations, and user interaction. This follows the responsibilities specified in the brief.

**En español:** Separación de datos, lógica y menú.

### 4. What does Transaction represent?

**Answer:** A single income or expense record containing an amount, category, description, date, and transaction type.

**En español:** Una operación financiera con cinco atributos.

### 5. What is a Java object?

**Answer:** An object is an instance of a class, with its own data and available methods. Each Transaction instance represents one record.

**En español:** Instancia concreta creada a partir de una clase.

### 6. What does a constructor do?

**Answer:** A constructor initializes a new Transaction and checks that its required values are valid.

**En español:** Crea una instancia válida y verifica datos.

### 7. What is encapsulation?

**Answer:** I keep fields private and expose controlled getters so other classes cannot freely change transaction state.

**En español:** Atributos privados, acceso controlado.

### 8. Why is an ArrayList appropriate?

**Answer:** An ArrayList lets the BudgetManager store a variable number of Transaction objects and iterate over them.

**En español:** Lista dinámica de objetos Transaction.

### 9. What is the difference between a class and a method?

**Answer:** A class defines a type of object or responsibility; a method specifies an operation, such as calculating total income.

**En español:** Clase define estructura; método realiza una acción.

### 10. What is the purpose of BudgetManager?

**Answer:** It stores the transaction list, computes totals, and handles loading and saving file data.

**En español:** Gestiona registros, sumas y archivos.

### 11. How do I calculate total income?

**Answer:** I sum the amounts of entries whose type is INCOME. I do not mix expenses into that total.

**En español:** Suma únicamente transacciones de ingreso.

### 12. How do I calculate total expenses?

**Answer:** I sum the amounts of entries whose type is EXPENSE.

**En español:** Suma únicamente transacciones de gasto.

### 13. How do I calculate the balance?

**Answer:** Remaining balance equals total income minus total expenses.

**En español:** Saldo = ingresos − gastos.

### 14. Why use BigDecimal instead of double?

**Answer:** BigDecimal represents money as exact decimal values, avoiding the binary floating-point rounding errors that can occur with double.

**En español:** Precisión decimal para cantidades monetarias.

### 15. Why must the amount be positive?

**Answer:** A positive amount and a separate income/expense type keep the business logic unambiguous. This is an implementation validation choice.

**En español:** Cantidad positiva; el tipo indica si suma o resta.

### 16. What if a user enters letters as an amount?

**Answer:** The input validation catches an invalid numeric value and asks again rather than accepting a corrupt transaction.

**En español:** Validación y nuevo intento, sin guardar basura.

### 17. What if a user enters a blank description?

**Answer:** If the description is blank, the program asks for a non-empty value instead of creating an incomplete transaction.

**En español:** No se aceptan descripciones vacías.

### 18. What happens if a user omits a date?

**Answer:** If I leave the date blank, the program uses today's date. Otherwise, it checks the entered date in YYYY-MM-DD format.

**En español:** Fecha opcional; hoy por defecto.

### 19. Why use an enum for transaction type?

**Answer:** The INCOME and EXPENSE enum values reduce accidental misspellings compared with uncontrolled strings.

**En español:** Solo dos tipos definidos, sin errores de escritura.

### 20. What is the role of Main?

**Answer:** Main presents the menu, reads user input with Scanner, and calls BudgetManager methods.

**En español:** Controla menú e interacción, no los cálculos.

### 21. Why is there a menu loop?

**Answer:** The user needs to perform multiple operations in one run. The loop continues until Exit is selected or input closes.

**En español:** Repite operaciones hasta salir.

### 22. How does the app display all transactions?

**Answer:** It iterates over the collection, showing the type, date, amount, category, and description of each record.

**En español:** Recorre la lista e imprime los detalles.

### 23. How is save implemented?

**Answer:** The Save Data option writes a UTF-8 CSV file with a header and a separate row for each transaction.

**En español:** CSV UTF-8, encabezado y una fila por transacción.

### 24. How is load implemented?

**Answer:** The Load Data option validates every CSV row before replacing the transaction list, so an invalid file does not partly overwrite existing data.

**En español:** Lee, valida y reemplaza datos si todo es válido.

### 25. What if I load the same file twice?

**Answer:** Loading the same file twice leaves the transaction count unchanged because each load replaces the list instead of appending duplicates.

**En español:** Dos cargas no duplican registros.

### 26. What happens if the data file is malformed?

**Answer:** The load method reports an error and preserves the existing transactions instead of partially replacing them.

**En español:** Archivo inválido no borra datos existentes.

### 27. What if no saved file exists at startup?

**Answer:** Without a saved file, the program starts with an empty budget, and I can add new entries through the menu.

**En español:** Comienza vacío sin fallar.

### 28. What if a CSV description contains a comma?

**Answer:** The CSV format surrounds text containing commas or quotation marks with quotes and escapes internal quotes. This preserves the original description when loading.

**En español:** Escapado CSV para comas y comillas.

### 29. Does Exit automatically save recent changes?

**Answer:** No. I need to select Save Data before Exit to keep my latest changes.

**En español:** El usuario debe elegir guardar antes de salir.

### 30. Why does the professor require JDK 25?

**Answer:** The separate installation guide specifies JDK 25 as the course runtime and compiler version, which I must verify locally.

**En español:** JDK 25 es exigencia del documento.

### 31. Which IDE should I use?

**Answer:** The guide recommends IntelliJ IDEA and permits Visual Studio Code. Only one is required.

**En español:** IntelliJ recomendado; VS Code permitido.

### 32. How do I verify the compiler?

**Answer:** I run java -version and javac -version and check that both report version 25.

**En español:** Comprobar Java y javac versión 25.

### 33. How do I compile the three classes without a framework?

**Answer:** I run javac -encoding UTF-8 Main.java BudgetManager.java Transaction.java, then java Main.

**En español:** javac compila, java ejecuta.

### 34. Does the professor require Maven or Spring Boot?

**Answer:** No. Neither the final-project brief nor the installation guide mandates a Java framework or Maven/Gradle build tool.

**En español:** No son requisitos del profesor.

### 35. Does the professor require GitHub Actions?

**Answer:** No. The installation instructions include installing the JDK and IDE, configuring Java, and running a HelloWorld test, not a CI/CD pipeline.

**En español:** No hay pipeline CI/CD exigido.

### 36. What tests should I run?

**Answer:** I test valid and invalid inputs, both transaction types, exact totals, save/load, malformed CSV, and a restart after saving.

**En español:** Validación, cálculos, persistencia y reinicio.

### 37. What totals should the included sample file produce?

**Answer:** The sample CSV produces $2,700.00 in income, $815.74 in expenses, and a $1,884.26 balance. I can calculate those totals independently to verify the result.

**En español:** Ingresos 2700; gastos 815.74; saldo 1884.26.

### 38. What are the known limitations?

**Answer:** It is a local, single-user console application. It saves to CSV but does not synchronize with the cloud, edit or delete individual entries, or automatically save on exit.

**En español:** Aplicación local, sin nube ni edición individual.

### 39. Is the portfolio webpage the Java application?

**Answer:** No. The HTML page is a static educational showcase; the graded Java program runs in the console or IDE.

**En español:** HTML es presentación, Java es el programa.

### 40. What files does the professor require me to deliver?

**Answer:** Compilable .java source files, a README with setup and known issues, and a sample data file demonstrating save/load.

**En español:** Código Java, README y muestra de datos.

### 41. Can I submit AI-generated source code as my own work?

**Answer:** No. The project's written rule limits AI use to learning concepts, not writing a complete final solution. I must follow that rule and be transparent about any reference material.

**En español:** La IA es apoyo conceptual; no atribuirse código ajeno.

### 42. How would I demonstrate the project live?

**Answer:** I would add an income, add an expense, inspect both entries, verify the balance, save, restart, reload, and compare the balances.

**En español:** Ingreso→gasto→historial→saldo→guardar→reiniciar→cargar.

## Live demonstration checklist

1. State the project goal and source-code organization.
2. Run `java -version` and `javac -version` on a machine with JDK 25.
3. Compile the three Java files and run `java Main`.
4. Add an income and an expense; inspect the history and balance.
5. Save to `transactions.csv`; exit, restart, and verify the same records.
6. Explain why this is a console Java app rather than a web or machine-learning application.
7. Explain the difference between required work and optional portfolio presentation.

**Course policy:** The final-project instructions allow AI tools for understanding concepts, not for writing the final submitted solution. The questions help me review the design and explain it accurately; any submitted work must follow Professor Huertas' authorship rules.