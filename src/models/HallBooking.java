package models;

import java.time.LocalDateTime;

/**
 * HallBooking – UC08: Check Hall Availability
 * Tracks bookings for Hall A and other venues.
 */
public class HallBooking {
    public enum Hall { HALL_A, HALL_B, AUDITORIUM, SEMINAR_ROOM }

    private int bookingId;
    private Hall hall;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private int societyId;
    private String bookedBy; // name of person who booked

    public HallBooking(int bookingId, Hall hall, LocalDateTime startTime,
                       LocalDateTime endTime, int societyId, String bookedBy) {
        this.bookingId  = bookingId;
        this.hall       = hall;
        this.startTime  = startTime;
        this.endTime    = endTime;
        this.societyId  = societyId;
        this.bookedBy   = bookedBy;
    }

    /**
     * UC08: Check if this booking overlaps with a requested time slot.
     * Used by DataStore.isHallAvailable() to scan all bookings.
     */
    public boolean overlapsWith(LocalDateTime reqStart, LocalDateTime reqEnd) {
        return !(reqEnd.isBefore(startTime) || reqStart.isAfter(endTime));
    }

    // Getters
    public int getBookingId()          { return bookingId; }
    public Hall getHall()              { return hall; }
    public LocalDateTime getStartTime(){ return startTime; }
    public LocalDateTime getEndTime()  { return endTime; }
    public int getSocietyId()          { return societyId; }
    public String getBookedBy()        { return bookedBy; }

    @Override
    public String toString() {
        return "HallBooking[hall=" + hall + ", from=" + startTime + ", to=" + endTime + "]";
    }
}
