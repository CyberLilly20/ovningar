package ovningarVecka3.lamp;
/*
Skapa en klass Lamp:
Konstruktorn ska ta in ett boolean-attribut isOn.
Skapa metoder turnOn och turnOff för att slå på och av lampan.
Skapa ett Lamp-objekt i main och växla mellan på och av.

 */

public class Lamp {
    private boolean isOn;

    //konstruktor
    public Lamp(boolean isOn) {
        this.isOn = isOn;
    }

    //Metod att slå på lampan
    public void turnOn() {
        if (!isOn) {
            isOn = true;
            System.out.println("Lampan är nu PÅ.");
        } else {
            System.out.println("Lampan är redan PÅ.");
        }
    }

    // Metod för att slå av lampan
    public void turnOff() {
        if (isOn) {
            isOn = false;
            System.out.println("Lampan är nu AV.");
        } else {
            System.out.println("Lampan är redan AV.");
        }
    }


}
