package JavaPractices;
import java.util.Scanner;

public class PrimeNumberCheck {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter a number: ");
        int num = scanner.nextInt();
        
        if (isPrime(num)) {
            System.out.println(num + " is a prime number.");
        } else {
            System.out.println(num + " is not a prime number.");
        }
        
        scanner.close();
    }

    /**
     * Method to check if a number is prime.
     * A prime number is greater than 1 and divisible only by 1 and itself.
     *
     * @param num The number to check.
     * @return true if the number is prime, false otherwise.
     */
    public static boolean isPrime(int num) {
        if (num <= 1) {
            return false; // Prime numbers must be greater than 1.
        }
        
        for (int i = 2; i <= Math.sqrt(num); i++) { // Optimized loop up to √num
            if (num % i == 0) {
                return false; // If divisible, it's not prime.
            }
        }
        
        return true; // Otherwise, it's prime.
    }
}