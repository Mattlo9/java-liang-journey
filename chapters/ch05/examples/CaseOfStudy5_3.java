import java.util.Scanner;
import java.util.random.RandomGenerator;

public class CaseOfStudy5_3 {
    void main() {
        // Guessing Numbers

        Scanner sc = new Scanner(System.in);
        RandomGenerator gen = RandomGenerator.getDefault();
        int number = gen.nextInt(101);

        
        
        while (true) {
            System.out.println("\nEnter your guess: ");
            int guess = sc.nextInt();

            if (guess == number){
                System.out.println("Yes, the number is " + number);
                break;
            }
            else if (guess > number)
                System.out.println("Your guess is too high");
            else
                System.out.println("Your guess is too low");
        }

    }
}
