package ovningarVecka1.ex1to10;
/*
7. Skapa ett program som beräknar vad du ska betala för en tank bensin. Indata är antal
liter, pris per liter och eventuell rabatt i procent. Utdata är priset som du ska betala.
Indatan kan vara definierade i variabler.
 */

import java.util.Scanner;

public class Ex7 {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Ange hur många litar vill du tanka: ");
        double liter= input.nextDouble();

        System.out.println("Ange suma i SEK per liter bensin: ");
        double pricePerLiter = input.nextDouble();

        System.out.println("Ange rabatt: ");
        double discountProcent= input.nextDouble();

        double totalPrice = liter * pricePerLiter;
        double discountAmount = totalPrice * (discountProcent / 100);
        double finalPrice = totalPrice - discountAmount;

        System.out.println("\n--- Beräkning per liter ---");
        System.out.println("Liter: " + liter);
        System.out.println("Price per liter: " + pricePerLiter + " SEK");
        System.out.println("Rabatt i procent: " + discountProcent+ "%");
        System.out.println("Total suma att betala: " + finalPrice + " SEK");







        //med angiven suma i koden
       /* double liter = 50.0;
        double pricePerLiter = 16.5;
        double discountProcent = 10.0;

        double totalPrice = liter * pricePerLiter;
        double discountAmount = totalPrice * (discountProcent / 100);
        double finalPrice = totalPrice - discountAmount;

        System.out.println("Bensin kostar: " + liter + " liter");
        System.out.println("Pris per liter: " + pricePerLiter + " SEK");
        System.out.println("Rabatt: " + discountProcent + "%");
        System.out.println("Total suma att betala: " + finalPrice + "SEK");
        */


    }
}
