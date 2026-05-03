package models;

/**
 * Society – core entity of the system.
 * UC03: View Recruiting Societies
 * UC04: Apply to Join Society
 */
public class Society {
    private int societyId;
    private String name;
    private String description;
    private boolean isRecruiting;
    private int headFacultyId;

    public Society(int societyId, String name, String description,
                   boolean isRecruiting, int headFacultyId) {
        this.societyId = societyId;
        this.name = name;
        this.description = description;
        this.isRecruiting = isRecruiting;
        this.headFacultyId = headFacultyId;
    }

    // Getters
    public int getSocietyId()        { return societyId; }
    public String getName()          { return name; }
    public String getDescription()   { return description; }
    public boolean isRecruiting()    { return isRecruiting; }
    public int getHeadFacultyId()    { return headFacultyId; }

    // Setters
    public void setName(String name)             { this.name = name; }
    public void setDescription(String desc)      { this.description = desc; }
    public void setRecruiting(boolean recruiting){ this.isRecruiting = recruiting; }
    public void setHeadFacultyId(int id)         { this.headFacultyId = id; }

    @Override
    public String toString() { return name; }
}
