import java.util.Scanner;

public class Listing_5_14 {
    void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a String: ");
        String s = sc.nextLine();

        int low = 0;
        int high = s.length() - 1;

        boolean isPlindrome = true;
        while (low < high) {
            if (s.charAt(low) != s.charAt(high)) {
                isPlindrome = false;
                break;
            }
            low++;
            high--;
        }

        if (isPlindrome) {
            System.out.println(s + " is Palindrome");
        } else {
            System.out.println(s + " is not Palindrome");
        }
    }
    
}
