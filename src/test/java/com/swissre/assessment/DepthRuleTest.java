package com.swissre.assessment;

import com.swissre.assessment.builder.OrganizationBuilder;
import com.swissre.assessment.model.Employee;
import com.swissre.assessment.validation.DepthRule;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DepthRuleTest {

    @Test
    public void testDepthViolation() {
        Employee ceo = new Employee(1, "John", "CEO", 150000, null);
        Employee mgr1 = new Employee(2, "Alice", "Manager", 70000, 1);
        Employee emp1 = new Employee(3, "Bob", "Emp", 40000, 2);
        Employee emp2 = new Employee(4, "Charlie", "Emp", 45000, 3);
        Employee emp3 = new Employee(5, "Charlie1", "Emp", 45000, 4);
        Employee emp4 = new Employee(6, "Frank", "Emp", 45000, 5);// depth 5

        // Wire hierarchy
        ceo.addSubordinate(mgr1);
        mgr1.addSubordinate(emp1);
        emp1.addSubordinate(emp2);
        emp2.addSubordinate(emp3);
        emp3.addSubordinate(emp4);

        DepthRule rule = new DepthRule(4);
        List<String> violations = rule.validate(ceo);
        assertEquals(1, violations.size());
    }
}
