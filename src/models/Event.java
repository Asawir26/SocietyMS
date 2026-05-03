package models;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Event – represents a society event.
 * UC07: View Events
 * UC11: Register for Event
 * UC15: Add Event Details
 */
public class Event {
    private int eventId;
    private String title;
    private String description;
    private LocalDateTime dateTime;
    private String venue;
    private int societyId;
    private int capacity;
    private List<Integer> registeredStudentIds; // student IDs who registered

    public Event(int eventId, String title, String description,
                 LocalDateTime dateTime, String venue, int societyId, int capacity) {
        this.eventId = eventId;
        this.title = title;
        this.description = description;
        this.dateTime = dateTime;
        this.venue = venue;
        this.societyId = societyId;
        this.capacity = capacity;
        this.registeredStudentIds = new ArrayList<>();
    }

    // Business logic – UC11 precondition check
    public boolean isFull() {
        return registeredStudentIds.size() >= capacity;
    }

    public boolean isStudentRegistered(int studentId) {
        return registeredStudentIds.contains(studentId);
    }

    public void registerStudent(int studentId) {
        if (!isFull() && !isStudentRegistered(studentId)) {
            registeredStudentIds.add(studentId);
        }
    }

    // Getters
    public int getEventId()                     { return eventId; }
    public String getTitle()                    { return title; }
    public String getDescription()              { return description; }
    public LocalDateTime getDateTime()          { return dateTime; }
    public String getVenue()                    { return venue; }
    public int getSocietyId()                   { return societyId; }
    public int getCapacity()                    { return capacity; }
    public List<Integer> getRegisteredStudentIds() { return registeredStudentIds; }
    public int getRegisteredCount()             { return registeredStudentIds.size(); }

    // Setters
    public void setTitle(String title)          { this.title = title; }
    public void setDescription(String desc)     { this.description = desc; }
    public void setDateTime(LocalDateTime dt)   { this.dateTime = dt; }
    public void setVenue(String venue)          { this.venue = venue; }
    public void setCapacity(int capacity)       { this.capacity = capacity; }

    @Override
    public String toString() { return title + " @ " + venue; }
}
