# UI Test Automation — Selenium + Java

> **Coursework · Pragmatic IT Learning & Outsourcing Center — Selenium WebDriver module**
> Written **26 February 2026** as the module's final task. Originally its own
> repository (`SvilenB24/SeleniumExam`), moved here so the portfolio holds the work
> in one place. The commit history of the original repository shows the date.

End-to-end UI tests for an OpenCart training instance, built on the Page Object
Model. Covers both the storefront (customer registration) and the admin panel
(login).

## Stack

| | |
|---|---|
| Language | Java 17 or later |
| Browser automation | Selenium 4.40.0 |
| Test runner | TestNG 7.12.0 |
| Build | Maven |
| Browser | Chrome |

## Application under test

[auto.pragmatic.bg](https://auto.pragmatic.bg/) — a training instance of
OpenCart. The storefront is at the root, the admin panel at `/manage/`.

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
    LeftNavigationBar.java
  pages/
    FrontPage.java                 storefront entry
    LoginPage.java                 admin login
    DashboardPage.java             admin landing page
    RegisterPage.java              customer registration form
    ConfirmationAccountPage.java   post-registration confirmation
  utils/
    BrowserTool.java    driver setup and teardown
    WaitTool.java       explicit-wait helpers (third party — see Attribution)
  Random/
    RandomEmailGenerator.java      unique address per run

src/test/java/
  LoginTest.java             admin login
  base/
    BaseTest.java            @BeforeMethod / @AfterMethod driver lifecycle
    AddCustomerTest.java     customer registration
```

## What the design demonstrates

**Page Object Model.** Locators and page behaviour live in the page classes.
A test reads as a sequence of intentions, not of selectors:

```java
webApp.loginPage().goToLoginPage();
webApp.loginPage().typeTextInUsernameInputField("admin");
webApp.loginPage().clickOnTheLoginButton();
```

**A single entry point for pages.** `WebApp` hands out page objects and creates
each one only when a test first asks for it, so a test that touches two pages
does not construct five.

**One driver per test method.** `BaseTest` opens a browser in `@BeforeMethod`
and quits it in `@AfterMethod`, so tests cannot leak state into each other.

**Explicit waits over sleeps.** There is no `Thread.sleep` anywhere. Waiting is
expressed as a condition — element visible, text present, page loaded.

**Generated test data.** Registration needs an address that has never been used.
`RandomEmailGenerator` produces one per run, so the test is repeatable instead
of passing once and then failing forever.

## Test coverage

| Test | Flow | Assertion |
|---|---|---|
| `LoginTest` | admin login | dashboard greets the logged-in user |
| `AddCustomerTest` | storefront → My Account → Register → fill form → accept privacy policy → submit | `"Your Account Has Been Created!"` |

## Running the tests

### Prerequisites

- JDK 25
- Maven 3.9+
- Chrome (Selenium 4 resolves the driver itself — no manual chromedriver)

### Run

```bash
mvn test
```

A single test:

```bash
mvn test -Dtest=LoginTest
```

The browser is visible while the tests run; there is no headless mode yet.

## Known limitations

These are deliberate notes, not hidden surprises:

- **Credentials and the base URL are hard-coded** in the tests and page classes.
  They belong in a properties file or in environment variables so the suite can
  point at another instance.
- **Chrome only.** `BrowserTool` constructs a `ChromeDriver` directly, so there
  is no way to select a browser at run time.
- **No headless mode**, which is what a CI pipeline would need first.
- **No CI pipeline.** Nothing runs these tests automatically on push.
- **No reporting** beyond TestNG's own output — no Allure or screenshots on
  failure.
- `AddCustomerTest` sits in the `base` package next to `BaseTest`; it belongs
  beside the other tests.
- The assertion in `LoginTest` expects `"   John Doe"` with leading whitespace,
  matching the raw page text. Trimming it would make the test less brittle.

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
