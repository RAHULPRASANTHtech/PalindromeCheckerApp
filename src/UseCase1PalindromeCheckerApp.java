import java.util.*;

// ============================================================
// UC12: Strategy Pattern - Interface
// ============================================================
interface PalindromeStrategy {
    boolean check(String text);
    String getName();
}

// ============================================================
// UC11: Object-Oriented Service Class
// ============================================================
class PalindromeService {
    // UC10: Normalization (Ignore case and spaces)
    public String normalize(String input) {
        return input.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
    }

    public void executeStrategy(PalindromeStrategy strategy, String original) {
        String clean = normalize(original);

        // UC13: Performance Comparison (Timing)
        long startTime = System.nanoTime();
        boolean isPalindrome = strategy.check(clean);
        long endTime = System.nanoTime();

        System.out.printf("%-25s | Result: %-10s | Time: %d ns%n",
                strategy.getName(), (isPalindrome ? "YES" : "NO"), (endTime - startTime));
    }
}

// ============================================================
// STRATEGY IMPLEMENTATIONS (UC3 - UC9)
// ============================================================

// UC3: String Reverse Approach
class ReverseStrategy implements PalindromeStrategy {
    public String getName() { return "String Reversal"; }
    public boolean check(String text) {
        String reversed = "";
        for (int i = text.length() - 1; i >= 0; i--) {
            reversed += text.charAt(i); // UC3: Concatenation
        }
        return text.equals(reversed);
    }
}

// UC4: Two-Pointer char[] Approach
class TwoPointerStrategy implements PalindromeStrategy {
    public String getName() { return "Two-Pointer (char[])"; }
    public boolean check(String text) {
        char[] chars = text.toCharArray();
        int left = 0, right = chars.length - 1;
        while (left < right) {
            if (chars[left++] != chars[right--]) return false;
        }
        return true;
    }
}

// UC5: Stack-Based
class StackStrategy implements PalindromeStrategy {
    public String getName() { return "Stack (LIFO)"; }
    public boolean check(String text) {
        Stack<Character> stack = new Stack<>();
        for (char c : text.toCharArray()) stack.push(c);
        for (char c : text.toCharArray()) {
            if (c != stack.pop()) return false;
        }
        return true;
    }
}

// UC6: Queue + Stack (FIFO vs LIFO)
class QueueStackStrategy implements PalindromeStrategy {
    public String getName() { return "Queue + Stack"; }
    public boolean check(String text) {
        Queue<Character> queue = new LinkedList<>();
        Stack<Character> stack = new Stack<>();
        for (char c : text.toCharArray()) {
            queue.add(c);
            stack.push(c);
        }
        while (!queue.isEmpty()) {
            if (queue.poll() != stack.pop()) return false;
        }
        return true;
    }
}

// UC7: Deque-Based
class DequeStrategy implements PalindromeStrategy {
    public String getName() { return "Deque (Double-Ended)"; }
    public boolean check(String text) {
        Deque<Character> deque = new LinkedList<>();
        for (char c : text.toCharArray()) deque.addLast(c);
        while (deque.size() > 1) {
            if (deque.removeFirst() != deque.removeLast()) return false;
        }
        return true;
    }
}

// UC8: Singly Linked List (Advanced)
class LinkedListStrategy implements PalindromeStrategy {
    public String getName() { return "Linked List"; }

    static class Node {
        char data; Node next;
        Node(char d) { data = d; }
    }

    public boolean check(String text) {
        if (text.isEmpty()) return true;
        // Build list
        Node head = new Node(text.charAt(0)), temp = head;
        for(int i=1; i<text.length(); i++) { temp.next = new Node(text.charAt(i)); temp = temp.next; }

        // Find middle (Fast/Slow)
        Node slow = head, fast = head;
        while (fast != null && fast.next != null) { slow = slow.next; fast = fast.next.next; }

        // Reverse second half
        Node prev = null, curr = slow;
        while (curr != null) { Node next = curr.next; curr.next = prev; prev = curr; curr = next; }

        // Compare
        Node p1 = head, p2 = prev;
        while (p2 != null) {
            if (p1.data != p2.data) return false;
            p1 = p1.next; p2 = p2.next;
        }
        return true;
    }
}

// UC9: Recursive Approach
class RecursiveStrategy implements PalindromeStrategy {
    public String getName() { return "Recursion"; }
    public boolean check(String text) {
        if (text.length() <= 1) return true;
        if (text.charAt(0) != text.charAt(text.length() - 1)) return false;
        return check(text.substring(1, text.length() - 1));
    }
}

// ============================================================
// MAIN APPLICATION
// ============================================================
public class UseCase1PalindromeCheckerApp {

    public static void main(String[] args) {
        // UC1: Welcome Message
        System.out.println("Welcome to the Palindrome Checker Management System");
        System.out.println("Version : 1.0");
        System.out.println("System initialized successfully.\n");

        PalindromeService service = new PalindromeService();
        Scanner scanner = new Scanner(System.in);

        // UC2: Hardcoded String Check
        System.out.println("--- UC2: Hardcoded Test ('madam') ---");
        service.executeStrategy(new TwoPointerStrategy(), "madam");
        System.out.println("-------------------------------------\n");

        // Interactive Menu for UC13 Performance Comparison
        System.out.print("Enter a string to test all algorithms: ");
        String userInput = scanner.nextLine();

        List<PalindromeStrategy> strategies = Arrays.asList(
                new ReverseStrategy(),
                new TwoPointerStrategy(),
                new StackStrategy(),
                new QueueStackStrategy(),
                new DequeStrategy(),
                new LinkedListStrategy(),
                new RecursiveStrategy()
        );

        System.out.println("\nPerformance Comparison (UC13):");
        System.out.println("Algorithm                 | Result     | Execution Time");
        System.out.println("-------------------------------------------------------");

        for (PalindromeStrategy s : strategies) {
            service.executeStrategy(s, userInput);
        }

        System.out.println("\nProgram finished successfully.");
        scanner.close();
    }
}