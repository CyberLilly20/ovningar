package ovningarVecka3.item;

public class ItemMain {
    static void main(String[] args) {
        Item item = new Item("Trådlös mus", 299.00);
        item.showPrice();         // Visar ursprungspris
        item.applyDiscount(20);   // Applicerar 20% rabatt
        item.showPrice();         // Visar nytt pris

    }
}
