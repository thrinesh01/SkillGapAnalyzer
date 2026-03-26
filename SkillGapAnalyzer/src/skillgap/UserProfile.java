package skillgap;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/**
 * UserProfile.java
 * -------------------------------------------------------
 * Represents the user's personal skill profile.
 *
 * Responsibilities:
 *  - Store the user's name
 *  - Hold user-provided skills as an ArrayList (raw input)
 *  - Expose a HashSet of normalized (lowercase) skills
 *    for efficient O(1) lookup during comparison
 * -------------------------------------------------------
 */
public class UserProfile {

    private String name;

    // Raw list preserving insertion order
    private ArrayList<String> rawSkills;

    // Normalized lowercase set for fast lookup
    private HashSet<String> normalizedSkills;

    public UserProfile(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("User name cannot be empty.");
        }
        this.name = name.trim();
        this.rawSkills = new ArrayList<>();
        this.normalizedSkills = new HashSet<>();
    }

    /**
     * Adds a skill to the profile.
     * Stores original casing in rawSkills and lowercase in normalizedSkills.
     */
    public void addSkill(String skill) {
        if (skill != null && !skill.trim().isEmpty()) {
            String trimmed = skill.trim();
            rawSkills.add(trimmed);
            normalizedSkills.add(trimmed.toLowerCase());
        }
    }

    /**
     * Bulk-adds skills from a comma-separated string.
     * e.g. "Java, Spring Boot, SQL"
     */
    public void addSkillsFromInput(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("Skill input cannot be empty.");
        }
        String[] parts = input.split(",");
        for (String part : parts) {
            addSkill(part);
        }
    }

    public String getName() { return name; }

    public ArrayList<String> getRawSkills() { return rawSkills; }

    public HashSet<String> getNormalizedSkills() { return normalizedSkills; }

    public int getSkillCount() { return normalizedSkills.size(); }
}
