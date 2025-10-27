package ovningarVecka3.circle;

public class CircleMain {
    static void main(String[] args) {
        Circle circle1 = new Circle(4.0);
        Circle circle2 = new Circle(7.0);

        System.out.println("Area: " + circle1.calcArea());
        System.out.println("Omkrets: " + circle1.calcRadius());

        System.out.println("Circle1 är större än Circle2 " + circle1.isBiggerThan(circle2));
    }
}
