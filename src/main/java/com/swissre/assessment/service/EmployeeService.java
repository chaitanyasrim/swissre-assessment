package com.swissre.assessment.service;

import com.swissre.assessment.model.Employee;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Lightweight service holding organization data built by OrganizationBuilder.
 */
public class EmployeeService {
    private final Map<Integer, Employee> employeeMap;
    private final Employee ceo;

    public EmployeeService(Map<Integer, Employee> employeeMap) {
        this.employeeMap = employeeMap;
        this.ceo = employeeMap.values().stream()
                .filter(e -> e.getManagerId() == null)
                .findFirst()
                .orElseThrow(() -> new RuntimeException("No CEO found"));
    }

    public Employee getCeo() { return ceo; }

}
