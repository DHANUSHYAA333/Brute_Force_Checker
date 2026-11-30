
package com.passwordchecker.simulator;

public class BruteForceSimulator {

    private int attempts = 0;

    // Limited character set for educational simulation
    private final String characters = "abc123";

    public int getAttempts() {
        return attempts;
    }

    public boolean simulate(String target, int maxLength) {

        attempts = 0;

        // Validate simulation length
        if (target == null || target.isEmpty()
                || maxLength < 1 || maxLength > 4
                || target.length() > maxLength) {

            return false;
        }

        // Check whether target uses allowed characters
        for (int i = 0; i < target.length(); i++) {

            if (characters.indexOf(target.charAt(i)) == -1) {
                return false;
            }
        }

        return generate("", target, maxLength);
    }

    private boolean generate(String current,
                             String target,
                             int maxLength) {

        // Compare generated combination
        if (!current.isEmpty()) {

            attempts++;

            if (current.equals(target)) {
                return true;
            }
        }

        // Stop at maximum length
        if (current.length() == maxLength) {
            return false;
        }

        // Generate next combinations
        for (int i = 0; i < characters.length(); i++) {

            char ch = characters.charAt(i);

            String next = current + ch;

            if (generate(next, target, maxLength)) {
                return true;
            }
        }

        return false;
    }
}
