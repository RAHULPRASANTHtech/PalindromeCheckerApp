import java.util.ArrayDeque;
import java.util.Deque;

public class PalindromeCheckerApp {
    public static void main(String[] args) {
        String str = "level";
        
        // Data Structure: Deque (Double Ended Queue)
        // Allows adding/removing from both ends
        Deque<Character> deque = new ArrayDeque<>();

        // Insert characters into the deque
        for (int i = 0; i < str.length(); i++) {
            deque.addLast(str.charAt(i));
        }

        boolean isPalindrome = true;

        // Optimization: Compare until empty or only one element left
        while (deque.size() > 1) {
            // Remove from first and last and compare
            char first = deque.removeFirst();
            char last = deque.removeLast();

            if (first != last) {
                isPalindrome = false;
                break;
            }
        }

        System.out.println("Input: " + str);
        System.out.println("Is Palindrome (Deque)? " + isPalindrome);
    }
}