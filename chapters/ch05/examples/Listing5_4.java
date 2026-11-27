import java.util.Scanner;
import java.util.random.RandomGenerator;

public class Listing5_4 {
    void main() {
        final int NUMBER_OF_QUESTIONS = 5;
        int correctCount = 0;
        int count = 0;
        long startTime = System.currentTimeMillis();
        String output = "";
        Scanner sc = new Scanner(System.in);
        RandomGenerator gen = RandomGenerator.getDefault();

        while (count < NUMBER_OF_QUESTIONS) {
            int number1 = gen.nextInt(10);
            int number2 = gen.nextInt(10);

            if (number1 < number2) {
                int temp = number1;
                number1 = number2;
                number2 = temp;
            }

            System.out.print(
                    "What is " + number1 + " - " + number2 + "? ");
            int answer = sc.nextInt();

            if(number1 - number2 == answer) {
                System.out.println("Your are correct!");
                correctCount++;
            } else {
                System.out.println("Your answer is wrong.\n" + number1
                    + " - " + number2 + " should be " + (number1-number2));
            }
            count++;

            output += "\n" + number1 + "-" + number2 + "=" + answer +
                ((number1 - number2 == answer) ? " correct": " wrong");

        }
        
            long endTime = System.currentTimeMillis();
            long testTime = endTime - startTime;

            System.out.println("Correct count is " + correctCount +
            "\nTest time is " + testTime / 1000 + " seconds\n" + output);
    }
}
