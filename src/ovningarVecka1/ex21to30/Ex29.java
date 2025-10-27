package ovningarVecka1.ex21to30;
/*
Skapa ett program som beräknar ankomsttiden för ett tåg. I inmatningsrutan finns
följande: tidpunkt i timma och minut för avgången (t ex 12:41) körtid i timma och minut (t
ex 3:47) I utmatningsrutan ska klockslaget för ankomsttiden skrivas. Om midnatt
passeras ska det även skrivas “NÄSTA DAG“ i utmatningsrutan.
 */

import java.util.Scanner;

public class Ex29 {
    static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Enter departure time (HH : MM): ");
        String departureInput = scan.nextLine();
        String[] departureParts = departureInput.split(":");
        int departureHour = Integer.parseInt(departureParts[0]);
        int departureMinute = Integer.parseInt(departureParts[1]);

        System.out.println("Enter travel time (HH : MM): ");
        String travelInput = scan.nextLine();
        String[] travelParts = departureInput.split(":");
        int travelHour = Integer.parseInt(departureParts[0]);
        int travelMinute = Integer.parseInt(departureParts[1]);

        int totalMinuts = departureMinute + travelMinute;
        int extraHour = totalMinuts / 60;
        int arrivalMinute = totalMinuts % 60;

        int totalHours = departureHour + travelHour + extraHour;
        boolean nextDay = totalHours >= 24;
        int arrivalHour = totalHours % 24;

        System.out.printf("Arrival time: %02d:%02d\n", arrivalHour, arrivalMinute);
        if(nextDay){
            System.out.println("Next Day");
        }
        scan.close();
    }
}
