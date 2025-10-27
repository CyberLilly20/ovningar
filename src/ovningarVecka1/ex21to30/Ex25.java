package ovningarVecka1.ex21to30;

/*
Skapa ett program där ett tal sparas och det skrivs ut om talet är positivt eller
negativt.
 */

import java.util.Scanner;

public class Ex25 {
    static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println(" Enter a number: ");
        int number = scan.nextInt();

        if (number > 0) {
            System.out.println("The number is positive!");
        } else if (number < 0) {
            System.out.println("The number is negative!");
        } else {
            System.out.println("The number is zero!");
        }
        scan.close();

    }
}
