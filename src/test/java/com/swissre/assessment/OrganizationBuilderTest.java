package com.swissre.assessment;

import com.swissre.assessment.builder.OrganizationBuilder;
import com.swissre.assessment.model.Employee;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class OrganizationBuilderTest {

    @Test
    void testWireSubordinates() {
        Employee ceo = new Employee(1, "John", "CEO", 100000, null);
        Employee mgr1 = new Employee(2, "Alice", "Manager", 70000, 1);
        Employee mgr2 = new Employee(3, "Bob", "Manager", 65000, 1);
        Employee emp1 = new Employee(4, "Charlie", "Emp", 40000, 2);
        Employee emp2 = new Employee(5, "David", "Emp", 42000, 2);
        Employee emp3 = new Employee(6, "Eve", "Emp", 39000, 3);

        Map<Integer, Employee> employeeMap = new HashMap<>();
        employeeMap.put(ceo.getId(), ceo);
        employeeMap.put(mgr1.getId(), mgr1);
        employeeMap.put(mgr2.getId(), mgr2);
        employeeMap.put(emp1.getId(), emp1);
        employeeMap.put(emp2.getId(), emp2);
        employeeMap.put(emp3.getId(), emp3);

        OrganizationBuilder.wireSubordinates(employeeMap);

        // Assertions
        assertEquals(2, ceo.getSubordinates().size());
        assertTrue(ceo.getSubordinates().contains(mgr1));
        assertTrue(ceo.getSubordinates().contains(mgr2));

        assertEquals(2, mgr1.getSubordinates().size());
        assertTrue(mgr1.getSubordinates().contains(emp1));
        assertTrue(mgr1.getSubordinates().contains(emp2));

        assertEquals(1, mgr2.getSubordinates().size());
        assertTrue(mgr2.getSubordinates().contains(emp3));

        assertTrue(emp1.getSubordinates().isEmpty());
        assertTrue(emp2.getSubordinates().isEmpty());
        assertTrue(emp3.getSubordinates().isEmpty());
    }
}