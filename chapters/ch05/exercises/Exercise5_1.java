package chapters.ch05.exercises;

import java.util.Scanner;

public class Exercise5_1 {
    void main() {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("Enter a Java score: ");
            int score = sc.nextInt();

            if (score == -1) {
                break;
            }

            if  (score >= 60) {
                System.out.println("You pass the exam");
            } else {
                System.out.println("You don't pass the exam");
            }

        }
    }
}