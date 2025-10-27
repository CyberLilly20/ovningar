package ovningarVecka1.ex21to30;
/*
Skapa ett program som testar om ett sparat tal är 0-9 men inte 5. Skriv ut lämplig text.
 */

import java.util.Scanner;

public class Ex22 {
    static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Enter a number: ");
        int num = scan.nextInt();
        // int num =8;


        if (num >= 0 && num <= 9 && num != 5) {
            System.out.println("The number is between 0 and 9 and is not number 5!");

        } else {
            System.out.println("The number is outside 0 and 9 or is number 5!");
        }
    }
}
