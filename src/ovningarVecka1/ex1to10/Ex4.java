package ovningarVecka1.ex1to10;
/*
4. Skapa ett program där tre tal är definierade i var sin variabel. Programmet beräknar
och skriver ut summan samt medelvärdet av de tre talen.
 */

public class Ex4 {
    static void main(String[] args) {
        int num1 = 12;
        int num2 = 8;
        int num3 = 20;

        int sum = num1 + num2 + num3;
        double average = sum / 3.0;

        System.out.println("Talen är: " + num1 + " " + num2 + " " + num3);
        System.out.println("Summan är: " + sum);
        System.out.println("Medelvärdet är: " + average);
    }

}
