package dao;

import models.*;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * DataStore – in-memory database (Singleton + DAO pattern).
 * Contains logic for ALL 20 use cases.
 * GUI only calls UC01-UC05, UC07, UC11, UC15.
 * UC06,UC08-UC14,UC16-UC20 are fully coded here but not wired to GUI.
 */
public class DataStore {

    // ── Singleton ──────────────────────────────────────────────────────────
    private static DataStore instance;
    public static DataStore getInstance() {
        if (instance == null) instance = new DataStore();
        return instance;
    }

    // ── Storage ────────────────────────────────────────────────────────────
    private Map<Integer, Student>           students           = new HashMap<>();
    private Map<Integer, FacultyHead>       facultyHeads       = new HashMap<>();
    private Map<Integer, Society>           societies          = new HashMap<>();
    private Map<Integer, MembershipRequest> membershipRequests = new HashMap<>();
    private Map<Integer, models.Event>      events             = new HashMap<>();

    // New collections for UC06–UC20
    private Map<Integer, Budget>            budgets            = new HashMap<>();
    private Map<Integer, HallBooking>       hallBookings       = new HashMap<>();
    private Map<Integer, Interview>         interviews         = new HashMap<>();
    private Map<Integer, EventFeedback>     feedbacks          = new HashMap<>();
    private Map<Integer, Announcement>      announcements      = new HashMap<>();
    private Map<Integer, SocietyMembership> memberships        = new HashMap<>();
    private Map<Integer, EventHistory>      eventHistories     = new HashMap<>();
    private Map<Integer, Speaker>           speakers           = new HashMap<>();
    private Map<Integer, S04Form>           s04Forms           = new HashMap<>();

    // Auto-increment counters
    private int nextUserId       = 1;
    private int nextSocietyId    = 1;
    private int nextRequestId    = 1;
    private int nextEventId      = 1;
    private int nextBudgetId     = 1;
    private int nextBookingId    = 1;
    private int nextInterviewId  = 1;
    private int nextFeedbackId   = 1;
    private int nextAnnouncId    = 1;
    private int nextMembershipId = 1;
    private int nextHistoryId    = 1;
    private int nextSpeakerId    = 1;
    private int nextFormId       = 1;

    // ── Seed data ──────────────────────────────────────────────────────────
    private DataStore() { seedData(); }

    private void seedData() {
        FacultyHead f1 = new FacultyHead(nextUserId++, "Dr. Ahmed",
                "ahmed@uni.edu", "pass123", "F001", "Professor");
        FacultyHead f2 = new FacultyHead(nextUserId++, "Prof. Sara",
                "sara@uni.edu",  "pass123", "F002", "Associate Professor");
        facultyHeads.put(f1.getUserId(), f1);
        facultyHeads.put(f2.getUserId(), f2);

        Society s1 = new Society(nextSocietyId++, "Coding Society",
                "Programming & hackathons", true, f1.getUserId());
        Society s2 = new Society(nextSocietyId++, "Drama Club",
                "Theater & performing arts", true, f2.getUserId());
        Society s3 = new Society(nextSocietyId++, "Debate Society",
                "Competitive debating", false, f1.getUserId());
        societies.put(s1.getSocietyId(), s1);
        societies.put(s2.getSocietyId(), s2);
        societies.put(s3.getSocietyId(), s3);

        f1.setManagedSocietyId(s1.getSocietyId());
        f2.setManagedSocietyId(s2.getSocietyId());

        Student st1 = new Student(nextUserId++, "Ali Khan",
                "ali@uni.edu", "pass123", "S001", "Computer Science");
        students.put(st1.getUserId(), st1);

        models.Event e1 = new models.Event(nextEventId++, "Annual Hackathon",
                "24-hour coding competition",
                LocalDateTime.now().plusDays(10), "Hall A", s1.getSocietyId(), 50);
        models.Event e2 = new models.Event(nextEventId++, "Spring Play",
                "Shakespeare's Hamlet",
                LocalDateTime.now().plusDays(20), "Auditorium", s2.getSocietyId(), 200);
        events.put(e1.getEventId(), e1);
        events.put(e2.getEventId(), e2);

        // Seed a budget for Coding Society (UC06)
        Budget b = new Budget(nextBudgetId++, s1.getSocietyId(), 50000.0);
        budgets.put(b.getBudgetId(), b);
    }

