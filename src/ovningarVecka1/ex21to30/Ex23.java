package ovningarVecka1.ex21to30;
/*
Skapa ett program som testar om ett sparat tal är jämnt delbart med 3 men inte med
30. I så fall ska talet divideras med 3.
 */

public class Ex23 {
    static void main(String[] args) {
        double num = 12;

        if (num % 3 == 0 && num % 30 != 0) {
            double result = num / 3;
            System.out.println("The number is divisible by 3 but not by 30!");
            System.out.println("Result after dividing by 3: " + result);
        } else {
            System.out.println("The number does not meet the condition!");
        }
    }
}
