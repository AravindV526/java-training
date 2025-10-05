import java.util.Scanner;

public class Assignment1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter an integer: ");
        String input = scanner.nextLine();
        
        try {
            int number = Integer.parseInt(input);
            int square = number * number;
            System.out.println("The square value is " + square);
            System.out.println("The work has been done successfully");
        } catch (NumberFormatException e) {
            System.out.println("Entered input is not a valid format for an integer.");
        }
        
        scanner.close();
    }
}