package ovningarVecka1.ex11to20;
/*
17.Skapa ett program som sparar två tal och dividerar det första talet med det andra
talet. Om det andra talet (nämnaren) är 0 ska ett felmeddelande ges, annars ska kvoten
skrivas ut.
 */

import java.util.Scanner;

public class Ex17 {
    static void main(String[] args) {
        int number = 50;
        int divide = 0;

        if (divide == 0) {
            System.out.println("Error: Första talet kan INTE dividera med andra talet");
        } else {
            int result = number / divide;
            System.out.println("Kvoten är: " + result);
        }

       /* Scanner input = new Scanner(System.in);

        // Ask the user for two numbers
        System.out.print("Enter the numerator: ");
        int numerator = input.nextInt();

        System.out.print("Enter the denominator: ");
        int denominator = input.nextInt();

        // Check for division by zero
        if (denominator == 0) {
            System.out.println("Error: Cannot divide by zero.");
        } else {
            int result = numerator / denominator;
            System.out.println("Result: " + result);
        }

        input.close(); // Always good to close the scanner*/
    }





}

