package com.swissre.assessment.validation;

import com.swissre.assessment.model.Employee;

import java.util.ArrayList;
import java.util.List;
import com.swissre.assessment.util.Constants;
/**
 * Ensures no employee has more than 4 managers above them.
 */
public class DepthRule implements ValidationRule {

    private final int maxDepth;

    public DepthRule() {
        this.maxDepth = Constants.MAX_REPORTING_DEPTH; // default
    }

    public DepthRule(int maxDepth) {
        this.maxDepth = maxDepth;
    }

    @Override
    public List<String> validate(Employee ceo) {
        List<String> results = new ArrayList<>();
        if (ceo == null) return results;
        traverse(ceo, 0, results);
        return results;
    }

    private void traverse(Employee manager, int depth, List<String> results) {
        for (Employee s : manager.getSubordinates()) {
            int newDepth = depth + 1;
            if (newDepth > maxDepth) {
                results.add(s.getFullName() + " exceeds reporting depth by " + (newDepth - maxDepth));
            }
            traverse(s, newDepth, results);
        }
    }
}
