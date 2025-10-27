package ovningarVecka3.lamp;

public class LampMain {
    static void main(String[] args) {
        Lamp myLamp = new Lamp(false); // Skapar en lampa som är avstängd
        myLamp.turnOn();  // Slår på lampan
        myLamp.turnOff(); // Slår av lampan
        myLamp.turnOff(); // Försöker slå av igen
        myLamp.turnOn();  // Slår på igen

    }
}
