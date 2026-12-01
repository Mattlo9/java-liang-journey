import java.util.Scanner;

public class CaseOfStudy5_11_1 {
    void main() {

        Scanner input = new Scanner(System.in);
        System.out.print("Enter first integer: ");
        int n1 = input.nextInt();
        System.out.print("Enter second integer: ");
        int n2 = input.nextInt();
        int gcd = 1;

        int min = Math.min(n1, n2);

        for (int k = min; k >= 2; k--) {
            if (n1 % k == 0 && n2 % k == 0) {
                gcd = k;
                break;
            }
        }

        System.out.println("The greatest common divisor for " + n1 +
        " and " + n2 + " is " + gcd);
    }
}