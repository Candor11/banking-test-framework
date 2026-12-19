# Banking Test Automation Framework

Automated UI tests for [ParaBank](https://parabank.parasoft.com), a public practice banking site.

**Stack:** Java 17+, Selenium 4, TestNG, Maven. Page Object Model design.

## Run
    mvn test                 # opens Chrome and runs the tests
    mvn test -Dheadless=true # same, without a visible window

## Status
- [x] Project setup and first login test
- [x] Open account, fund transfer and bill payment tests
- [ ] Loan request and transaction search tests
- [x] Screenshot saved when a test fails
- [ ] Visual report
- [ ] Automatic runs (CI)
