package chapters.ch02.exercises;
import java.util.Scanner;

public class Exercise02_03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a value for meter: ");
        double meter = sc.nextDouble();
        double feet = 3.2786;
        System.out.println(meter + " meters is " + meter*feet);
    }
}
