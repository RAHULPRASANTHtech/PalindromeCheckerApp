public class PalindromeCheckerApp {
    public static void main(String[] args) {
        String word = "madam"; // Hardcoded String Literal

        // Simple string manipulation to reverse (built-in for basic check)
        String reversed = new StringBuilder(word).reverse().toString();

        if (word.equals(reversed)) {
            System.out.println(word + " is a Palindrome.");
        } else {
            System.out.println(word + " is NOT a Palindrome.");
        }
    }
}