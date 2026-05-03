package models;

/**
 * Speaker – UC16: Add Speaker Information
 * Society heads add details about event speakers.
 */
public class Speaker {
    private int speakerId;
    private int eventId;
    private String name;
    private String designation;
    private String organization;
    private String topic;
    private String contactEmail;

    public Speaker(int speakerId, int eventId, String name,
                   String designation, String organization,
                   String topic, String contactEmail) {
        this.speakerId    = speakerId;
        this.eventId      = eventId;
        this.name         = name;
        this.designation  = designation;
        this.organization = organization;
        this.topic        = topic;
        this.contactEmail = contactEmail;
    }

    public int getSpeakerId()        { return speakerId; }
    public int getEventId()          { return eventId; }
    public String getName()          { return name; }
    public String getDesignation()   { return designation; }
    public String getOrganization()  { return organization; }
    public String getTopic()         { return topic; }
    public String getContactEmail()  { return contactEmail; }

    public void setName(String n)         { this.name = n; }
    public void setDesignation(String d)  { this.designation = d; }
    public void setOrganization(String o) { this.organization = o; }
    public void setTopic(String t)        { this.topic = t; }
    public void setContactEmail(String e) { this.contactEmail = e; }

    @Override
    public String toString() {
        return "Speaker[name=" + name + ", topic=" + topic + ", event=" + eventId + "]";
    }
}
