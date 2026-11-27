package chapters.ch02.exercises;

import java.util.Scanner;

public class Exercise02_16 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the side of a hexagon: ");
        double side = input.nextDouble();

        double s = ( 3 * Math.sqrt(3) ) * 0.5 * Math.pow(side, 2);

        System.out.println("The area of the hexagon is: " + s);
        input.close();
    }
}
