# Employee Analyzer

A simple Maven + Java solution for the employee analysis assignment.

## What it does

- Reads employees from a CSV file
- Finds managers who earn too little or too much compared to their direct reports
- Finds employees whose reporting line is longer than 4 managers
- Prints the results to the console

## Run

```bash
mvn test
mvn exec:java -Dexec.mainClass=com.bigcompany.Main -Dexec.args=sample.csv
```

If you do not want to use the exec plugin, you can run the `Main` class from your IDE.

## Assumptions

- Employee IDs are unique.
- The CSV is valid and follows the given header format.
- Salary values are whole numbers in the input file.
