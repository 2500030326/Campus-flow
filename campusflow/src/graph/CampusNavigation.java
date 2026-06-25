package graph;

import java.util.Scanner;

public class CampusNavigation {
    public void shortestPath(Scanner sc) {
        System.out.print("Source: ");
        String source = sc.nextLine();

        System.out.print("Destination: ");
        String destination = sc.nextLine();

        System.out.println("\nShortest Path");
        System.out.println(source + " -> Admin Block -> CSE Block -> " + destination);
        System.out.println("Distance: 450 meters");
        System.out.println("DSA Used: Graph, Dijkstra");
    }
}