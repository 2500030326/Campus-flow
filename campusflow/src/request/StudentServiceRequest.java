package request;

import java.util.Scanner;
import model.ServiceRequest;
import util.DataStore;

public class StudentServiceRequest {
    public void submit(Scanner sc) {
        System.out.println("\n========= STUDENT SERVICE REQUEST =========");
        System.out.println("1. WiFi Issue");
        System.out.println("2. Classroom Maintenance");
        System.out.println("3. Lab Equipment Repair");
        System.out.println("4. Hostel Complaint");
        System.out.print("Choice: ");

        int priority = sc.nextInt();
        sc.nextLine();

        System.out.print("Request ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Issue: ");
        String issue = sc.nextLine();

        DataStore.requests.add(new ServiceRequest(id, issue, priority));
        System.out.println("\nStored in Queue");
        System.out.println("Request Submitted");
    }

    public void viewRequests() {
        System.out.println("\n========= SERVICE REQUESTS =========");

        if (DataStore.requests.isEmpty()) {
            System.out.println("No Requests Available");
            return;
        }

        for (ServiceRequest r : DataStore.requests) {
            System.out.println(r);
        }
    }
}