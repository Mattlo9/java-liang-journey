package chapters.ch02.exercises;

import java.util.Scanner;

public class Exercise02_13 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the monthly saving amount: ");
        double amount = input.nextDouble();
        double interest = (3.75 / 100) / 12;

        double firstMonth = amount * (1 + interest);
        double secondMonth = (amount + firstMonth) * (1 + interest);
        double thirdMonth = (amount + secondMonth) * (1 + interest);
        double fourMonth = (amount + thirdMonth) * (1 + interest);
        double fiveMonth = (amount + fourMonth) * (1 + interest);
        double sixthMonth = (amount + fiveMonth) * (1 + interest);
        System.out.println("After first month, the account value is: " + firstMonth);

        System.out.println("After sixth month, the account value is: " + sixthMonth);
        input.close();
    }
}
