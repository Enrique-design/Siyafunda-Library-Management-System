/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package za.siyafunda.lms;

import java.time.LocalDate;
import java.time.Month;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;
/**
 *
 * @author enriq
 */

/**
 * Main driver class for the Siyafunda Community Library.
 * Handles staff login, menus and library operations.
 */
public class LibraryApp {

    private Scanner scanner;
    private Library library;
    private boolean running;

    // Demonstration staff PIN
    // Configure this environment variable before starting the application.
    private static final String STAFF_PIN = System.getenv("SIYAFUNDA_STAFF_PIN");

    /**
     * Constructor.
     */
    public LibraryApp() {
        scanner = new Scanner(System.in);
        library = new Library();
        running = true;
    }

    /**
     * Starts the application.
     */
    public static void main(String[] args) {

        LibraryApp app = new LibraryApp();

        if (app.login()) {
            app.runMenu();
        }

        app.scanner.close();
    }

    /**
     * Checks the staff PIN.
     *
     * @return true if login succeeds
     */
    public boolean login() {

    if (STAFF_PIN == null || STAFF_PIN.trim().isEmpty()) {
        System.out.println("Staff PIN is not configured.");
        System.out.println("Set the SIYAFUNDA_STAFF_PIN environment variable and restart.");
        return false;
    }

    int attempts = 0;

    while (attempts < 3) {

        System.out.print("Enter staff PIN: ");
        String enteredPIN = scanner.nextLine();

        if (STAFF_PIN.equals(enteredPIN)) {

            System.out.println("Login successful. Welcome!");
            return true;

        } else {

            attempts++;

            System.out.println("Incorrect PIN.");

            if (attempts < 3) {
                System.out.println("Attempts remaining: "
                        + (3 - attempts));
            }
        }
    }

    System.out.println("Three incorrect attempts.");
    System.out.println("System is closing.");

    return false;
}

    /**
     * Displays the main menu repeatedly.
     */
    private void runMenu() {

        while (running) {

            displayMenu();

            int choice = readInt("Enter your choice: ", 0, 8);

            switch (choice) {

                case 1:
                    addNewItem();
                    break;

                case 2:
                    registerMember();
                    break;

                case 3:
                    borrowItem();
                    break;

                case 4:
                    returnItem();
                    break;

                case 5:
                    reserveItem();
                    break;

                case 6:
                    searchItems();
                    break;

                case 7:
                    displayReports();
                    break;

                case 8:
                    payOutstandingFees();
                    break;

                case 0:
                    running = false;
                    System.out.println("Thank you for using Siyafunda LMS.");
                    break;
            }
        }
    }

    /**
     * Displays the available menu options.
     */
    private void displayMenu() {

        System.out.println("\n======================================");
        System.out.println("   SIYAFUNDA COMMUNITY LIBRARY");
        System.out.println("======================================");
        System.out.println("1. Add a new item");
        System.out.println("2. Register a member");
        System.out.println("3. Borrow an item");
        System.out.println("4. Return an item");
        System.out.println("5. Reserve an item");
        System.out.println("6. Search items");
        System.out.println("7. Reports");
        System.out.println("8. Pay outstanding fees");
        System.out.println("0. Exit");
        System.out.println("======================================");
    }

    /**
     * Adds a new book, DVD or magazine.
     */
    private void addNewItem() {

        System.out.println("\n--- ADD NEW ITEM ---");
        System.out.println("1. Book");
        System.out.println("2. DVD");
        System.out.println("3. Magazine");

        int type = readInt("Choose item type: ", 1, 3);

        try {

            String itemID = readText("Enter item ID: ");

            if (library.findItemByID(itemID) != null) {
                System.out.println("This item ID already exists.");
                return;
            }

            String title = readText("Enter title: ");

            int year = readInt("Enter publication year: ",
                    1900, LocalDate.now().getYear());

            LibraryItem item;

            switch (type) {

                case 1:
                    String author = readText("Enter author: ");
                    String isbn = readText("Enter ISBN: ");

                    int pages = readInt(
                            "Enter number of pages: ", 1, 10000);

                    item = new Book(itemID, title, year,
                            author, isbn, pages);
                    break;

                case 2:
                    String director = readText("Enter director: ");

                    int runningTime = readInt(
                            "Enter running time in minutes: ", 1, 1000);

                    System.out.println("Age restrictions: 0, 13, 16, 18");

                    int ageRestriction = readInt(
                            "Enter age restriction: ", 0, 18);

                    if (ageRestriction != 0 && ageRestriction != 13
                            && ageRestriction != 16
                            && ageRestriction != 18) {

                        System.out.println("Invalid age restriction.");
                        return;
                    }

                    item = new DVD(itemID, title, year,
                            director, runningTime, ageRestriction);
                    break;

                default:
                    int issueNumber = readInt(
                            "Enter issue number: ", 1, 10000);

                    String month = readText(
                            "Enter publication month: ");

                    item = new Magazine(itemID, title, year,
                            issueNumber, month);
                    break;
            }

            if (library.addItem(item)) {
                System.out.println("Item added successfully!");
            } else {
                System.out.println("Unable to add item.");
            }

        } catch (IllegalArgumentException e) {
            System.out.println("Invalid information: " + e.getMessage());
        }
    }

