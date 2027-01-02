# QA Engineering Portfolio — Svilen Borisov

Manual test design, exploratory testing, bug reporting, API test automation and CI.
Every folder is a self-contained project with its own README.

📄 **[CV (PDF)](./cv/Svilen-Borisov-CV.pdf)** · 📓 **[Learning journal — month by month, October 2025 onward](./learning-journal/README.md)** · 📊 **[Assessments](./learning-journal/assessments.md)**

---

## Where I am

I have not worked in QA yet — but I have not just arrived either.

**BSc Informatics**, University of Economics – Varna, 2021, 240 ECTS. Examined
certificates in programming and QA fundamentals in 2019 and 2023, taken around
full-time work and paid for myself. A seven-month QA programme in 2025–26, taken
around a warehouse job. Structured self-study since, measured rather than assumed.
**ISTQB Foundation Level** in preparation.

The full story, with dates, is in the **[learning journal](./learning-journal/README.md)**.

I would rather you check this than take my word for it, so each project says what it
demonstrates, how it was built, and what it does not cover. Where something is a
course exercise, it says so. Where I found a real defect, the root cause is written
down. Where a claim is measurable, the number is in the file you can open.

---

## What this repository proves

| Capability | Evidence |
|---|---|
| **API testing** | [Risk-based suite against a live invoicing API](./api-testing-inv-bg) — 9 requests, 16 assertions, self-cleaning, **a real defect found and root-caused**. [A second suite](./api-testing-postman) with an auth flow, negative cases and a written [test strategy](./api-testing-postman/docs/test-strategy.md). |
| **CI / automation** | [Newman + GitHub Actions](./.github/workflows/newman.yml) — the collection runs on every push. Environment files are never committed; the variables are passed in from repository secrets at run time. |
| **Bug reporting & triage** | [Seven reports](./bug-reports-saucedemo) with reproduction steps and **justified Severity vs Priority**, real-vs-by-design triage, exported from Jira. |
| **Test design** | [Nine test cases](./qa-test-design-demoqa) built with Equivalence Partitioning and Boundary Value Analysis, executed in Jira, with a screenshot per case. |
| **Exploratory testing** | [An SBTM session](./exploratory-testing-academybugs) — charter-driven and time-boxed, 25 defects with severity triage and a written debrief. |
| **SQL** | [Data-validation queries](./sql-hr-queries) on an HR database: JOINs, **anti-joins** for orphaned and missing records, aggregation, date functions, DML/DDL. |
| **Java / OOP** | Four runnable projects — [banking](./java-oop-banking), [library](./java-oop-library), [user management](./java-oop-user-management), [notepad](./java-oop-notepad). These are programming exercises, not QA artefacts, and are here to show the language, not testing skill. |

**Working on next:** deeper SQL, ISTQB Foundation Level, then Playwright.

---

## Projects

| Project | What it demonstrates |
|---------|----------------------|
| [**api-testing-inv-bg**](./api-testing-inv-bg) | **Risk-based API testing** (Postman) against a real invoicing API — a 9-request self-cleaning suite with 16 assertions and secure token handling. **Found a real API bug** (REST-semantics violation) and confirmed the root cause. |
| [**api-testing-postman**](./api-testing-postman) | **API testing in CI** — collection, environments and variables, auth flow, negative tests, Newman running from GitHub Actions, a bug report and a test strategy. |
| [**bug-reports-saucedemo**](./bug-reports-saucedemo) | **Bug reporting and triage** — seven written reports with reproduction steps and justified Severity vs Priority; real-vs-by-design triage; logged and exported from Jira. |
| [**qa-test-design-demoqa**](./qa-test-design-demoqa) | **Test design (EP + BVA)** — nine test cases authored and executed in Jira (Kanban), each with evidence. |
| [**exploratory-testing-academybugs**](./exploratory-testing-academybugs) | **Exploratory testing (SBTM)** — charter-driven, time-boxed session; a 25-defect session sheet with severity triage and a professional debrief. |
| [**sql-hr-queries**](./sql-hr-queries) | **SQL for QA** — data-validation and analysis queries on an HR database: JOINs, anti-joins for orphaned and missing data, aggregations, date functions, DML/DDL. |
| [**java-oop-banking**](./java-oop-banking) | **Java OOP** — banking model: encapsulation, inheritance, polymorphism, exception handling, static state. Runnable console demo. |
| [**java-oop-library**](./java-oop-library) | **Java OOP** — library model: abstract classes, interfaces, polymorphism, collections (`List`), exception handling. Runnable console demo. |
| [**java-oop-user-management**](./java-oop-user-management) | **Java OOP** — user and admin roles via interfaces plus an abstract class, interface inheritance (`AdminUser extends User`), composition, polymorphism (`instanceof`), edge-case handling. |
| [**java-oop-notepad**](./java-oop-notepad) | **Java OOP** — interface, inheritance and a password-protection pattern: the secured notepad overrides each operation and delegates through `super`. |

---

## Skills

- **Test design** — equivalence partitioning, boundary value analysis, decision tables, state transition
- **Exploratory testing** — SBTM, charters, heuristics (SFDPOT)
- **Bug reporting** — reproduction steps, Severity vs Priority, triage
- **API testing** — REST, Postman, assertions on status, format and data, risk-based prioritisation
- **SQL** — JOINs, anti-joins for data integrity, aggregation, date functions, DML/DDL
- **Java OOP** — encapsulation, inheritance, polymorphism, abstraction, collections, exceptions
- **Automation / CI** — Newman, GitHub Actions
- **Tools** — Postman, Jira, Git and GitHub, DBeaver / MySQL, Linux

---

## How this was built

The [learning journal](./learning-journal/README.md) has the dates: which module ran
when, what was produced at each stage, and how the ISTQB preparation has been
measured. Practice papers under exam conditions went from **75% to 92%** on
comparable papers; a written module assessment scored **63%** against a **29%**
baseline taken before the structured review began.

I measure rather than assume because the difference turned out to matter: verbal
answers were running at 3/3 while the first written assessment came back at 29%.
Since then a topic closes only on written production from scratch.

**On AI assistance:** this work was built with AI help, and that is stated rather
than hidden. Every claim here is something I can reproduce and explain in an
interview — that is the point of writing it all down.

---

## Author

**Svilen Borisov** — Breda, Netherlands · open to remote
[GitHub](https://github.com/SvilenB24) · [CV](./cv/Svilen-Borisov-CV.pdf)
