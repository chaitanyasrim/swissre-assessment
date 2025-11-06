package com.swissre.assessment.util;

import com.swissre.assessment.model.Employee;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.Map;
import java.util.HashMap;

/**
 * Reads CSV and returns a Map of EmployeeDTOs.
 */
public class InputReader {

    public static Map<Integer, Employee> read(String filePath) {
        Map<Integer, Employee> EmployeeMap = new HashMap<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line = br.readLine(); // header
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] parts = line.split(",");
                if (parts.length < 4) continue;
                int id = Integer.parseInt(parts[0].trim());
                String firstName = parts[1].trim();
                String lastName = parts[2].trim();
                double salary = Double.parseDouble(parts[3].trim());
                Integer managerId = null;
                if (parts.length > 4 && parts[4].trim().length() > 0) {
                    managerId = Integer.parseInt(parts[4].trim());
                }
                Employee e = new Employee(id, firstName, lastName, salary, managerId);
                EmployeeMap.put(id, e);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return EmployeeMap;
    }
}
