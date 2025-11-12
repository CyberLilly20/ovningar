package ovningarVecka6;

import java.util.Random;
import java.util.Scanner;

public class GuessTheNumber {
    static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        Random random = new Random();

        System.out.println("Mata in högsta talet N: ");
        int max = scan.nextInt();

        if (max < 0) {
            System.out.println("Fel!!! N måste vara ett positivt heltal! ");
            return;
        }
        int secretNumber = (int) (Math.random() * (max + 1));
        int guess;
        int attempts = 0;

        System.out.println("Gissa talet melan 0 och " + max + "!");

        do {
            System.out.println("Din gissning: ");
            guess = scan.nextInt();
            attempts++;

            if (guess < secretNumber) {
                System.out.println("For lågt!");
            } else if (guess > secretNumber) {
                System.out.println("För högt!");
            } else {
                System.out.println("Rätt! Du gissade rätt på " + attempts + " försök.");
            }
        } while (guess != secretNumber);
        scan.close();


    }

}
