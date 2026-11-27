package chapters.ch03.exercises;

import java.util.Scanner;

public class Exercise03_09 {
    void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the first 9 digits of an ISBN as integer: ");
        int num1 = sc.nextInt();

        int d1 = num1 / 100_000_000;
        int d2 = (num1 / 10_000_000) % 10;
        int d3 = (num1 / 1_000_000) % 10;
        int d4 = (num1 / 100_000) % 10;
        int d5 = (num1 / 10_000) % 10;
        int d6 = (num1 / 1_000) % 10;
        int d7 = (num1 / 100) % 10;
        int d8 = (num1 / 10) % 10;
        int d9 = num1 % 10;

        int checksum = (d1 * 1 + d2 * 2 + d3 * 3 + d4 * 4 + d5 * 5
                + d6 * 6 + d7 * 7 + d8 * 8 + d9 * 9) % 11;

        String d10;
        if (checksum == 10) {
            d10 = "X";
        } else {
            d10 = "" + checksum;
        }
        
        System.out.printf("The ISBN-10 number is %09d%s%n", num1, d10);

        sc.close();
    }
}