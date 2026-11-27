/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package za.siyafunda.lms;

import java.util.ArrayList;
import java.time.LocalDate;
/**
 *
 * @author enriq
 */

/**
 * Manages library items, members and loan records.
 */
public class Library {

    // Collections used by the library
    private ArrayList<LibraryItem> items;
    private ArrayList<Member> members;
    private ArrayList<Loan> loans;

    /**
     * Constructor that creates the library collections
     * and loads sample data.
     */
    public Library() {

        items = new ArrayList<>();
        members = new ArrayList<>();
        loans = new ArrayList<>();

        loadTestData();
    }

    /**
     * Loads sample items, members and overdue loans.
     */
    private void loadTestData() {

        // ================= BOOKS =================

        addItem(new Book("B001", "OOP12: Object-Oriented Programming",
                2026, "STADIO OOP12 Course Material",
                "OOP12-2026-001", 180));

        addItem(new Book("B002", "Atomic Habits",
                2018, "James Clear",
                "9780735211292", 320));

        addItem(new Book("B003", "The Psychology of Money",
                2020, "Morgan Housel",
                "9780857197689", 256));

        addItem(new Book("B004", "Clean Code",
                2008, "Robert C. Martin",
                "9780132350884", 464));


        // ================= DVDs =================

        addItem(new DVD("D001", "Manchester City: The Treble Season",
                2023, "Manchester City Studios", 120, 0));

        addItem(new DVD("D002", "Messi: The Greatest Story",
                2024, "Sports Documentary", 95, 0));

        addItem(new DVD("D003", "The Social Network",
                2010, "David Fincher", 120, 13));


        // ================= MAGAZINES =================

        addItem(new Magazine("M001", "FourFourTwo: Football Special",
                2026, 11, "November"));

        addItem(new Magazine("M002", "TechLife: Software and AI",
                2026, 5, "October"));

        addItem(new Magazine("M003", "Justin Bieber Is Married to Hailey!",
                2026, 1, "September"));


        // ================= MEMBERS =================

        registerMember(new Member("SL-1001", "Sample Adult One",
                "0000000000", 19, "ADULT"));

        registerMember(new Member("SL-1002", "Sample Adult Two",
                "0000000000", 37, "ADULT"));

        registerMember(new Member("SL-1003", "Sample Junior One",
                "0000000000", 16, "JUNIOR"));

        registerMember(new Member("SL-1004", "Sample Adult Three",
                "0000000000", 22, "ADULT"));

        registerMember(new Member("SL-1005", "Sample Junior Two",
                "0000000000", 13, "JUNIOR"));


        // ================= EXISTING OVERDUE LOANS =================

        // First overdue loan: sample OOP12 book borrowed by an adult member
        Loan bookLoan = new Loan(
                findItemByID("B001"),
                findMemberByID("SL-1001"),
                LocalDate.now().minusDays(20)
        );

        recordLoan(bookLoan);


        // Second overdue loan: Manchester City DVD borrowed by Geraldo
        Loan dvdLoan = new Loan(
                findItemByID("D001"),
                findMemberByID("SL-1002"),
                LocalDate.now().minusDays(12)
        );

        recordLoan(dvdLoan);
        // Sample outstanding fees for testing borrowing restrictions
findMemberByID("SL-1003").addOutstandingFees(50.00);
findMemberByID("SL-1004").addOutstandingFees(60.00);
    }

    /**
     * Adds a new item to the library.
     *
     * @param item item to add
     * @return true if successfully added
     */
    public boolean addItem(LibraryItem item) {

        if (item == null) {
            return false;
        }

        if (findItemByID(item.getItemID()) != null) {
            return false;
        }

        items.add(item);
        return true;
    }

    /**
     * Registers a new library member.
     *
     * @param member member to register
     * @return true if successfully registered
     */
    public boolean registerMember(Member member) {

        if (member == null) {
            return false;
        }

        if (findMemberByID(member.getMemberID()) != null) {
            return false;
        }

        members.add(member);
        return true;
    }

    /**
     * Records a new loan.
     *
     * @param loan loan to record
     */
    public void recordLoan(Loan loan) {

        if (loan == null) {
            throw new IllegalArgumentException(
                    "Loan cannot be null.");
        }

        if (findItemByID(loan.getItem().getItemID()) == null
                || findMemberByID(loan.getMember().getMemberID()) == null) {

            throw new IllegalArgumentException(
                    "Item or member does not exist.");
        }

        if (findActiveLoanByItemID(
                loan.getItem().getItemID()) != null) {

            throw new IllegalArgumentException(
                    "Item already has an active loan.");
        }

        loans.add(loan);

        loan.getItem().setAvailabilityStatus("ON_LOAN");
    }

    /**
     * Finds an item using its ID.
     *
     * @param itemID item identifier
     * @return item if found, otherwise null
     */
    public LibraryItem findItemByID(String itemID) {

        if (itemID == null) {
            return null;
        }

        for (LibraryItem item : items) {

            if (item.getItemID().equalsIgnoreCase(itemID.trim())) {
                return item;
            }
        }

        return null;
    }

    /**
     * Finds a member using their ID.
     *
     * @param memberID member identifier
     * @return member if found, otherwise null
     */
    public Member findMemberByID(String memberID) {

        if (memberID == null) {
            return null;
        }

        for (Member member : members) {

            if (member.getMemberID().equalsIgnoreCase(memberID.trim())) {
                return member;
            }
        }

        return null;
    }

    /**
     * Finds an active loan using an item ID.
     *
     * @param itemID item identifier
     * @return active loan if found, otherwise null
     */
    public Loan findActiveLoanByItemID(String itemID) {

        if (itemID == null) {
            return null;
        }

        for (Loan loan : loans) {

            if (loan.getItem().getItemID().equalsIgnoreCase(itemID.trim())
                    && loan.getReturnDate() == null) {

                return loan;
            }
        }

        return null;
    }

    /**
     * Counts the active loans belonging to a member.
     *
     * @param member member to check
     * @return number of active loans
     */
    public int countActiveLoans(Member member) {

        if (member == null) {
            return 0;
        }

        int count = 0;

        for (Loan loan : loans) {

            if (loan.getMember().getMemberID()
                    .equalsIgnoreCase(member.getMemberID())
                    && loan.getReturnDate() == null) {

                count++;
            }
        }

        return count;
    }

    /**
     * Returns all library items.
     *
     * @return collection of library items
     */
    public ArrayList<LibraryItem> getItems() {
        return items;
    }

    /**
     * Returns all registered members.
     *
     * @return collection of members
     */
    public ArrayList<Member> getMembers() {
        return members;
    }

    /**
     * Returns all loan records.
     *
     * @return collection of loans
     */
    public ArrayList<Loan> getLoans() {
        return loans;
    }

    /**
     * Counts items currently on loan.
     *
     * @return number of items on loan
     */
    public int getItemsOnLoanCount() {

        int count = 0;

        for (LibraryItem item : items) {

            if (item.getAvailabilityStatus().equals("ON_LOAN")) {
                count++;
            }
        }

        return count;
    }

    /**
     * Calculates the total outstanding fees owed
     * by all registered members.
     *
     * @return total outstanding fees
     */
    public double getTotalOutstandingFees() {

        double total = 0.0;

        for (Member member : members) {
            total += member.getOutstandingFees();
        }

        return total;
    }
}