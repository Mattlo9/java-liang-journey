package chapters.ch06.exercises;

import java.util.Scanner;

public class Exercise5_18 {
    void main() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a password: ");
        String password = sc.nextLine();

        if (isValidPassword(password)) {
            System.out.println("Valid password");
        } else {
            System.out.println("Invalid password");
        }
    }

    public static boolean isValidPassword(String password) {
        if (password.length() < 10) {
            return false;
        }


        int digitCount = 0;
        for (int i = 0; i < password.length(); i++) {
            char ch = password.charAt(i);
            if (!Character.isLetterOrDigit(ch)) {
                return false;
            }

            if(Character.isDigit(ch)) {
                digitCount++;
            }
        }

        if (digitCount < 3) {
            return false;
        }
        
        return true;
    }
}