// Step 1: Create a custom exception class
class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}

public class CustomExceptionExample {
    // Step 2: Method that can throw the custom exception
    public static void checkAge(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("Age must be 18 or above to register.");
        } else {
            System.out.println("Welcome! You are eligible to register.");
        }
    }

    public static void main(String[] args) {
        try {
            // Step 3: Test with invalid age
            int userAge = 16;
            checkAge(userAge);
        } catch (InvalidAgeException e) {
            // Step 4: Catch and display a proper message
            System.out.println("Exception caught: " + e.getMessage());
        }

        // Another valid test
        try {
            int userAge = 20;
            checkAge(userAge);
        } catch (InvalidAgeException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }
    }
}

