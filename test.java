import java.util.Random;
import java.util.Scanner;
 
public class test {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
 
        int secretNumber = random.nextInt(100) + 1; // Random number between 1 and 100
        int maxAttempts = 7;
        int attempts = 0;
        boolean guessed = false;
 
        System.out.println("Welcome to the Number Guessing Game!");
        System.out.println("I'm thinking of a number between 1 and 100.");
        System.out.println("You have " + maxAttempts + " attempts. Good luck!\n");
 
        while (attempts < maxAttempts && !guessed) {
            System.out.print("Attempt " + (attempts + 1) + "/" + maxAttempts + " - Enter your guess: ");
            int guess = scanner.nextInt();
            attempts++;
 
            if (guess == secretNumber) {
                guessed = true;
                System.out.println("Correct! You guessed it in " + attempts + " attempt(s)!");
            } else if (guess < secretNumber) {
                System.out.println("Too low! Try higher.");
            } else {
                System.out.println("Too high! Try lower.");
            }
 
            if (!guessed && attempts < maxAttempts) {
                System.out.println("   Attempts remaining: " + (maxAttempts - attempts) + "\n");
            }
        }
 
        if (!guessed) {
            System.out.println("\nOut of attempts! The number was: " + secretNumber);
        }
 
        scanner.close();
    }
}