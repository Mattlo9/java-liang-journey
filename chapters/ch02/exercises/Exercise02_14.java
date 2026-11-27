package chapters.ch02.exercises;

import java.util.Scanner;

public class Exercise02_14 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter weight in pounds: ");
        double weightPounds = input.nextDouble();
        System.out.print("Enter height in inches: ");
        double heightInches = input.nextDouble();

        double weight = weightPounds * 0.45359237;
        double height = heightInches *  0.0254;

        double bmi = weight / Math.pow(height, 2);

        System.out.println("BMI is: " + bmi);
        input.close();
    }
}
