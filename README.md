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
