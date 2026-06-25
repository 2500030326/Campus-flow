package service;

import java.util.Scanner;
import util.DataStore;
import booking.ClassroomBooking;
import booking.LaboratoryBooking;
import request.StudentServiceRequest;
import graph.CampusNavigation;

public class StudentService {

    public void menu(Scanner sc) {

        while (true) {

            System.out.println("\n========= STUDENT PANEL =========");
            System.out.println("1. Classroom Booking");
            System.out.println("2. Laboratory Booking");
            System.out.println("3. Submit Service Request");
            System.out.println("4. Campus Navigation");
            System.out.println("5. View Facilities");
            System.out.println("6. Logout");
            System.out.print("Enter Choice: ");

            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {

                case 1:
                    new ClassroomBooking().book(sc, "Student");
                    break;

                case 2:
                    new LaboratoryBooking().book(sc, "Student");
                    break;

                case 3:
                    new StudentServiceRequest().submit(sc);
                    break;

                case 4:
                    new CampusNavigation().shortestPath(sc);
                    break;

                case 5:
                    DataStore.facilities.forEach(System.out::println);
                    break;

                case 6:
                    return;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}