package com.bigcompany;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.io.IOException;
import java.util.List;
import org.junit.jupiter.api.Test;

class CsvEmployeeReaderTest {

    @Test
    void readsEmployeesFromCsv() throws IOException {
        CsvEmployeeReader reader = new CsvEmployeeReader();

        List<Employee> employees = reader.read("src/test/resources/sample-test.csv");

        assertEquals(3, employees.size());
        assertEquals(1, employees.get(0).getId());
        assertEquals("Joe", employees.get(0).getFirstName());
        assertNull(employees.get(0).getManagerId());
        assertEquals(2, employees.get(1).getManagerId());
    }
}
