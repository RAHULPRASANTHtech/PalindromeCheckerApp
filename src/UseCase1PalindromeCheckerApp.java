public class PalindromeCheckerApp {
    public static void main(String[] args) {
        String str = "level";
        char[] chars = str.toCharArray(); // Data Structure: char[]

        int left = 0;
        int right = chars.length - 1;
        boolean isPalindrome = true;

        while (left < right) {
            if (chars[left] != chars[right]) {
                isPalindrome = false;
                break;
            }
            left++;
            right--;
        }

        System.out.println("Is Palindrome? " + isPalindrome);
    }
}