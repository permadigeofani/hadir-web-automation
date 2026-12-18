# Hadir web automation

Automated UI tests for the Division menu of Hadir, a web attendance system. This was a team final project (Kelompok 2) in the Juara Coding software QA bootcamp. Built with Java, Selenium WebDriver, Cucumber and TestNG, using the Page Object Model.

## What is covered

| Action | Positive scenarios | Negative scenarios |
|---|---|---|
| Add division | Add a new division | Empty name, duplicate name, special characters, mixed characters |
| Edit division | Rename a division | Empty name, existing name |
| Delete division | Confirm deletion | Cancel deletion |
| Filter and paging | Search, reset, rows per page | Invalid characters, invalid row count |

## Run the tests

These tests add, edit and delete data. Run them only on a test environment that you are allowed to use.

You need Java 17, Maven, Chrome or Firefox, and a Hadir test account. The account is read from environment variables, so no login is stored in the code.

```bash
export HADIR_EMAIL="your-test-account"
export HADIR_PASSWORD="your-test-password"
mvn test
```

| Option | Example |
|---|---|
| Choose the browser | `mvn test -Dbrowser=firefox` |
| Run without a window | `mvn test -Dheadless=true` |
| Check the steps without a browser test | `mvn test -Dcucumber.execution.dry-run=true` |

Some scenarios expect certain divisions, such as "Public Relations", to exist already.

## Reports

Reports are created on every run and are not stored in Git:

- `Reports/Spark.html`
- `HtmlReport/ExtentHtml.html`
- `Reports/PdfReport/ExtentPdf.pdf`

## Project structure

```text
src/main/java/.../drivers    Browser setup
src/main/java/.../pages      Page objects
src/test/java/.../steps      Step definitions
src/test/resources/features  Positive and negative scenarios
```
