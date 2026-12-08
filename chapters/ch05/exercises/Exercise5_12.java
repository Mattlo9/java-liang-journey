package chapters.ch05.exercises;

public class Exercise5_12 {
    void main() {
        int n = 0;

        while (true) {
            if ( n * n * n > 12_000) {
                break;
            }
            n++;
        }

        System.out.println(n);

    }
}