package ovningarVecka1.ex21to30;
/*
Skapa ett program som sparar två tal och skriver ut det största talet följt av orden “är
störst “. Om talen är lika ska “Talen är lika“ skrivas ut.
 */

import java.util.Scanner;

public class Ex26 {
    static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Enter the first number: ");
        int num1 = scan.nextInt();

        System.out.println("Enter the second number: ");
        int num2 = scan.nextInt();

        if (num1 > num2) {
            System.out.println(num1 + " is te largest!");
        } else if (num2 > num1) {
            System.out.println(num2 + " is the largest!");
        } else {
            System.out.println("The numbers are equal!");
        }
        System.out.println("You entered: " + num1 + " and " + num2);

        scan.close();
    }

}
