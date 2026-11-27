package chapters.ch02.exercises;
/*
    (Convert mile to kilometer) Write a program that reads a mile in a double value
    from the console, converts it to kilometers, and displays the result. The formula
    for the conversion is as follows:
                    1 mile = 1.6 kilometers

*/

import java.util.Scanner;

public class Exercise02_01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a mile value: ");
        double mile = sc.nextDouble();

        double kilometer = mile * 1.6;

        System.out.println(mile + " miles is " + (int)(kilometer * 100 + 0.5) / 100.0);
    }
    
}
