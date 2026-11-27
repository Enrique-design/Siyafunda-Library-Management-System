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
 * Represents a DVD in the library.
 */
public class DVD extends LibraryItem implements Reservable {

    // DVD-specific attributes
    private String director;
    private int runningTime;
    private int ageRestriction;
    private Member reservedMember;

    // Constants
    private static final int LOAN_PERIOD = 7;
    private static final double LATE_FEE_RATE = 5.00;
    private static final double MAX_LATE_FEE = 100.00;

    /**
     * Constructor for creating a DVD.
     */
    public DVD(String itemID, String title, int year,
            String director, int runningTime, int ageRestriction) {

        super(itemID, title, year);

        setDirector(director);
        setRunningTime(runningTime);
        setAgeRestriction(ageRestriction);

        reservedMember = null;
    }

    // Getter and setter for director
    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        if (director == null || director.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Director cannot be empty.");
        }

        this.director = director.trim();
    }

    // Getter and setter for running time
    public int getRunningTime() {
        return runningTime;
    }

    public void setRunningTime(int runningTime) {
        if (runningTime <= 0) {
            throw new IllegalArgumentException(
                    "Running time must be positive.");
        }

        this.runningTime = runningTime;
    }

    // Getter and setter for age restriction
    public int getAgeRestriction() {
        return ageRestriction;
    }

    public void setAgeRestriction(int ageRestriction) {
        if (ageRestriction != 0
                && ageRestriction != 13
                && ageRestriction != 16
                && ageRestriction != 18) {

            throw new IllegalArgumentException(
                    "Age restriction must be 0, 13, 16 or 18.");
        }

        this.ageRestriction = ageRestriction;
    }

    public Member getReservedMember() {
        return reservedMember;
    }

    // Returns DVD loan period
    @Override
    public int getLoanPeriod() {
        return LOAN_PERIOD;
    }

    // Calculates DVD late fee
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

    // Reserves DVD for a member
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

    // Cancels reservation
    @Override
    public void cancelReservation() {
        reservedMember = null;
    }

    // Checks whether DVD is reserved
    @Override
    public boolean isReserved() {
        return reservedMember != null;
    }

    // Displays DVD information
    @Override
    public String toString() {
        return super.toString()
                + "\nDirector: " + director
                + "\nRunning Time: " + runningTime + " minutes"
                + "\nAge Restriction: " + ageRestriction;
    }
}
