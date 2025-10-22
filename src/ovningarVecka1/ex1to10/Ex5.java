package ovningarVecka1.ex1to10;
/*
5. Definiera ett heltal i en variabel som anger svenska kronor. Skriv ut motsvarande värde
i pund respektive dollar. Antag att kursen är: 1 dollar = 6 kr, 1 pund = 10 kr.
 */

public class Ex5 {
    static void main(String[] args) {
        int sek = 1200;
        int dollarRate = 6;
        int poundRate = 10;

        int dollar = sek / dollarRate;
        int pounds = sek / poundRate;

        System.out.println(sek + " SEK har värde: ");
        System.out.println(dollar + " USD");
        System.out.println(pounds + " GBR");
    }
}
