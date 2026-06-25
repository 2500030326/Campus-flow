package facultyallocation;

import java.util.Scanner;
import model.Faculty;
import util.DataStore;

public class FacultyAllocationSystem {
    public void allocate(Scanner sc) {
        System.out.print("Enter Faculty Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Subject: ");
        String subject = sc.nextLine();

        System.out.print("Enter Time Slot: ");
        String slot = sc.nextLine();

        for (Faculty f : DataStore.facultyAllocations) {
            if (f.name.equalsIgnoreCase(name) && f.timeSlot.equalsIgnoreCase(slot)) {
                System.out.println("\nFaculty Busy at This Time Slot");
                System.out.println("Available Faculty:");
                System.out.println("1. Suresh");
                System.out.println("2. Priya");
                System.out.println("3. Kiran");
                return;
            }
        }

        DataStore.facultyAllocations.add(new Faculty(name, subject, slot));
        System.out.println("\nIs Faculty Available? YES");
        System.out.println("Faculty Allocated Successfully");
    }
}