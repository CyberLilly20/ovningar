package ovningarVecka3.dog;
/*
Skapa en klass Dog:
Konstruktorn ska ta in namnet och rasen på hunden.
Skapa en metod bark som skriver ut ”Voff!".
Skapa ett Dog-objekt i main och låt det skälla.
Utöka Dog:
Lägg till ett attribut age för hundens ålder. Skapa en metod som gör att du kan uppdatera hundens ålder.
Skapa en metod getHumanAge som returnerar hundens ålder omvandlad till människoår (multiplicera med 7).
Testa metoden i main-metoden.

 */

public class Dog {
    private String name;
    private String breed;
    private int age;


    public Dog(String name, String breed, int age) {
        this.name = name;
        this.breed = breed;
        this.age = age;
    }

    public void bark() {
        System.out.println("Voff!");
    }

  /* public void setAge(int newAge) {
        if (newAge >= 0) {
            this.age = newAge;
        } else {
            System.out.println("Åldern kan inte vara 0!");
        }
    }*/

    public int getHumanAge() {
        return age * 7;
    }
}
