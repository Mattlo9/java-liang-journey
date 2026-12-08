package chapters.ch05.exercises;

import java.util.Scanner;

public class Exercise5_30 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the monthly saving amount (e.g., 100): ");
        double monthlyAmount = input.nextDouble();

        System.out.print("Enter the annual interest rate (e.g., 3.75): ");
        double annualInterestRate = input.nextDouble();

        System.out.print("Enter the number of months (e.g., 6): ");
        int months = input.nextInt();

        double monthlyInterestRate = annualInterestRate / 1200.0;
        double accountValue = 0.0;

        for (int i = 1; i <= months; i++) {
            accountValue = (monthlyAmount + accountValue) * (1 + monthlyInterestRate);
        }

        System.out.printf("After month %d, the value in the account is $%.3f%n", months, accountValue);

        input.close();
    }
}