package chapters.ch03.exercises;

import java.util.Scanner;
import java.util.random.RandomGenerator;

public class Exercise03_15 {
    void main() {
        Scanner sc = new Scanner(System.in);
        RandomGenerator gen = RandomGenerator.getDefault();

        System.out.print("Enter a three-digit number (100-999): ");
        int number = sc.nextInt();

        // Guardia de entrada: coherente con gen.nextInt(100, 1000)
        if (number < 100 || number > 999) {
            System.out.println("Invalid input: enter a number between 100 and 999.");
            sc.close();
            return;
        }

        int lottery = gen.nextInt(100, 1000);

        int firstDigit1 = number / 100;
        int middle1 = (number / 10) % 10;
        int lastDigit1 = number % 10;

        int firstDigit2 = lottery / 100;
        int middle2 = (lottery / 10) % 10;
        int lastDigit2 = lottery % 10;

        int award = 0;

        if (lottery == number) {
            award = 12_000;
        } else if ((firstDigit1 == firstDigit2 && middle1 == lastDigit2 && lastDigit1 == middle2)
                || (middle1 == firstDigit2 && firstDigit1 == middle2 && lastDigit1 == lastDigit2)
                || (middle1 == firstDigit2 && lastDigit1 == middle2 && firstDigit1 == lastDigit2)
                || (lastDigit1 == firstDigit2 && firstDigit1 == middle2 && middle1 == lastDigit2)
                || (lastDigit1 == firstDigit2 && middle1 == middle2 && firstDigit1 == lastDigit2)) {
            award = 5_000;
        } else if (firstDigit1 == firstDigit2 || firstDigit1 == middle2 || firstDigit1 == lastDigit2
                || middle1 == firstDigit2 || middle1 == middle2 || middle1 == lastDigit2
                || lastDigit1 == firstDigit2 || lastDigit1 == middle2 || lastDigit1 == lastDigit2) {
            award = 2_000;
        }

        System.out.println("The lottery number is " + lottery);
        if (award > 0) {
            System.out.println("You win $" + award + "!");
        } else {
            System.out.println("Sorry, no match.");
        }

        sc.close();
    }
}