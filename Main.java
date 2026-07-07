import java.util.Scanner;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int secretNumber = random.nextInt(100) + 1;
        int guess = 0;
        int attempts = 0;
        int maxAttempts = 7;

        System.out.println("============================");
        System.out.println("   NUMBER GUESSING GAME");
        System.out.println("============================");
        System.out.println("I'm thinking of a number between 1 and 100.");
        System.out.println("You have " + maxAttempts + " attempts. Good luck!\n");

        while(attempts < maxAttempts && guess != secretNumber) {
            System.out.print("Attempt " + (attempts + 1) + " → Enter your guess: ");
            guess = scanner.nextInt();
            attempts++;

            if(guess < secretNumber)
                System.out.println("📈 Too LOW! Try higher.\n");
            else if(guess > secretNumber)
                System.out.println("📉 Too HIGH! Try lower.\n");
            else
                System.out.println("🎉 CORRECT! You guessed it in " + attempts + " attempts!");
        }

        if(guess != secretNumber)
            System.out.println("😔 Game Over! The number was: " + secretNumber);

        scanner.close();
    }
}
