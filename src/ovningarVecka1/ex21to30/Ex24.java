package ovningarVecka1.ex21to30;
/*
Skapa ett program som sparar kroppstemperaturen och skriver ut ett lämpligt
meddelande om temperaturen är mindre än 35 grader eller större än 42 grader.
 */

import java.util.Scanner;

public class Ex24 {
    static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Enter your body temperature in degrees Celsius: ");
        double temp = scan.nextDouble();

        if (temp < 35.0) {
            System.out.println("Your temperature is to low!");
        } else if (temp > 42.0) {
            System.out.println("Your temperature is high!");
        } else {
            System.out.println("Your temperatur is in normal range!");
        }
        scan.close();
    }
}
