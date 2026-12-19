# Banking Test Automation Framework

[![Tests](https://github.com/Candor11/banking-test-framework/actions/workflows/tests.yml/badge.svg)](https://github.com/Candor11/banking-test-framework/actions/workflows/tests.yml)
**[Latest test report](https://candor11.github.io/banking-test-framework/)**

Automated UI and API tests for [ParaBank](https://parabank.parasoft.com), a public practice banking site.

**Stack:** Java 17+, Selenium 4, REST Assured, TestNG, Maven, Allure, GitHub Actions. Page Object Model design.

## Run
    mvn test                 # opens Chrome and runs the tests
    mvn test -Dheadless=true # same, without a visible window

## Status
- [x] Project setup and first login test
- [x] Open account, fund transfer and bill payment tests
- [x] API tests with response shape (schema) checks
- [ ] Loan request and transaction search tests
- [x] Screenshot saved when a test fails
- [x] Visual report (Allure)
- [x] Automatic runs on every change (GitHub Actions)
