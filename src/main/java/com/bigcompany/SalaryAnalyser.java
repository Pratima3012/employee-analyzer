package com.bigcompany;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SalaryAnalyser {

    public List<String> analyze(List<Employee> employees) {
        List<String> issues = new ArrayList<>();

        Map<Integer, Employee> employeeById = new HashMap<>();
        Map<Integer, List<Employee>> reportsByManager = new HashMap<>();

        for (Employee employee : employees) {
            employeeById.put(employee.getId(), employee);
            if (employee.getManagerId() != null) {
                reportsByManager
                        .computeIfAbsent(employee.getManagerId(), key -> new ArrayList<>())
                        .add(employee);
            }
        }

        for (Employee manager : employees) {
            List<Employee> directReports = reportsByManager.get(manager.getId());
            if (directReports == null || directReports.isEmpty()) {
                continue;
            }

            double averageSalary = averageSalary(directReports);
            double minAllowed = averageSalary * 1.2;
            double maxAllowed = averageSalary * 1.5;

            if (manager.getSalary() < minAllowed) {
                issues.add(String.format(
                        "%s %s earns too little by %.2f",
                        manager.getFirstName(),
                        manager.getLastName(),
                        minAllowed - manager.getSalary()
                ));
            } else if (manager.getSalary() > maxAllowed) {
                issues.add(String.format(
                        "%s %s earns too much by %.2f",
                        manager.getFirstName(),
                        manager.getLastName(),
                        manager.getSalary() - maxAllowed
                ));
            }
        }

        for (Employee employee : employees) {
            int managersAbove = countManagersAbove(employee, employeeById);
            if (managersAbove > 4) {
                issues.add(String.format(
                        "%s %s has a reporting line too long by %d",
                        employee.getFirstName(),
                        employee.getLastName(),
                        managersAbove - 4
                ));
            }
        }

        return issues;
    }

    private double averageSalary(List<Employee> employees) {
        double total = 0.0;
        for (Employee employee : employees) {
            total += employee.getSalary();
        }
        return total / employees.size();
    }

    private int countManagersAbove(Employee employee, Map<Integer, Employee> employeeById) {
        int count = 0;
        Integer currentManagerId = employee.getManagerId();

        while (currentManagerId != null) {
            count++;
            Employee manager = employeeById.get(currentManagerId);
            if (manager == null) {
                break;
            }
            currentManagerId = manager.getManagerId();
        }

        return count;
    }
}
