package ovningarVecka1.ex11to20;
/*
14.Skapa ett program som sparar ett tal i en variabel och skriver ut om det är udda eller
jämnt.
 */

public class Ex14 {
    static void main(String[] args) {
        int number = 15;

        if (number % 2 == 0) {
            System.out.println("Talet " + number + " är jämt");
        } else {
            System.out.println("Talet " + number + " är udda");
        }
    }
}
