package com.swissre.assessment.builder;

import com.swissre.assessment.model.Employee;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Builds Employee model objects and wires the hierarchy.
 */
public class OrganizationBuilder {


    /**
     * Wires subordinates in the employee map
     */
    public static void wireSubordinates(Map<Integer, Employee> employeeMap) {
        for (Employee e : employeeMap.values()) {
            Integer mgrId = e.getManagerId();
            if (mgrId != null) {
                Employee mgr = employeeMap.get(mgrId);
                if (mgr != null) mgr.addSubordinate(e);
            }
        }
    }
}
