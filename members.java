
package cec111;

/*
 Name: _______________________________
 ID: _________________________________
 Section: ____________________________
 Project: Phase 2
*/

import java.util.Scanner;

/*
 This class represents the library system interface.
 The program:
 - Allows each member to log in
 - Provides menu operations (borrow, return, view count)
 - Tracks session statistics for each member
 - Tracks total statistics for the administrator
 nnnnnnn
 mmmmm
*/
public class LibrarySimulator {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Predefined members available in the system
        Member user1 = new Member(1, "User One", 0);
        Member user2 = new Member(2, "User Two", 0);
        Member user3 = new Member(3, "User Three", 0);

        boolean running = true;

        // Main program loop
        while (running) {

            // Main menu
            System.out.println("\n========= Welcome to the Library Simulation =========");
            System.out.println("1. Login as " + user1.getName());
            System.out.println("2. Login as " + user2.getName());
            System.out.println("3. Login as " + user3.getName());
            System.out.println("4. Login as Administrator");
            System.out.println("5. Exit Program");
            System.out.print("Enter your choice: ");

            int choice = input.nextInt();

            // -------- Member login --------
            if (choice >= 1 && choice <= 3) {

                Member current = (choice == 1)
                        ? user1 : (choice == 2)
                        ? user2 : user3;

                current.reset(); // Reset session statistics

                boolean sessionActive = true;

                // Member session loop
                while (sessionActive) {

                    // Member menu
                    System.out.println("\nWelcome, " + current.getName() + "!");
                    System.out.println("1. View Borrowed Books Count");
                    System.out.println("2. Borrow Book");
                    System.out.println("3. Return Book");
                    System.out.println("4. View Session Summary");
                    System.out.println("5. Exit to Main Menu");
                    System.out.print("Choose an option: ");

                    int option = input.nextInt();

                    switch (option) {

                        case 1:
                            current.viewBorrowedCount();
                            break;

                        case 2:
                            current.borrowOne();
                            break;

                        case 3:
                            current.returnOne();
                            break;

                        case 4:
                            current.displayStatistics();
                            break;

                        case 5:
                            System.out.println("Ending session. Books currently borrowed: "
                                    + current.getBorrowedCount());
                            sessionActive = false;
                            break;

                        default:
                            System.out.println("Invalid option, try again.");
                    }
                }

            }

            // -------- Administrator login --------
            else if (choice == 4) {

                System.out.print("Enter Admin Password: ");
                String password = input.next();

                if (!password.equals("admin")) {
                    System.out.println("Incorrect Password.");
                } else {

                    boolean adminActive = true;

                    // Admin menu loop
                    while (adminActive) {

                        System.out.println("\n========= Administrator Menu =========");
                        System.out.println("1. View Total Revenue");
                        System.out.println("2. View Most Frequent Operation");
                        System.out.println("3. Exit to Main Menu");
                        System.out.print("Choose an option: ");

                        int adminChoice = input.nextInt();

                        switch (adminChoice) {

                            case 1:
                                System.out.printf("Total Revenue: %.2f\n",
                                        Member.TotalRevenue);
                                break;

                            case 2:

                                System.out.println("\nMost Frequent Operation:");

                                if (Member.TotalBorrows == 0 &&
                                        Member.TotalReturns == 0) {
                                    System.out.println("- No operations performed yet.");
                                }
                                else if (Member.TotalBorrows > Member.TotalReturns) {
                                    System.out.println("- Borrow");
                                }
                                else if (Member.TotalReturns > Member.TotalBorrows) {
                                    System.out.println("- Return");
                                }
                                else {
                                    System.out.println("- Tie (Borrow & Return)");
                                }

                                break;

                            case 3:
                                adminActive = false;
                                break;

                            default:
                                System.out.println("Invalid option.");
                        }
                    }
                }

            }

            // Exit Program
            else if (choice == 5) {
                System.out.println("Thank you for using the system!");
                running = false;
            }

            else {
                System.out.println("Invalid choice!");
            }
        }

        input.close();
    }
}


