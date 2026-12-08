\# CSE482 – Automated Software Testing

\## Part A: Cucumber BDD – Shopping Cart



\### Project Overview

This project implements a Java shopping cart application and tests its behavior using Cucumber BDD, Gherkin, JUnit 5, and Maven.



\### Technologies

\- Java 17

\- Apache Maven

\- Cucumber 7

\- JUnit 5

\- PicoContainer



\### Product Prices

| Product | Price |

|---|---:|

| Pen | $2 |

| Notebook | $5 |

| Backpack | $40 |

| Headphones | $60 |



\### Business Rules

\- Minimum quantity is 1.

\- Maximum quantity per item is 10.

\- Adding an existing product increases its quantity.

\- SAVE10 applies a 10% discount.

\- SAVE20 applies a 20% discount when subtotal is at least $100.

\- Invalid coupons return `Invalid code`.

\- Shipping costs $5 when discounted subtotal is below $50.

\- Shipping is free when discounted subtotal is at least $50.

\- Empty cart total is $0.



\### Project Structure

```text

CucumberShoppingCart/

├── pom.xml

├── README.md

├── src/

│   ├── main/java/shop/Cart.java

│   └── test/

│       ├── java/runner/RunCucumberTest.java

│       ├── java/steps/CartSteps.java

│       ├── java/steps/CartWorld.java

│       ├── java/steps/CartHooks.java

│       └── resources/

│           ├── features/cart.feature

│           └── junit-platform.properties

└── target/cucumber-reports/

&#x20;   ├── cucumber.html

&#x20;   └── cucumber.json

```



\### Setup

Install Java 17 or later and Apache Maven.



\### Run All Tests

```bash

mvn clean test

```



\### Run Smoke Tests

```bash

mvn test "-Dcucumber.filter.tags=@smoke"

```



\### Run Regression Tests

```bash

mvn test "-Dcucumber.filter.tags=@regression"

```



\### Run Negative Tests

```bash

mvn test "-Dcucumber.filter.tags=@negative"

```



\### Reports

After running the tests, open:

`target/cucumber-reports/cucumber.html`



The JSON report is located at:

`target/cucumber-reports/cucumber.json`



\### Test Coverage

The feature file includes product addition, repeated additions, removal, empty cart totals, subtotal calculations, shipping boundaries, invalid quantities, missing products, custom parameter types, and coupon scenarios using a Scenario Outline with six examples.



\### Execution

Run `mvn clean test` to execute the complete Cucumber test suite.

