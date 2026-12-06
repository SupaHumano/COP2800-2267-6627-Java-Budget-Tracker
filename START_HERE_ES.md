# COMIENZA AQUÍ — Java Budget Tracker

[English version](START_HERE_EN.md) | [Español](START_HERE_ES.md)

**Estudiante:** Juan Luna Santibanez  
**Clase:** COP2800-2267-6627 — Java Programming  
**Profesor:** Andres Huertas  
**Institución:** Miami Dade College

## Qué contiene

- **Obligatorio en el documento:** `Main.java`, `BudgetManager.java`, `Transaction.java`, `README.md`, `sample-data.csv`.
- **Apoyo opcional al estudio:** `docs/ORAL_QA_EN_ES.md` (42 preguntas), `docs/REQUIREMENTS_MATRIX.md`, `docs/ARCHITECTURE.md`, `docs/TEST_PLAN.md` y `tests/`.
- **Portafolio opcional:** `docs/index.html`, que solo ilustra visualmente la aplicación Java.

## Preparar el entorno

El PDF del profesor exige JDK 25 y recomienda IntelliJ IDEA. Instálalo y verifica en la terminal:

```bash
java -version
javac -version
```

También debes hacer el ejercicio `HelloWorld.java` incluido en la guía de instalación.

## Compilar y ejecutar

```bash
javac -encoding UTF-8 Main.java BudgetManager.java Transaction.java
java Main
```

## Probar datos de ejemplo

Si todavía no tienes datos propios, copia `sample-data.csv` como `transactions.csv`. Si ya existe `transactions.csv`, primero guarda una copia para no perder tus registros. Total de ingresos esperado: **$2,700.00**, gastos **$815.74**, saldo **$1,884.26**. Usa el menú para explorar los siete comandos. Recuerda elegir **Save Data** para conservar cambios antes de salir.

## Preparar la presentación

Lee `docs/ORAL_QA_EN_ES.md`, responde de forma propia cada pregunta y comprueba que puedes mostrar el comportamiento en vivo. El material es una **referencia de aprendizaje**; el profesor restringe IA al aprendizaje conceptual y no permite presentar soluciones escritas por IA como trabajo personal.

## Repositorio y presentación web

- [Repositorio COP2800 en GitHub](https://github.com/SupaHumano/COP2800-2267-6627-Java-Budget-Tracker)
- [Presentación web](https://supahumano.github.io/COP2800-2267-6627-Java-Budget-Tracker/)
- [Pruebas Java 25](https://github.com/SupaHumano/COP2800-2267-6627-Java-Budget-Tracker/actions/workflows/java-25-validation.yml)

Los pasos técnicos están explicados en `docs/GITHUB_SETUP.md`.