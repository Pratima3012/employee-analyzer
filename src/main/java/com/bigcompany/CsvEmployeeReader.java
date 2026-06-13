package com.bigcompany;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class CsvEmployeeReader {

    public List<Employee> read(String filePath) throws IOException {
        List<Employee> employees = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line = reader.readLine(); // header
            if (line == null) {
                return employees;
            }

            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                employees.add(parseLine(line));
            }
        }

        return employees;
    }

    private Employee parseLine(String line) {
        String[] parts = line.split("\\s*,\\s*", -1);

        int id = Integer.parseInt(parts[0]);
        String firstName = parts[1];
        String lastName = parts[2];
        double salary = Double.parseDouble(parts[3]);
        Integer managerId = parts[4].isBlank() ? null : Integer.parseInt(parts[4]);

        return new Employee(id, firstName, lastName, salary, managerId);
    }
}
