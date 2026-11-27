import java.util.Scanner;
import java.util.random.RandomGenerator;
public class Listing5_1 {
    void main() {
        //RepeatAdditionQuiz
        RandomGenerator gen = RandomGenerator.getDefault();
        int number1 = gen.nextInt(11);
        int number2 = gen.nextInt(11);

        Scanner sc = new Scanner(System.in);
        System.out.println(
        "What is " + number1 + " + " + number2 + "? ");
        int answer = sc.nextInt();

        while (number1 + number2 != answer) {
            System.out.println("Wrong answer. Try Again. What is " + number1 + " + " + number2 + "? ");
            answer = sc.nextInt();
        }
        System.out.println("You got it!!");
    }
}
