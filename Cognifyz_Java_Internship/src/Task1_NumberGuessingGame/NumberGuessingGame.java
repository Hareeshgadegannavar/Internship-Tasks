package Task1_NumberGuessingGame;
import java.util.*;
import java.util.Scanner;
public class NumberGuessingGame {
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        // Generate a random number between 1 and 100
        int secretNumber = random.nextInt(100)+1;

        int guess;
        int attempts = 0;

        System.out.println("================================");
        System.out.println("     WELCOME TO NUMBER GAME");
        System.out.println("================================");

        System.out.println("I have selected a number between 1 and 100.");
        System.out.println("Try to guess the correct number!");

        //Game Logic
        while(true)
        {
            System.out.print("\nEnter your guess: ");

            if (!scanner.hasNextInt()) {

                System.out.println("Invalid input! Please enter a number.");

                scanner.next();
                continue;
            }
            guess = scanner.nextInt();
            attempts++;


            if(guess < 1 || guess > 100)
            {
                System.out.println("Please enter a number between 1 and 100.");
            }
            else if(guess < secretNumber)
            {
                System.out.println("Too low! Try a higher number.");
            }
            else if (guess > secretNumber)
            {
                System.out.println("Too high! Try a lower number.");
            }
            else {
                System.out.println("\nCongratulations! You won!");
                System.out.println("Correct number: " + secretNumber);
                System.out.println("Total attempts: " + attempts);

                break;
            }
        }
        System.out.println("\nThank you for playing");

        scanner.close();

    }

}
