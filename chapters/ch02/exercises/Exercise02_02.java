package chapters.ch02.exercises;
import java.util.Scanner;

public class Exercise02_02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter length of the sides and height of the equilateral triangle: ");
        double side = sc.nextDouble();    // Reads the first value (side)
        double length = sc.nextDouble();  // Reads the second value (length)

        double area = (Math.sqrt(3) / 4) * Math.pow(side, 2);
        double volume = area * length;

        // Truncate or round to 2 decimal places
        double truncatedArea = (long)(area * 100) / 100.0;
        double roundedVolume = (long)(volume * 100 + 0.5) / 100.0;

        System.out.println("The area is " + truncatedArea);
        System.out.println("The volume of the Triangular prism is " + roundedVolume);
    }
}