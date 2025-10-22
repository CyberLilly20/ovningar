package ovningarVecka1.ex11to20;
/*
16.En firma erbjuder sina kunder 10 procents rabatt om man vid ett inköpstillfälle
handlar för minst 1000 kr. Antag för enkelhetens skull att man bara handlar varor av ett
visst slag. Skapa ett program som beräknar vad en kund ska betala. Indata till algoritmen
ska vara antalet köpta enheter och priset per enhet.
 */

public class Ex16 {
    static void main(String[] args) {
        int quantity = 10;
        double priceUnit = 100.0;

        double totalPrice = quantity * priceUnit;

        if (totalPrice >= 1000) {
             //för att få 10% rabat /100% − 10% = 90% of the price And 90% as a decimal is 0.90
            totalPrice = totalPrice * 0.09;
        }
        System.out.println("Att betala: " + totalPrice);

    }
}
