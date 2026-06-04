# Selenium Cucumber Java Project

A BDD-style automation framework using Selenium WebDriver, Cucumber, and Java.

## Project Structure

```
selenium-cucumber-project/
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/
│   │           └── automation/
│   │               └── utils/
│   │                   ├── DriverManager.java      # WebDriver initialization and management
│   │                   ├── WaitHelper.java         # Explicit wait utilities
│   │                   └── LoggerUtil.java         # Logging utilities
│   └── test/
│       ├── java/
│       │   └── com/
│       │       └── automation/
│       │           ├── stepDefinitions/
│       │           │   └── GoogleSearchSteps.java  # Step definitions
│       │           └── runners/
│       │               └── TestRunner.java         # Test runner
│       └── resources/
│           └── features/
│               └── GoogleSearch.feature            # Feature file
├── pom.xml                                         # Maven configuration
└── README.md
```

## Prerequisites

- Java JDK 11 or higher
- Maven 3.6 or higher
- Chrome browser (or modify DriverManager.java for other browsers)

## Dependencies

- Selenium WebDriver 4.18.1
- Cucumber 7.15.0
- WebDriverManager 5.6.3 (automatic driver management)
- JUnit 4.13.2
- SLF4J for logging

## Installation

1. Navigate to the project directory:
```bash
cd selenium-cucumber-project
```

2. Install dependencies:
```bash
mvn clean install
```

## Running Tests

### Run all tests
```bash
mvn test
```

### Run with specific browser
The default browser is Chrome. To use a different browser, modify the `setUp()` method in `GoogleSearchSteps.java`:
```java
DriverManager.initializeDriver("firefox"); // or "edge"
```

### Run specific feature
```bash
mvn test -Dcucumber.filter.tags="@smoke"
```

## Test Scenario

The project includes a sample test that:
1. Navigates to Google homepage
2. Searches for "tshirt"
3. Waits for results to load
4. Verifies search results are displayed
5. Extracts and logs the first 5 search results (title, link, description)

## Reports

After test execution, reports are generated in:
- HTML Report: `target/cucumber-reports/cucumber.html`
- JSON Report: `target/cucumber-reports/cucumber.json`

## Utilities

### DriverManager
Manages WebDriver lifecycle with thread-safe implementation. Supports Chrome, Firefox, and Edge browsers.

### WaitHelper
Provides explicit wait methods:
- `waitForElementToBeVisible(By locator)`
- `waitForElementToBeClickable(By locator)`
- `waitForElementToBeInvisible(By locator)`
- `waitForPageLoad()`
- `hardWait(int seconds)`

### LoggerUtil
Centralized logging utility using SLF4J for consistent log formatting.

## Customization

### Adding New Features
1. Create a new `.feature` file in `src/test/resources/features/`
2. Create corresponding step definitions in `src/test/java/com/automation/stepDefinitions/`

### Adding New Utilities
Create new utility classes in `src/main/java/com/automation/utils/`

## Notes

- WebDriverManager automatically downloads and manages browser drivers
- The framework uses implicit and explicit waits for better stability
- All test execution logs are captured in the console and reports
- Chrome runs in maximized mode with notifications disabled
