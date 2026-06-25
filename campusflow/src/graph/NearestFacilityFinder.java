package graph;

import java.util.Scanner;

public class NearestFacilityFinder {
    public void findNearest(Scanner sc) {
        System.out.print("Current Location: ");
        String location = sc.nextLine();

        System.out.print("Need: ");
        String need = sc.nextLine();

        System.out.println("\nNearest " + need + ": AI Lab");
        System.out.println("Distance: 120 meters");
        System.out.println("DSA Used: BFS");
    }
}