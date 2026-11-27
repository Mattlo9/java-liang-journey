package chapters.ch04.exercises;

import java.util.Scanner;

public class Exercise4_02 {
    
    void main() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter point 1 (latitude and longitude) in degrees: ");

        double latitude1 = Math.toRadians(sc.nextDouble());
        double longitude1 = Math.toRadians(sc.nextDouble());

        System.out.println("Enter point 2 (latitude and longitude) in degrees: ");

        double latitude2 = Math.toRadians(sc.nextDouble());
        double longitude2 = Math.toRadians(sc.nextDouble());

        double radius = 6371.01;

        double d = radius * ( Math.acos( 
            (Math.sin(latitude1) * Math.sin(latitude2)) + 
            (Math.cos(latitude1) * Math.cos(latitude2)) * Math.cos(longitude2 - longitude1) ) );

        System.out.println("The distance between the two points is: " + d);
    }
   
}
