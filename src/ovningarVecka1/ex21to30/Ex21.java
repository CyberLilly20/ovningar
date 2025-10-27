package ovningarVecka1.ex21to30;
/*
Skapa ett program som testar om ett tal är mindre än -10 eller större än +10. I så fall
ska ett lämpligt meddelande ges.
 */

public class Ex21 {
    static void main(String[] args) {
        int num =-20;

        if (num < -10 || num > 10) {
            System.out.println("The number " + num + " is outside the range -10 to 10!");
        } else {
            System.out.println("The number " + num + " is in the range -10 to 10!");
        }
    }
}
