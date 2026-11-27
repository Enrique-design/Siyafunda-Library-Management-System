/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package za.siyafunda.lms;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 *
 * @author enriq
 */

/**
 * Represents a loan of a library item to a member.
 */
public class Loan {

    // Loan attributes
    private LibraryItem item;
    private Member member;
    private LocalDate borrowDate;
    private LocalDate dueDate;
    private LocalDate returnDate;

    /**
     * Constructor for creating a loan.
     *
     * @param item library item being borrowed
     * @param member member borrowing the item
     * @param borrowDate date the item is borrowed
     */
    public Loan(LibraryItem item, Member member, LocalDate borrowDate) {

        if (item == null || member == null || borrowDate == null) {
            throw new IllegalArgumentException(
                    "Loan information cannot be null.");
        }

        this.item = item;
        this.member = member;
        this.borrowDate = borrowDate;

        // Calculate due date using the item's loan period
        this.dueDate = borrowDate.plusDays(item.getLoanPeriod());

        // Item has not yet been returned
        this.returnDate = null;
    }

    // Returns the borrowed item
    public LibraryItem getItem() {
        return item;
    }

    // Returns the member
    public Member getMember() {
        return member;
    }

    // Returns the borrow date
    public LocalDate getBorrowDate() {
        return borrowDate;
    }

    // Returns the due date
    public LocalDate getDueDate() {
        return dueDate;
    }

    // Returns the return date
    public LocalDate getReturnDate() {
        return returnDate;
    }

    // Records the item's return date
    public void setReturnDate(LocalDate returnDate) {

        if (returnDate == null || returnDate.isBefore(borrowDate)) {
            throw new IllegalArgumentException(
                    "Invalid return date.");
        }

        if (this.returnDate != null) {
            throw new IllegalArgumentException(
                    "This item has already been returned.");
        }

        this.returnDate = returnDate;
    }

    /**
     * Checks whether a loan is overdue.
     *
     * @param today date used for checking
     * @return true if overdue and not returned
     */
    public boolean isOverdue(LocalDate today) {

        if (today == null) {
            throw new IllegalArgumentException("Date cannot be null.");
        }

        return returnDate == null && today.isAfter(dueDate);
    }

    /**
     * Calculates the number of days an item is late.
     *
     * @param date date used for calculation
     * @return number of days late
     */
    public int getDaysLate(LocalDate date) {

        if (date == null) {
            throw new IllegalArgumentException("Date cannot be null.");
        }

        if (!date.isAfter(dueDate)) {
            return 0;
        }

        return (int) ChronoUnit.DAYS.between(dueDate, date);
    }

    /**
     * Displays loan information.
     *
     * @return loan details
     */
    @Override
    public String toString() {
        return "Item: " + item.getTitle()
                + "\nMember: " + member.getFullName()
                + "\nBorrow Date: " + borrowDate
                + "\nDue Date: " + dueDate
                + "\nReturn Date: " + returnDate;
    }
}