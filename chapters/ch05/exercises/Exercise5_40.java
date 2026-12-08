package chapters.ch05.exercises;

import java.util.random.RandomGenerator;

public class Exercise5_40 {
    void main() {
        RandomGenerator gen = RandomGenerator.getDefault();
        long heads = 0;
        long tails = 0;

        for (int i = 1; i <= 10_000_000; i++) {
            int random = gen.nextInt(0,2);
            
            if (random == 0) {
                heads++;
            } else {
                tails++;
            }
        }
        System.out.println("Heads: " + heads);
        System.out.println("Tails: " + tails);
    }
}
