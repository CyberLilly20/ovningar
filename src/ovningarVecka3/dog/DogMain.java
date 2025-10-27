package ovningarVecka3.dog;

public class DogMain {
    static void main(String[] args) {
        Dog myDog = new Dog("Lucky", "Pekingese", 12);
        myDog.bark();

        System.out.println("Hundens ålder i människoår är: " + myDog.getHumanAge());
       /* myDog.setAge(5); // Uppdaterar åldern
        System.out.println("Uppdaterad ålder i människoår: " + myDog.getHumanAge());*/

    }
}
