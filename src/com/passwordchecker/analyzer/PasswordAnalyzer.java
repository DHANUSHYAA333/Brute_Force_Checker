
package com.passwordchecker.analyzer;

import com.passwordchecker.model.PasswordResult;
import java.util.ArrayList;
import java.util.List;

public class PasswordAnalyzer {

    public PasswordResult analyzePassword(String password) {

        int score = 0;

        List<String> suggestions = new ArrayList<>();

        // Check password length
        if (password.length() >= 8) {
            score++;
        } else {
            suggestions.add("Use at least 8 characters.");
        }

        // Check uppercase letters
        if (password.matches(".*[A-Z].*")) {
            score++;
        } else {
            suggestions.add("Add an uppercase letter.");
        }

        // Check lowercase letters
        if (password.matches(".*[a-z].*")) {
            score++;
        } else {
            suggestions.add("Add a lowercase letter.");
        }

        // Check numbers
        if (password.matches(".*[0-9].*")) {
            score++;
        } else {
            suggestions.add("Add a number.");
        }

        // Check special characters
        if (password.matches(".*[^a-zA-Z0-9].*")) {
            score++;
        } else {
            suggestions.add("Add a special character.");
        }

        // Determine password strength
        String strength;

        if (score <= 2) {
            strength = "Weak";
        } else if (score <= 4) {
            strength = "Medium";
        } else {
            strength = "Strong";
        }

        return new PasswordResult(
                score, strength, suggestions
        );
    }
}
