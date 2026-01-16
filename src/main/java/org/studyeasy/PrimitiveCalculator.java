import java.util.Scanner;

/**
 * PrimitiveCalculator
 * Demonstrates:
 * - Java primitive data types & memory usage
 * - Scanner input
 * - Arithmetic operations
 * - Type casting
 * - Input validation
 * - printf formatting
 * - Local, instance, and static variables
 */
public class PrimitiveCalculator{

    // 🔹 Static variable (shared across all objects)
    static int programRunCount = 1;

    // 🔹 Instance variable (belongs to object)
    double lastResult;

    public static void main(String[] args) {

        // 🔹 Local variables (exist only inside main method)

        // Primitive data types with memory usage
        byte byteVar = 10;        // 1 byte
        short shortVar = 100;     // 2 bytes
        int intVar = 1000;        // 4 bytes
        long longVar = 10000L;    // 8 bytes
        float floatVar = 10.5f;   // 4 bytes
        double doubleVar = 20.99; // 8 bytes
        char charVar = 'A';       // 2 bytes
        boolean boolVar = true;   // 1 bit (JVM dependent)

        System.out.println("=== Java Primitive Data Types ===");
        System.out.println("byte: " + byteVar);
        System.out.println("short: " + shortVar);
        System.out.println("int: " + intVar);
        System.out.println("long: " + longVar);
        System.out.println("float: " + floatVar);
        System.out.println("double: " + doubleVar);
        System.out.println("char: " + charVar);
        System.out.println("boolean: " + boolVar);

        Scanner scanner = new Scanner(System.in);

        // Input validation using conditional checks
        System.out.print("\nEnter first number: ");
        if (!scanner.hasNextDouble()) {
            System.out.println("Invalid input! Please enter a number.");
            return;
        }
        double num1 = scanner.nextDouble();

        System.out.print("Enter second number: ");
        if (!scanner.hasNextDouble()) {
            System.out.println("Invalid input! Please enter a number.");
            return;
        }
        double num2 = scanner.nextDouble();

        // Arithmetic operations
        double sum = num1 + num2;
        double diff = num1 - num2;
        double product = num1 * num2;

        // Handle division safely
        double division = 0;
        if (num2 != 0) {
            division = num1 / num2;
        } else {
            System.out.println("Division by zero is not allowed.");
        }

        // Type casting demonstration
        int castedSum = (int) sum; // Explicit casting (double → int)

        // Formatted output
        System.out.printf("\n--- Calculator Results ---\n");
        System.out.printf("Sum: %.2f\n", sum);
        System.out.printf("Difference: %.2f\n", diff);
        System.out.printf("Product: %.2f\n", product);
        if (num2 != 0) {
            System.out.printf("Division: %.2f\n", division);
        }

        System.out.println("\nType Casting Example:");
        System.out.println("Sum as double: " + sum);
        System.out.println("Sum after casting to int: " + castedSum);

        // Instance variable usage
        PrimitiveCalculator calc = new PrimitiveCalculator();
        calc.lastResult = sum;

        System.out.println("\nInstance variable (lastResult): " + calc.lastResult);
        System.out.println("Static variable (programRunCount): " + programRunCount);

        scanner.close();
    }
}
