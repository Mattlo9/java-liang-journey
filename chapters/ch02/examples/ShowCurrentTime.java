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

        // Definir el desfase horario de tu país
        int timeZoneOffset = -5;

        // Se suma 24 antes del módulo para evitar números negativos
        long localHour = (currentHour + timeZoneOffset + 24) % 24;

        System.out.println("Hora local: " + localHour + ":" + currentMinute + ":" + currentSecond);
    }
}