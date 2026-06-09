import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;



    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("=================================");
        System.out.println("      WELCOME TO MEDMINDER");
        System.out.println("=================================");

        // Name
        System.out.print("Enter your name: ");
        String name = input.nextLine();

        if (name.trim().isEmpty()) {
            System.out.println("No name entered. Exiting program.");
            return;
        }

        // Data structures
        ArrayList<String> medications = new ArrayList<>();
        ArrayList<String> history = new ArrayList<>();
        HashMap<String, String> reminders = new HashMap<>();

        // Add medications
        System.out.print("Do you want to add medication? (Yes/No): ");
        String answer = input.nextLine();

        if (answer.equalsIgnoreCase("Yes")) {

            boolean addMore = true;

            while (addMore) {

                System.out.print("Enter medication name: ");
                String med = input.nextLine();

                while (med.trim().isEmpty()) {
                    System.out.print("Medication name cannot be empty. Enter again: ");
                    med = input.nextLine();
                }

                medications.add(med);
                history.add("[ADDED] " + med);

                System.out.print("Add another medication? (Yes/No): ");
                String more = input.nextLine();

                if (!more.equalsIgnoreCase("Yes")) {
                    addMore = false;
                }
            }

        } else {
            System.out.println("No medications added.");
        }

        // Main Menu
        boolean running = true;

        while (running) {

            System.out.println("\n=================================");
            System.out.println("Hello, " + name);
            System.out.println("1. View Medications");
            System.out.println("2. Mark Medication as Taken/Missed");
            System.out.println("3. View History");
            System.out.println("4. Add/View Reminders");
            System.out.println("5. Exit");
            System.out.println("=================================");

            System.out.print("Choose an option: ");
            int choice;

            try {
                choice = input.nextInt();
                input.nextLine();
            } catch (Exception e) {
                System.out.println("Invalid input.");
                input.nextLine();
                continue;
            }

            switch (choice) {

                // View Medications
                case 1:

                    if (medications.isEmpty()) {
                        System.out.println("No medications on record.");
                    } else {
                        System.out.println("\n" + name + "'s Medications:");

                        for (int i = 0; i < medications.size(); i++) {
                            System.out.println((i + 1) + ". " + medications.get(i));
                        }
                    }

                    break;

                // Mark Taken/Missed
                case 2:

                    if (medications.isEmpty()) {
                        System.out.println("No medications available.");
                    } else {

                        System.out.println("\nSelect Medication:");

                        for (int i = 0; i < medications.size(); i++) {
                            System.out.println((i + 1) + ". " + medications.get(i));
                        }

                        System.out.print("Enter medication number: ");
                        int medChoice = input.nextInt();
                        input.nextLine();

                        if (medChoice < 1 || medChoice > medications.size()) {
                            System.out.println("Invalid selection.");
                            break;
                        }

                        String selected = medications.get(medChoice - 1);

                        System.out.println("1. Taken");
                        System.out.println("2. Missed");
                        System.out.print("Choose status: ");

                        int status = input.nextInt();
                        input.nextLine();

                        if (status == 1) {
                            history.add("[TAKEN] " + selected);
                            System.out.println(selected + " marked as TAKEN.");
                        } else if (status == 2) {
                            history.add("[MISSED] " + selected);
                            System.out.println(selected + " marked as MISSED.");
                        } else {
                            System.out.println("Invalid status.");
                        }
                    }

                    break;

                // View History
                case 3:

                    if (history.isEmpty()) {
                        System.out.println("No history available.");
                    } else {

                        System.out.println("\nMedication History:");

                        for (String item : history) {
                            System.out.println(item);
                        }
                    }

                    break;

                // Reminders
                case 4:

                    System.out.println("\n1. Add Reminder");
                    System.out.println("2. View Reminders");
                    System.out.print("Choose option: ");

                    int reminderChoice = input.nextInt();
                    input.nextLine();

                    if (reminderChoice == 1) {

                        System.out.print("Enter reminder message: ");
                        String reminderMsg = input.nextLine();

                        String reminderTime;

                        while (true) {

                            System.out.print("Enter reminder time (HH:MM): ");
                            reminderTime = input.nextLine();

                            if (reminderTime.matches("^([01]\\d|2[0-3]):[0-5]\\d$")) {
                                break;
                            }

                            System.out.println("Invalid format. Use HH:MM.");
                        }

                        reminders.put(reminderMsg, reminderTime);

                        System.out.println("Reminder added successfully.");

                    } else if (reminderChoice == 2) {

                        if (reminders.isEmpty()) {
                            System.out.println("No reminders available.");
                        } else {

                            System.out.println("\nYour Reminders:");

                            for (Map.Entry<String, String> entry : reminders.entrySet()) {
                                System.out.println(entry.getValue() + " - " + entry.getKey());
                            }
                        }

                    } else {
                        System.out.println("Invalid choice.");
                    }

                    break;

                // Exit
                case 5:

                    System.out.println("Goodbye, " + name + "! Stay healthy!");
                    running = false;

                    break;

                default:
                    System.out.println("Invalid option.");
            }
        }

        input.close();
    }
