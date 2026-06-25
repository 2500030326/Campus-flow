package model;

public class ServiceRequest {
    public int id;
    public String issue;
    public int priority;

    public ServiceRequest(int id, String issue, int priority) {
        this.id = id;
        this.issue = issue;
        this.priority = priority;
    }

    public String toString() {
        return "Request ID: " + id + " | Issue: " + issue + " | Priority: " + priority;
    }
}