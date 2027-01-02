# SQL for data validation

A tester does not query a database to build features. They query it to answer one
question: **did the data actually land the way the screen says it did?**

These are the patterns that answer it. Each one starts from the question, not from
the syntax — that is the order you meet them in real work.

Written against a normalised HR schema:

```
employees   (Id, Name, Email, Salary, ManagerId, DepartmentId, TitleId, HireDate, EndDate)
departments (Id, Name)          titles       (Id, Name)
vacations   (Id, EmployeeId, FromDate, ToDate, Status, RequestDate)
skills      (Id, Name)          employee_skills       (EmployeeId, SkillId)
certificates(Id, Name)          employee_certificates (EmployeeId, CertificateId)
```

---

## 1. Orphaned and missing records — the anti-join

> *"Which departments have no employees at all?"*
> Also: which order has no line items, which user has no profile, which record was
> left behind by a migration.

```sql
select distinct d.Name
from departments d
left join employees e on d.Id = e.DepartmentId
where e.DepartmentId is null;
```

**Why it matters.** This is the single most useful query shape in testing. A plain
`JOIN` cannot answer it: a department with nobody in it produces no joined row, so
it is gone before any filter runs. `LEFT JOIN` keeps it with nulls on the right,
and `IS NULL` is what "nothing attached" looks like.

⚠️ `= null` never matches anything. Absence is tested with `IS NULL`, never with `=`.

---

## 2. Counting what might not be there

> *"How many certificates does each employee hold — including the ones with none?"*

```sql
select e.Name, count(ec.EmployeeId) as NumberOfCertificates
from employees e
left join employee_certificates ec on e.Id = ec.EmployeeId
group by e.Id, e.Name;
```

**Why it matters.** After a `LEFT JOIN`, **count the column from the side that can
be empty.** `count(e.Id)` would return 1 for an employee with no certificates,
because the left side always has a value. `count(ec.EmployeeId)` returns 0,
because `COUNT` does not count nulls.

The same trap applies to `count(*)`, which counts rows and so also returns 1.

---

## 3. Date ranges — the half-open interval

> *"Everything requested during 2009."*

```sql
select v.Id
from vacations v
where v.RequestDate >= '2009-01-01'
  and v.RequestDate <  '2010-01-01'
order by v.RequestDate desc;
```

**Why it matters.** `<= '2009-12-31'` looks equivalent and is not. If the column
holds a time as well as a date, `2009-12-31 14:20` is greater than
`2009-12-31 00:00` and silently drops out of the result. The half-open interval —
`>= start` and `< next start` — is correct whether or not there is a time
component, which is why it is the form worth keeping as a habit.

---

## 4. Filtering rows versus filtering groups

> *"Which departments have more than two employees earning over 2000?"*

```sql
select d.Id as DepartmentId, count(e.Id) as CountOfEmployees
from departments d
join employees e on d.Id = e.DepartmentId
where e.Salary > 2000
group by d.Id
having count(e.Id) > 2;
```

**Why it matters.** Two filters, two different jobs, and they are not
interchangeable. `WHERE` removes **people** before anything is counted; `HAVING`
removes **departments** after the count exists. Put the salary filter in `HAVING`
and the people you meant to exclude are still in the total.

The question to ask: *does this condition remove rows, or groups?*

---

## 5. Comparing a record against its own group

> *"Who earns more than the average for their own department?"*

```sql
select e.Name, e.Salary
from employees e
where e.Salary > (
      select avg(e2.Salary)
      from employees e2
      where e2.DepartmentId = e.DepartmentId
);
```

**Why it matters.** The inner query runs once **per row** and looks at that row —
`e2.DepartmentId = e.DepartmentId` is the link. Without that line it would compare
everyone against a single company-wide average, which is a different question with
a plausible-looking wrong answer.

Useful whenever "normal" is defined per group rather than globally: per region,
per product, per tenant.

---

## 6. Reconciling totals

> *"Total salary cost per job title, including titles nobody holds."*

```sql
select t.Name as TitleName, sum(e.Salary) as TotalSalaries
from titles t
left join employees e on t.Id = e.TitleId
group by t.Id, t.Name;
```

**Why it matters.** Reconciliation is most of what data validation is: a number on
a report against the same number recomputed from source. Grouping by `t.Id` as
well as `t.Name` matters — two titles can share a name, and grouping by name alone
would silently merge them into one row.

---

## 7. Records on both sides, and neither — the self-join

> *"Every employee with their manager's name, including the one with no manager."*

```sql
select e.Name as EmployeeName, m.Name as ManagerName
from employees e
left join employees m on e.ManagerId = m.Id;
```

**Why it matters.** The same table, joined to itself under two aliases, because one
row is the employee and another row is their manager. `LEFT` rather than `INNER`,
or the person at the top of the hierarchy — exactly the record most worth checking —
disappears from the result.

---

## 8. Nulls in a calculation

> *"How many days has each person been with the company — current staff included?"*

```sql
select e.Name,
       datediff(ifnull(e.EndDate, curdate()), e.HireDate) as DaysInCompany
from employees e;
```

**Why it matters.** A current employee has no end date. Subtracting from `NULL`
gives `NULL`, not an error — the row stays in the result with an empty value, and
any total built on it is quietly wrong. `IFNULL` substitutes a sensible default
before the arithmetic happens.

---

## 9. Data-quality checks with pattern matching

> *"Names containing 'ov' but not ending in it."*

```sql
select e.Name
from employees e
where e.Name like '%ov%'
  and e.Name not like '%ov';
```

**Why it matters.** Most real data-quality bugs are shaped like this — a value that
is almost right. `%` matches any run of characters, `_` matches exactly one, and
combining a positive and a negative pattern expresses "this but not that" without
a single line of application code.

---

## 10. Distinct, and when it is a warning sign

> *"How many people are actually managers?"*

```sql
select count(distinct e.ManagerId) as Managers
from employees e
where e.ManagerId is not null;
```

**Why it matters.** Without `DISTINCT` this counts *reports*, not managers — one
manager with six reports is counted six times. When a join multiplies rows,
`DISTINCT` is the fix for the count; but it is also a signal worth pausing on,
because duplicated rows often mean the join condition itself is wrong.

---

## One trap worth its own section: `NOT IN` and `NULL`

```sql
-- returns nothing at all if any DepartmentId in the list is NULL
select d.Name
from departments d
where d.Id not in (select e.DepartmentId from employees e where e.Salary > 4000);

-- correct
select d.Name
from departments d
where d.Id not in (
      select e.DepartmentId
      from employees e
      where e.Salary > 4000
        and e.DepartmentId is not null
);
```

`NOT IN (1, 2, NULL)` expands to *"≠ 1 **and** ≠ 2 **and** ≠ NULL"*. The last
comparison is never true, so the whole condition collapses and **zero rows come
back — with no error and no warning.**

`IN` survives the same null, because it expands to *"= 1 **or** = 2 **or** = NULL"*
and one true is enough.

This is the worst class of defect there is: a report that shows nothing, looks
like it ran fine, and nobody questions.

---

← [back to the portfolio](../README.md) · see also [worked exercises](./exercises.md) and [HR database queries](./hr-queries)
