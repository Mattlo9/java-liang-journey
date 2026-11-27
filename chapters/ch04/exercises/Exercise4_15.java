package chapters.ch04.exercises;

import java.util.Scanner;

public class Exercise4_15 {
    void main() {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter a letter: ");
        String letter = input.nextLine().toUpperCase();

        int number = 0;

        switch (letter) {
            case "A", "B", "C" -> number = 2;
            case "D", "E", "F" -> number = 3;
            case "G", "H", "I" -> number = 4;
            case "J", "K", "L" -> number = 5;
            case "M", "N", "O" -> number = 6;
            case "P", "Q", "R", "S" -> number = 7;
            case "T", "U", "V" -> number = 8;
            case "W", "X", "Y", "Z" -> number = 9;
            default -> System.out.println(letter + " is an invalid input");
        }

        if (number != 0) {
            System.out.println("The corresponding number is " + number);
        }

    }
}
