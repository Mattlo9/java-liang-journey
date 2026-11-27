package chapters.ch02.exercises;

import java.util.Scanner;

public class Exercise02_10 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the amount of water in kilograms: ");
        double amountWater = input.nextDouble();
        System.out.print("Enter the initial temperature:  ");
        double iTemperature = input.nextDouble();
        System.out.print("Enter the final temperature: ");
        double fTemperature = input.nextDouble();

        double q = amountWater * (fTemperature - iTemperature) * 4184;

        System.out.println("The energy needed is: " + q);


        input.close();
    }
}
