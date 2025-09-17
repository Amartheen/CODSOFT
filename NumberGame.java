
    import java.util.Random;
import java.util.Scanner;

    public class NumberGame {
        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);
            Random random = new Random();

            int playAgain;
            int score = 0;

            System.out.println("===== Welcome to the Number Guessing Game =====");

            do {
                int numberToGuess = random.nextInt(100) + 1; // 1 to 100
                int attempts = 0;
                int maxAttempts = 7;
                boolean guessed = false;

                System.out.println("\nI have selected a number between 1 and 100.");
                System.out.println("You have " + maxAttempts + " attempts to guess it!");

                while (attempts < maxAttempts) {
                    System.out.print("Enter your guess: ");
                    int userGuess = scanner.nextInt();
                    attempts++;

                    if (userGuess == numberToGuess) {
                        System.out.println("🎉 Correct! You guessed the number in " + attempts + " tries.");
                        guessed = true;
                        score++;
                        break;
                    } else if (userGuess < numberToGuess) {
                        System.out.println("Too low! Try again.");
                    } else {
                        System.out.println("Too high! Try again.");
                    }
                }

                if (!guessed) {
                    System.out.println("❌ Sorry, you've used all attempts.");
                    System.out.println("The correct number was: " + numberToGuess);
                }

                System.out.print("\nDo you want to play again? (1 = Yes / 0 = No): ");
                playAgain = scanner.nextInt();

            } while (playAgain == 1);

            System.out.println("\n===== Game Over =====");
            System.out.println("Your total score (rounds won): " + score);

            scanner.close();
        }
    }


