import java.util.Scanner;

public class BinaryRepresentation {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter an integer between 1 and 255: ");
        int number = scanner.nextInt();
        
        if (number < 1 || number > 255) {
            System.out.println("Number must be between 1 and 255");
        } else {
            String binary = String.format("%8s", Integer.toBinaryString(number)).replace(' ', '0');
            System.out.println(binary);
        }
        
        scanner.close();
    }
}