package chapters.ch04.exercises;

import java.util.Scanner;

public class Exercise4_21 {

    void main() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter an IMEI number: ");
        String imeiNumber = sc.nextLine();

        boolean isValid = imeiNumber.length() == 18
                && imeiNumber.charAt(2) == '-'
                && imeiNumber.charAt(9) == '-'
                && imeiNumber.charAt(16) == '-'
                && Character.isDigit(imeiNumber.charAt(0))
                && Character.isDigit(imeiNumber.charAt(1))
                // ... resto de índices (3 al 8, 0 al 15, y 17)
                && Character.isDigit(imeiNumber.charAt(17));

        if (isValid) {
            System.out.println(imeiNumber + " is a valid IMEI number");
        } else {
            System.out.println(imeiNumber + " is an invalid IMEI number");
        }
    }
}
