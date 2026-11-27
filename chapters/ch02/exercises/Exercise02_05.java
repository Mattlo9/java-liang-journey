package chapters.ch02.exercises;

import java.util.Scanner;

public class Exercise02_05 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the subtotal and the gratuity rate: ");
        double subtotal = input.nextDouble();
        double gratuityRate = input.nextDouble();

        double gratuity =  10 * (gratuityRate / 100.0);
        double total = subtotal + gratuity;

        System.out.println("The gratuity is " + gratuity + " and the total is " + total);

        input.close();
    }
}