    // ══════════════════════════════════════════════════════════════════════
    // UC01 – Register Student
    // ══════════════════════════════════════════════════════════════════════
    public boolean registerStudent(String name, String email, String password,
                                   String studentId, String department) {
        for (Student s : students.values())
            if (s.getEmail().equalsIgnoreCase(email)) return false;
        Student s = new Student(nextUserId++, name, email, password, studentId, department);
        students.put(s.getUserId(), s);
        return true;
    }

    // ══════════════════════════════════════════════════════════════════════
    // UC02 – Register Faculty Head
    // ══════════════════════════════════════════════════════════════════════
    public boolean registerFaculty(String name, String email, String password,
                                   String facultyId, String designation) {
        for (FacultyHead f : facultyHeads.values())
            if (f.getEmail().equalsIgnoreCase(email)) return false;
        FacultyHead f = new FacultyHead(nextUserId++, name, email, password, facultyId, designation);
        facultyHeads.put(f.getUserId(), f);
        return true;
    }

    // ══════════════════════════════════════════════════════════════════════
    // Authentication (shared by UC01 & UC02)
    // ══════════════════════════════════════════════════════════════════════
    public User login(String email, String password) {
        for (Student s : students.values())
            if (s.getEmail().equalsIgnoreCase(email) && s.getPassword().equals(password))
                return s;
        for (FacultyHead f : facultyHeads.values())
            if (f.getEmail().equalsIgnoreCase(email) && f.getPassword().equals(password))
                return f;
        return null;
    }

    // ══════════════════════════════════════════════════════════════════════
    // UC03 – View Recruiting Societies
    // ══════════════════════════════════════════════════════════════════════
    public List<Society> getRecruitingSocieties() {
        return societies.values().stream()
                .filter(Society::isRecruiting)
                .collect(Collectors.toList());
    }

    public List<Society> getAllSocieties() {
        return new ArrayList<>(societies.values());
    }

    // ══════════════════════════════════════════════════════════════════════
    // UC04 – Apply to Join Society
    // ══════════════════════════════════════════════════════════════════════
    public String applyToSociety(int studentId, int societyId) {
        Student student = students.get(studentId);
        Society society = societies.get(societyId);
        if (student == null || society == null) return "Invalid student or society.";
        if (!society.isRecruiting()) return "This society is not currently recruiting.";

        for (MembershipRequest r : membershipRequests.values()) {
            if (r.getStudentId() == studentId && r.getSocietyId() == societyId) {
                if (r.getStatus() == MembershipRequest.Status.APPROVED)
                    return "You are already a member of this society.";
                if (r.getStatus() == MembershipRequest.Status.PENDING)
                    return "You already have a pending application.";
            }
        }
        MembershipRequest req = new MembershipRequest(
                nextRequestId++, studentId, societyId,
                student.getName(), society.getName());
        membershipRequests.put(req.getRequestId(), req);
        return "SUCCESS";
    }

    // ══════════════════════════════════════════════════════════════════════
    // UC05 – Approve / Reject Membership Request
    // ══════════════════════════════════════════════════════════════════════
    public List<MembershipRequest> getPendingRequestsForSociety(int societyId) {
        return membershipRequests.values().stream()
                .filter(r -> r.getSocietyId() == societyId
                          && r.getStatus() == MembershipRequest.Status.PENDING)
                .collect(Collectors.toList());
    }

    public boolean updateRequestStatus(int requestId, MembershipRequest.Status status) {
        MembershipRequest r = membershipRequests.get(requestId);
        if (r == null) return false;
        r.setStatus(status);

        // When approved, also create a SocietyMembership record (UC20)
        if (status == MembershipRequest.Status.APPROVED) {
            Society society = societies.get(r.getSocietyId());
            String societyName = (society != null) ? society.getName() : "Unknown";
            SocietyMembership m = new SocietyMembership(
                    nextMembershipId++, r.getStudentId(), r.getSocietyId(),
                    r.getStudentName(), societyName);
            memberships.put(m.getMembershipId(), m);
        }
        return true;
    }

