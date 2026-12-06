# Repository, GitHub Pages and JDK 25

**Juan Luna Santibanez · COP2800-2267-6627 · Professor Andres Huertas · Miami Dade College**

## Current repository

- [Main GitHub repository](https://github.com/SupaHumano/COP2800-2267-6627-Java-Budget-Tracker) — branch `main`, public.
- [Static GitHub Pages portfolio](https://supahumano.github.io/COP2800-2267-6627-Java-Budget-Tracker/) — deployed from `main` / `docs`.
- [Successful Java 25 validation](https://github.com/SupaHumano/COP2800-2267-6627-Java-Budget-Tracker/actions/runs/47677905367).
- [Successful GitHub Pages deployment](https://github.com/SupaHumano/COP2800-2267-6627-Java-Budget-Tracker/actions/runs/47677903545).
- [GitHub Actions workflows](https://github.com/SupaHumano/COP2800-2267-6627-Java-Budget-Tracker/actions) — latest runs and live-site check.

## Java application (course requirements)

Install Eclipse Temurin JDK **25** and one Java IDE: IntelliJ IDEA (instructor recommended) or Visual Studio Code. In a terminal, verify:

```bash
java -version
javac -version
javac -encoding UTF-8 Main.java BudgetManager.java Transaction.java
java Main
```

Use the professor's HelloWorld procedure as a separate local setup check.

## Automated verification (optional engineering)

The `.github/workflows/java-25-validation.yml` workflow uses GitHub-hosted Ubuntu, installs Eclipse Temurin 25, checks the compiler version, runs the Java test suite and checks the site over HTTPS. GitHub Actions is **not specified by the professor as a required framework or pipeline**. The application itself is plain Java with no external dependencies.

The GitHub Pages site renders an *educational static presentation* from `docs/index.html`, not a Java runtime in the browser.

## Page settings

Settings → Pages → Deploy from branch → `main` → `/docs` → Save. The pages build/deployment appears under repository Actions.

## Academic use and attribution

The source is disclosed as an AI-assisted learning reference, not independently student-authored coursework. Follow Professor Huertas' stated rules, which limit AI assistance to learning concepts and prohibit submitting AI-written full solutions as one's own work. GitHub tests and successful deployment do not establish any grade or approval.
