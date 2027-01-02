# QA Engineering Portfolio — Svilen Borisov

Manual test design, exploratory testing, bug reporting, API test automation and CI.

📄 **[CV (PDF)](./cv/Svilen-Borisov-CV.pdf)** · 📓 **[Learning journal — how I got here](./learning-journal/README.md)** · 📊 **[Assessments](./learning-journal/assessments.md)**

---

## 🟢 Available now for a work placement

I am in a reintegration programme in the Netherlands, and what that means for a
company considering me is straightforward:

- **My salary continues to be paid by my current employer.** A host company takes
  on no wage cost for the placement.
- I am looking for a placement where I can do real QA work next to people who do
  it professionally — that is the one thing this repository cannot give me.
- If it goes well, a permanent move can follow once my current contract ends.

I am **also** applying for regular junior QA automation roles, in the Netherlands
and remote. The placement route simply costs an employer less to try.

📧 **svilen.b.borisov@gmail.com** · also reachable here on GitHub.

---

## Where I am

I have not worked in QA yet — but I have not just arrived either.

**BSc Informatics**, University of Economics – Varna, 2021, 240 ECTS. Examined
certificates in programming and QA fundamentals in 2019 and 2023, taken around
full-time work and paid for myself. A seven-month QA programme in 2025–26, taken
around a warehouse job. Structured self-study since, measured rather than assumed.
**ISTQB Foundation Level** in preparation.

The full story, with dates, is in the **[learning journal](./learning-journal/README.md)**.

Everything here is work I produced while learning. Each project says what it
demonstrates, how it was built, and what it does not cover. Where something is a
course exercise, it says so. Where I found a real defect, the root cause is
written down.

---

## What this repository proves

| Capability | Evidence |
|---|---|
| **API testing** | [Risk-based suite against a live invoicing API](./testing/api-inv-bg) — 9 requests, 16 assertions, self-cleaning, **a real defect found and root-caused**. [A second suite](./testing/api-postman-ci) with an auth flow, negative cases and a written [test strategy](./testing/api-postman-ci/docs/test-strategy.md). |
| **CI / automation** | [Newman + GitHub Actions](./.github/workflows/newman.yml) — the collection runs on every push. Environment files are never committed; the variables come from repository secrets at run time. |
| **Bug reporting & triage** | [Seven reports](./testing/bug-reports) with reproduction steps and **justified Severity vs Priority**, real-vs-by-design triage, exported from Jira. |
| **Test design** | [Nine test cases](./testing/test-design) built with Equivalence Partitioning and Boundary Value Analysis, executed in Jira, with a screenshot per case. |
| **Exploratory testing** | [An SBTM session](./testing/exploratory) — charter-driven and time-boxed, 25 defects with severity triage and a written debrief. |
| **SQL** | [Data validation for testers](./sql/data-validation.md) — the query patterns a tester actually needs, each with the question it answers. Plus [HR database queries](./sql/hr-queries) and [worked exercises](./sql/exercises.md). |
| **UI automation** | [Selenium + Java on the Page Object Model](./testing/selenium-exam) — storefront registration and admin login, with TestNG and Maven. A [second suite](./testing/selenium-navigation) covers admin navigation. Both written during the course in February 2026. |
| **Java / OOP** | [Four runnable projects](./java). These are programming exercises, not QA artefacts, and are here to show the language rather than testing skill. |

**Working on next:** finishing SQL, ISTQB Foundation Level, then Playwright.

---

## How this repository is laid out

```
cv/                  the CV, as a PDF
learning-journal/    how I got here, month by month, and every assessment score
testing/             the QA work — API suites, Selenium automation, bug reports,
                     test design, exploratory
sql/                 data-validation patterns, HR database queries, worked exercises
java/                four OOP projects: banking, library, user management, notepad
.github/             the CI workflow, and a script that audits this repo against itself
```

Every project folder has its own README. Nothing here links to a page that does not exist —
[`.github/audit.py`](./.github/audit.py) checks that, along with the counted claims
and whether any credential has been committed.

---

## Skills

- **Test design** — equivalence partitioning, boundary value analysis, decision tables, state transition
- **Exploratory testing** — SBTM, charters, heuristics (SFDPOT)
- **Bug reporting** — reproduction steps, Severity vs Priority, triage
- **API testing** — REST, Postman, assertions on status, format and data, risk-based prioritisation
- **SQL** — joins and anti-joins, aggregation, subqueries including correlated ones, data-integrity checks
- **Java OOP** — encapsulation, inheritance, polymorphism, abstraction, collections, exceptions
- **Automation / CI** — Newman, GitHub Actions
- **Tools** — Postman, Jira, Git and GitHub, DBeaver / MySQL, Linux

## On AI assistance

This work was built with AI assistance, and that is stated rather than hidden.
Every claim here is something I can reproduce and explain in an interview — which
is the point of writing it all down.

## Author

**Svilen Borisov** — Breda, Netherlands · open to remote
[GitHub](https://github.com/SvilenB24) · [CV](./cv/Svilen-Borisov-CV.pdf)
