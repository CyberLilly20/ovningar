package ovningarVecka1.ex1to10;
/*
9. Skapa ett program där en cirkels radie är definierad i en variabel. Cirkelns diameter,
omkrets och area skall beräknas och skrivas ut. (anta att pi = 3.14).
 */

public class Ex9 {
    static void main(String[] args) {
        double radius = 5.0;
        double pi = 3.14;

        double diameter = 2 * radius;
        double parametar = 2 * pi * radius;
        double area = pi * radius * radius;

        System.out.println("Radie: " + radius);
        System.out.println("Diameter: " + diameter);
        System.out.println("Omkrets: " + parametar);
        System.out.println("Area: " + area);


    }

}
