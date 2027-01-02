# Learning Journal

How this portfolio was built, and when. Every date below is verifiable against course
platform records, homework submitted to and answered by the lecturers, or commit
history — none of it is reconstructed from memory.

> This is the appendix, not the product. If you are evaluating me for a role, the
> [portfolio README](../README.md) is the 45-second version.

**Contents:** [month by month](#month-by-month) · [assessments](./assessments.md) ·
[what each module covered](#what-each-module-covered)

---

## Month by month

### 2025

| | |
|---|---|
| **October** | Enrolled in *QA Complete*, a seven-month programme at Pragmatic IT Learning & Outsourcing Center. First module, **Relational Databases**, started 28 October: database foundations, MySQL and DBeaver set up locally against a normalised HR schema. |
| **November** | SQL — basic SELECT, aggregations and functions, querying multiple tables, DML and DDL. Three homework sets written: filtering and pattern matching, grouping with `HAVING` and date functions, and multi-table joins including anti-joins for orphaned records. |
| **December** | SQL module closed with a database test on 1 December. **Core Java** began the next day: primitive types, control flow, loops, classes, fields and methods, constructors, strings and arrays, inheritance. |

### 2026

| | |
|---|---|
| **January** | Java continued — encapsulation and access modifiers, abstraction, polymorphism, generic types and collections, exceptions. Module closed with a final test on 25 January. **Selenium WebDriver** began on 27 January with selectors and locating elements. |
| **February** | Selenium — the WebDriver API, controlling test flow with TestNG, a practice project, the **Page Object Model**, and version control with Git. Homework submitted to the lecturer on the 7th, 13th and 21st and returned with feedback, including the note to prefer explicit waits over `sleep` — a habit that stuck. |
| **March** | Selenium closed on 2 March with a final task. **Linux** began on 10 March: the kernel and navigation, text tools, pipes and redirects, file editing, processes, permissions and user management. Homework submitted on the 14th and the 27th. |
| **April** | Linux finished on 13 April — networking and services, bash scripting, scheduled tasks. A bash homework submitted on 4 April. The **Software Testing** module began on 14 April. |
| **May** | Software Testing — the QA theory module: test design, test cases, bug management, exploratory testing, web and API testing, non-functional and mobile. The programme completed at the end of the month. |
| **June** | Certificate issued on 1 June. Portfolio work began: two API testing suites in Postman, test cases designed with EP and BVA and executed in Jira, seven written bug reports, a time-boxed exploratory session, and SQL data-validation queries. |
| **July** | Four Java OOP projects — banking, library, user management and a notepad with a password-protection pattern. |
| **November** | Took an external assessment and scored poorly. That result prompted a decision: rebuild the fundamentals deliberately and **measure** rather than assume. Structured review of testing fundamentals began, one topic at a time, each closing only on written production from scratch. |
| **December** | Testing fundamentals completed — 16 topics across the ISTQB syllabus. Written assessment: **63%**, against a 29% baseline taken before the review began. ISTQB preparation followed: four practice papers, ending at **92%** on a full-length 60-question paper. SQL rebuild started. |

### 2027

| | |
|---|---|
| **January** | SQL in depth — clause execution order, `WHERE` versus `HAVING`, the `GROUP BY` rule, join types and their traps, `LEFT JOIN` with `IS NULL`, and subqueries including correlated ones. Practised against my own November 2025 homework, which turned out to already contain much of it. |

---

## What each module covered

### Testing fundamentals — 16 topics
Error, defect and failure · the seven testing principles and the test process ·
test levels (component, integration, system, acceptance) · test types, smoke,
sanity, regression and re-testing · SDLC models, Agile and shift-left · static
testing, review types and roles · **equivalence partitioning and boundary value
analysis** · decision tables · state transition testing · white-box coverage
(statement and branch) · risk-based testing, severity versus priority, entry and
exit criteria · test plans, defect lifecycle, traceability and estimation ·
test tools and what is worth automating · test environments (OTAP) and test data
management under GDPR · browser developer tools for investigating a defect ·
flaky tests, the test pyramid and traceability matrices.

### ISTQB CTFL preparation
Chapter-by-chapter review with active recall, then four practice papers under exam
conditions with a full review of every wrong answer. Results are in
**[assessments.md](./assessments.md)**.

### SQL
Rebuilt rather than introduced. Clause execution order, filtering rows versus
filtering groups, the `GROUP BY` rule, aggregate functions, all four join types,
the traps around `COUNT(*)` versus `COUNT(column)` after a `LEFT JOIN`, anti-joins
with `IS NULL`, and subqueries — scalar, list and correlated — including why
`NOT IN` silently returns nothing when the list contains a `NULL`.

---

## Method

Topics close on written production from scratch, not on verbal recall. That
distinction turned out to matter: verbal answers were running at 3/3 while the
first written assessment came back at 29%.

Weak areas are closed with exercises rather than more reading, and recurring
mistakes get a written check rather than another round of drilling — the same way
a defect gets a regression test rather than a promise to be more careful.

## On AI assistance

This work was built with AI assistance, and that is stated rather than hidden.
Every claim here is something I can reproduce and explain in an interview.

The working relationship is adversarial by design. During the ISTQB rebuild I
identified and defended **five defective task statements** written by the AI tutor,
including one it initially defended before checking and conceding; one of those
corrections moved a module assessment from a failing score to a passing one.
Verifying what a tool tells you, and holding your ground when the evidence is on
your side, is the same skill the job asks for.
