package chapters.ch02.exercises;
import java.util.Scanner;

public class Exercise02_02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter length of the sides and height of the equilateral triangle: ");
        double side = sc.nextDouble();    // Lee el 3 (o primer número)
        double length = sc.nextDouble();  // Lee el 5 (o segundo número)

        double area = (Math.sqrt(3) / 4) * Math.pow(side, 2);
        double volume = area * length;

        // Truncar o redondear a 2 decimales
        double areaTruncada = (long)(area * 100) / 100.0;
        double volumeTruncado = (long)(volume * 100 + 0.5) / 100.0;

        System.out.println("The area is " + areaTruncada);
        System.out.println("The volume of the Triangular prism is " + volumeTruncado);
    }
}