import java.util.Scanner;

public class Assignment5 {
    
    public static int divide(int a, int b) throws ArithmeticException {
        return a / b;
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        try {
            System.out.println("Enter two numbers:");
            int num1 = scanner.nextInt();
            int num2 = scanner.nextInt();
            
            int result = divide(num1, num2);
            System.out.println("The quotient of " + num1 + "/" + num2 + " = " + result);
            
        } catch (ArithmeticException e) {
            System.out.println("DivideByZeroException caught");
        } finally {
            System.out.println("Inside finally block");
        }
        
        scanner.close();
    }
}