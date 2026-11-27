package chapters.ch03.exercises;

public class Exercise03_12 {
    public static void main(String[] args) {
        System.out.println(isPalindrome1(111));
        System.out.println(isPalindrome2(123));
         System.out.println(isPalindrome2(125));
    }

    static boolean isPalindrome1(int n) {
        int number = Math.abs(n);
        int lastDigit = number % 10;
        int firstDigit = (number / 100);
        
        return firstDigit == lastDigit;
    }
    static boolean isPalindrome2(int n) {
        String original = String.valueOf(Math.abs(n));
        String reversed = new StringBuilder(original).reverse().toString();
        return original.equals(reversed);
    }
    static boolean isPalindrome3(int n) {
        return n == reverseNumber(n);
    }

    static int reverseNumber(int n) {
        int number = Math.abs(n);
        int reversed = 0;
        int workingNumber = number;

        while (workingNumber > 0) {
            int lastDigit = workingNumber % 10;
            reversed = (reversed*10) + lastDigit;
            workingNumber /= 10;
        }
        return reversed;
    }
}
