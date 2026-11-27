package chapters.ch03.exercises;

import java.util.concurrent.ThreadLocalRandom;
import java.util.Scanner;

public class Exercise03_13 {
    void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a random number (1-0): ");
        int number = sc.nextInt();

        int randomFlip = ThreadLocalRandom.current().nextInt(0,2);

        if (number == randomFlip) {
            System.out.println("Correct!");
        } else {
            System.out.println("Incorrect! The coin landed on " + randomFlip);
        }

        sc.close();
    }
}
