import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        boolean playAgain = true;
        int round = 0;
        int score = 0;

        System.out.println(" Welcome to the Number Guessing Game!");

        while (playAgain) {
            round++;
            int numberToGuess = random.nextInt(100) + 1; // random 1–100
            int attemptsLeft = 7; // limit attempts per round
            boolean guessedCorrectly = false;

            System.out.println("\n--- Round " + round + " ---");
            System.out.println("I have picked a number between 1 and 100.");
            System.out.println("You have " + attemptsLeft + " attempts to guess it!");

            while (attemptsLeft > 0) {
                System.out.print("Enter your guess: ");
                int guess = scanner.nextInt();
                attemptsLeft--;

                if (guess == numberToGuess) {
                    System.out.println("Correct! The number was " + numberToGuess);
                    guessedCorrectly = true;
                    score += 10; // award points
                    break;
                } else if (guess < numberToGuess) {
                    System.out.println("⬇ Too low! Attempts left: " + attemptsLeft);
                } else {
                    System.out.println("⬆ Too high! Attempts left: " + attemptsLeft);
                }
            }

            if (!guessedCorrectly) {
                System.out.println(" Out of attempts! The number was " + numberToGuess);
            }

            System.out.println("Your current score: " + score);

            // Ask if user wants to play again
            System.out.print("Do you want to play again? (yes/no): ");
            String choice = scanner.next().toLowerCase();
            playAgain = choice.equals("yes");
        }

        System.out.println("\n Game Over! Final Score: " + score);
        scanner.close();
    }
}

