package ovningarVecka6.Switch;
/*
Skapa ett program där användaren matar in en siffra (1-7)
och programmet använder en switch-sats för att skriva ut
motsvarande dag i veckan (1 är Måndag, 2 är Tisdag, etc.).

 */

import java.util.Scanner;

public class SwitchEx {
    static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String förtsätt;

        do {
            System.out.println("Motsvarande dag i veckan med siffra!");
            System.out.println("Mata in en siffra mellan 1 - 7: ");
            int dag = scan.nextInt();
            scan.nextLine();

            switch (dag) {
                case 1:
                    System.out.println("Måndag");
                    break;
                case 2:
                    System.out.println("Tisdag");
                    break;
                case 3:
                    System.out.println("Onsdag");
                    break;
                case 4:
                    System.out.println("Torsdag");
                    break;
                case 5:
                    System.out.println("Fredag");
                    break;
                case 6:
                    System.out.println("Lördag");
                    break;
                case 7:
                    System.out.println("Söndag");
                    break;
                default:
                    System.out.println("Felaktig val! Försök igen.");
            }
            while (true) {
                System.out.print("Vill du fortsätta? (ja/nej): ");
                förtsätt = scan.nextLine().trim().toLowerCase();

                if (förtsätt.equals("ja") || förtsätt.equals("nej")) {
                    break; // giltigt svar, bryt loopen
                } else {
                    System.out.println("Ogiltigt svar. Skriv 'ja' eller 'nej'.");
                }
            }

        } while (förtsätt.equals("ja"));
        System.out.println("Programmet avslutas. Hej då!");
        scan.close();
    }
}
