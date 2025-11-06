package com.swissre.assessment.validation;

import com.swissre.assessment.model.Employee;
import java.util.List;

/**
 * ValidationRule defines a contract for rules operating on the organization.
 */
public interface ValidationRule {
    /**
     * Validate starting from the CEO node and return list of violation messages.
     */
    List<String> validate(Employee ceo);
}