    public List<MembershipRequest> getRequestsForStudent(int studentId) {
        return membershipRequests.values().stream()
                .filter(r -> r.getStudentId() == studentId)
                .collect(Collectors.toList());
    }

    // ══════════════════════════════════════════════════════════════════════
    // UC06 – Track Budget
    // ══════════════════════════════════════════════════════════════════════
    public boolean allocateBudget(int societyId, double amount) {
        if (amount <= 0) return false;
        Budget b = new Budget(nextBudgetId++, societyId, amount);
        budgets.put(b.getBudgetId(), b);
        return true;
    }

    public String recordExpenditure(int societyId, double amount) {
        Budget b = getBudgetBySociety(societyId);
        if (b == null) return "No budget allocated for this society.";
        if (!b.canSpend(amount)) return "Budget limit exceeded. Remaining: " + b.getRemainingBudget();
        b.addExpenditure(amount);
        return "SUCCESS";
    }

    public Budget getBudgetBySociety(int societyId) {
        return budgets.values().stream()
                .filter(b -> b.getSocietyId() == societyId)
                .findFirst().orElse(null);
    }

    // ══════════════════════════════════════════════════════════════════════
    // UC07 – View Events
    // ══════════════════════════════════════════════════════════════════════
    public List<models.Event> getAllEvents() {
        return new ArrayList<>(events.values());
    }

    public List<models.Event> getUpcomingEvents() {
        return events.values().stream()
                .filter(e -> e.getDateTime().isAfter(LocalDateTime.now()))
                .collect(Collectors.toList());
    }

    // ══════════════════════════════════════════════════════════════════════
    // UC08 – Check Hall Availability
    // ══════════════════════════════════════════════════════════════════════
    public boolean isHallAvailable(HallBooking.Hall hall,
                                   LocalDateTime start, LocalDateTime end) {
        for (HallBooking b : hallBookings.values()) {
            if (b.getHall() == hall && b.overlapsWith(start, end)) return false;
        }
        return true;
    }

    public String bookHall(HallBooking.Hall hall, LocalDateTime start,
                           LocalDateTime end, int societyId, String bookedBy) {
        if (!isHallAvailable(hall, start, end))
            return "Hall " + hall + " is not available for the requested time slot.";
        HallBooking booking = new HallBooking(nextBookingId++, hall, start, end, societyId, bookedBy);
        hallBookings.put(booking.getBookingId(), booking);
        return "SUCCESS";
    }

    public List<HallBooking> getHallSchedule(HallBooking.Hall hall) {
        return hallBookings.values().stream()
                .filter(b -> b.getHall() == hall)
                .collect(Collectors.toList());
    }

    // ══════════════════════════════════════════════════════════════════════
    // UC09 – Conduct Interviews
    // ══════════════════════════════════════════════════════════════════════
    public boolean scheduleInterview(int requestId, int studentId,
                                     int societyId, LocalDateTime scheduledTime) {
        Interview iv = new Interview(nextInterviewId++, requestId,
                studentId, societyId, scheduledTime);
        interviews.put(iv.getInterviewId(), iv);
        return true;
    }

    public boolean recordInterviewOutcome(int interviewId,
                                          Interview.Outcome outcome, String notes) {
        Interview iv = interviews.get(interviewId);
        if (iv == null) return false;
        iv.recordOutcome(outcome, notes);
        return true;
    }

    public boolean rescheduleInterview(int interviewId, LocalDateTime newTime) {
        Interview iv = interviews.get(interviewId);
        if (iv == null) return false;
        iv.reschedule(newTime);
        return true;
    }

    public List<Interview> getInterviewsForSociety(int societyId) {
        return interviews.values().stream()
                .filter(iv -> iv.getSocietyId() == societyId)
                .collect(Collectors.toList());
    }

