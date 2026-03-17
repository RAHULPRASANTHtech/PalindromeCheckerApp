import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class PalindromeCheckerApp {
    public static void main(String[] args) {
        String str = "level";
        
        // Data Structure 1: Queue (FIFO - First In First Out)
        Queue<Character> queue = new LinkedList<>();
        
        // Data Structure 2: Stack (LIFO - Last In First Out)
        Stack<Character> stack = new Stack<>();

        // Enqueue and Push characters
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            queue.add(ch);  // Enqueue
            stack.push(ch); // Push
        }

        boolean isPalindrome = true;

        // Logical Comparison: Compare dequeue vs pop
        while (!queue.isEmpty()) {
            // Queue returns first added ('l'), Stack returns last added ('l')
            if (!queue.remove().equals(stack.pop())) {
                isPalindrome = false;
                break;
            }
        }

        System.out.println("Input: " + str);
        System.out.println("Is Palindrome (Queue + Stack)? " + isPalindrome);
    }
}