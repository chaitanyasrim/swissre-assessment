package com.swissre.assessment.validation;

import com.swissre.assessment.model.Employee;

import java.util.ArrayList;
import java.util.List;

/**
 * Runs registered validation rules against the org starting at CEO.
 */
public class ValidationEngine {

    private final List<ValidationRule> rules = new ArrayList<ValidationRule>();

    public void registerRule(ValidationRule rule) {
        rules.add(rule);
    }

    public List<String> run(Employee ceo) {
        List<String> all = new ArrayList<String>();
        for (ValidationRule rule : rules) {
            List<String> r = rule.validate(ceo);
            if (r != null) all.addAll(r);
        }
        return all;
    }
}
