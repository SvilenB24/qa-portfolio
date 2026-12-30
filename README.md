# QA Engineering Portfolio — Svilen Borisov

Hands-on QA work: manual test design, exploratory testing, bug reporting, API test
automation and CI. Each folder is a self-contained project with its own README.

**BSc Informatics** (University of Economics – Varna, 2021, 240 ECTS) ·
QA training completed Oct 2025 – May 2026 · **ISTQB CTFL in preparation**
([see progress](./learning-journal/README.md))

---

## What this repository proves

| Capability | Evidence |
|---|---|
| **API testing** | [Risk-based suite on a live invoicing API](./api-testing-inv-bg) — 9 requests, 16 assertions, **a real defect found and root-caused**. [Second suite](./api-testing-postman) with auth flow, negative tests and a written [test strategy](./api-testing-postman/docs/test-strategy.md). |
| **CI / automation** | [Newman + GitHub Actions](./.github/workflows/newman.yml) — collection runs on every push, environment generated at runtime from secrets so no token is ever committed. |
| **Bug reporting & triage** | [7 reports](./bug-reports-saucedemo) with reproduction steps and **justified Severity vs Priority**; real-vs-by-design triage; logged in Jira. |
| **Test design** | [9 test cases](./qa-test-design-demoqa) built with Equivalence Partitioning and Boundary Value Analysis, executed in Jira with evidence. |
| **Exploratory testing** | [SBTM session](./exploratory-testing-academybugs) — charter-driven, time-boxed, 25-defect session sheet with severity triage and debrief. |
| **SQL** | [Data-validation queries](./sql-hr-queries) on an HR database: JOINs, **anti-joins** for orphaned and missing data, aggregations, date functions, DML/DDL. |
| **Java / OOP** | Four runnable projects — [banking](./java-oop-banking), [library](./java-oop-library), [user management](./java-oop-user-management), [notepad](./java-oop-notepad) — covering inheritance, abstract classes, interfaces, polymorphism, collections and exception handling. |

**Currently working on:** deeper SQL, ISTQB CTFL, then Playwright.

---

## Projects

| Project | What it demonstrates |
|---------|----------------------|
| [**api-testing-inv-bg**](./api-testing-inv-bg) | **Risk-based API testing** (Postman) of a real invoicing API — 9-request self-cleaning suite, 16 assertions, secure token handling. **Found a real API bug** (REST-semantics violation) with confirmed root cause. |
| [**api-testing-postman**](./api-testing-postman) | **API testing + CI/CD** — Postman collection, environments/variables, auth flow, negative tests, **Newman + GitHub Actions** pipeline, bug report, test strategy. |
| [**bug-reports-saucedemo**](./bug-reports-saucedemo) | **Bug reporting & triage** — 7 professional bug reports with reproduction steps and **justified Severity vs Priority**; real-vs-by-design triage; logged in Jira. |
| [**qa-test-design-demoqa**](./qa-test-design-demoqa) | **Test design (EP + BVA)** — 9 test cases authored and executed in **Jira (Kanban)** with evidence. |
| [**exploratory-testing-academybugs**](./exploratory-testing-academybugs) | **Exploratory testing (SBTM)** — charter-driven, time-boxed session; 25-defect session sheet with severity triage; professional debrief. |
| [**sql-hr-queries**](./sql-hr-queries) | **SQL for QA** — data-validation & analysis queries on an HR database: JOINs, **anti-joins** (orphaned/missing data), aggregations, date functions, DML/DDL. |
| [**java-oop-banking**](./java-oop-banking) | **Java OOP** — banking model: encapsulation, inheritance, polymorphism, exception handling, static state. Runnable console demo. |
| [**java-oop-library**](./java-oop-library) | **Java OOP** — library model: **abstract classes**, **interfaces**, polymorphism, collections (`List`), exception handling. Runnable console demo. |
| [**java-oop-user-management**](./java-oop-user-management) | **Java OOP** — user/admin roles via interfaces + abstract class, **interface inheritance** (`AdminUser extends User`), composition, polymorphism (`instanceof`), edge-case handling. |
| [**java-oop-notepad**](./java-oop-notepad) | **Java OOP** — interface + inheritance + a **password-protection pattern** (secured notepad overrides each operation and delegates via `super`). |

## Skills shown
- Test design: Equivalence Partitioning, Boundary Value Analysis, decision tables, state transition
- Exploratory testing: SBTM, charters, heuristics (SFDPOT)
- Bug reporting: repro steps, Severity vs Priority, triage
- API testing: REST, Postman, assertions (status/format/data), risk-based prioritisation
- SQL: JOINs, anti-joins for data integrity, aggregations, date functions, DML/DDL
- Java OOP: encapsulation, inheritance, polymorphism, abstraction (abstract classes + interfaces), collections, exceptions
- Automation/CI: Newman, GitHub Actions
- Tools: Postman, Jira, Git/GitHub, DBeaver/MySQL

---

## A note on AI assistance

This work was built with AI assistance, and that is stated rather than hidden. Every
claim in this repository is something I can reproduce and explain in an interview —
the [learning journal](./learning-journal/README.md) records how, and how it was
measured.

## Author
**Svilen Borisov** — Junior QA Engineer · [GitHub](https://github.com/SvilenB24)
