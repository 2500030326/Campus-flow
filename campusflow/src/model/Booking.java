package model;

public class Booking {
    public String room;
    public String date;
    public String time;
    public String bookedBy;

    public Booking(String room, String date, String time, String bookedBy) {
        this.room = room;
        this.date = date;
        this.time = time;
        this.bookedBy = bookedBy;
    }

    public String toString() {
        return room + " | " + date + " | " + time + " | Booked By: " + bookedBy;
    }
}