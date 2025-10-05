// Custom exception class
class InvalidCountryException extends Exception {
    public InvalidCountryException() {
        super("User Outside India cannot be registered");
    }
    
    public InvalidCountryException(String message) {
        super(message);
    }
}

// Main class
public class UserRegistration {
    
    public void registerUser(String username, String userCountry) throws InvalidCountryException {
        if (!userCountry.equalsIgnoreCase("India")) {
            throw new InvalidCountryException();
        } else {
            System.out.println("User registration done successfully");
        }
    }
    
    public static void main(String[] args) {
        UserRegistration registration = new UserRegistration();
        
        try {
            // Test case 1: Should throw exception
            registration.registerUser("Mickey", "US");
        } catch (InvalidCountryException e) {
            System.out.println(e.getMessage());
        }
        
        try {
            // Test case 2: Should succeed
            registration.registerUser("Mini", "India");
        } catch (InvalidCountryException e) {
            System.out.println(e.getMessage());
        }
    }
}
