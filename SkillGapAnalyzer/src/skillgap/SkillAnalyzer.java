package skillgap;

import java.util.*;

/**
 * SkillAnalyzer.java
 * -------------------------------------------------------
 * Core engine of the application. Performs skill gap
 * analysis between a UserProfile and a selected role.
 *
 * Responsibilities:
 *  - Calculate matching skills (intersection)
 *  - Calculate missing skills (difference)
 *  - Compute match percentage
 *  - Build a recommended learning path sorted by priority
 *  - Format and print the full analysis report
 * -------------------------------------------------------
 */
public class SkillAnalyzer {

    private UserProfile userProfile;
    private String selectedRole;
    private HashSet<String> roleSkills;
    private List<String> priorityOrder;
    private Map<String, String> displayNames;

    // Analysis results (populated by analyze())
    private List<String> matchingSkills;
    private List<String> missingSkills;
    private double matchPercentage;

    public SkillAnalyzer(UserProfile userProfile, String selectedRole) {
        this.userProfile       = userProfile;
        this.selectedRole      = selectedRole;
        this.roleSkills        = RoleData.getSkillsForRole(selectedRole);
        this.priorityOrder     = RoleData.getSkillPriorityOrder(selectedRole);
        this.displayNames      = RoleData.getDisplayNames(selectedRole);
        this.matchingSkills    = new ArrayList<>();
        this.missingSkills     = new ArrayList<>();
    }

    /**
     * Runs the full gap analysis. Must be called before printReport().
     */
    public void analyze() {
        HashSet<String> userSkills = userProfile.getNormalizedSkills();

        // --- Matching Skills: user has AND role requires ---
        for (String skill : priorityOrder) {
            if (userSkills.contains(skill)) {
                matchingSkills.add(skill);
            }
        }

        // --- Missing Skills: role requires BUT user lacks ---
        // Iterate priority order so missing skills are already sorted by importance
        for (String skill : priorityOrder) {
            if (!userSkills.contains(skill)) {
                missingSkills.add(skill);
            }
        }

        // --- Match Percentage ---
        int totalRequired = roleSkills.size();
        int matched       = matchingSkills.size();
        matchPercentage   = (totalRequired == 0) ? 0.0
                            : ((double) matched / totalRequired) * 100.0;
    }

    /**
     * Prints the complete analysis report to console.
     */
    public void printReport() {
        String divider     = "=".repeat(55);
        String thinDivider = "-".repeat(55);

        System.out.println("\n" + divider);
        System.out.printf("  SKILL GAP ANALYSIS REPORT%n");
        System.out.printf("  Candidate : %s%n", userProfile.getName());
        System.out.printf("  Target Role: %s%n", selectedRole);
        System.out.println(divider);

        // ---- Matching Skills ----
        System.out.println("\n  ✅  MATCHING SKILLS (" + matchingSkills.size() + ")");
        System.out.println(thinDivider);
        if (matchingSkills.isEmpty()) {
            System.out.println("  None matched. Consider building fundamentals first.");
        } else {
            for (int i = 0; i < matchingSkills.size(); i++) {
                System.out.printf("  %2d. %s%n", i + 1, display(matchingSkills.get(i)));
            }
        }

        // ---- Missing Skills ----
        System.out.println("\n  ❌  MISSING SKILLS (" + missingSkills.size() + ")");
        System.out.println(thinDivider);
        if (missingSkills.isEmpty()) {
            System.out.println("  Congratulations! You have all required skills.");
        } else {
            for (int i = 0; i < missingSkills.size(); i++) {
                System.out.printf("  %2d. %s%n", i + 1, display(missingSkills.get(i)));
            }
        }

        // ---- Match Percentage ----
        System.out.println("\n  📊  SKILL MATCH PERCENTAGE");
        System.out.println(thinDivider);
        System.out.printf("  %d / %d skills matched  →  %.1f%%%n",
            matchingSkills.size(), roleSkills.size(), matchPercentage);
        System.out.println("  " + buildProgressBar(matchPercentage));
        System.out.println("  " + matchLevel(matchPercentage));

        // ---- Recommended Learning Path ----
        System.out.println("\n  🎯  RECOMMENDED LEARNING PATH (by priority)");
        System.out.println(thinDivider);
        if (missingSkills.isEmpty()) {
            System.out.println("  You're fully prepared for this role. Keep practising!");
        } else {
            System.out.println("  Learn these skills in the following order:\n");
            for (int i = 0; i < missingSkills.size(); i++) {
                String skill = missingSkills.get(i);
                String tip   = getLearningTip(skill);
                System.out.printf("  Step %d  ▶  %-22s  %s%n",
                    i + 1, display(skill), tip);
            }
        }

        System.out.println("\n" + divider + "\n");
    }

