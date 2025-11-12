package ovningarVecka6;

import java.util.Scanner;

public class GuessGameReplay {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String playAgain;

        do {
            play(scanner);
            System.out.print("Play again? (yes/no): ");
            playAgain = scanner.next().toLowerCase();
        } while (playAgain.equals("yes"));

        scanner.close();
    }

    public static void play(Scanner scanner) {
        System.out.print("Enter max number: ");
        int max = scanner.nextInt();
        int secret = (int) (Math.random() * (max + 1));
        int guess, tries = 0;

        while (true) {
            System.out.print("Guess: ");
            guess = scanner.nextInt();
            tries++;
            if (guess == secret) {
                System.out.println("Correct! Tries: " + tries);
                break;
            } else if (guess < secret) {
                System.out.println("Too low!");
            } else {
                System.out.println("Too high!");
            }
        }
    }
}