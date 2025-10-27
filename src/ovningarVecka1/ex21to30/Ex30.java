package ovningarVecka1.ex21to30;
/*
Spara ett tal. Skriv ut om talet är mindre än 10, mindre än 100 eller större än 100
 */

import java.util.Scanner;

public class Ex30 {
    static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Enter a number: ");
        int number = scan.nextInt();


        if (number < 10) {
            System.out.println("The number is less than 10!");
        } else if (number < 100) {
            System.out.println("The number is less than 100!");
        } else {
            System.out.println("The number is greater than 100!");
        }
        scan.close();
    }
}
