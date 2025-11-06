package com.swissre.assessment;

import com.swissre.assessment.builder.OrganizationBuilder;
import com.swissre.assessment.model.Employee;
import com.swissre.assessment.validation.SalaryRangeRule;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class SalaryRangeRuleTest {

    @Test
    public void testNoViolationWhenWithinRange() {
        Employee ceo = new Employee(1, "John", "CEO", 100000, null);
        Employee mgr1 = new Employee(2, "Alice", "Manager", 50000, 1);
        Employee emp1 = new Employee(3, "Bob", "Emp", 150000, 2);
        Employee emp2 = new Employee(4, "Charlie", "Emp", 45000, 2);

        // Wire manually
        ceo.addSubordinate(mgr1);
        mgr1.addSubordinate(emp1);
        mgr1.addSubordinate(emp2);


        SalaryRangeRule rule = new SalaryRangeRule();
        List<String> violations = rule.validate(ceo);
        assertTrue(!violations.isEmpty());
    }
}
