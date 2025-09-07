# AutomationExercise

This repository contains a robust test automation framework designed for the e-commerce website [Automation Exercise](https://www.automationexercise.com/). Built with Java, Selenium, TestNG, and Maven, it follows the Page Object Model (POM) design pattern to ensure maintainable and scalable test scripts.

## Features

-   **Page Object Model (POM):** Clean separation of UI elements from test logic for improved code reusability and maintainability.
-   **Data-Driven Testing:** Test data is externalized into a `test-data.json` file, allowing easy modification without altering the source code.
-   **Cross-Browser Support:** Configurable to run tests on Chrome, Firefox, and Edge, with support for headless execution.
-   **Allure Reporting:** Generates detailed and interactive HTML reports with steps, logs, and screenshots attached for each test execution.
-   **Comprehensive Logging:** Utilizes Log4j2 to provide detailed logs for debugging and tracing test execution flow.
-   **Automated Screenshots:** Automatically captures screenshots upon test success, failure, or skip and embeds them within the Allure report.
-   **Utility Suite:** Includes a rich set of utility classes for handling browser actions, element interactions, explicit waits, file operations, and more.
-   **TestNG Integration:** Leverages TestNG for test management, execution, and assertions, configured via a `testing.xml` suite file.

## Technologies & Tools

-   **Language:** Java 21
-   **Test Automation:** Selenium WebDriver
-   **Test Framework:** TestNG
-   **Build & Dependency Management:** Apache Maven
-   **Reporting:** Allure Framework
-   **Logging:** Log4j2
-   **Data Handling:** JSON-simple, JsonPath

## Project Structure

The framework is organized into a logical structure to promote clarity and separation of concerns.

```
.
├── src
│   ├── main
│   │   ├── java/com/automationexcercise
│   │   │   ├── assertions    # Custom hard and soft assertion classes
│   │   │   ├── drivers       # Browser factory and WebDriver manager
│   │   │   ├── listeners     # TestNG listeners for custom actions during test lifecycle
│   │   │   ├── pages         # Page Object classes for each application page
│   │   │   └── utils         # Reusable utilities (Allure, Actions, Logging, etc.)
│   │   └── resources         # Configuration files (properties, Log4j2 settings)
│   └── test
│       ├── java/com/automationexcercise/tests
│       │   └── E2E.java      # End-to-end test scenarios
│       └── resources
│           ├── test-data.json # Test data for scenarios
│           └── testing.xml    # TestNG suite definition
├── test-outputs              # Output directory for logs, screenshots, and Allure results
└── pom.xml                   # Maven build and dependency management
```

## Setup and Installation

### Prerequisites

-   Java JDK (version 21 or higher)
-   Apache Maven
-   Allure Commandline (for generating reports)

### Steps

1.  **Clone the repository:**
    ```bash
    git clone https://github.com/mohammedali47/AutomationExercise.git
    cd AutomationExercise
    ```
2.  **Install dependencies:** Maven automatically handles the download and installation of all required project dependencies upon the first build or test run.

## Configuration

The framework can be configured through property files located in `src/main/resources/`:

-   **`web.properties`:** Configure the `browserType` (`chrome`, `firefox`, `edge`) and `executionType` (`local` for UI or `headless`).
-   **`environment.properties`:** Set the base URLs for different pages of the application.
-   **`test-data.json`:** Located in `src/test/resources/`, this file stores test data such as user credentials and personal information for registration.

## How to Run Tests

You can execute the entire test suite using Maven from the project's root directory.

```bash
mvn clean test
```

This command will:
1.  Clean the project.
2.  Compile the source code.
3.  Run the tests as defined in the `src/test/resources/testing.xml` suite file.
4.  Generate test artifacts (logs, screenshots, Allure results) in the `test-outputs/` directory.

## Viewing Reports

After the test execution is complete, you can generate and view the Allure HTML report.

1.  **Serve the report:**
    ```bash
    allure serve test-outputs/allure-results
    ```
2.  This command will generate the report and open it in your default web browser, providing a detailed and interactive overview of the test results.
