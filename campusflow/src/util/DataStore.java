package util;

import java.util.*;
import model.*;

public class DataStore {
    public static ArrayList<Facility> facilities = new ArrayList<>();
    public static ArrayList<Booking> bookings = new ArrayList<>();
    public static ArrayList<Faculty> facultyAllocations = new ArrayList<>();
    public static Queue<ServiceRequest> requests = new LinkedList<>();

    static {
        facilities.add(new Facility(101, "CSE Block Room 101", "Classroom"));
        facilities.add(new Facility(102, "CSE Block Room 102", "Classroom"));
        facilities.add(new Facility(201, "AI Lab", "Laboratory"));
        facilities.add(new Facility(202, "Java Lab", "Laboratory"));
        facilities.add(new Facility(301, "Seminar Hall", "Auditorium"));
    }
}