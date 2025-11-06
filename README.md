# SwissRe Assessment - Employee Hierarchy Validator

## Overview

This is a Java 8 Maven project that reads an employee CSV and validates the organization against a set of rules:
- Each manager should earn between **+20%** and **+50%** of the average salary of their direct subordinates.
- No employee should have more than **4 managers** between them and the CEO (i.e., reporting depth <= 4).

The project uses a **refactored, rule-based** architecture:
- **CSVReader** parses the CSV into DTOs.
- **OrganizationBuilder** constructs `Employee` model objects and wires parent-child relationships.
- **ValidationRule** interface: each business rule is implemented as a separate class (e.g., `SalaryRangeRule`, `DepthRule`).
- **ValidationEngine** coordinates running all registered rules and aggregates results.

## Design Goals & Rationale

- **Separation of Concerns**: parsing, building, and validation are separated into distinct modules to improve readability and testability.
- **Open/Closed Principle**: new checks can be added by implementing `ValidationRule` without changing existing code.
- **Single Responsibility**: classes are small and focused.
- **Testability**: each rule can be tested in isolation using unit tests (JUnit 5).
- **Reusability**: validation rules are reusable and can be registered dynamically.
- **Clean Code**: meaningful names, small methods, and documentation comments.

## Assumptions

- CSV format: `Id,firstName,lastName,salary,managerId` (header included).
- `managerId` is empty for CEO.
- No cycles in management (input is a tree).
- Salary is a non-negative decimal.
- If manager has no direct subordinates, salary checks are not applied.

## How to run

Build:
```
mvn clean package
```

Run (example using sample CSV included):
```
mvn exec:java -Dexec.mainClass="com.swissre.assessment.Main" -Dexec.args="employees.csv"
```

Run tests:
```
mvn test
```

## Project structure

- `src/main/java/com/swissre/assessment/...` - source code
- `src/test/java/com/swissre/assessment/...` - tests
- `employees.csv` - sample data

## Extensibility

To add a new validation, implement `ValidationRule` and register it in `Main` (or via a config-driven registry). The engine will collect violations from all rules.

## Notes for reviewers

- Focus was given to modularity and ability to extend.
- Simple, readable code was preferred over clever or compact constructs.
- Java 8 compatible; avoids later language features intentionally.
