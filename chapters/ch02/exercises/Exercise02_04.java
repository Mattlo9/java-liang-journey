package chapters.ch02.exercises;

import java.util.Scanner;

public class Exercise02_04 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number in square meter: ");
        double squareMeter = input.nextDouble();
        double ping = 0.3025;
        System.out.println(squareMeter + " square meters is " + squareMeter*ping + " pings");

        input.close();
    }
}

