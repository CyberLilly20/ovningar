package ovningarVecka1.ex1to10;

public class Ex2 {
    /*
    2. En försäljare har delvis prestationslön. Han får 8000 kr per månad i grundlön och 9%
        av försäljningssumman. Skapa ett program som beräknar lönesumman under en period.
        Försäljningssumman ska vara definierad i en variabel.
     */

    static void main(String[] args) {
        double baseSalary = 8000.0; //grundLon
        double salesAmount = 50000.0; //forsaljningssumma
        double procent = 0.09; // 9% provision

        double totalSalary = baseSalary + (salesAmount * procent);
        System.out.println("Total lönesumman är: " + totalSalary);
    }

}
