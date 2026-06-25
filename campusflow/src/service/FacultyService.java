package service;

import java.util.Scanner;
import util.DataStore;
import booking.LaboratoryBooking;
import request.StudentServiceRequest;
import graph.CampusNavigation;

public class FacultyService {

    public void menu(Scanner sc) {
        while (true) {
            System.out.println("\n========= FACULTY PANEL =========");
            System.out.println("1. View Facilities");
            System.out.println("2. Laboratory Booking");
            System.out.println("3. Submit Service Request");
            System.out.println("4. Campus Navigation");
            System.out.println("5. Logout");
            System.out.print("Enter Choice: ");

            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1 -> DataStore.facilities.forEach(System.out::println);
                case 2 -> new LaboratoryBooking().book(sc, "Faculty");
                case 3 -> new StudentServiceRequest().submit(sc);
                case 4 -> new CampusNavigation().shortestPath(sc);
                case 5 -> {
                    System.out.println("Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid Choice");
            }
        }
    }
}