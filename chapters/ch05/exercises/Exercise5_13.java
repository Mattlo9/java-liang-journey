package chapters.ch05.exercises;

public class Exercise5_13 {
    void main() {
        int n = 0;
        while ( true ) {
            if (n * n >= 12_000) {
                break;
            }
            n++;
        }
        n = n-1;
        System.out.println(n);
    }
}
