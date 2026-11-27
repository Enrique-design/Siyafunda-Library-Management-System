/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package za.siyafunda.lms;
import java.time.LocalDate;
/**
 *
 * @author enriq
 */
public abstract class LibraryItem {
    // Common attributes shared by all library items
private String itemID;
private String title;
private int year;
private String availabilityStatus;

 /**
     * Default constructor.
     */
    public LibraryItem() {
        this("UNASSIGNED", "Untitled", LocalDate.now().getYear());
    }

    /**
     * Constructor with parameters.
     *
     * @param itemID unique item identifier
     * @param title item title
     * @param year publication or release year
     */
    public LibraryItem(String itemID, String title, int year) {
        setItemID(itemID);
        setTitle(title);
        setYear(year);
        setAvailabilityStatus("AVAILABLE");
    }

    // Getter and setter for itemID
    public String getItemID() {
        return itemID;
    }

    public void setItemID(String itemID) {
        if (itemID == null || itemID.trim().isEmpty()) {
            throw new IllegalArgumentException("Item ID cannot be empty.");
        }
        this.itemID = itemID.trim();
    }

    // Getter and setter for title
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be empty.");
        }
        this.title = title.trim();
    }

    // Getter and setter for year
    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        int currentYear = LocalDate.now().getYear();

        if (year < 1900 || year > currentYear) {
            throw new IllegalArgumentException("Invalid publication year.");
        }
        this.year = year;
    }

    // Getter and setter for availability status
    public String getAvailabilityStatus() {
        return availabilityStatus;
    }

    public void setAvailabilityStatus(String availabilityStatus) {
        if (availabilityStatus == null) {
            throw new IllegalArgumentException("Status cannot be empty.");
        }

        String status = availabilityStatus.trim().toUpperCase();

        if (!status.equals("AVAILABLE")
                && !status.equals("ON_LOAN")
                && !status.equals("RESERVED")) {
            throw new IllegalArgumentException("Invalid availability status.");
        }

        this.availabilityStatus = status;
    }

    /**
     * Returns the loan period.
     *
     * @return loan period in days
     */
    public abstract int getLoanPeriod();

    /**
     * Calculates the late fee.
     *
     * @param daysLate number of days late
     * @return calculated late fee
     */
    public abstract double calculateLateFee(int daysLate);

    /**
     * Returns the item's information.
     *
     * @return item details
     */
    @Override
    public String toString() {
        return "Item ID: " + itemID
                + "\nTitle: " + title
                + "\nYear: " + year
                + "\nAvailability Status: " + availabilityStatus;
    }
}