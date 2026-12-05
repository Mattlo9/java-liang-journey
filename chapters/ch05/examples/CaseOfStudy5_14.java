public class CaseOfStudy5_14 {
    void main() {
        final int NUMBER_OF_PRIMES = 1000; // Number of primes to display
        final int NUMBER_OF_PRIMES_PER_LINE = 10;
        int count = 0;
        int number = 2;

        System.out.println("The first 50 prime numbers are \n");

        while (count < NUMBER_OF_PRIMES) {
            if (isPrime(number)) {
                count ++;
                if (count % NUMBER_OF_PRIMES_PER_LINE == 0) {
                    System.out.println(number);
                } else {
                    System.out.print(number + " ");
                }
            }
            number++;
        }
    }

    static boolean isPrime(int number) {
        int i = 2;
        
        if (number <= 1) {
            return false;
        }

        while (i <= number / 2) {
            if (number % i == 0) {
                return false;
            }
            i++;
        }
        return true;
    }
}