    /**
     * Registers a new library member.
     */
    private void registerMember() {

        System.out.println("\n--- REGISTER MEMBER ---");

        try {

            String memberID = readText(
                    "Enter member ID (SL-0000): ");

            if (library.findMemberByID(memberID) != null) {
                System.out.println("Member ID already exists.");
                return;
            }

            String fullName = readText("Enter full name: ");

            String phone = readText(
                    "Enter 10-digit phone number: ");

            int age = readInt("Enter member age: ", 0, 120);

            String category = readText(
                    "Enter category (ADULT/JUNIOR): ");

            Member member = new Member(
                    memberID, fullName, phone, age, category);

            if (library.registerMember(member)) {
                System.out.println("Member registered successfully!");
            } else {
                System.out.println("Unable to register member.");
            }

        } catch (IllegalArgumentException e) {
            System.out.println("Invalid member details: " + e.getMessage());
        }
    }

    /**
     * Processes an item borrowing request.
     */
    private void borrowItem() {

        System.out.println("\n--- BORROW ITEM ---");

        String itemID = readText("Enter item ID: ");
        String memberID = readText("Enter member ID: ");

        LibraryItem item = library.findItemByID(itemID);
        Member member = library.findMemberByID(memberID);

        if (item == null) {
            System.out.println("Item not found.");
            return;
        }

        if (member == null) {
            System.out.println("Member not found.");
            return;
        }

        String status = item.getAvailabilityStatus();

        if (status.equals("ON_LOAN")) {
            System.out.println("Item is currently on loan.");
            return;
        }

        // Check whether a reserved item belongs to this member
        if (status.equals("RESERVED")) {

            Member reservedMember = getReservedMember(item);

            if (reservedMember == null
                    || !reservedMember.getMemberID().equalsIgnoreCase(
                            member.getMemberID())) {

                System.out.println("Item is reserved for another member.");
                return;
            }
        } else if (!status.equals("AVAILABLE")) {

            System.out.println("Item is unavailable.");
            return;
        }

        // Check borrowing limit
        if (library.countActiveLoans(member)
                >= member.getMaximumLoans()) {

            System.out.println("Borrowing limit reached.");
            return;
        }

        // Check outstanding fees
        if (member.getOutstandingFees() > 50.00) {

            System.out.println("Outstanding fees exceed R50.00.");
            System.out.println("Please pay your fees first.");
            return;
        }

        // Check DVD age restriction
        if (item instanceof DVD) {

            DVD dvd = (DVD) item;

            if (member.getAge() < dvd.getAgeRestriction()) {
                System.out.println(
                        "Member does not meet the DVD age restriction.");
                return;
            }
        }

        // Create and record loan
        Loan loan = new Loan(item, member, LocalDate.now());

        library.recordLoan(loan);

        // Remove reservation after successful collection
        if (item instanceof Reservable) {

            Reservable reservable = (Reservable) item;

            if (reservable.isReserved()) {
                reservable.cancelReservation();
            }
        }

        System.out.println("\nItem borrowed successfully!");
        System.out.println("Member: " + member.getFullName());
        System.out.println("Item: " + item.getTitle());
        System.out.println("Borrow date: " + loan.getBorrowDate());
        System.out.println("Due date: " + loan.getDueDate());
    }

