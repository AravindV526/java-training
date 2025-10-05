// Custom exception class
class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}

public class Assignment8 {
    public static void main(String[] args) {
        try {
            if (args.length < 2) {
                System.out.println("Usage: java Assignment8 <name> <age>");
                return;
            }
            
            String name = args[0];
            int age = Integer.parseInt(args[1]);
            
            if (age < 18) {
                throw new InvalidAgeException("Age must be at least 18 years");
            } else if (age >= 60) {
                throw new InvalidAgeException("Age must be less than 60 years");
            } else {
                System.out.println("Name: " + name + ", Age: " + age + " - Validated successfully");
            }
            
        } catch (NumberFormatException e) {
            System.out.println("Error: Age must be a valid integer");
        } catch (InvalidAgeException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}