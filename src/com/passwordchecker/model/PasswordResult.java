

package com.passwordchecker.model;

import java.util.List;

public class PasswordResult {

    private int score;
    private String strength;
    private List<String> suggestions;

    public PasswordResult(int score, String strength,
                          List<String> suggestions) {

        this.score = score;
        this.strength = strength;
        this.suggestions = suggestions;
    }

    public int getScore() {
        return score;
    }

    public String getStrength() {
        return strength;
    }

    public List<String> getSuggestions() {
        return suggestions;
    }
}
