package ovningarVecka2.fruit;

public class FruitSalad {

    public static void main(String[] args) {
    Fruit apple = new Fruit("röd");
    Fruit banana = new Fruit("gul");
    Fruit kiwi = new Fruit("grön");

    // Använder printColor-metoden
    apple.printColor();
    banana.printColor();
    kiwi.printColor();

    // Eller använder gettern direkt
    System.out.println("Kiwin är " + kiwi.getColor());
}
}
