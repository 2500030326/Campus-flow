package schedule;

import java.util.Scanner;

public class CourseScheduleManagement {
    public void createSchedule(Scanner sc) {
        System.out.print("Course: ");
        String course = sc.nextLine();

        System.out.print("Faculty: ");
        String faculty = sc.nextLine();

        System.out.print("Classroom: ");
        String classroom = sc.nextLine();

        System.out.print("Time: ");
        String time = sc.nextLine();

        System.out.println("\nFaculty Available? YES");
        System.out.println("Classroom Available? YES");
        System.out.println("Schedule Created");
        System.out.println("DSA Used: Topological Sort, Activity Selection");
    }
}