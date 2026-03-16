public class PalindromeCheckerApp {
    public static void main(String[] args) {
        String original = "racecar";
        String reversed = ""; // Immutability and Concatenation

        for (int i = original.length() - 1; i >= 0; i--) {
            reversed = reversed + original.charAt(i);
        }

        if (original.equals(reversed)) {
            System.out.println(original + " is a Palindrome.");
        } else {
            System.out.println(original + " is NOT a Palindrome.");
        }
    }
}