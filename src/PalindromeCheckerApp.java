// Logic is encapsulated in this service class
class PalindromeService {
    
    /**
     * Single Responsibility: This method only cares about checking palindromes.
     * It uses a simple two-pointer approach internally.
     */
    public boolean checkPalindrome(String str) {
        if (str == null) return false;
        
        // Internal data handling
        String cleanStr = str.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        int left = 0;
        int right = cleanStr.length() - 1;

        while (left < right) {
            if (cleanStr.charAt(left) != cleanStr.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}

public class PalindromeCheckerApp {
    public static void main(String[] args) {
        // Create an instance of the service
        PalindromeService service = new PalindromeService();

        String testInput = "Racecar";
        
        // Call the exposed method
        boolean result = service.checkPalindrome(testInput);

        System.out.println("Input: " + testInput);
        System.out.println("Is Palindrome? " + result);
    }
}