    // ══════════════════════════════════════════════════════════════════════
    // UC10 – Submit Event Feedback
    // ══════════════════════════════════════════════════════════════════════
    public String submitFeedback(int studentId, int eventId, int rating, String comments) {
        models.Event event = events.get(eventId);
        if (event == null) return "Event not found.";

        // Precondition: student must have registered for the event
        if (!event.isStudentRegistered(studentId))
            return "You did not attend this event. Feedback rejected.";

        // Duplicate feedback check
        for (EventFeedback f : feedbacks.values())
            if (f.getStudentId() == studentId && f.getEventId() == eventId)
                return "You have already submitted feedback for this event.";

        EventFeedback fb = new EventFeedback(nextFeedbackId++, eventId,
                studentId, rating, comments);
        feedbacks.put(fb.getFeedbackId(), fb);
        return "SUCCESS";
    }

    public List<EventFeedback> getFeedbackForEvent(int eventId) {
        return feedbacks.values().stream()
                .filter(f -> f.getEventId() == eventId)
                .collect(Collectors.toList());
    }

    // ══════════════════════════════════════════════════════════════════════
    // UC11 – Register for Event
    // ══════════════════════════════════════════════════════════════════════
    public String registerForEvent(int studentId, int eventId) {
        models.Event event = events.get(eventId);
        if (event == null) return "Event not found.";
        if (event.isFull()) return "Event is full. Registration rejected.";
        if (event.isStudentRegistered(studentId)) return "Already registered for this event.";
        event.registerStudent(studentId);
        return "SUCCESS";
    }

    // ══════════════════════════════════════════════════════════════════════
    // UC12 – Send Announcements
    // ══════════════════════════════════════════════════════════════════════
    public String sendAnnouncement(int societyId, String subject,
                                   String body, int eventId) {
        if (subject == null || subject.isBlank()) return "Subject cannot be empty.";
        if (body == null || body.isBlank()) return "Body cannot be empty.";

        Announcement a = new Announcement(nextAnnouncId++, societyId, subject, body);

        // Add all society member emails as recipients
        for (SocietyMembership m : memberships.values()) {
            if (m.getSocietyId() == societyId && m.isActive()) {
                Student st = students.get(m.getStudentId());
                if (st != null) a.addRecipient(st.getEmail());
            }
        }

        // UC12 special requirement: check 1-week-prior rule
        models.Event event = events.get(eventId);
        if (event != null && !a.isOnTime(event.getDateTime()))
            return "Warning: Announcement must be sent at least 1 week before the event.";

        announcements.put(a.getAnnouncementId(), a);
        return "SUCCESS";
    }

    public List<Announcement> getAnnouncementsForSociety(int societyId) {
        return announcements.values().stream()
                .filter(a -> a.getSocietyId() == societyId)
                .collect(Collectors.toList());
    }

    // ══════════════════════════════════════════════════════════════════════
    // UC13 – Leave Society
    // ══════════════════════════════════════════════════════════════════════
    public String leaveSociety(int studentId, int societyId) {
        SocietyMembership m = memberships.values().stream()
                .filter(mb -> mb.getStudentId() == studentId
                           && mb.getSocietyId() == societyId
                           && mb.isActive())
                .findFirst().orElse(null);

        if (m == null) return "You are not an active member of this society.";
        boolean left = m.leaveSociety();
        return left ? "SUCCESS" : "Failed to leave society.";
    }

    // ══════════════════════════════════════════════════════════════════════
    // UC14 – Maintain Event History
    // ══════════════════════════════════════════════════════════════════════
    public boolean archiveEventToHistory(int eventId, int totalAttended, String summary) {
        models.Event event = events.get(eventId);
        if (event == null) return false;

        // Only archive past events
        if (event.getDateTime().isAfter(LocalDateTime.now())) return false;

        EventHistory h = new EventHistory(nextHistoryId++, eventId,
                event.getTitle(), event.getVenue(), event.getSocietyId(),
                event.getDateTime(), event.getRegisteredCount());
        h.setTotalAttended(totalAttended);
        h.setSummary(summary);
        eventHistories.put(h.getHistoryId(), h);
        return true;
    }

    public List<EventHistory> getAllEventHistory() {
        return new ArrayList<>(eventHistories.values());
    }

    public List<EventHistory> getEventHistoryBySociety(int societyId) {
        return eventHistories.values().stream()
                .filter(h -> h.getSocietyId() == societyId)
                .collect(Collectors.toList());
    }

