package facility;

import java.util.Scanner;
import model.Facility;
import util.DataStore;

public class FacilityManagement {
    public void menu(Scanner sc) {
        while (true) {
            System.out.println("\n========= FACILITY MANAGEMENT =========");
            System.out.println("1. Add Classroom");
            System.out.println("2. Add Laboratory");
            System.out.println("3. Add Auditorium");
            System.out.println("4. Search Facility");
            System.out.println("5. Delete Facility");
            System.out.println("6. View Facilities");
            System.out.println("7. Back");
            System.out.print("Enter Choice: ");

            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1 -> add(sc, "Classroom");
                case 2 -> add(sc, "Laboratory");
                case 3 -> add(sc, "Auditorium");
                case 4 -> search(sc);
                case 5 -> delete(sc);
                case 6 -> DataStore.facilities.forEach(System.out::println);
                case 7 -> { return; }
                default -> System.out.println("Invalid Choice");
            }
        }
    }

    void add(Scanner sc, String type) {
        System.out.print("Enter Facility ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Facility Name: ");
        String name = sc.nextLine();

        DataStore.facilities.add(new Facility(id, name, type));
        System.out.println("Facility Added Successfully");
    }

    void search(Scanner sc) {
        System.out.print("Enter Facility ID: ");
        int id = sc.nextInt();

        for (Facility f : DataStore.facilities) {
            if (f.id == id) {
                System.out.println("Facility Found: " + f);
                return;
            }
        }
        System.out.println("Facility Not Found");
    }

    void delete(Scanner sc) {
        System.out.print("Enter Facility ID: ");
        int id = sc.nextInt();

        DataStore.facilities.removeIf(f -> f.id == id);
        System.out.println("Facility Deleted Successfully");
    }
}