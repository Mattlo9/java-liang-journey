package chapters.ch06.examples;

import java.util.Scanner;

public class Listing6_6 {
    void main() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first integer: ");
        int n1 = sc.nextInt();
        System.out.println("Enter second integer: ");
        int n2 = sc.nextInt();

        System.out.println("The greatest common divisor for " + n1 +
         " and " + n2 + " is " + gcd(n1, n2));
        }

    public static int gcd(int n1, int n2) {
            int gdc = 1;
            int min = Math.min(n1, n2);
            int k = min;
            while (k > 1) {
                if (n1 % k == 0 && n2 % k == 0) {
                    gdc = k;
                    break;
                } 
                k--;
            }
            return gdc;
        }
}

