package booking;

import java.util.Scanner;

public class LaboratoryBooking {
    public void book(Scanner sc, String user) {
        System.out.println("\n========= LABORATORY BOOKING =========");
        System.out.println("1. Java Lab");
        System.out.println("2. AI Lab");
        System.out.println("3. Networking Lab");
        System.out.print("Select Lab: ");

        int ch = sc.nextInt();
        sc.nextLine();

        String lab = switch (ch) {
            case 1 -> "Java Lab";
            case 2 -> "AI Lab";
            case 3 -> "Networking Lab";
            default -> "Invalid Lab";
        };

        System.out.println("\nSelected Lab: " + lab);
        System.out.println("Seats Available: 35");
        System.out.println("Booking Successful");
    }
}