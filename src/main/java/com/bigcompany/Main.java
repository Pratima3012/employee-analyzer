package com.bigcompany;

import java.io.IOException;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        String filePath = args.length > 0 ? args[0] : "sample.csv";

        CsvEmployeeReader reader = new CsvEmployeeReader();
        SalaryAnalyser analyser = new SalaryAnalyser();

        try {
            List<Employee> employees = reader.read(filePath);
            List<String> issues = analyser.analyze(employees);

            if (issues.isEmpty()) {
                System.out.println("No issues found.");
                return;
            }

            for (String issue : issues) {
                System.out.println(issue);
            }
        } catch (IOException e) {
            System.err.println("Failed to read file: " + e.getMessage());
        }
    }
}
