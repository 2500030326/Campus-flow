package booking;

import java.util.Scanner;
import model.Booking;
import util.DataStore;

public class ClassroomBooking {
    public void book(Scanner sc, String user) {
        System.out.print("Enter Room Number: ");
        String room = sc.nextLine();

        System.out.print("Enter Date: ");
        String date = sc.nextLine();

        System.out.print("Enter Time: ");
        String time = sc.nextLine();

        for (Booking b : DataStore.bookings) {
            if (b.room.equalsIgnoreCase(room)
                    && b.date.equalsIgnoreCase(date)
                    && b.time.equalsIgnoreCase(time)) {
                System.out.println("\nAlready Booked");
                System.out.println("Suggested Rooms:");
                System.out.println("C102");
                System.out.println("C103");
                System.out.println("LAB201");
                return;
            }
        }

        DataStore.bookings.add(new Booking(room, date, time, user));
        System.out.println("\nRoom Available? YES");
        System.out.println("Booking Confirmed");
    }
}