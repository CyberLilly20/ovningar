package ovningarVecka1.ex21to30;
/*
Skapa ett program som sparar tre tal och avgör vilket tal som är minst. Resultatet ska
skrivas ut.
 */

import java.util.Scanner;

public class Ex27 {
    static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Enter a number: ");
        int num1 = scan.nextInt();

        System.out.println("Enter the second number: ");
        int num2 = scan.nextInt();

        System.out.println("Enter the third number: ");
        int num3 = scan.nextInt();

        int smallestNum = num1;

        if (num2 < smallestNum) {
            smallestNum = num2;
        }
        if (num3 < smallestNum) {
            smallestNum = num3;
        }
        System.out.println("The smallest number is : " + smallestNum);

        scan.close();
    }
}
