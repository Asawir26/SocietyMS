package models;

/**
 * Student – extends User.
 * UC01: Register in System
 * UC03: View Recruiting Societies
 * UC04: Apply to Join Society
 * UC07: View Events
 * UC11: Register for Event
 */
public class Student extends User {
    private String studentId;
    private String department;

    public Student(int userId, String name, String email,
                   String password, String studentId, String department) {
        super(userId, name, email, password, "STUDENT");
        this.studentId = studentId;
        this.department = department;
    }

    @Override
    public String getDashboardTitle() {
        return "Student Dashboard – " + getName();
    }

    public String getStudentId()   { return studentId; }
    public String getDepartment()  { return department; }

    public void setStudentId(String id)      { this.studentId = id; }
    public void setDepartment(String dept)   { this.department = dept; }
}
