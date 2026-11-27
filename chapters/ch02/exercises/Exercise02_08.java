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

        // Obtener el total de segundos
        long totalSeconds = totalMilliseconds / 1000;

        // Calcular el segundo actual (0 a 59)
        long currentSecond = totalSeconds % 60;

        // Obtener el total de minutos
        long totalMinutes = totalSeconds / 60;

        // Calcular el minuto actual (0 a 59)
        long currentMinute = totalMinutes % 60;

        // Obtener el total de horas
        long totalHours = totalMinutes / 60;

        // Calcular la hora actual en formato 24h GMT (0 a 23)
        long currentHour = totalHours % 24;

        long localHour = (currentHour + gmt) % 24;
        if (localHour < 0) {
            localHour += 24;
        }

        // Mostrar la hora en consola
        System.out.println("Current time is " + localHour + ":" 
            + currentMinute + ":" + currentSecond + " GMT");
}


}
