package ovningarVecka1.ex11to20;
/*
18.Skapa ett program där värden på variablerna X och Y sparas. Skapa en variabel A och
tilldela variabel A värdet 2 om X är större än 5 + Y, annars tilldela A värdet 5. Skriv ut
variabeln A.
 */

public class EX18 {
    static void main(String[] args) {
        int x = 33;
        int y = 5;

        int a;

        if (x > 5 + y) {
            a = 2;
        } else {
            a = 5;
        }
        System.out.println("Variabeln A har värde: " + a);

    }
}
