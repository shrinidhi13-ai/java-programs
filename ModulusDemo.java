import java.util.Scanner;

public class ModulusDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter first integer: ");
            int a = sc.nextInt();
            System.out.print("Enter second integer: ");
            int b = sc.nextInt();

            // modulus operation can throw ArithmeticException if b == 0
            int result = a % b;
            System.out.println(a + " % " + b + " = " + result);
        } catch (ArithmeticException ae) {
            System.out.println("Error: Cannot take modulus by zero.");
        } catch (Exception e) {
            System.out.println("Invalid input. Please enter integers.");
        } finally {
            sc.close();
        }
    }
}
