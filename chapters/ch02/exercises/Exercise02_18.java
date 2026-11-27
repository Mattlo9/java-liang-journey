package chapters.ch02.exercises;

import java.util.Scanner;

public class Exercise02_18 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter the first x-axis: ");
        double x = input.nextDouble();

        System.out.println("Enter the first y-axis: ");
        double y = input.nextDouble();  

        
        System.out.println("Enter the second x-axis: ");
        double x2 = input.nextDouble();

        System.out.println("Enter the second y-axis: ");
        double y2 = input.nextDouble();  

        double middlePointX = (x + x2) * 0.5;
        double middlePointY = (y +y2) * 0.5;

        System.out.println("The middle point is: " + "(" + middlePointX + "," + middlePointY + ")");

        



        input.close();
    }
}
