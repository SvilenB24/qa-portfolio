# Selenium Page Object Model — Admin Panel Navigation

> **Coursework · Pragmatic IT Learning & Outsourcing Center — Selenium WebDriver module**
> Written **21 February 2026**, in the week the module covered the Page Object Model,
> and sent to the lecturer the same day. Originally its own repository
> (`SvilenB24/Selenium-Test`), moved here so the portfolio holds the work in one place.

UI tests for the admin panel of an OpenCart training instance, built on the Page
Object Model. The focus here is **navigation**: that each menu path lands on the
page it promises, and that the way back works too.

A companion repository,
[selenium-exam](../selenium-exam), applies the same
framework to the storefront and registration flow.

## Stack

| | |
|---|---|
| Language | Java 17 or later |
| Browser automation | Selenium 4.40.0 |
| Test runner | TestNG 7.12.0 |
| Build | Maven |
| Browser | Chrome |

## Application under test

[auto.pragmatic.bg/manage](https://auto.pragmatic.bg/manage/) — the admin panel
of an OpenCart training instance.

The credentials in the tests (`admin` / `parola123!`) are the training
instance's published demo credentials. They are not real credentials and grant
no access to anything else.

## Structure

```
src/main/java/
  base/
    BasePage.java       abstract page parent: click, typeText, getText,
                        scrollIntoView — each overloaded for WebElement and By
    WebApp.java         page registry; pages are created on first use
  components/
    LeftNavigationBar.java   the Catalog menu and its links
  pages/
    LoginPage.java           admin login
    DashboardPage.java       admin landing page
    CategoriesPage.java      Catalog → Categories
    ProductsPage.java        Catalog → Products
  utils/
    BrowserTool.java    driver setup and teardown
    WaitTool.java       explicit-wait helpers (third party — see Attribution)

src/test/java/
  LoginTest.java              admin login
  NavigationBarTests.java     four navigation tests
  base/
    BaseTest.java             driver lifecycle + loginAsAdmin() helper
```

## What the design demonstrates

**A navigation bar as a component, not a page.** The Catalog menu appears on
every admin screen, so it lives in `components/` rather than being duplicated
across page objects.

**Login as a precondition, not as the test.** `BaseTest` exposes
`loginAsAdmin()`, so a navigation test states the thing it is actually testing
and does not restate six lines of login:

```java
loginAsAdmin();
webApp.navigationBar().clickOnTheCatalogLink();
webApp.navigationBar().clickOnCategoriesLink();
Assert.assertEquals(webApp.categoriesPage().getPageTitle(), "Categories");
```

**Round trips, not one-way checks.** Two of the four tests navigate away and
then back to the dashboard. A link that opens the right page but strands the
user there is still a defect.

**Assertion messages on every check.** Each `assertEquals` carries a third
argument, so a failure in a CI log says what was expected instead of only
printing two strings.

**One driver per test method.** `BaseTest` opens a browser in `@BeforeMethod`
and quits it in `@AfterMethod`, so no test inherits another's session.

## Test coverage

| Test | Flow | Assertion |
|---|---|---|
| `LoginTest` | admin login | dashboard greets the logged-in user |
| `navigateToCategoriesAndVerifyTitle` | Catalog → Categories | title is `Categories` |
| `navigateToCategoriesAndBackToHome` | Catalog → Categories → Back to home | title returns to `Dashboard` |
| `navigateToProductsAndVerifyTitle` | Catalog → Products | title is `Products` |
| `navigateToProductsAndBackToHome` | Catalog → Products → Back to home | title returns to `Dashboard` |

## Running the tests

### Prerequisites

- JDK 25
- Maven 3.9+
- Chrome (Selenium 4 resolves the driver itself — no manual chromedriver)

### Run

```bash
mvn test
```

A single class:

```bash
mvn test -Dtest=NavigationBarTests
```

The browser is visible while the tests run; there is no headless mode yet.

## Known limitations

- **Credentials and the base URL are hard-coded.** They belong in a properties
  file or in environment variables so the suite can point at another instance.
- **Chrome only.** `BrowserTool` constructs a `ChromeDriver` directly, so the
  browser cannot be chosen at run time.
- **No headless mode**, which is what a CI pipeline would need first.
- **No CI pipeline.** Nothing runs these tests automatically on push.
- **No reporting** beyond TestNG's own output — no Allure, no screenshot on
  failure.
- **Every navigation test logs in again** through the UI. Reusing a session
  would cut the runtime several times over.
- The Maven `artifactId` is still `Lecture7PageObjectModel34`, from the exercise
  this grew out of.

## Attribution

`src/main/java/utils/WaitTool.java` is **not my own work.** It is an openly
published utility class by Chon Chung, Mark Collin, Andre and Tarun Kumar,
licensed under the Apache License 2.0, supplied as part of the course materials
and included here unmodified apart from the Selenium 4 `Duration` API.
Everything else in this repository is mine.

## Author

Svilen Borisov — QA Engineer · [GitHub](https://github.com/SvilenB24)

---

← [back to testing](../README.md)
