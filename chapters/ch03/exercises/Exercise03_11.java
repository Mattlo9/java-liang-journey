package chapters.ch03.exercises;

import java.util.Scanner;

public class Exercise03_11 {

    private static final String[] MONTH_NAMES = {
        "January", "February", "March", "April", "May", "June",
        "July", "August", "September", "October", "November", "December"
    };
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the month and the year: ");
        int month = sc.nextInt();
        int year = sc.nextInt();
        System.out.println(formatMonthInfo(month, year));

    }

     static boolean isLeapYear(int year) {
        return (year % 4 == 0 && year % 100 != 0) || year % 400 == 0;
    }

    static String formatMonthInfo(int month, int year) {
        if (month < 1 || month > 12){
            return "Invalid month: " + month + ". Please enter a valid month";
        }

        String name = MONTH_NAMES[month - 1];
        int days = switch (month) {
            case 1, 3, 5, 7, 8, 10, 12 -> 31;
            case 4, 6, 9, 11 -> 30;
            case 2 -> isLeapYear(year) ? 29: 28;
            default -> throw new IllegalArgumentException("Unexpected month: " + month);
        };
        return String.format("%s %d has %d days", name, year, days);
    }
}
