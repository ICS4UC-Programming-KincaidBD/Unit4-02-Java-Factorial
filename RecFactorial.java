
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

/**
 * This program calculates the factorial of a number using recursion,
 * using the data fetched from the input file.
 * Then outputs the factorial to the output file.
 *
 * @author KincaidBD
 * @since 2026-12-02
 * @version 1.0
 */

class RecFactorial {
    /**
     * Calculates the factorial of a non-negative integer recursively.
     *
     * @param n the number whose factorial is calculated
     * @return the factorial of n
     */
    public static int factorial(final int n) {
        // The factorial of zero is one, which ends the recursion.
        if (n == 0) {
            return 1;
        } else {
            // Multiply n by the factorial of the preceding integer.
            return n * factorial(n - 1);
        }
    }

    /**
     * Reads integers from the input file and writes their factorials to the
     * output file.
     *
     * @param args command-line arguments
     */
    public static void main(final String[] args) {
        // Set the input and output file locations.
        File inputFile = new File(
"/home/vscode/ICS4UC/Unit4/Unit4-02/Unit4-02-Java-Factorial/input.txt");
        File outputFile = new File(
"/home/vscode/ICS4UC/Unit4/Unit4-02/Unit4-02-Java-Factorial/output.txt");

        // Automatically close the scanner and writer when processing finishes.
        try (Scanner scanner = new Scanner(inputFile);
            PrintWriter writer = new PrintWriter(outputFile)) {
            // Process each integer found in the input file.
            while (scanner.hasNextInt()) {
                int number = scanner.nextInt();
                System.out.println("Calculating factorial of " + number);
                writer.println(factorial(number));
                System.out.println("Wrote to output file.");
            }
        } catch (FileNotFoundException e) {
            // Report an error if either file cannot be opened.
            System.out.println("Either file does not exist or cannot be read.");
        }
    }
}
