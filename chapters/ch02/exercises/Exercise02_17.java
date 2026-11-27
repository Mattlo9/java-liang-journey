package chapters.ch02.exercises;

import java.util.Scanner;

public class Exercise02_17 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter the temperature in Fahrenheit: ");
        double temp = input.nextDouble();
        System.out.println("Enter the wind speed in milles per hour: ");
        double wind = input.nextDouble();

        double tempOutside = 35.74 + (0.6215 * temp) - (35.75 * Math.pow(wind, 0.16)) + (0.4275 * temp * Math.pow(wind, 0.16));
        input.close();

        System.out.println("The wind chill index is: " + tempOutside);
    }
}
