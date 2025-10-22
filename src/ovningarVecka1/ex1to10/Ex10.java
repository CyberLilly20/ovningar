package ovningarVecka1.ex1to10;
/*
10.Sambandet mellan Fahrenheit och Celsius grader ges av formeln F=9*C / 5 + 32.
Skapa ett program där en temperatur i Celsius och motsvarande temperatur i
Fahrenheit skrivs ut.
 */

public class Ex10 {
    static void main(String[] args) {
        int celsius = 20;
        int fahrenheit = (9 * celsius) / 5 + 32;

        System.out.println("Temperatur i Celsius: " + celsius);
        System.out.println("Motsvarande temperatur i Fahrenheit: " + fahrenheit);
    }


}

