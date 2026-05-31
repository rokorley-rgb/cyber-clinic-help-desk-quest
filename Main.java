import java.util.Scanner;

public class Main {

    static class Ticket {
        String issue;
        String category;
        String correctAction;
        String explanation;

        Ticket(String issue, String category, String correctAction, String explanation) {
            this.issue = issue;
            this.category = category;
            this.correctAction = correctAction;
            this.explanation = explanation;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int score = 0;
        int escalations = 0;
        int resolved = 0;

        Ticket[] tickets = {
            new Ticket(
                "A nurse reports that the clinic computer is running slowly.",
                "Performance",
                "A",
                "Checking Task Manager is a good first step because it helps identify CPU, memory, or disk usage problems."
            ),
            new Ticket(
                "A receptionist says Wi-Fi is connected, but websites will not load.",
                "Network",
                "B",
                "Running a ping test helps confirm whether the device can reach an outside network."
            ),
            new Ticket(
                "A workstation shows a Windows security/update warning.",
                "Security",
                "C",
                "Security/update warnings should be documented and escalated if the system is unsupported or missing critical updates."
            ),
            new Ticket(
                "A provider says the patient chart application will not open.",
                "Application Support",
                "D",
                "Application failures that affect clinical workflow may need restart steps first, then escalation if unresolved."
            ),
            new Ticket(
                "A staff member cannot find a saved report file in the shared folder.",
                "Access / File Support",
                "E",
                "File-access issues require checking the path, permissions, and whether the user is looking in the correct location."
            )
        };

        printIntro();

        System.out.print("Enter your name: ");
        String playerName = scanner.nextLine();

        System.out.println("\nWelcome, " + playerName + "! You are the new Junior Healthcare IT Support Analyst.");
        System.out.println("Your mission: solve support tickets, protect patient workflow, and document your decisions.\n");

        for (int i = 0; i < tickets.length; i++) {
            Ticket ticket = tickets[i];

            System.out.println("=================================================");
            System.out.println("Ticket #" + (i + 1));
            System.out.println("Issue: " + ticket.issue);
            System.out.println("Category: " + ticket.category);
            System.out.println("=================================================");

            printOptions();
            System.out.print("Choose the best action (A, B, C, D, or E): ");
            String answer = scanner.nextLine().trim().toUpperCase();

            if (answer.equals(ticket.correctAction)) {
                System.out.println("✅ Correct! +20 points");
                score += 20;
                resolved++;
            } else {
                System.out.println("⚠️ Not the best first action. +5 points for attempting documentation.");
                score += 5;
            }

            if (ticket.correctAction.equals("C") || ticket.correctAction.equals("D")) {
                escalations++;
            }

            System.out.println("Why: " + ticket.explanation);
            System.out.println();
        }

        printFinalReport(playerName, score, resolved, escalations, tickets.length);
        scanner.close();
    }

    public static void printIntro() {
        System.out.println("============================================");
        System.out.println("       CYBER CLINIC: HELP DESK QUEST");
        System.out.println("============================================");
        System.out.println("A beginner Java game for IT Support, QA, healthcare systems, and technical decision-making.");
        System.out.println();
    }

    public static void printOptions() {
        System.out.println("A. Open Task Manager and review CPU, memory, and disk usage.");
        System.out.println("B. Run a ping test and check basic network connectivity.");
        System.out.println("C. Document the security/update warning and escalate for review.");
        System.out.println("D. Restart the application/device, document steps, and escalate if unresolved.");
        System.out.println("E. Check file path, folder location, and access permissions.");
    }

    public static void printFinalReport(String playerName, int score, int resolved, int escalations, int totalTickets) {
        System.out.println("============================================");
        System.out.println("              FINAL IT REPORT");
        System.out.println("============================================");
        System.out.println("Analyst: " + playerName);
        System.out.println("Total Tickets Reviewed: " + totalTickets);
        System.out.println("Tickets Resolved Correctly: " + resolved);
        System.out.println("Tickets Requiring Escalation: " + escalations);
        System.out.println("Final Score: " + score + "/100");

        if (score >= 85) {
            System.out.println("Rank: Senior Spark Analyst ✨");
        } else if (score >= 65) {
            System.out.println("Rank: Rising Support Specialist 💻");
        } else {
            System.out.println("Rank: Training Analyst — keep practicing 🌱");
        }

        System.out.println("\nSkills Practiced:");
        System.out.println("- Java classes and objects");
        System.out.println("- Arrays");
        System.out.println("- Loops");
        System.out.println("- Conditional logic");
        System.out.println("- User input with Scanner");
        System.out.println("- Help desk decision-making");
        System.out.println("- Healthcare IT support scenarios");
        System.out.println("- Technical documentation thinking");
        System.out.println("============================================");
    }
}
