# Worked exercises

Queries I wrote while rebuilding SQL, December 2026 – January 2027. Each one is
the version I arrived at, against the task as it was set.

Not every one was right first time. Several took three or four attempts, and a
few recurring mistakes needed a written check before they stopped — the boundary
between `>` and `>=` took longer than I would like to admit. That record lives in
a private log; what is here is what I produced.

**The point of this page is not that the queries are clever.** They are ordinary.
The point is that there are a lot of them, they get harder down the page, and I
wrote them.

Schema as in [data-validation.md](./data-validation.md).

---

## Grouping, and filtering groups

**Departments with more than three employees earning over 2000**

```sql
select d.Name, count(e.Id)
from departments d
left join employees e on d.Id = e.DepartmentId
where e.Salary > 2000
group by d.Id, d.Name
having count(e.Id) > 3;
```

**Job titles with at least two employees hired in 2024 or later, most numerous first**

```sql
select t.Name, count(e.Id)
from titles t
left join employees e on t.Id = e.TitleId
where e.HireDate >= '2024-01-01'
group by t.Id, t.Name
having count(e.Id) >= 2
order by count(e.Id) desc;
```

**Departments with at least two testers, most numerous first**

```sql
select d.Name, count(e.Id)
from departments d
join employees e on d.Id = e.DepartmentId
join titles t on t.Id = e.TitleId
where t.Name = 'Tester'
group by d.Id, d.Name
having count(e.Id) >= 2
order by count(e.Id) desc;
```

**Job titles with at least two employees in the Sales department**

```sql
select t.Name, count(e.Id)
from titles t
join employees e on t.Id = e.TitleId
join departments d on d.Id = e.DepartmentId
where d.Name = 'Sales'
group by t.Id, t.Name
having count(e.Id) >= 2
order by count(e.Id) desc;
```

---

## Aggregates other than `COUNT`

**Departments where the average salary of testers is above 3000, highest first**

```sql
select d.Name, avg(e.Salary)
from departments d
join employees e on d.Id = e.DepartmentId
join titles t on t.Id = e.TitleId
where t.Name = 'Tester'
group by d.Id, d.Name
having avg(e.Salary) > 3000
order by avg(e.Salary) desc;
```

---

## Absence

**Departments with no employees**

```sql
select d.Name
from departments d
left join employees e on d.Id = e.DepartmentId
where e.Id is null;
```

**Departments with no testers** — the condition moves into `ON`, because in `WHERE`
it would discard the very rows the `LEFT JOIN` was keeping:

```sql
select d.Name
from departments d
left join employees e on d.Id = e.DepartmentId
left join titles    t on t.Id = e.TitleId
                     and t.Name = 'Tester'
group by d.Id, d.Name
having count(t.Id) = 0;
```

---

## Subqueries

**Employees earning more than the company-wide average**

```sql
select e.Name, e.Salary
from employees e
where e.Salary > (select avg(Salary) from employees)
order by e.Salary desc;
```

**Employees earning less than the average for their own department** — the inner
query runs per row and reads the row it is judging:

```sql
select e.Name, e.Salary
from employees e
where e.Salary < (
      select avg(e2.Salary)
      from employees e2
      where e2.DepartmentId = e.DepartmentId
);
```

**Departments with at least one employee earning over 4000**

```sql
select d.Name
from departments d
where d.Id in (
      select e.DepartmentId
      from employees e
      where e.Salary > 4000
);
```

**Departments where nobody earns over 4000** — the same shape, except `NOT IN`
needs the null guard or it returns nothing at all:

```sql
select d.Name
from departments d
where d.Id not in (
      select e.DepartmentId
      from employees e
      where e.Salary > 4000
        and e.DepartmentId is not null
);
```

---

## Reconciliation across both sides

**Every department and every employee, showing only the mismatches** — departments
with nobody, and employees with no department, in one result:

```sql
select d.Name, e.Name
from departments d
full join employees e on d.Id = e.DepartmentId
where d.Id is null or e.Id is null;
```

MySQL has no `FULL JOIN`; there it is built from a `LEFT JOIN` and a `RIGHT JOIN`
combined with `UNION`. This is the one situation where `RIGHT JOIN` earns its place.

---

## Earlier work, November 2025

The queries in [hr-queries](./hr-queries) were written during the database module
of the course, a year before the rebuild above. Going back to them was the useful
part of this exercise: `WHERE` with `HAVING`, grouping by key and name together,
anti-joins, `COUNT(DISTINCT …)`, `SUM`, `DATEDIFF` with `IFNULL`, half-open date
intervals and a self-join for manager names were all already there.

Which reframed the work. Not learning SQL — **getting back what had gone quiet
through four years of not using it.**

---

← [back to the portfolio](../README.md) · [data validation patterns](./data-validation.md)
