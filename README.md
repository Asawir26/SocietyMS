# Society Management System (SocietyMS)

A desktop Java application built as an **SDA (Software Design and Architecture)** project. It manages university student societies through a Swing-based GUI, implementing 20 use cases across student, faculty, and director roles.

---

## Project Structure

```
SocietyMS/
├── src/
│   ├── Main.java                  # Application entry point
│   ├── models/                    # Domain model classes
│   │   ├── User.java
│   │   ├── Student.java
│   │   ├── FacultyHead.java
│   │   ├── Director.java
│   │   ├── Society.java
│   │   ├── Membership.java
│   │   ├── MembershipRequest.java
│   │   ├── SocietyMembership.java
│   │   ├── Event.java
│   │   ├── EventHistory.java
│   │   ├── EventFeedback.java
│   │   ├── Budget.java
│   │   ├── HallBooking.java
│   │   ├── Interview.java
│   │   ├── Announcement.java
│   │   ├── Speaker.java
│   │   └── S04Form.java
│   ├── dao/
│   │   └── DataStore.java         # In-memory database (Singleton + DAO)
│   ├── gui/
│   │   ├── LoginWindow.java       # Login & registration screen
│   │   ├── StudentDashboard.java  # Student portal
│   │   └── FacultyDashboard.java  # Faculty head portal
│   └── utils/
│       └── UITheme.java           # Centralized colors, fonts & UI helpers
```

---

## Design Patterns Used

This project was built with SDA principles in mind:

- **Singleton** — `DataStore` has a single global instance (`DataStore.getInstance()`)
- **DAO (Data Access Object)** — All data operations are centralized in `DataStore.java`, keeping the GUI layer separate from data logic
- **MVC-inspired separation** — Models, data access, and GUI are in separate packages
- **Factory-style UI** — `UITheme` acts as a centralized factory for styled Swing components

---

## Use Cases Implemented

All 20 use cases are coded in `DataStore.java`. The GUI currently wires up the following:

| Use Case | Description | Available In GUI |
|----------|-------------|-----------------|
| UC01 | Register Student | ✅ |
| UC02 | Register Faculty Head | ✅ |
| UC03 | View Recruiting Societies | ✅ |
| UC04 | Apply to Join Society | ✅ |
| UC05 | Approve / Reject Membership Request | ✅ |
| UC06 | Track Budget | ⬜ Backend only |
| UC07 | View Events | ✅ |
| UC08 | Check Hall Availability | ⬜ Backend only |
| UC09 | Conduct Interviews | ⬜ Backend only |
| UC10 | Submit Event Feedback | ⬜ Backend only |
| UC11 | Register for Event | ✅ |
| UC12 | Send Announcements | ⬜ Backend only |
| UC13 | Leave Society | ⬜ Backend only |
| UC14 | Maintain Event History | ⬜ Backend only |
| UC15 | Add Event Details | ✅ |
| UC16 | Add Speaker Information | ⬜ Backend only |
| UC17 | Submit S04 Form | ⬜ Backend only |
| UC18 | Fill Form Details | ⬜ Backend only |
| UC19 | Approve / Reject Event Form (Director) | ⬜ Backend only |
| UC20 | Maintain Member Records | ⬜ Backend only |

---

## GUI Overview

The application has a dark navy theme built with Java Swing.

### Login Window
- Student and Faculty Head login
- New user registration forms for both roles

### Student Dashboard
- **Societies tab** — Browse all currently recruiting societies
- **Apply tab** — Submit a membership application to a society
- **Events tab** — View all upcoming events
- **Register for Event** — Sign up for an event
- **My Applications** — Track application status

### Faculty Dashboard
- **Membership Requests tab** — Approve or reject pending student applications
- **Add Event tab** — Create new events for your managed society
- **All Events tab** — View all scheduled events

---

## Default Login Credentials (Seed Data)

The app seeds the following test accounts on startup:

| Role | Name | Email | Password |
|------|------|-------|----------|
| Faculty Head | Dr. Ahmed | ahmed@uni.edu | pass123 |
| Faculty Head | Prof. Sara | sara@uni.edu | pass123 |
| Student | Ali Khan | ali@uni.edu | pass123 |

Societies seeded: **Coding Society**, **Drama Club**, **Debate Society**

---

## How to Compile & Run

### Prerequisites
- Java JDK 11 or higher

### Compile

```bash
javac -d out src/models/*.java src/dao/*.java src/utils/*.java src/gui/*.java src/Main.java
```

### Run

```bash
java -cp out Main
```

---

## Tech Stack

| Layer | Technology |
|-------|-----------|
| Language | Java (JDK 11+) |
| GUI Framework | Java Swing |
| Data Storage | In-memory (HashMap-based, no database) |
| Architecture | Singleton, DAO, MVC-inspired layering |
