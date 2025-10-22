package ovningarVecka1.ex1to10;
/*
3. Skapa ett program där antal timmar är definierad i en variabel. Programmet beräknar
och skriver ut hur mycket det blir omvandlat till minuter resp. sekunder.
 */

public class Ex3 {
    static void main(String[] args) {
        int timmar = 5; //den kan ändras
        int minuter = timmar * 60;
        int sekunder = timmar * 60 * 60;

        System.out.println(timmar + " timmar är: ");
        System.out.println(minuter + " minuter");
        System.out.println(sekunder + " sekunder");
    }

}
