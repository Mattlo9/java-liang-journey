public class CaseOfStudy5_11_2 {
    void main() {
        double tuition = 10_000;
        int year = 0;
        while (tuition < 20_000) {
            tuition = tuition * 1.07;
            year++;
        }

        System.out.println("Tuition will be doubled in " + year + " years");
        System.out.printf("Tuition will be $%.2f in %1d years", tuition, year);
    }
}
