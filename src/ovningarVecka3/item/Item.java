package ovningarVecka3.item;
/*
Skapa en klass Item:
Konstruktorn ska ta in ett namn och ett pris.
Skapa en metod applyDiscount som tar in en procent och sänker priset med den procentsatsen.
Skapa ett Item-objekt i main, applicera en rabatt och visa det nya priset.

 */

public class Item {
    private String name;
    private double price;

    public Item(String name, double price) {
        this.name = name;
        this.price = price;

    }
    // Metod för att applicera rabatt
    public void applyDiscount(double percent) {
        if (percent >= 0 && percent <= 100) {
            double discountAmount = price * (percent / 100);
            price -= discountAmount;
            System.out.println("Rabatt på " + percent + "% har applicerats.");
        } else {
            System.out.println("Ogiltig rabattprocent: " + percent);
        }
    }
    // Metod för att visa priset
    public void showPrice() {
        System.out.printf("Nuvarande pris för %s: %.2f kr%n", name, price);
    }



}
