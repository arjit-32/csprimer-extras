package class01_syntax_basics_control_flow.s10_exercise;

import java.util.Scanner;

/**
 * LearnerManagementSystem — Class 1 exercise solution.
 *
 * A menu-driven console app that manages learners.
 *
 * Concepts used:
 *  - Parallel arrays (names, ages, xp) — deliberately primitive; class 3+ replaces them with objects
 *  - switch for menu selection
 *  - if-else for age validation
 *  - while loop to keep the menu running
 *  - Scanner for input, reading whole lines so the newline trap (s14) never happens
 *  - Small methods to keep main() clean
 */
public class LearnerManagementSystem {

    static final int MAX_LEARNERS = 10;
    static final int MIN_AGE = 18;
    static final int MAX_AGE = 100;

    // Parallel arrays: index i in each array describes the same learner.
    static String[] names  = new String[MAX_LEARNERS];
    static int[]    ages   = new int[MAX_LEARNERS];
    static int[]    xpVals = new int[MAX_LEARNERS];
    static int      count  = 0;      // how many slots are in use

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("===== Learner Manager =====");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt();

            switch (choice) {
                case 1 -> addLearner();
                case 2 -> displayLearners();
                case 3 -> calculateAverage();
                case 4 -> {
                    System.out.println("Goodbye!");
                    running = false;
                }
                default -> System.out.println("Invalid option. Please choose 1-4.");
            }
            System.out.println();
        }

        scanner.close();
    }

    // Read a whole line and parse it. Returns -1 for non-numeric input instead of crashing.
    static int readInt() {
        String line = scanner.nextLine().trim();
        try {
            return Integer.parseInt(line);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    static void printMenu() {
        System.out.println("1. Add Learner");
        System.out.println("2. Display All Learners");
        System.out.println("3. Calculate Average XP");
        System.out.println("4. Exit");
        System.out.print("Select: ");
    }

    static void addLearner() {
        if (count >= MAX_LEARNERS) {
            System.out.println("Learner list is full. Cannot add more.");
            return;
        }

        System.out.print("Enter name: ");
        String name = scanner.nextLine().trim();
        if (name.isBlank()) {
            System.out.println("Name cannot be empty.");
            return;
        }

        System.out.print("Enter age: ");
        int age = readInt();
        if (age < MIN_AGE || age > MAX_AGE) {
            System.out.println("Invalid age. Age must be between " + MIN_AGE + " and " + MAX_AGE + ".");
            return;
        }

        System.out.print("Enter XP: ");
        int xp = readInt();
        if (xp < 0) {
            System.out.println("Invalid XP. Enter a whole number, 0 or more.");
            return;
        }

        names[count]  = name;
        ages[count]   = age;
        xpVals[count] = xp;
        count++;

        System.out.println("Learner added successfully!");
    }

    static void displayLearners() {
        if (count == 0) {
            System.out.println("No learners added yet.");
            return;
        }

        System.out.println("--- Learner List ---");
        for (int i = 0; i < count; i++) {          // only the first 'count' slots hold real data
            System.out.println((i + 1) + ". " + names[i]
                    + " | Age: " + ages[i]
                    + " | XP: "  + xpVals[i]);
        }
    }

    static void calculateAverage() {
        if (count == 0) {
            System.out.println("No learners to calculate average for.");
            return;
        }

        int total = 0;
        for (int i = 0; i < count; i++) {
            total += xpVals[i];
        }

        // Cast BEFORE dividing; (double) (total / count) would still truncate (s4).
        double average = (double) total / count;
        System.out.printf("Average XP: %.2f%n", average);
    }
}
