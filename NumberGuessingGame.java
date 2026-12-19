import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {

    public static void main(String[] args) {

        // --- SETUP ---
        Scanner scanner = new Scanner(System.in);  // Used to read player input
        Random random = new Random();              // Used to generate a random number

        int secretNumber = random.nextInt(100) + 1; // Picks a number between 1 and 100
        int numberOfGuesses = 0;                    // Counts how many guesses the player makes
        boolean hasWon = false;                     // Tracks if the player has guessed correctly

        // --- WELCOME MESSAGE ---
        System.out.println("========================================");
        System.out.println("   Welcome to the Number Guessing Game!");
        System.out.println("========================================");
        System.out.println("I am thinking of a number between 1 and 100.");
        System.out.println("Can you guess what it is? Good luck!\n");

        
        while (!hasWon) {

            System.out.print("Enter your guess: ");
            int playerGuess = scanner.nextInt(); 
            numberOfGuesses++;                   

            // --- CHECK THE GUESS ---
            if (playerGuess < 1 || playerGuess > 100) {
                // Guess is out of the valid range
                System.out.println("⚠️  Please enter a number between 1 and 100!\n");

            } else if (playerGuess < secretNumber) {
                // Guess is too low
                System.out.println("📉 Too LOW! Try a bigger number.\n");

            } else if (playerGuess > secretNumber) {
                // Guess is too high
                System.out.println("📈 Too HIGH! Try a smaller number.\n");

            } else {
                // Guess is correct!
                hasWon = true;
                System.out.println("\n🎉 CORRECT! The number was " + secretNumber + "!");
                System.out.println("You guessed it in " + numberOfGuesses + " attempt(s).");

                // Give a fun rating based on number of guesses
                if (numberOfGuesses <= 3) {
                    System.out.println("⭐ Amazing! You're a mind reader!");
                } else if (numberOfGuesses <= 7) {
                    System.out.println("👍 Great job! Well done!");
                } else {
                    System.out.println("😊 You got it! Keep practicing!");
                }
            }
        }

        // --- PLAY AGAIN ---
        System.out.print("\nWould you like to play again? (yes / no): ");
        String playAgain = scanner.next();

        if (playAgain.equalsIgnoreCase("yes")) {
            System.out.println(); // Add a blank line for spacing
            main(args);           // Restart the game
        } else {
            System.out.println("\nThanks for playing! Goodbye! 👋");
        }

        scanner.close(); // Close the scanner when done
    }
}
