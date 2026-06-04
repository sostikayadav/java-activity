import java.util.Scanner;

public class SafeDivision {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("╔══════════════════════════════╗");
        System.out.println("║      Safe Division Program   ║");
        System.out.println("╚══════════════════════════════╝");

        try {
            System.out.print("\n Enter the dividend : ");
            int dividend = scanner.nextInt();

            System.out.print(" Enter the divisor  : ");
            int divisor = scanner.nextInt();

            if (divisor == 0) {
                throw new ArithmeticException("Division by zero is not allowed.");
            }

            double result = (double) dividend / divisor;

            System.out.println("\n┌──────────────────────────────┐");
            System.out.printf( "│  Result : %-6d / %-4d = %-6.2f│%n", dividend, divisor, result);
            System.out.println("└──────────────────────────────┘");

        } catch (ArithmeticException e) {
            System.out.println("\n [ERROR] Mathematical Exception: " + e.getMessage());
            System.out.println(" ✘ The program handled this gracefully. No crash occurred.");
        } catch (Exception e) {
            System.out.println("\n [ERROR] Invalid input. Please enter integers only.");
        } finally {
            System.out.println("\n Program execution completed.");
            scanner.close();
        }
    }
}