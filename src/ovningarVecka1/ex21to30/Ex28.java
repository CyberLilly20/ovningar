package ovningarVecka1.ex21to30;
/*
Skapa ett program som sparar en temperatur. Om temperaturen är mellan 18 och 25
grader ska meddelandet “Lagom temp“ skrivas ut. Om det är varmare än 25 grader ska
“För varmt“ skrivas ut och om det är kallare än 18grader ska “För kallt“ skrivas ut.
 */

import java.util.Scanner;

public class Ex28 {
    static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Ange temperaturen i grader Celsius: ");
        double temp = scan.nextDouble();

        if(temp>=18 && temp<= 25){
            System.out.println("Lagom temperatur");
        } else if (temp>25) {
            System.out.println("För varmt");
        }else {
            System.out.println("För kallt");
        }
        scan.close();
    }
}
