package skillgap;

import java.util.*;

/**
 * RoleData.java
 * -------------------------------------------------------
 * Stores predefined skill sets and priority rankings for
 * each job role. Acts as the "database" of the application.
 *
 * Responsibilities:
 *  - Map role names to their required skill sets (HashSet)
 *  - Map role names to ordered skill priority lists
 *  - Provide role menu display names
 * -------------------------------------------------------
 */
public class RoleData {

    public static final List<String> ROLE_NAMES = Arrays.asList(
        "Java Developer",
        "Cloud Engineer",
        "Cyber Security Analyst",
        "Data Analyst",
        "Backend Developer"
    );

    public static HashSet<String> getSkillsForRole(String role) {
        HashSet<String> skills = new HashSet<>();
        switch (role) {
            case "Java Developer":
                skills.addAll(Arrays.asList(
                    "java", "oop", "collections", "exception handling",
                    "jdbc", "sql", "spring boot", "git"));
                break;
            case "Cloud Engineer":
                skills.addAll(Arrays.asList(
                    "aws", "azure", "gcp", "linux",
                    "docker", "kubernetes", "networking", "terraform"));
                break;
            case "Cyber Security Analyst":
                skills.addAll(Arrays.asList(
                    "networking", "linux", "ethical hacking", "cryptography",
                    "siem", "firewalls", "penetration testing"));
                break;
            case "Data Analyst":
                skills.addAll(Arrays.asList(
                    "sql", "excel", "python", "power bi",
                    "statistics", "data visualization"));
                break;
            case "Backend Developer":
                skills.addAll(Arrays.asList(
                    "java", "spring boot", "rest api", "sql",
                    "microservices", "git", "docker"));
                break;
            default:
                throw new IllegalArgumentException("Unknown role: " + role);
        }
        return skills;
    }

    public static List<String> getSkillPriorityOrder(String role) {
        switch (role) {
            case "Java Developer":
                return Arrays.asList(
                    "java", "oop", "collections", "exception handling",
                    "jdbc", "sql", "spring boot", "git");
            case "Cloud Engineer":
                return Arrays.asList(
                    "linux", "networking", "aws", "docker",
                    "kubernetes", "azure", "terraform", "gcp");
            case "Cyber Security Analyst":
                return Arrays.asList(
                    "networking", "linux", "firewalls", "cryptography",
                    "ethical hacking", "siem", "penetration testing");
            case "Data Analyst":
                return Arrays.asList(
                    "sql", "excel", "statistics", "python",
                    "data visualization", "power bi");
            case "Backend Developer":
                return Arrays.asList(
                    "java", "sql", "spring boot", "rest api",
                    "git", "docker", "microservices");
            default:
                throw new IllegalArgumentException("Unknown role: " + role);
        }
    }

    public static Map<String, String> getDisplayNames(String role) {
        Map<String, String> display = new LinkedHashMap<>();
        switch (role) {
            case "Java Developer":
                putAll(display, "java","Java","oop","OOP","collections","Collections",
                    "exception handling","Exception Handling","jdbc","JDBC",
                    "sql","SQL","spring boot","Spring Boot","git","Git");
                break;
            case "Cloud Engineer":
                putAll(display, "aws","AWS","azure","Azure","gcp","GCP",
                    "linux","Linux","docker","Docker","kubernetes","Kubernetes",
                    "networking","Networking","terraform","Terraform");
                break;
            case "Cyber Security Analyst":
                putAll(display, "networking","Networking","linux","Linux",
                    "ethical hacking","Ethical Hacking","cryptography","Cryptography",
                    "siem","SIEM","firewalls","Firewalls",
                    "penetration testing","Penetration Testing");
                break;
            case "Data Analyst":
                putAll(display, "sql","SQL","excel","Excel","python","Python",
                    "power bi","Power BI","statistics","Statistics",
                    "data visualization","Data Visualization");
                break;
            case "Backend Developer":
                putAll(display, "java","Java","spring boot","Spring Boot",
                    "rest api","REST API","sql","SQL",
                    "microservices","Microservices","git","Git","docker","Docker");
                break;
        }
        return display;
    }

    private static void putAll(Map<String, String> map, String... pairs) {
        for (int i = 0; i < pairs.length - 1; i += 2) {
            map.put(pairs[i], pairs[i + 1]);
        }
    }
}
