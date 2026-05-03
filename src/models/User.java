package models;

/**
 * Abstract base class for all users in the Society Management System.
 * Follows OOP principle of Abstraction and Inheritance.
 */
public abstract class User {
    private int userId;
    private String name;
    private String email;
    private String password;
    private String role; // "STUDENT", "FACULTY", "DIRECTOR"

    public User(int userId, String name, String email, String password, String role) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.password = password;
        this.role = role;
    }

    // Abstract method – every user type must implement this (Polymorphism)
    public abstract String getDashboardTitle();

    // Getters
    public int getUserId()     { return userId; }
    public String getName()    { return name; }
    public String getEmail()   { return email; }
    public String getPassword(){ return password; }
    public String getRole()    { return role; }

    // Setters
    public void setName(String name)       { this.name = name; }
    public void setEmail(String email)     { this.email = email; }
    public void setPassword(String pass)   { this.password = pass; }

    @Override
    public String toString() {
        return "User[id=" + userId + ", name=" + name + ", role=" + role + "]";
    }
}
