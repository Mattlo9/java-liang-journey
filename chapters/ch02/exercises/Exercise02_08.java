package chapters.ch02.exercises;

import java.util.Scanner;

public class Exercise02_08 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the time offset to GMT: ");
        int gmt = input.nextInt();
        showCurrentTime(gmt);

        input.close();
    }


    
static void showCurrentTime(int gmt) {
    long totalMilliseconds = System.currentTimeMillis();

        // Get total seconds
        long totalSeconds = totalMilliseconds / 1000;

        // Compute the current second (0 to 59)
        long currentSecond = totalSeconds % 60;

        // Get total minutes
        long totalMinutes = totalSeconds / 60;

        // Compute the current minute (0 to 59)
        long currentMinute = totalMinutes % 60;

        // Get total hours
        long totalHours = totalMinutes / 60;

        // Compute the current hour in 24h GMT format (0 to 23)
        long currentHour = totalHours % 24;

        long localHour = (currentHour + gmt) % 24;
        if (localHour < 0) {
            localHour += 24;
        }

        // Display current time in the console
        System.out.println("Current time is " + localHour + ":" 
            + currentMinute + ":" + currentSecond + " GMT");
}


}
