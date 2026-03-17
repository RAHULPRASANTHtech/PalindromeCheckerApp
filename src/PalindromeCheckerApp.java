public class PalindromeCheckerApp {
    public static void main(String[] args) {
        String str = "level";
        
        // Logical check using Recursion
        boolean isPalindrome = checkRecursively(str, 0, str.length() - 1);

        System.out.println("Input: " + str);
        System.out.println("Is Palindrome (Recursion)? " + isPalindrome);
    }

    /**
     * Recursive method to check palindrome
     * @param s The string to check
     * @param left Starting index
     * @param right Ending index
     * @return true if palindrome, false otherwise
     */
    public static boolean checkRecursively(String s, int left, int right) {
        // Base Condition 1: If indices cross or meet, it's a palindrome
        if (left >= right) {
            return true;
        }

        // Base Condition 2: If characters don't match, it's NOT a palindrome
        if (s.charAt(left) != s.charAt(right)) {
            return false;
        }

        // Recursive Call: Shrink the problem by moving pointers inward
        return checkRecursively(s, left + 1, right - 1);
    }
}