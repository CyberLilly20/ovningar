package ovningarVecka1.ex11to20;
/*
19.En anställd som har timlön får, när arbetstiden överstiger 40 tim en vecka,
övertidsbetalning för tiden utöver 40 tim med 1½ tim. Skapa ett program som har sparat
en anställds timlön och en veckas arbetstid. Den totala veckolönen ska beräknas och
skrivas ut.
 */

public class Ex19 {
    static void main(String[] args) {
        double hourWage = 150.0;
        double hourWorked = 43.0;

        double totalSalary;

        if (hourWorked > 40) {
            double regularPay = 40 * hourWage;
            double overtimeHours = hourWorked - 40;
            double overtimePay = overtimeHours * hourWage * 1.5;
            totalSalary = regularPay + overtimePay;
        } else {
            totalSalary = hourWorked * hourWage;
        }
        System.out.println("Total lön är: " + totalSalary + " SEK");

    }
}
