package chapters.ch02.exercises;

import java.util.Scanner;

public class Exercise02_12 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter speed and aceleration: ");
        double speed = input.nextDouble();
        double aceleration = input.nextDouble();
        double lenght = Math.pow(speed, 2) / (2 * aceleration);

        System.out.println("The minimum runway length for this airplane is: " + lenght);

        input.close();
    }
}
