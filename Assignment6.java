import java.util.Scanner;

// Custom exception classes
class NegativeValueException extends Exception {
    public NegativeValueException(String message) {
        super(message);
    }
}

class OutOfRangeException extends Exception {
    public OutOfRangeException(String message) {
        super(message);
    }
}

public class Assignment6 {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] students = new String[2];
        int[][] marks = new int[2][3];
        
        try {
            for (int i = 0; i < 2; i++) {
                System.out.println("Enter name of student " + (i + 1) + ":");
                students[i] = scanner.nextLine();
                
                for (int j = 0; j < 3; j++) {
                    System.out.println("Enter marks for subject " + (j + 1) + ":");
                    String input = scanner.nextLine();
                    int mark = Integer.parseInt(input);
                    
                    // Check for negative values
                    if (mark < 0) {
                        throw new NegativeValueException("Marks cannot be negative");
                    }
                    
                    // Check for out of range values
                    if (mark > 100) {
                        throw new OutOfRangeException("Marks should be between 0 and 100");
                    }
                    
                    marks[i][j] = mark;
                }
            }
            
            // Calculate and display averages
            for (int i = 0; i < 2; i++) {
                int sum = 0;
                for (int j = 0; j < 3; j++) {
                    sum += marks[i][j];
                }
                double average = sum / 3.0;
                System.out.println("Average marks for " + students[i] + ": " + average);
            }
            
        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter valid integer values for marks");
        } catch (NegativeValueException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (OutOfRangeException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}