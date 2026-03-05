import java.util.*;

public class PalindromeCheckerApp {

    // Stack Based Palindrome
    public static boolean stackPalindrome(String input) {

        Stack<Character> stack = new Stack<>();

        for(char c : input.toCharArray()) {
            stack.push(c);
        }

        String reversed = "";

        while(!stack.isEmpty()) {
            reversed += stack.pop();
        }

        return input.equals(reversed);
    }

    // Deque Based Palindrome
    public static boolean dequePalindrome(String input) {

        Deque<Character> deque = new ArrayDeque<>();

        for(char c : input.toCharArray()) {
            deque.addLast(c);
        }

        while(deque.size() > 1) {

            if(deque.removeFirst() != deque.removeLast()) {
                return false;
            }
        }

        return true;
    }

    // Two Pointer Palindrome
    public static boolean twoPointerPalindrome(String input) {

        int start = 0;
        int end = input.length() - 1;

        while(start < end) {

            if(input.charAt(start) != input.charAt(end)) {
                return false;
            }

            start++;
            end--;
        }

        return true;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("=================================");
        System.out.println(" Palindrome Performance Checker ");
        System.out.println("=================================");

        System.out.print("Enter a word: ");
        String input = scanner.nextLine();

        // STACK PERFORMANCE
        long startTime = System.nanoTime();
        boolean stackResult = stackPalindrome(input);
        long endTime = System.nanoTime();
        long stackTime = endTime - startTime;

        // DEQUE PERFORMANCE
        startTime = System.nanoTime();
        boolean dequeResult = dequePalindrome(input);
        endTime = System.nanoTime();
        long dequeTime = endTime - startTime;

        // TWO POINTER PERFORMANCE
        startTime = System.nanoTime();
        boolean pointerResult = twoPointerPalindrome(input);
        endTime = System.nanoTime();
        long pointerTime = endTime - startTime;

        System.out.println("\nResults:");

        System.out.println("Stack Approach: " + stackResult + " | Time: " + stackTime + " ns");
        System.out.println("Deque Approach: " + dequeResult + " | Time: " + dequeTime + " ns");
        System.out.println("Two Pointer Approach: " + pointerResult + " | Time: " + pointerTime + " ns");

        scanner.close();
    }
}