    // ══════════════════════════════════════════════════════════════════════
    // UC15 – Add Event Details
    // ══════════════════════════════════════════════════════════════════════
    public boolean addEvent(String title, String description, LocalDateTime dateTime,
                            String venue, int societyId, int capacity) {
        if (title == null || title.isBlank()) return false;
        models.Event e = new models.Event(nextEventId++, title, description,
                dateTime, venue, societyId, capacity);
        events.put(e.getEventId(), e);
        return true;
    }

    // ══════════════════════════════════════════════════════════════════════
    // UC16 – Add Speaker Information
    // ══════════════════════════════════════════════════════════════════════
    public String addSpeaker(int eventId, String name, String designation,
                             String organization, String topic, String email) {
        if (events.get(eventId) == null) return "Event not found.";
        if (name == null || name.isBlank()) return "Speaker name is required.";

        Speaker sp = new Speaker(nextSpeakerId++, eventId, name,
                designation, organization, topic, email);
        speakers.put(sp.getSpeakerId(), sp);
        return "SUCCESS";
    }

    public List<Speaker> getSpeakersForEvent(int eventId) {
        return speakers.values().stream()
                .filter(sp -> sp.getEventId() == eventId)
                .collect(Collectors.toList());
    }

    // ══════════════════════════════════════════════════════════════════════
    // UC17 – Submit S04 Form  /  UC18 – Fill Form Details
    // ══════════════════════════════════════════════════════════════════════
    public int createS04Form(int eventId, int submittedByUserId) {
        S04Form form = new S04Form(nextFormId++, eventId, submittedByUserId);
        s04Forms.put(form.getFormId(), form);
        return form.getFormId(); // return id so caller can then fillDetails()
    }

    public String fillS04FormDetails(int formId, LocalDateTime eventDateTime,
                                     String venue, String guestInfo, String notes) {
        S04Form form = s04Forms.get(formId);
        if (form == null) return "Form not found.";
        boolean ok = form.fillDetails(eventDateTime, venue, guestInfo, notes);
        return ok ? "SUCCESS" : "Date/time and venue are required.";
    }

    public String submitS04Form(int formId) {
        S04Form form = s04Forms.get(formId);
        if (form == null) return "Form not found.";
        boolean ok = form.submit();
        return ok ? "SUCCESS" : "Please fill all required details before submitting.";
    }

    // ══════════════════════════════════════════════════════════════════════
    // UC19 – Approve / Reject Event Form (Director)
    // ══════════════════════════════════════════════════════════════════════
    public List<S04Form> getSubmittedForms() {
        return s04Forms.values().stream()
                .filter(f -> f.getStatus() == S04Form.FormStatus.SUBMITTED)
                .collect(Collectors.toList());
    }

    public boolean approveS04Form(int formId, String remarks) {
        S04Form form = s04Forms.get(formId);
        if (form == null) return false;
        form.approve(remarks);
        return true;
    }

    public boolean rejectS04Form(int formId, String remarks) {
        S04Form form = s04Forms.get(formId);
        if (form == null) return false;
        form.reject(remarks);
        return true;
    }

    // ══════════════════════════════════════════════════════════════════════
    // UC20 – Maintain Member Records
    // ══════════════════════════════════════════════════════════════════════
    public List<SocietyMembership> getAllMemberships() {
        return new ArrayList<>(memberships.values());
    }

    public List<SocietyMembership> getActiveMembershipsForSociety(int societyId) {
        return memberships.values().stream()
                .filter(m -> m.getSocietyId() == societyId && m.isActive())
                .collect(Collectors.toList());
    }

    public List<SocietyMembership> getMembershipsForStudent(int studentId) {
        return memberships.values().stream()
                .filter(m -> m.getStudentId() == studentId)
                .collect(Collectors.toList());
    }

    // ── General helpers ────────────────────────────────────────────────────
    public Society    getSocietyById(int id)  { return societies.get(id); }
    public Student    getStudentById(int id)  { return students.get(id); }
    public FacultyHead getFacultyById(int id) { return facultyHeads.get(id); }
    public models.Event getEventById(int id)  { return events.get(id); }
    public S04Form    getFormById(int id)     { return s04Forms.get(id); }
}
