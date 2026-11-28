# E-commerce QA Automation Framework
Java 17 | Selenium | RestAssured | TestNG | JDBC (H2) | Maven | GitHub Actions

## Run
    mvn clean test
    mvn test -Dgroups=api   # or ui / db
    mvn test -Dgroups=ui -Dheadless=false

## What is covered
- UI: login, cart, checkout (Page Object Model)
- API: products, auth, carts (GET/POST, status, body, response time)
- DB: order creation, stock, cancellation, status flow

## CI note
GitHub Actions runs the UI and DB tests (9 tests). The 7 REST API tests pass locally
(`mvn test -Dgroups=api`) but the public demo API (fakestoreapi.com) returns 403 to
GitHub's cloud runners, so they are excluded from CI.

## Live test report
https://qareport292105194.z7.web.core.windows.net/

## Project page
https://qareport292105194.z7.web.core.windows.net/ (summary page, with the full report at /report.html)
