package service;

import java.util.Scanner;
import facility.FacilityManagement;
import facultyallocation.FacultyAllocationSystem;
import booking.ClassroomBooking;
import booking.LaboratoryBooking;
import request.StudentServiceRequest;
import graph.CampusNavigation;
import graph.ConnectivityCheck;
import graph.NetworkDesign;
import schedule.CourseScheduleManagement;
import analytics.UsageAnalytics;
import optimization.InvestmentPlanner;
import optimization.DemandTrendAnalysis;

public class AdminService {

    public void menu(Scanner sc) {

        while (true) {

            System.out.println("\n========= ADMIN PANEL =========");
            System.out.println("1. Manage Facilities");
            System.out.println("2. Faculty Allocation");
            System.out.println("3. Classroom Booking");
            System.out.println("4. Laboratory Booking");
            System.out.println("5. Student Service Requests");
            System.out.println("6. Campus Navigation");
            System.out.println("7. Connectivity Analysis");
            System.out.println("8. Network Optimization");
            System.out.println("9. Course Scheduling");
            System.out.println("10. Usage Analytics");
            System.out.println("11. Investment Planning");
            System.out.println("12. Demand Trend Analysis");
            System.out.println("13. Logout");
            System.out.print("Enter Choice: ");

            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {

                case 1:
                    new FacilityManagement().menu(sc);
                    break;

                case 2:
                    new FacultyAllocationSystem().allocate(sc);
                    break;

                case 3:
                    new ClassroomBooking().book(sc, "Admin");
                    break;

                case 4:
                    new LaboratoryBooking().book(sc, "Admin");
                    break;

                case 5:
                    new StudentServiceRequest().viewRequests();
                    break;

                case 6:
                    new CampusNavigation().shortestPath(sc);
                    break;

                case 7:
                    new ConnectivityCheck().check();
                    break;

                case 8:
                    new NetworkDesign().minimumCableCost();
                    break;

                case 9:
                    new CourseScheduleManagement().createSchedule(sc);
                    break;

                case 10:
                    new UsageAnalytics().showUsage();
                    break;

                case 11:
                    new InvestmentPlanner().plan();
                    break;

                case 12:
                    new DemandTrendAnalysis().analyze();
                    break;

                case 13:
                    return;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}