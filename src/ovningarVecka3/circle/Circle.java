package ovningarVecka3.circle;
/*
Skapa en klass Circle. Konstruktorn ska ta in radien som ett attribut
Skapa en metod calculateArea som returnerar cirkelns area.
Skapa en metod calculateCircumference som returnerar cirkelns omkrets.
Skapa ett objekt i din main-metod och skriv ut arean och omkretsen.
Utöka Circle. Lägg till en metod isBiggerThan som tar in en annan Circle och
returnerar om den aktuella cirkeln har större area än den andra cirkeln.

 */

public class Circle {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;

    }

    public double calcArea() {
        return Math.PI * radius * radius;

    }

    public double calcRadius() {
        return 2 * Math.PI * radius;
    }

    public boolean isBiggerThan(Circle circle2) {
        return this.calcArea() > circle2.calcArea();

       /* if (this.calcArea() > circle2.calcArea()) return true;
        return false;*/ //vi kan skriva såhär med.
    }


}
