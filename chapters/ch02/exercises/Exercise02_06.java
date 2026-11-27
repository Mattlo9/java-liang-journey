package chapters.ch02.exercises;

import java.util.Scanner;

public class Exercise02_06 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a number between 0 and 1000: ");
        int number = input.nextInt();
        int unidad = number % 10;
        int decena = (number / 10) % 10;
        int centena = number / 100;
        
        int sum = unidad + decena + centena;
        System.out.println("The sub of the digts is: " + sum);

        input.close();
    }
}
