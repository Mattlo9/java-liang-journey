package chapters.ch02.examples;
//Displaying the Current Time

public class ShowCurrentTime {
    public static void main(String[] args) {

        long totalMilliseconds = System.currentTimeMillis();

        long totalSeconds = totalMilliseconds / 1000;

        long currentSecond = totalSeconds % 60;

        long totalMinutes = totalSeconds / 60;

        long currentMinute = totalMinutes % 60;

        long totalHour = totalMinutes / 60;

        long currentHour = totalHour % 24;

        // Set the time zone offset for your country
        int timeZoneOffset = -5;

        // Add 24 before the modulo operation to avoid negative numbers
        long localHour = (currentHour + timeZoneOffset + 24) % 24;

        System.out.println("Local time: " + localHour + ":" + currentMinute + ":" + currentSecond);
    }
}