    /**
     * Processes the return of a borrowed item.
     */
    private void returnItem() {

        System.out.println("\n--- RETURN ITEM ---");

        String itemID = readText("Enter item ID: ");

        Loan loan = library.findActiveLoanByItemID(itemID);

        if (loan == null) {
            System.out.println("No active loan found for this item.");
            return;
        }

        LibraryItem item = loan.getItem();
        Member member = loan.getMember();

        LocalDate returnDate = LocalDate.now();

        int daysLate = loan.getDaysLate(returnDate);

        // Calculate fee polymorphically
        double lateFee = item.calculateLateFee(daysLate);

        // Apply junior discount
        if (member.getCategory().equals("JUNIOR")) {
            lateFee = lateFee * 0.50;
        }

        lateFee = Math.round(lateFee * 100.0) / 100.0;

        member.addOutstandingFees(lateFee);

        loan.setReturnDate(returnDate);

        // Check whether the item has a reservation
        if (item instanceof Reservable
                && ((Reservable) item).isReserved()) {

            item.setAvailabilityStatus("RESERVED");

            System.out.println(
                    "Item returned and held for the reserving member.");

        } else {

            item.setAvailabilityStatus("AVAILABLE");

            System.out.println("Item returned and is now available.");
        }

        // Display receipt
        System.out.println("\n========== RETURN RECEIPT ==========");
        System.out.println("Item: " + item.getTitle());
        System.out.println("Member: " + member.getFullName());
        System.out.println("Return date: " + returnDate);
        System.out.println("Days late: " + daysLate);
        System.out.printf(Locale.US, "Late fee: R%.2f%n", lateFee);
        System.out.printf(Locale.US,
                "Outstanding balance: R%.2f%n",
                member.getOutstandingFees());
        System.out.println("====================================");
    }

    /**
     * Returns the member who reserved an item.
     */
    private Member getReservedMember(LibraryItem item) {

        if (item instanceof Book) {
            return ((Book) item).getReservedMember();
        }

        if (item instanceof DVD) {
            return ((DVD) item).getReservedMember();
        }

        return null;
    }

    /**
     * Reserves a book or DVD for a member.
     */
    private void reserveItem() {

        System.out.println("\n--- RESERVE ITEM ---");

        String itemID = readText("Enter item ID: ");
        String memberID = readText("Enter member ID: ");

        LibraryItem item = library.findItemByID(itemID);
        Member member = library.findMemberByID(memberID);

        if (item == null || member == null) {
            System.out.println("Item or member not found.");
            return;
        }

        if (!(item instanceof Reservable)) {
            System.out.println("Magazines cannot be reserved.");
            return;
        }

        if (!item.getAvailabilityStatus().equals("ON_LOAN")) {
            System.out.println("Only items currently on loan can be reserved.");
            return;
        }

        Loan activeLoan = library.findActiveLoanByItemID(itemID);

        if (activeLoan != null
                && activeLoan.getMember().getMemberID()
                        .equalsIgnoreCase(member.getMemberID())) {

            System.out.println("You cannot reserve an item you borrowed.");
            return;
        }

        Reservable reservable = (Reservable) item;

        if (reservable.reserve(member)) {
            System.out.println("Reservation successful!");
        } else {
            System.out.println(
                    "Item already has a reservation or cannot be reserved.");
        }
    }

    /**
     * Searches items by title or item type.
     */
    private void searchItems() {

        System.out.println("\n--- SEARCH ITEMS ---");
        System.out.println("1. Search by title");
        System.out.println("2. Display items by type");

        int choice = readInt("Choose search option: ", 1, 2);

        if (choice == 1) {

            String searchTitle = readText("Enter title or part of title: ");

            boolean found = false;

            for (LibraryItem item : library.getItems()) {

                if (item.getTitle().toLowerCase().contains(
                        searchTitle.toLowerCase())) {

                    System.out.println("\n" + item);
                    found = true;
                }
            }

            if (!found) {
                System.out.println("No matching items found.");
            }

        } else {

            System.out.println("1. Books");
            System.out.println("2. DVDs");
            System.out.println("3. Magazines");

            int type = readInt("Choose item type: ", 1, 3);

            for (LibraryItem item : library.getItems()) {

                if ((type == 1 && item instanceof Book)
                        || (type == 2 && item instanceof DVD)
                        || (type == 3 && item instanceof Magazine)) {

                    System.out.println("\n" + item);
                }
            }
        }
    }

    /**
     * Displays the available reports.
     */
    private void displayReports() {

        System.out.println("\n--- LIBRARY REPORTS ---");
        System.out.println("1. Overdue loans report");
        System.out.println("2. Library summary");
        System.out.println("3. Loans per month");

        int choice = readInt("Choose report: ", 1, 3);

        switch (choice) {

            case 1:
                displayOverdueReport();
                break;

            case 2:
                displayLibrarySummary();
                break;

            case 3:
                displayLoansPerMonth();
                break;
        }
    }

    /**
     * Counts overdue loans recursively.
     *
     * Base case: all loan records have been checked.
     * Recursive case: check the current loan and move to the next index.
     *
     * @param loans list of loans
     * @param index current index
     * @param today date used for checking
     * @return total overdue loans
     */
    public int countOverdue(ArrayList<Loan> loans,
            int index, LocalDate today) {

        // Base case
        if (index >= loans.size()) {
            return 0;
        }

        // Recursive case
        int currentOverdue = 0;

        if (loans.get(index).isOverdue(today)) {
            currentOverdue = 1;
        }

        return currentOverdue
                + countOverdue(loans, index + 1, today);
    }

