package com.swissre.assessment.validation;

import com.swissre.assessment.model.Employee;
import com.swissre.assessment.util.Constants;

import java.util.ArrayList;
import java.util.List;

/**
 * Ensures managers earn between +20% and +50% of direct subordinates' average salary.
 */
public class SalaryRangeRule implements ValidationRule {

    @Override
    public List<String> validate(Employee ceo) {
        List<String> violations = new ArrayList<>();
        if (ceo == null) return violations;
        traverse(ceo, violations);
        return violations;
    }

    private void traverse(Employee manager, List<String> violations) {
        if (manager.getSubordinates().isEmpty()) return;

        double avgSalary = manager.getSubordinates().stream()
                .mapToDouble(Employee::getSalary)
                .average().orElse(0);

        double min = avgSalary * Constants.MIN_MANAGER_SALARY_FACTOR;
        double max = avgSalary * Constants.MAX_MANAGER_SALARY_FACTOR;

        double salary = manager.getSalary();
        if (salary < min) {
            violations.add(manager.getFullName() + " earns less than required by " +
                    String.format("%.2f", (min - salary)));
        } else if (salary > max) {
            violations.add(manager.getFullName() + " earns more than allowed by " +
                    String.format("%.2f", (salary - max)));
        }

        for (Employee s : manager.getSubordinates()) {
            traverse(s, violations);
        }
    }
}
