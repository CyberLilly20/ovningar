package ovningarVecka1.ex1to10;
/*
8. Skapa ett program som beräknar och skriver ut arean och omkretsen av en rektangel.
Rektangelns sidor ska vara definierade i olika variabler.
 */

public class Ex8 {
    static void main(String[] args) {
        //definerade variabler
        double lenght = 10.5;
        double width = 20.5;

        //beräkna area och omkretsen
        double area = lenght * width;
        double perimeter = 2 * (lenght + width);

        System.out.println("Längd: " + lenght);
        System.out.println("Bredd: " + width);
        System.out.println("Area: " + area);
        System.out.println("Omkrets: " + perimeter);


    }

}
