import java.util.*;

public class PalindromeCheckerApp {
    public static void main(String[] args) {
        String str = "racecar"; // For better results, try a much longer string
        
        System.out.println("Performance Comparison (in Nanoseconds)");
        System.out.println("---------------------------------------");

        // 1. Benchmark: Two-Pointer Approach (UC4)
        long start = System.nanoTime();
        checkTwoPointer(str);
        long end = System.nanoTime();
        System.out.println("Two-Pointer Approach: " + (end - start) + " ns");

        // 2. Benchmark: Stack-Based Approach (UC5)
        start = System.nanoTime();
        checkStack(str);
        end = System.nanoTime();
        System.out.println("Stack-Based Approach: " + (end - start) + " ns");

        // 3. Benchmark: Deque-Based Approach (UC7)
        start = System.nanoTime();
        checkDeque(str);
        end = System.nanoTime();
        System.out.println("Deque-Based Approach: " + (end - start) + " ns");
    }

    // Logic for Two-Pointer
    public static boolean checkTwoPointer(String s) {
        int left = 0, right = s.length() - 1;
        while (left < right) {
            if (s.charAt(left++) != s.charAt(right--)) return false;
        }
        return true;
    }

    // Logic for Stack
    public static boolean checkStack(String s) {
        Stack<Character> stack = new Stack<>();
        for (char ch : s.toCharArray()) stack.push(ch);
        StringBuilder rev = new StringBuilder();
        while (!stack.isEmpty()) rev.append(stack.pop());
        return s.equals(rev.toString());
    }

    // Logic for Deque
    public static boolean checkDeque(String s) {
        Deque<Character> deque = new ArrayDeque<>();
        for (char ch : s.toCharArray()) deque.addLast(ch);
        while (deque.size() > 1) {
            if (deque.removeFirst() != deque.removeLast()) return false;
        }
        return true;
    }
}