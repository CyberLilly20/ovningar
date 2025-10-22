package ovningarVecka1.ex11to20;
/*
20.Skapa ett program som har sparat ett tal. Om talet är mellan 0 och 9 ska kvadraten på
talet skrivas ut. Annars ska lämpligt felmeddelande ges.
 */

public class Ex20 {
    static void main(String[] args) {
        int number = 7;

        if (number >= 0 && number <= 9) {
            int square = number * number;
            System.out.println("Kvadraten på talet " + number + " är " + square);
        }

    }
}
