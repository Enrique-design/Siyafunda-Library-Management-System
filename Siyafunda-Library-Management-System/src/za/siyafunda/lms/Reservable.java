/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package za.siyafunda.lms;

/**
 *
 * @author enriq
 */
/**
 * Interface defining reservation operations
 * for reservable library items.
 */
public interface Reservable {

    /**
     * Reserves an item for a member.
     *
     * @param member member requesting the reservation
     * @return true if reservation is successful
     */
    boolean reserve(Member member);

    /**
     * Cancels an existing reservation.
     */
    void cancelReservation();

    /**
     * Checks whether an item is reserved.
     *
     * @return true if reserved
     */
    boolean isReserved();
}
