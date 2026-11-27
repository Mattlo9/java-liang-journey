package chapters.ch04.exercises;

import java.util.Scanner;

public class Exercise4_15 {
    void main() {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter a letter: ");
        String letter = input.nextLine().toUpperCase();

        int respuesta = 0;

        switch (letter) {
            case "A", "B", "C" -> respuesta = 2;
            case "D", "E", "F" -> respuesta = 3;
            case "G", "H", "I" -> respuesta = 4;
            case "J", "K", "L" -> respuesta = 5;
            case "M", "N", "O" -> respuesta = 6;
            case "P", "Q", "R", "S" -> respuesta = 7;
            case "T", "U", "V" -> respuesta = 8;
            case "W", "X", "Y", "Z" -> respuesta = 9;
            default -> System.out.println(letter + " is an invalid input");
        }

        if (respuesta != 0) {
            System.out.println("The corresponding number is " + respuesta);
        }

    }
}
