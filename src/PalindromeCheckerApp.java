import java.util.Scanner;

public class PalindromeCheckerApp {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("=================================");
        System.out.println("   Welcome to Palindrome Checker ");
        System.out.println("=================================");

        // UC10: Case-Insensitive & Space-Ignored Palindrome

        System.out.print("Enter a sentence: ");
        String input = scanner.nextLine();

        // Normalize string: remove spaces and convert to lowercase
        String normalized = input.replaceAll("\\s+", "").toLowerCase();

        int start = 0;
        int end = normalized.length() - 1;

        boolean isPalindrome = true;

        // Compare characters
        while(start < end) {

            if(normalized.charAt(start) != normalized.charAt(end)) {
                isPalindrome = false;
                break;
            }

            start++;
            end--;
        }

        if(isPalindrome) {
            System.out.println("\"" + input + "\"" + " is a Palindrome (ignoring case and spaces)");
        } else {
            System.out.println("\"" + input + "\"" + " is NOT a Palindrome");
        }

        scanner.close();
    }
}