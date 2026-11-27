package chapters.ch02.exercises;

import java.util.Scanner;

public class Exercise02_09 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter u, t and a: ");
        double u = input.nextDouble();
        double t = input.nextDouble();
        double a = input.nextDouble();

        double s = (u * t) + ( 0.5 * a * Math.pow(t,2));

        System.out.println("The distance covered is: " + s);

        input.close();
    }
}
