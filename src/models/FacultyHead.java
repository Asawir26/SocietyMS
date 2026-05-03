package models;

/**
 * FacultyHead – extends User.
 * UC02: Faculty Head Registration
 * UC05: Approve/Reject Membership Request
 * UC09: Conduct Interviews
 * UC12: Send Announcements
 * UC15: Add Event Details
 */
public class FacultyHead extends User {
    private String facultyId;
    private String designation;
    private int managedSocietyId; // which society this faculty heads

    public FacultyHead(int userId, String name, String email,
                       String password, String facultyId, String designation) {
        super(userId, name, email, password, "FACULTY");
        this.facultyId = facultyId;
        this.designation = designation;
        this.managedSocietyId = -1; // not assigned yet
    }

    @Override
    public String getDashboardTitle() {
        return "Faculty Head Dashboard – " + getName();
    }

    public String getFacultyId()         { return facultyId; }
    public String getDesignation()       { return designation; }
    public int getManagedSocietyId()     { return managedSocietyId; }

    public void setFacultyId(String id)        { this.facultyId = id; }
    public void setDesignation(String d)       { this.designation = d; }
    public void setManagedSocietyId(int id)    { this.managedSocietyId = id; }
}
