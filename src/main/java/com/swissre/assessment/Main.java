package com.swissre.assessment;

import com.swissre.assessment.builder.OrganizationBuilder;
import com.swissre.assessment.model.Employee;
import com.swissre.assessment.service.EmployeeService;
import com.swissre.assessment.util.InputReader;
import com.swissre.assessment.validation.DepthRule;
import com.swissre.assessment.validation.SalaryRangeRule;
import com.swissre.assessment.validation.ValidationEngine;
import com.swissre.assessment.util.Constants;

import java.util.Map;
import java.util.List;
/**
 * Entry point: reads CSV, builds organization and runs validations.
 */
public class Main {
    public static void main(String[] args) {
        String path = "employees.csv";
        if (args.length > 0) path = args[0];

        // Read CSV and create Employee map
        Map<Integer, Employee> employeeMap = InputReader.read(Constants.EMPLOYEE_CSV_FILE);

        // Wire subordinates
        OrganizationBuilder.wireSubordinates(employeeMap);

        // Initialize service
        EmployeeService service = new EmployeeService(employeeMap);
        Employee ceo = service.getCeo();

        // Run validations
        ValidationEngine engine = new ValidationEngine();
        engine.registerRule(new SalaryRangeRule());
        engine.registerRule(new DepthRule(4));

        List<String> violations = engine.run(ceo);

        System.out.println("=== Violations Report ===");
        if (violations.isEmpty()) {
            System.out.println("No violations found.");
        } else {
            for (String v : violations) {
                System.out.println(v);
            }
        }
    }
}
