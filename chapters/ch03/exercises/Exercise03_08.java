package chapters.ch03.exercises;

import java.util.Scanner;

public class Exercise03_08 {
    void main() {
        Scanner sc = new Scanner(System.in);
      
        System.out.println("Enter three integers: ");
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();
        int num3 = sc.nextInt();
        
        if (num1 > num2) {
            int temp = num1;
            num1 = num2;
            num2 = temp;
        }

        if (num2 > num3) {
            int temp = num2;
            num2 = num3;
            num3 = temp;
        }

        if (num1 > num2) {
            int temp = num1;
            num1 = num2;
            num2 = temp;
        }

        System.out.println("Numbers: " + num1 + " " + num2 + " " + num3);
     }
}
