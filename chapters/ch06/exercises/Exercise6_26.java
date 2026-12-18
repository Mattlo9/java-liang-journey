package chapters.ch06.exercises;

public class Exercise6_26 {
    void main() {
        printPalindromicPrimes(10, 10);
    }

    public static void printPalindromicPrimes(int totalToPrint, int numbersPerLine) {
        int count = 0;
        int number = 2;

        while (count < totalToPrint) {
            if (isPalindrome(number) && isPrime(number)) {
                count++;
                System.out.print(number);

                if (count % numbersPerLine == 0) {
                    System.out.println();
                } else {
                    System.out.print(" ");
                }
            }
            number++;
        }
    }

    public static boolean isPrime(int number) {
        if (number < 2) {
            return false;
        }

        for (int divisor = 2; divisor <= number / 2; divisor++) {
            if (number % divisor == 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean isPalindrome(int number) {
        String s = String.valueOf(number);
        int left = 0;
        int right = s.length() - 1;

        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}