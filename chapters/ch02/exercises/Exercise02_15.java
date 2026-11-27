package chapters.ch02.exercises;
import java.util.Scanner;

public class Exercise02_15 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Prompt the user to enter two points
        System.out.print("Enter x-axis: ");
        double x1 = input.nextDouble();
        System.out.print("Enter y-axis: ");
        double y1 = input.nextDouble();

        System.out.print("Enter x2-axis: ");
        double x2 = input.nextDouble();
        System.out.print("Enter y2-axis: ");
        double y2 = input.nextDouble();

        // Compute the distance using the formula: sqrt((x2 - x1)^2 + (y2 - y1)^2)
        double distance = Math.pow(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2), 0.5);

        // Display result
        System.out.println("The distance between the two points is " + distance);

        input.close();
    }
}
