package chapters.ch05.exercises;

public class Exercise5_24 {
    void main() {
        double sum = 0;
        int i = 1;

        while (i <= 97) {
            sum += (double) i / (i+2);
            i += 2;
        }
        System.out.println(sum);
    }
}
