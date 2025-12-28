import java.util.Random;
import java.util.Scanner;

public class GuessTheNumber {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int totalScore = 0;
        int rounds = 3;        
        int maxAttempts = 5;    

        System.out.println("🎮 Welcome to Guess The Number Game!");
        System.out.println("Guess a number between 1 and 100");

        for (int r = 1; r <= rounds; r++) {

            int number = rand.nextInt(100) + 1;
            int attempts = 0;
            boolean guessed = false;

            System.out.println("\n Round " + r + " begins!");

            while (attempts < maxAttempts) {
                System.out.print("Enter your guess: ");
                int guess = sc.nextInt();
                attempts++;

                if (guess == number) {
                    System.out.println("Correct! You guessed the number.");
                    int points = (maxAttempts - attempts + 1) * 10;
                    totalScore += points;
                    System.out.println("Points earned: " + points);
                    guessed = true;
                    break;
                } 
                else if (guess > number) {
                    System.out.println("Too High!");
                } 
                else {
                    System.out.println("Too Low!");
                }
            }

            if (!guessed) {
                System.out.println("Out of attempts!");
                System.out.println("The correct number was: " + number);
            }
        }

        System.out.println("\nGame Over!");
        System.out.println("Your Total Score: " + totalScore);

        sc.close();
    }
}
