package ovningarVecka2.fruit;

public class Fruit {
    private String color;

    // Konstruktor
    public Fruit(String color) {
        this.color = color;
    }

    // Getter för färgen
    public String getColor() {
        return color;
    }

    // Metod för att skriva ut färgen
    public void printColor() {
        System.out.println("Fruktens färg är: " + color);
    }

}
