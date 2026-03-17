import java.util.Stack;

public class PalindromeCheckerApp {
    public static void main(String[] args) {
        String str = "level";
        
        // Data Structure: Stack (LIFO - Last In First Out)
        Stack<Character> stack = new Stack<>();

        // Push Operation: Insert characters into the stack
        for (int i = 0; i < str.length(); i++) {
            stack.push(str.charAt(i));
        }

        StringBuilder reversedStr = new StringBuilder();

        // Pop Operation: Remove characters in reverse order
        while (!stack.isEmpty()) {
            reversedStr.append(stack.pop());
        }

        // Reversal Logic: Compare original with the reversed version
        boolean isPalindrome = str.equals(reversedStr.toString());

        System.out.println("Input: " + str);
        System.out.println("Is Palindrome? " + isPalindrome);
    }
}