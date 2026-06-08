import java.util.Random;
import java.util.Scanner;
import java.util.InputMismatchException;

public class NumberGuessingGame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int totalScore = 0;
        char playAgain;

        System.out.println("=================================");
        System.out.println("      NUMBER GUESSING GAME");
        System.out.println("=================================");

        do {
            int targetNumber = random.nextInt(100) + 1;
            int maxAttempts = 7;
            int attempts = 0;
            boolean guessedCorrectly = false;

            System.out.println("\nI have selected a number between 1 and 100.");
            System.out.println("You have " + maxAttempts + " attempts.");

            while (attempts < maxAttempts) {

                try {
                    System.out.print("\nEnter your guess: ");
                    int guess = sc.nextInt();

                    attempts++;

                    if (guess == targetNumber) {
                        guessedCorrectly = true;

                        int roundScore = (maxAttempts - attempts + 1) * 10;
                        totalScore += roundScore;

                        System.out.println("\nCongratulations!");
                        System.out.println("You guessed the number correctly.");
                        System.out.println("Attempts used: " + attempts);
                        System.out.println("Round Score: " + roundScore);
                        break;
                    }

                    else if (guess < targetNumber) {
                        System.out.println("Too Low! Try Again.");
                    }

                    else {
                        System.out.println("Too High! Try Again.");
                    }

                    System.out.println("Attempts Left: "
                            + (maxAttempts - attempts));

                } catch (InputMismatchException e) {
                    System.out.println("Invalid Input! Please enter a number.");
                    sc.nextLine();
                }
            }

            if (!guessedCorrectly) {
                System.out.println("\nGame Over!");
                System.out.println("The correct number was: "
                        + targetNumber);
            }

            System.out.println("\nCurrent Total Score: " + totalScore);

            System.out.print("\nDo you want to play again? (Y/N): ");
            playAgain = sc.next().charAt(0);

        } while (playAgain == 'Y' || playAgain == 'y');

        System.out.println("\n=================================");
        System.out.println("Thanks for Playing!");
        System.out.println("Final Score: " + totalScore);
        System.out.println("=================================");

        sc.close();
    }
}