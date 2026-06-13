package com.bigcompany;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;

class SalaryAnalyserTest {

    @Test
    void findsUnderpaidOverpaidAndLongReportingLine() {
        List<Employee> employees = List.of(
                new Employee(1, "Joe", "Doe", 200000, null),
                new Employee(2, "Martin", "Chekov", 80000, 1),
                new Employee(3, "Bob", "Ronstad", 50000, 2),
                new Employee(4, "Alice", "Hasacat", 50000, 2),
                new Employee(5, "Brett", "Hardleaf", 55000, 1),
                new Employee(6, "Jane", "Smith", 50000, 5),
                new Employee(7, "Tom", "Jones", 50000, 5),
                new Employee(8, "Sue", "Adams", 50000, 6),
                new Employee(9, "Max", "Stone", 50000, 8),
                new Employee(10, "Nina", "Brown", 50000, 9)
        );

        SalaryAnalyser analyser = new SalaryAnalyser();
        List<String> issues = analyser.analyze(employees);

        assertEquals(3, issues.size());
        assertTrue(issues.stream().anyMatch(s -> s.contains("Martin Chekov earns too little")));
        assertTrue(issues.stream().anyMatch(s -> s.contains("Brett Hardleaf earns too little")));
        assertTrue(issues.stream().anyMatch(s -> s.contains("Nina Brown has a reporting line too long by 1")));
    }
}
