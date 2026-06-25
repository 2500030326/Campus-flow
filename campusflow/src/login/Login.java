package login;

import java.util.Scanner;
import service.AdminService;
import service.FacultyService;
import service.StudentService;

public class Login {
    public void adminLogin(Scanner sc) {
        System.out.println("\nAdmin Login Successful");
        new AdminService().menu(sc);
    }

    public void facultyLogin(Scanner sc) {
        System.out.println("\nFaculty Login Successful");
        new FacultyService().menu(sc);
    }

    public void studentLogin(Scanner sc) {
        System.out.println("\nStudent Login Successful");
        new StudentService().menu(sc);
    }
}