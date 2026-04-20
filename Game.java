import java.util.Scanner;
import java.util.Random;

public class RockPaperScissors {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        System.out.println("=== Rock Paper Scissors Game ===");
        System.out.println("Enter your choice:");
        System.out.println("1. Rock");
        System.out.println("2. Paper");
        System.out.println("3. Scissors");

        int userChoice = sc.nextInt();

        // Generate random number (1 to 3) for computer
        int compChoice = rand.nextInt(3) + 1;

        System.out.println("Computer chose: " + getChoiceName(compChoice));

        // Using switch case for result
        switch (userChoice) {
            case 1: // Rock
                if (compChoice == 1) {
                    System.out.println("It's a Draw!");
                } else if (compChoice == 2) {
                    System.out.println("You Lose! Paper beats Rock.");
                } else {
                    System.out.println("You Win! Rock beats Scissors.");
                }
                break;

            case 2: // Paper
                if (compChoice == 1) {
                    System.out.println("You Win! Paper beats Rock.");
                } else if (compChoice == 2) {
                    System.out.println("It's a Draw!");
                } else {
                    System.out.println("You Lose! Scissors beats Paper.");
                }
                break;

            case 3: // Scissors
                if (compChoice == 1) {
                    System.out.println("You Lose! Rock beats Scissors.");
                } else if (compChoice == 2) {
                    System.out.println("You Win! Scissors beats Paper.");
                } else {
                    System.out.println("It's a Draw!");
                }
                break;

            default:
                System.out.println("Invalid choice! Please run again.");
        }

        sc.close();
    }

    // Function to convert number into choice name
    public static String getChoiceName(int choice) {
        switch (choice) {
            case 1:
                return "Rock";
            case 2:
                return "Paper";
            case 3:
                return "Scissors";
            default:
                return "Unknown";
        }
    }
}