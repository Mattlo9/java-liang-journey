package chapters.ch05.exercises;

public class Exercise5_7 {
    void main() {

        double firstTuition = 0;
        double secondTuition = 0;
        double tuition = 10_000;

        for (int year = 1; year <= 14; year++) {
            tuition *= 1.06;
            if (year == 10) {
                firstTuition = tuition;
            } else if (year > 10) {
                secondTuition += tuition;
            }
          
        }
        System.out.printf("Tuition after ten years: %.2f\n",firstTuition);
        System.out.printf("Tuition' four years after tenth year: %.2f", secondTuition);
    }
}
