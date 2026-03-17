class Node {
    char data;
    Node next;
    Node(char data) { this.data = data; }
}

public class PalindromeCheckerApp {
    public static void main(String[] args) {
        String str = "level";
        if (str == null || str.length() == 0) return;

        // 1. Convert string to Singly Linked List
        Node head = new Node(str.charAt(0));
        Node current = head;
        for (int i = 1; i < str.length(); i++) {
            current.next = new Node(str.charAt(i));
            current = current.next;
        }

        // 2. Find middle using Fast and Slow pointers
        Node slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // 3. Reverse the second half
        Node secondHalf = reverse(slow);
        Node firstHalf = head;

        // 4. Compare halves
        boolean isPalindrome = true;
        Node tempSecond = secondHalf;
        while (tempSecond != null) {
            if (firstHalf.data != tempSecond.data) {
                isPalindrome = false;
                break;
            }
            firstHalf = firstHalf.next;
            tempSecond = tempSecond.next;
        }

        System.out.println("Input: " + str);
        System.out.println("Is Palindrome (Linked List)? " + isPalindrome);
    }

    // Helper method for In-Place Reversal
    private static Node reverse(Node head) {
        Node prev = null, current = head, next = null;
        while (current != null) {
            next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }
        return prev;
    }
}