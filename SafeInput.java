import java.util.Scanner;
import java.util.regex.Pattern;

public class SafeInput {

    /**
     * Get a string matching a regular expression
     */
    public static String getRegExString(Scanner pipe, String prompt, String regEx) {
        String input = "";
        boolean done = false;

        do {
            System.out.print(prompt);
            input = pipe.nextLine().trim();

            if (Pattern.matches(regEx, input)) {
                done = true;
            } else {
                System.out.println("Invalid input. Try again.");
            }
        } while (!done);

        return input;
    }

    /**
     * Get an integer within a specified range
     */
    public static int getRangedInt(Scanner pipe, String prompt, int low, int high) {
        int input = 0;
        boolean done = false;

        do {
            System.out.print(prompt);
            if (pipe.hasNextInt()) {
                input = pipe.nextInt();
                pipe.nextLine(); // consume the newline
                if (input >= low && input <= high) {
                    done = true;
                } else {
                    System.out.println("Number out of range. Try again.");
                }
            } else {
                System.out.println("Invalid integer. Try again.");
                pipe.nextLine(); // discard invalid input
            }
        } while (!done);

        return input;
    }

    /**
     * Ask a yes/no question and return true for yes, false for no
     */
    public static boolean getYNConfirm(Scanner pipe, String prompt) {
        String input = "";
        boolean done = false;

        do {
            System.out.print(prompt + " [Y/N]: ");
            input = pipe.nextLine().trim();
            if (input.equalsIgnoreCase("Y") || input.equalsIgnoreCase("YES")) {
                return true;
            } else if (input.equalsIgnoreCase("N") || input.equalsIgnoreCase("NO")) {
                return false;
            } else {
                System.out.println("Invalid input. Please enter Y or N.");
            }
        } while (!done);

        return false; // default, shouldn't reach here
    }

    /**
     * Get a non-empty string from the user
     */
    public static String getNonZeroLengthString(Scanner pipe, String prompt) {
        String input = "";
        do {
            System.out.print(prompt);
            input = pipe.nextLine().trim();
            if (input.length() == 0) {
                System.out.println("Input cannot be empty. Try again.");
            }
        } while (input.length() == 0);
        return input;
    }
}
