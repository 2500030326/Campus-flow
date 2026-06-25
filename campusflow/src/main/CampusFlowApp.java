package main;

import java.util.Scanner;
import login.Login;

public class CampusFlowApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Login login = new Login();

        while (true) {
            System.out.println("\n========= CAMPUSFLOW =========");
            System.out.println("1. Admin Login");
            System.out.println("2. Faculty Login");
            System.out.println("3. Student Login");
            System.out.println("4. Exit");
            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> login.adminLogin(sc);
                case 2 -> login.facultyLogin(sc);
                case 3 -> login.studentLogin(sc);
                case 4 -> {
                    System.out.println("Thank you for using CampusFlow");
                    return;
                }
                default -> System.out.println("Invalid Choice");
            }
        }
    }
}