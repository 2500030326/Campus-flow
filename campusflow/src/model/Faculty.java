package model;

public class Faculty {
    public String name;
    public String subject;
    public String timeSlot;

    public Faculty(String name, String subject, String timeSlot) {
        this.name = name;
        this.subject = subject;
        this.timeSlot = timeSlot;
    }

    public String toString() {
        return name + " | " + subject + " | " + timeSlot;
    }
}