package models;

/**
 * Director – UC19: Approve/Reject Event Form
 * The Director reviews submitted S04 forms and approves or rejects them.
 * Extends User so they can log in through the same login system.
 */
public class Director extends User {
    private String officeRoom;

    public Director(int userId, String name, String email,
                    String password, String officeRoom) {
        super(userId, name, email, password, "DIRECTOR");
        this.officeRoom = officeRoom;
    }

    @Override
    public String getDashboardTitle() {
        return "Director Dashboard – " + getName();
    }

    // Getters
    public String getOfficeRoom() { return officeRoom; }

    // Setters
    public void setOfficeRoom(String r) { this.officeRoom = r; }
}
