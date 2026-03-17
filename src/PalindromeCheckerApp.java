public class PalindromeCheckerApp {
    public static void main(String[] args) {
        String str = "A man a plan a canal Panama";
        
        // Step 1: Normalize string (String Pre-processing)
        // regex [^a-zA-Z0-9] means "anything that is NOT a letter or a number"
        String normalizedStr = str.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();

        // Step 2: Apply Palindrome Logic (Two-Pointer approach)
        boolean isPalindrome = true;
        int left = 0;
        int right = normalizedStr.length() - 1;

        while (left < right) {
            if (normalizedStr.charAt(left) != normalizedStr.charAt(right)) {
                isPalindrome = false;
                break;
            }
            left++;
            right--;
        }

        System.out.println("Original: " + str);
        System.out.println("Normalized: " + normalizedStr);
        System.out.println("Is Palindrome? " + isPalindrome);
    }
}