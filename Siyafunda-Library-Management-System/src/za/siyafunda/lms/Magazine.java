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
 * Represents a magazine in the library.
 */
public class Magazine extends LibraryItem {

    // Magazine-specific attributes
    private int issueNumber;
    private String publicationMonth;

    // Constants
    private static final int LOAN_PERIOD = 7;
    private static final double LATE_FEE_RATE = 1.00;
    private static final double MAX_LATE_FEE = 100.00;

    /**
     * Constructor for creating a magazine.
     */
    public Magazine(String itemID, String title, int year,
            int issueNumber, String publicationMonth) {

        super(itemID, title, year);

        setIssueNumber(issueNumber);
        setPublicationMonth(publicationMonth);
    }

    // Getter and setter for issue number
    public int getIssueNumber() {
        return issueNumber;
    }

    public void setIssueNumber(int issueNumber) {
        if (issueNumber <= 0) {
            throw new IllegalArgumentException(
                    "Issue number must be positive.");
        }

        this.issueNumber = issueNumber;
    }

    // Getter and setter for publication month
    public String getPublicationMonth() {
        return publicationMonth;
    }

    public void setPublicationMonth(String publicationMonth) {
        if (publicationMonth == null
                || publicationMonth.trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Publication month cannot be empty.");
        }

        this.publicationMonth = publicationMonth.trim();
    }

    // Returns magazine loan period
    @Override
    public int getLoanPeriod() {
        return LOAN_PERIOD;
    }

    // Calculates magazine late fee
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

    // Displays magazine information
    @Override
    public String toString() {
        return super.toString()
                + "\nIssue Number: " + issueNumber
                + "\nPublication Month: " + publicationMonth;
    }
}
