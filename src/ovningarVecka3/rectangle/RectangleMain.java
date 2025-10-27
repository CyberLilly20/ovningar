package ovningarVecka3.rectangle;

public class RectangleMain {
    static void main(String[] args) {
        //objekt
        Rectangle myRectangle = new Rectangle(5, 10);

        System.out.println("Area: " + myRectangle.calculateArea());
        System.out.println("Omkrets: " + myRectangle.calculatePerimeter());
        System.out.println("Den är kvadratisk: "+ myRectangle.isKvadrat());
    }
}
