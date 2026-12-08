package chapters.ch05.exercises;

public class Exercise5_23 {
    void main() {
        int n = 50_000;

        double leftToRight = sumLeftToRight(n);
        double rightToLeft = sumRightToLeft(n);

        System.out.println("Izquierda a derecha: " + leftToRight);
        System.out.println("Derecha a izquierda: " + rightToLeft);
        System.out.println("Diferencia:          " + Math.abs(rightToLeft - leftToRight));
    }

    double sumLeftToRight(int n) {
        int i = 1;
        double sum = 0;

        while (i <= n) {
            sum += 1.0 / i;
            i++;
        }

        return sum;
    }

    double sumRightToLeft(int n) {
        int i = n;
        double sum = 0;

        while (i >= 1) {
            sum += 1.0 / i;
            i--;
        }

        return sum;
    }
}