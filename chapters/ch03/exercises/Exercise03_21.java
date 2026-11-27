package chapters.ch03.exercises;

import java.util.Scanner;

public class Exercise03_21 {
    void main() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter year (e.g., 2012): ");
        int year = sc.nextInt();
        System.out.println("Enter month 1-12: ");
        int month = sc.nextInt();
        System.out.println("Enter the day of the month 1-31: ");
        int day = sc.nextInt();

        if (month == 1 || month == 2) {
            month += 12;
            year--;
        }

        int j = year / 100;
        int k = year % 100;

        int h = (day + ((26 * (month + 1)) / 10) + k + (k / 4) + (j / 4) + (5 * j)) % 7;

        String dayName = "";
        switch (h) {
            case 0:
                dayName = "Saturday";
                break;
            case 1:
                dayName = "Sunday";
                break;
            case 2:
                dayName = "Monday";
                break;
            case 3:
                dayName = "Tuesday";
                break;
            case 4:
                dayName = "Wednesday";
                break;
            case 5:
                dayName = "Thursday";
                break;
            case 6:
                dayName = "Friday";
                break;
        }

        System.out.println("Day of the week is " + dayName);
        sc.close();
    }
}