import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;
import java.util.Scanner; // Added for user input

/**
 * =========================================================================
 * MAIN CLASS - UseCase6PalindromeCheckerApp
 * =========================================================================
 * * Use Case 6: Queue + Stack Fairness Check (Dynamic Input)
 * * Description:
 * This class demonstrates palindrome validation using
 * two different data structures:
 * * - Queue (FIFO - First In First Out)
 * - Stack (LIFO - Last In First Out)
 * * Characters are inserted into both structures and then
 * compared by removing from the front of the queue and
 * the top of the stack.
 * * If all characters match, the input string is confirmed
 * as a palindrome.
 * * @author Developer
 * @version 6.1
 */
public class PalindromeCheckerApp {

    /**
     * Application entry point for UC6.
     * * @param args Command-line arguments
     */
    public static void main(String[] args) {
        // Create Scanner object to read input from console
        Scanner scanner = new Scanner(System.in);

        System.out.print("Input : ");
        // Read the user-provided string
        String input = scanner.nextLine();

        // Create a Queue to store characters in FIFO order
        Queue<Character> queue = new LinkedList<>();

        // Create a Stack to store characters in LIFO order
        Stack<Character> stack = new Stack<>();

        // Insert each character into both queue and stack
        for (char c : input.toCharArray()) {
            queue.add(c);  // Enqueue operation
            stack.push(c); // Push operation
        }

        // Flag to track palindrome status
        boolean isPalindrome = true;

        // Compare characters until the queue becomes empty
        while (!queue.isEmpty()) {
            // Compare the front of the queue (FIFO) with the top of the stack (LIFO)
            if (!queue.remove().equals(stack.pop())) {
                isPalindrome = false;
                break;
            }
        }

        // Displays the result
        System.out.println("Is Palindrome? : " + isPalindrome);

        // Close scanner to free resources
        scanner.close();
    }
}