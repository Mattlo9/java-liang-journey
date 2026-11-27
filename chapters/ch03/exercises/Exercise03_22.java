package chapters.ch03.exercises;

import java.util.Scanner;

public class Exercise03_22 {
    void main () {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a point with two coodinaes: ");
        double x = sc.nextDouble();
        double y = sc.nextDouble();

        //Center Points
        int x2 = 0;
        int y2 = 0;

        int radius = 10;

        double distance = Math.sqrt(Math.pow((x2 - x),2) + Math.pow((y-y2), 2));

        if (distance <= radius) {
            System.out.printf("Point (%.2f, %.2f) is in the circle ", x, y);
        } else {
            System.out.printf("Point (%.2f, %.2f) is not in the circle ", x,y);
        }
    }
}
