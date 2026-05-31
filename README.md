# Bikeleasing Serenity Kotlin PoC

This repository contains a small proof-of-concept test project built with Gradle, Kotlin, JUnit Jupiter, and Serenity BDD.

The project demonstrates two simple automated checks:

- a UI test that opens the Bikeleasing website and verifies the canonical URL;
- an API test that requests cat facts from `catfact.ninja`, verifies the number of returned facts, and checks the reported length of the first fact.

## Tech Stack

- Gradle Wrapper
- Kotlin
- JUnit Jupiter
- Serenity BDD
- Serenity REST Assured
- Selenium/WebDriver managed by Serenity

## Project Structure

```text
features/authentication
src/test/kotlin/de/bikeleasing/TestConfig.kt
src/test/kotlin/de/bikeleasing/api
src/test/kotlin/de/bikeleasing/ui
src/test/resources/serenity.conf
src/test/resources/test.properties
```

### API Tests

API tests are located in:

```text
src/test/kotlin/de/bikeleasing/api
```

`CatFactsApiTest` calls:

```text
https://catfact.ninja/facts?limit=5
```

It verifies that:

- the API returns HTTP status `200`;
- the response contains the requested number of cat facts;
- the first fact's reported `length` matches the actual string length of the `fact` value.

### UI Tests

UI tests are located in:

```text
src/test/kotlin/de/bikeleasing/ui
```

`WebsiteUrlTest` opens the configured Bikeleasing website URL and verifies that the browser reaches the canonical homepage URL:

```text
https://bikeleasing.de/
```

The browser is managed by Serenity using a headless Chrome WebDriver.

### Feature Files

BDD-style feature files are stored in:

```text
features/authentication
```

They document authentication and registration scenarios, but they are not wired into the Gradle test run in this PoC.

## Configuration

The Bikeleasing website URL can be configured through an environment variable:

```text
BIKELEASING_WEBSITE_URL
```

If the environment variable is not set, the fallback value is read from:

```text
src/test/resources/test.properties
```

Default fallback:

```properties
bikeleasing.website.url=https://www.bikeleasing.de
```

The expected canonical URL is calculated from the configured URL by removing `www.` and ensuring a trailing slash.

For the default value, the expected URL is:

```text
https://bikeleasing.de/
```

## Running Tests

Run all tests:

```powershell
.\gradlew.bat test
```

Run tests and generate the Serenity aggregate report:

```powershell
.\gradlew.bat clean test aggregate
```

Run tests with a custom website URL:

```powershell
$env:BIKELEASING_WEBSITE_URL="https://www.bikeleasing.de"
.\gradlew.bat test
```

## Serenity Report

After running:

```powershell
.\gradlew.bat clean test aggregate
```

the Serenity report is generated at:

```text
target/site/serenity/index.html
```

## Requirements

- Java 21
- Chrome browser available for the UI test

Gradle does not need to be installed globally because the project includes the Gradle Wrapper.