    /**
     * Calculates the estimated late fee for an overdue loan.
     */
    private double calculateEstimatedFee(Loan loan, LocalDate today) {

        int daysLate = loan.getDaysLate(today);

        double fee = loan.getItem().calculateLateFee(daysLate);

        if (loan.getMember().getCategory().equals("JUNIOR")) {
            fee = fee * 0.50;
        }

        return fee;
    }

    /**
     * Displays all currently overdue loans.
     */
    private void displayOverdueReport() {

        System.out.println("\n--- OVERDUE LOANS REPORT ---");

        LocalDate today = LocalDate.now();

        ArrayList<Loan> loans = library.getLoans();

        int overdueCount = countOverdue(loans, 0, today);

        if (overdueCount == 0) {
            System.out.println("There are no overdue loans.");
            return;
        }

        System.out.println("Number of overdue loans: " + overdueCount);

        for (Loan loan : loans) {

            if (loan.isOverdue(today)) {

                int daysLate = loan.getDaysLate(today);

                double fee = calculateEstimatedFee(loan, today);

                System.out.println("\n--------------------------------");
                System.out.println("Member: " + loan.getMember().getFullName());
                System.out.println("Item: " + loan.getItem().getTitle());
                System.out.println("Due date: " + loan.getDueDate());
                System.out.println("Days late: " + daysLate);
                System.out.printf(Locale.US, "Estimated fee: R%.2f%n", fee);
            }
        }
    }

    /**
     * Displays the library summary.
     */
    private void displayLibrarySummary() {

        System.out.println("\n--- LIBRARY SUMMARY ---");

        System.out.println("Total items: " + library.getItems().size());

        System.out.println("Items currently on loan: "
                + library.getItemsOnLoanCount());

        System.out.printf(Locale.US,
                "Total outstanding fees: R%.2f%n",
                library.getTotalOutstandingFees());
    }

    /**
     * Displays the number of loans recorded in each month.
     */
    private void displayLoansPerMonth() {

        System.out.println("\n--- LOANS PER MONTH ---");

        int[] monthlyLoans = new int[12];

        for (Loan loan : library.getLoans()) {

            int monthIndex = loan.getBorrowDate().getMonthValue() - 1;

            monthlyLoans[monthIndex]++;
        }

        for (int i = 0; i < monthlyLoans.length; i++) {

            String monthName = Month.of(i + 1)
                    .getDisplayName(TextStyle.FULL, Locale.ENGLISH);

            System.out.println(monthName + ": " + monthlyLoans[i]);
        }
    }

    /**
     * Allows members to pay outstanding fees.
     */
    private void payOutstandingFees() {

        System.out.println("\n--- PAY OUTSTANDING FEES ---");

        String memberID = readText("Enter member ID: ");

        Member member = library.findMemberByID(memberID);

        if (member == null) {
            System.out.println("Member not found.");
            return;
        }

        double balance = member.getOutstandingFees();

        System.out.printf(Locale.US,
                "Current outstanding balance: R%.2f%n", balance);

        if (balance == 0.0) {
            System.out.println("This member has no outstanding fees.");
            return;
        }

        double payment = readDouble(
                "Enter payment amount: R", 0.01, balance);

        member.payOutstandingFees(payment);

        System.out.println("Payment successful!");

        System.out.printf(Locale.US,
                "Remaining balance: R%.2f%n",
                member.getOutstandingFees());
    }

    /**
     * Reads a non-empty text value.
     */
    private String readText(String prompt) {

        while (true) {

            System.out.print(prompt);

            String value = scanner.nextLine().trim();

            if (!value.isEmpty()) {
                return value;
            }

            System.out.println("Input cannot be empty. Try again.");
        }
    }

    /**
     * Reads and validates an integer.
     */
    private int readInt(String prompt, int minimum, int maximum) {

        while (true) {

            System.out.print(prompt);

            try {

                int value = Integer.parseInt(scanner.nextLine().trim());

                if (value >= minimum && value <= maximum) {
                    return value;
                }

                System.out.println("Enter a number between "
                        + minimum + " and " + maximum + ".");

            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }

    /**
     * Reads and validates a decimal number.
     */
    private double readDouble(String prompt, double minimum,
            double maximum) {

        while (true) {

            System.out.print(prompt);

            try {

                String input = scanner.nextLine().trim().replace(",", ".");

                double value = Double.parseDouble(input);

                if (Double.isFinite(value)
                        && value >= minimum && value <= maximum) {

                    return value;
                }

                System.out.println("Enter an amount between R"
                        + minimum + " and R" + maximum + ".");

            } catch (NumberFormatException e) {
                System.out.println("Invalid amount. Please try again.");
            }
        }
    }
}
