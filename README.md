# REST API Framework

A Java API test automation framework for the [Restful Booker](https://restful-booker.herokuapp.com/apidoc/index.html) hotel booking API, built with **REST Assured** and **TestNG**.

## What it tests

| Test class | Request | What it checks |
|---|---|---|
| `HealthCheckTest` | `GET /ping` | The API is up |
| `CreateTokenTest` | `POST /auth` | A login returns a token |
| `CreateBookingTest` | `POST /booking` | The booking is created with the right names and matches the JSON schema |
| `GetBookingTest` | `GET /booking/{id}` | The booking has the right names |
| `GetBookingIdsTest` | `GET /booking` | The booking is in the list: without a filter, by name and by dates (3 tests) |
| `UpdateBookingTest` | `PUT /booking/{id}` | The whole booking is updated |
| `PartialUpdateBookingTest` | `PATCH /booking/{id}` | Only the first name is updated |
| `DeleteBookingTest` | `DELETE /booking/{id}` | The booking is deleted |

A full run has 10 tests. Every test also checks the status code and that the response takes less than 5 seconds. Each test class first creates its own booking, so the classes don't depend on each other.

`CreateBookingFakeTest` creates bookings with random data. It isn't part of the full run; see [Running the tests](#running-the-tests).

## Tech stack

| Tool | Version | Used for |
|---|---|---|
| Java | 21+ | Language |
| Maven | 3.9+ | Build and dependencies |
| REST Assured | 5.5.6 | Sending requests, checking responses and the JSON schema |
| TestNG | 7.10.2 | Test runner, data providers, retries |
| Jackson | 2.20.0 | Turning Java objects into JSON |
| Java Faker | 1.0.2 | Random test data |
| Extent Reports | 5.0.9 | HTML test report |
| dotenv-java | 3.2.0 | Reading the API login from `.env` |

## Project structure

```
REST_API_Framework/
├── pom.xml
├── testng.xml                        # Test suite: every class in the tests package
├── .env                              # The API login (you create it, Git ignores it)
├── .github/workflows/
│   └── ci.yml                        # Runs the tests on GitHub
└── src/test/
    ├── java/
    │   ├── tests/                    # One class per request (see the table above)
    │   ├── testcomponents/
    │   │   └── BaseTest.java         # Reads settings and creates a booking before each class
    │   ├── model/
    │   │   ├── Booking.java          # Request body
    │   │   └── BookingDates.java
    │   ├── listeners/
    │   │   ├── APITestListener.java  # Fills the Extent report
    │   │   └── RetryAnalyzer.java    # Runs a failed test again
    │   └── utils/
    │       ├── SpecBuilder.java           # Shared request and response settings
    │       ├── ExtentReporter.java        # Extent report setup
    │       ├── FakerDataGenerator.java    # Random bookings
    │       └── CreateBookingFakeTest.java # Creates bookings with random data
    └── resources/
        ├── Booking.json              # JSON schema for a created booking
        ├── config.qa.properties      # Settings for qa (default)
        └── config.uat.properties     # Settings for uat
```

## Prerequisites

- JDK 21 or newer
- Maven 3.9 or newer

## Setup

1. Clone the repository:

   ```bash
   git clone https://github.com/ankyhunk/REST_API_Framework.git
   cd REST_API_Framework
   ```

2. Create a file named `.env` in the project folder. The demo login is in the [API documentation](https://restful-booker.herokuapp.com/apidoc/index.html), under **Auth**.

   ```properties
   API_USERNAME=<username from the documentation>
   API_PASSWORD=<password from the documentation>
   ```

   `.env` is listed in `.gitignore`. You can also set these two as environment variables instead.

## Running the tests

Run these from the project folder.

| To run | Command |
|---|---|
| All tests | `mvn clean test` |
| All tests with the uat settings | `mvn clean test "-Denv=uat"` |
| One test class (no Extent report) | `mvn clean test "-Dtest=GetBookingTest"` |
| Bookings with random data | `mvn clean test "-Dtest=CreateBookingFakeTest"` |
| A different number of random bookings (default 3) | `mvn clean test "-Dtest=CreateBookingFakeTest" "-DfakerCount=5"` |

### In Eclipse

1. **File → Import → Maven → Existing Maven Projects**, then choose the project folder.
2. Right-click `testng.xml`, then **Run As → TestNG Suite** (needs the TestNG plugin from the Eclipse Marketplace).

## Settings

`config.qa.properties` and `config.uat.properties` contain:

| Setting | Meaning |
|---|---|
| `BASE_URI` | Address of the API. Both files use the same address, because Restful Booker has only one |
| `MAX_NUMBER_OF_ATTEMPTS` | How many times a failing test is tried in total (3) |

## Reports

| Report | Location |
|---|---|
| Extent report | `reports/index.html` |
| TestNG report | `target/surefire-reports/index.html` |

Both folders are git-ignored.

## GitHub Actions

`.github/workflows/ci.yml` runs the tests on every push and pull request to `main`, every day at midnight (IST), and whenever you start it from the **Actions** tab, where you can choose `qa` or `uat`. It uploads the reports after each run.

It needs two repository secrets: `API_USERNAME` and `API_PASSWORD` (**Settings → Secrets and variables → Actions**).

## Credits

Based on [generic-api-test-framework](https://github.com/bishnu-das1191/generic-api-test-framework) by Bishnu Das, with the tests and framework structure rewritten.
