package chapters.ch05.exercises;

public class Exercise5_11 {
    void main() {
        final int NUMBERS_PER_LINE = 10;
        int count = 0;
        for(int i = 100; i <= 200; i++) {
            if ((i % 3 == 0 || i % 4 == 0) && i % 12 != 0) {
                count++;
                if (count % NUMBERS_PER_LINE == 0) {
                    System.out.println(i);
                } else {
                    System.out.print(i + " ");
                }
            }
        }

    }
}
