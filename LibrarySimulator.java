package cec111;

/*
 Names: _______________________________
 IDs: _________________________________
 Section: ____________________________
 Project: Phase 2
*/

/*
 This class represents a library member.
 It stores:
 - Member information (id, name)
 - Borrowed books count (persistent)
 - Session statistics (borrow/return/view counts)
 - Fees collected during the session

 It also updates class-level totals shared by all members.
*/
public class Member {

    // -------- Persistent attributes --------
    private int id;              // Member ID
    private String name;         // Member name
    private int borrowedCount;   // Number of books currently borrowed (0–5)

    // -------- Session attributes --------
    private int numViewBorrowed; // How many times borrowed count was viewed in THIS session
    private int numBorrows;      // Books borrowed in THIS session
    private int numReturns;      // Books returned in THIS session
    private double sessionFees;  // Fees earned during THIS session

    // -------- Class-level totals (for ALL members) --------
    public static double TotalRevenue = 0.0;   // Total revenue from all borrowing operations
    public static int TotalViewBorrowed = 0;   // Total views of borrowed count
    public static int TotalBorrows = 0;        // Total borrow operations
    public static int TotalReturns = 0;        // Total return operations

    // Constructor initializes a member object
    public Member(int id, String name, int borrowedCount) {
        this.id = id;
        this.name = name;
        this.borrowedCount = borrowedCount;
    }

    // Check if the member can borrow another book (must be less than 5)
    private boolean canBorrow() {
        return borrowedCount < 5;
    }

    // Check if the member can return a book (must have at least 1)
    private boolean canReturn() {
        return borrowedCount > 0;
    }

    // Displays current borrowed count + updates counters
    public void viewBorrowedCount() {
        numViewBorrowed++;
        TotalViewBorrowed++;
        System.out.println("Books currently borrowed: " + borrowedCount);
    }

    // Borrow one book — updates session + global counters
    public boolean borrowOne() {
        if (!canBorrow()) {
            System.out.println("You cannot borrow more than 5 books.");
            return false;
        }

        borrowedCount++;
        numBorrows++;
        TotalBorrows++;

        sessionFees += 0.50; // Add session fee
        TotalRevenue += 0.50;

        System.out.println("Book borrowed successfully. Fee: 0.50");
        return true;
    }

    // Return one book — updates counters
    public boolean returnOne() {
        if (!canReturn()) {
            System.out.println("You have no books to return.");
            return false;
        }

        borrowedCount--;
        numReturns++;
        TotalReturns++;

        System.out.println("Book returned successfully.");
        return true;
    }

    // Print session details for the member
    public void displayStatistics() {
        System.out.println("\n====== Session Summary for " + name + " (ID: " + id + ") ======");
        System.out.println("Books Borrowed This Session: " + numBorrows);
        System.out.println("Books Returned This Session: " + numReturns);
        System.out.println("Times Borrowed-Count Viewed: " + numViewBorrowed);
        System.out.printf("Fees Incurred This Session: %.2f\n", sessionFees);
    }

    // Reset session counters when member logs in
    public void reset() {
        numViewBorrowed = 0;
        numBorrows = 0;
        numReturns = 0;
        sessionFees = 0.0;
    }

    // ------- Getters -------
    public int getId() { return id; }
    public String getName() { return name; }
    public int getBorrowedCount() { return borrowedCount; }
}

