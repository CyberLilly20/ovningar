package ovningarVecka1.ex31to40;

public class Uppgift35 {
    /*
    35.Skapa ett program som beräknar och skriver ut kvadraterna för talen 1 till 9.
     Dvs 1 multiplicerat med 1, 2 multiplicerat med 2 osv.
     */
    static void main(String[] args) {
        for (int i = 1; i <= 9; i++) {
            int kvadrat = i * i;
            System.out.println(i + " * " + i + " = " + kvadrat);
        }



    }
}