    // ----------------------------------------------------------------
    // Helper: display name (pretty-cased) from lowercase key
    // ----------------------------------------------------------------
    private String display(String key) {
        return displayNames.getOrDefault(key, capitalize(key));
    }

    private String capitalize(String s) {
        if (s == null || s.isEmpty()) return s;
        return Character.toUpperCase(s.charAt(0)) + s.substring(1);
    }

    // ----------------------------------------------------------------
    // Helper: ASCII progress bar
    // ----------------------------------------------------------------
    private String buildProgressBar(double pct) {
        int filled = (int) (pct / 5);   // 20-char bar  (100% / 5 = 20 blocks)
        StringBuilder bar = new StringBuilder("[");
        for (int i = 0; i < 20; i++) bar.append(i < filled ? "█" : "░");
        bar.append("]");
        return bar.toString();
    }

    // ----------------------------------------------------------------
    // Helper: readiness label based on percentage
    // ----------------------------------------------------------------
    private String matchLevel(double pct) {
        if (pct == 100) return "  🏆 Perfect Match — You're job-ready!";
        if (pct >= 75)  return "  🟢 Strong Match   — Minor gaps to fill.";
        if (pct >= 50)  return "  🟡 Moderate Match — Some learning needed.";
        if (pct >= 25)  return "  🟠 Partial Match  — Significant gaps exist.";
        return              "  🔴 Low Match      — Focus on fundamentals first.";
    }

    // ----------------------------------------------------------------
    // Helper: short learning tip per skill keyword
    // ----------------------------------------------------------------
    private String getLearningTip(String skill) {
        Map<String, String> tips = new HashMap<>();
        tips.put("java",              "→ Oracle Java Tutorials / Udemy");
        tips.put("oop",               "→ Head First Java (book)");
        tips.put("collections",       "→ Java Docs + LeetCode practice");
        tips.put("exception handling","→ Java Docs — try/catch/finally");
        tips.put("jdbc",              "→ JDBC Tutorial — Baeldung");
        tips.put("sql",               "→ SQLZoo / Mode Analytics");
        tips.put("spring boot",       "→ Spring.io official guides");
        tips.put("git",               "→ learngitbranching.js.org");
        tips.put("aws",               "→ AWS Free Tier + A Cloud Guru");
        tips.put("azure",             "→ Microsoft Learn (free)");
        tips.put("gcp",               "→ Google Cloud Skills Boost");
        tips.put("linux",             "→ Linux Journey / OverTheWire");
        tips.put("docker",            "→ Docker official docs + Play with Docker");
        tips.put("kubernetes",        "→ Kubernetes.io interactive tutorial");
        tips.put("networking",        "→ CompTIA Network+ / Professor Messer");
        tips.put("terraform",         "→ HashiCorp Learn (free)");
        tips.put("ethical hacking",   "→ TryHackMe / CEH course");
        tips.put("cryptography",      "→ Coursera Cryptography I (Stanford)");
        tips.put("siem",              "→ Splunk Free Training");
        tips.put("firewalls",         "→ Cisco NetAcad");
        tips.put("penetration testing","→ OWASP + HackTheBox");
        tips.put("excel",             "→ ExcelJet.net / Chandoo.org");
        tips.put("python",            "→ Python.org / Automate the Boring Stuff");
        tips.put("power bi",          "→ Microsoft Power BI Guided Learning");
        tips.put("statistics",        "→ Khan Academy Statistics");
        tips.put("data visualization","→ Tableau Public / Matplotlib docs");
        tips.put("rest api",          "→ REST API Tutorial + Postman");
        tips.put("microservices",     "→ Martin Fowler's blog + Spring guides");
        return tips.getOrDefault(skill, "→ Search on Coursera / Udemy");
    }

    // Getters for unit-test access
    public List<String> getMatchingSkills()  { return matchingSkills; }
    public List<String> getMissingSkills()   { return missingSkills; }
    public double getMatchPercentage()       { return matchPercentage; }
}
