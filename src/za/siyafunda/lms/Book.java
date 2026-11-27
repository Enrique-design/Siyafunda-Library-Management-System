/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package za.siyafunda.lms;

/**
 *
 * @author enriq
 */
/**
 * Represents a book in the library.
 */
public class Book extends LibraryItem implements Reservable {

    // Book-specific attributes
    private String author;
    private String isbn;
    private int numberOfPages;
    private Member reservedMember;

    // Constants
    private static final int LOAN_PERIOD = 14;
    private static final double LATE_FEE_RATE = 2.50;
    private static final double MAX_LATE_FEE = 100.00;

    /**
     * Constructor for creating a book.
     */
    public Book(String itemID, String title, int year,
            String author, String isbn, int numberOfPages) {

        super(itemID, title, year);

        setAuthor(author);
        setIsbn(isbn);
        setNumberOfPages(numberOfPages);

        reservedMember = null;
    }

    // Getters and setters
    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        if (author == null || author.trim().isEmpty()) {
            throw new IllegalArgumentException("Author cannot be empty.");
        }
        this.author = author.trim();
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        if (isbn == null || isbn.trim().isEmpty()) {
            throw new IllegalArgumentException("ISBN cannot be empty.");
        }
        this.isbn = isbn.trim();
    }

    public int getNumberOfPages() {
        return numberOfPages;
    }

    public void setNumberOfPages(int numberOfPages) {
        if (numberOfPages <= 0) {
            throw new IllegalArgumentException(
                    "Number of pages must be positive.");
        }
        this.numberOfPages = numberOfPages;
    }

    public Member getReservedMember() {
        return reservedMember;
    }

    // Returns the book loan period
    @Override
    public int getLoanPeriod() {
        return LOAN_PERIOD;
    }

    // Calculates the book late fee
    @Override
    public double calculateLateFee(int daysLate) {
        if (daysLate <= 0) {
            return 0.0;
        }

        double fee = daysLate * LATE_FEE_RATE;

        if (fee > MAX_LATE_FEE) {
            fee = MAX_LATE_FEE;
        }

        return fee;
    }

    // Reserves the book for a member
    @Override
    public boolean reserve(Member member) {
        if (member == null
                || !getAvailabilityStatus().equals("ON_LOAN")
                || reservedMember != null) {
            return false;
        }

        reservedMember = member;
        return true;
    }

    // Cancels the reservation
    @Override
    public void cancelReservation() {
        reservedMember = null;
    }

    // Checks whether the book is reserved
    @Override
    public boolean isReserved() {
        return reservedMember != null;
    }

    // Displays book information
    @Override
    public String toString() {
        return super.toString()
                + "\nAuthor: " + author
                + "\nISBN: " + isbn
                + "\nNumber of Pages: " + numberOfPages;
    }
}
