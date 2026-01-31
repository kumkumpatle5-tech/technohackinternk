import java.util.Scanner;

public class Factorial {
    
    
    public static long factorial(int n) {
        
        if (n == 0 || n == 1) {
            return 1;
        }
        
        return n * factorial(n - 1);
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter a number: ");
        int number = sc.nextInt();
        
        // Validate input
        if (number < 0) {
            System.out.println("error: factorial is not defined.");
        } else {
            long result = factorial(number);
            System.out.println("factorial of " + number + " is: " + result);
        }
        
        
    }
}
