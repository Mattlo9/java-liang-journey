package chapters.ch06.exercises;

public class Exercise6_20 {
    void main() {
        
    }

    public static int countLetters(String s) {
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (Character.isLetter(ch)) {
                count++;
            }
        }
        return count;
    }
}
