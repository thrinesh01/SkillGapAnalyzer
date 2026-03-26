package skillgap;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

/**
 * Main.java
 * -------------------------------------------------------
 * Entry point of the Multi-Role Resume Skill Gap Analyzer.
 *
 * Responsibilities:
 *  - Display welcome banner
 *  - Collect user name
 *  - Show role selection menu
 *  - Accept comma-separated skill input
 *  - Delegate analysis to SkillAnalyzer
 *  - Offer repeat analysis loop
 *  - Handle all user-input exceptions gracefully
 * -------------------------------------------------------
 */
public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        printBanner();

        boolean continueApp = true;

        while (continueApp) {
            try {
                // ── Step 1: Get user name ─────────────────────────────
                System.out.print("  Enter your name: ");
                String name = scanner.nextLine().trim();
                if (name.isEmpty()) {
                    System.out.println("  ⚠  Name cannot be blank. Please try again.\n");
                    continue;
                }

                // ── Step 2: Show role menu ────────────────────────────
                String selectedRole = selectRole(scanner);

                // ── Step 3: Collect skills ────────────────────────────
                System.out.println("\n  Enter your skills (comma-separated).");
                System.out.print("  Example: Java, SQL, Git, Docker\n  > ");
                String skillInput = scanner.nextLine();

                if (skillInput == null || skillInput.trim().isEmpty()) {
                    System.out.println("  ⚠  No skills entered. Please enter at least one skill.\n");
                    continue;
                }

                // ── Step 4: Build UserProfile ─────────────────────────
                UserProfile user = new UserProfile(name);
                user.addSkillsFromInput(skillInput);

                // ── Step 5: Run Analysis ──────────────────────────────
                SkillAnalyzer analyzer = new SkillAnalyzer(user, selectedRole);
                analyzer.analyze();
                analyzer.printReport();

            } catch (IllegalArgumentException e) {
                System.out.println("  ⚠  Input Error: " + e.getMessage() + "\n");
            } catch (Exception e) {
                System.out.println("  ⚠  Unexpected error: " + e.getMessage() + "\n");
            }

            // ── Ask to repeat ─────────────────────────────────────────
            System.out.print("  Analyze another role? (yes / no): ");
            String again = scanner.nextLine().trim().toLowerCase();
            continueApp = again.equals("yes") || again.equals("y");
            System.out.println();
        }

        printGoodbye();
        scanner.close();
    }

    // ----------------------------------------------------------------
    // Displays role menu and returns the chosen role name.
    // ----------------------------------------------------------------
    private static String selectRole(Scanner scanner) {
        List<String> roles = RoleData.ROLE_NAMES;

        System.out.println();
        System.out.println("  ┌─────────────────────────────────────┐");
        System.out.println("  │         SELECT A TARGET ROLE         │");
        System.out.println("  └─────────────────────────────────────┘");
        for (int i = 0; i < roles.size(); i++) {
            System.out.printf("    [%d]  %s%n", i + 1, roles.get(i));
        }
        System.out.println();

        while (true) {
            System.out.print("  Enter choice (1–" + roles.size() + "): ");
            try {
                String line = scanner.nextLine().trim();
                int choice = Integer.parseInt(line);
                if (choice >= 1 && choice <= roles.size()) {
                    String chosen = roles.get(choice - 1);
                    System.out.println("  ✔  Role selected: " + chosen);
                    return chosen;
                } else {
                    System.out.printf("  ⚠  Please enter a number between 1 and %d.%n", roles.size());
                }
            } catch (NumberFormatException e) {
                System.out.println("  ⚠  Invalid input. Please enter a number.");
            }
        }
    }

    // ----------------------------------------------------------------
    // ASCII welcome banner
    // ----------------------------------------------------------------
    private static void printBanner() {
        System.out.println();
        System.out.println("  ╔═══════════════════════════════════════════════════════╗");
        System.out.println("  ║      MULTI-ROLE RESUME SKILL GAP ANALYZER             ║");
        System.out.println("  ║      Identify gaps • Plan your learning path          ║");
        System.out.println("  ╚═══════════════════════════════════════════════════════╝");
        System.out.println();
    }

    private static void printGoodbye() {
        System.out.println("  ────────────────────────────────────────────────────────");
        System.out.println("  Thanks for using the Skill Gap Analyzer. Good luck! 🚀");
        System.out.println("  ────────────────────────────────────────────────────────");
    }
}
