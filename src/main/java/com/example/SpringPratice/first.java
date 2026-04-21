import java.util.Scanner;

public class first {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        try {
            System.out.print("Enter a number: ");
            int number = scanner.nextInt();
            
            int result = processInput(number);
            System.out.println("Response: " + result);
            
        } catch (Exception e) {
            System.err.println("Error: Invalid input. Please enter a valid number.");
            e.printStackTrace();
        } finally {
            scanner.close();
        }
    }
    
    public static int processInput(int number) throws IllegalArgumentException {
        if (number < 0) {
            throw new IllegalArgumentException("Number cannot be negative");
        }
        return number * 2;
    }
}