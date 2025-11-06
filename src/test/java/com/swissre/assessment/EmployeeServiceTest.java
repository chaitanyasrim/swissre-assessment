package com.swissre.assessment;

import com.swissre.assessment.model.Employee;
import com.swissre.assessment.service.EmployeeService;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class EmployeeServiceTest {

    @Test
    void testCeoFound() {
        Employee ceo = new Employee(1, "John", "CEO", 100000, null);
        Map<Integer, Employee> empMap = new HashMap<>();
        empMap.put(ceo.getId(), ceo);

        EmployeeService service = new EmployeeService(empMap);
        assertEquals(ceo, service.getCeo());
    }

    @Test
    void testNoCeoThrows() {
        Map<Integer, Employee> empMap = new HashMap<>();
        empMap.put(2, new Employee(2, "Alice", "Manager", 70000, 1));

        assertThrows(RuntimeException.class, () -> new EmployeeService(empMap));
    }
}

