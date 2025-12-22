package hust.soict.dsai.aims.cart;

import java.util.ArrayList;
import hust.soict.dsai.aims.media.Media;

public class Cart {
    public static final int MAX_NUMBERS_ORDERED = 20;

    private ArrayList<Media> itemsOrdered = new ArrayList<>();

    public ArrayList<Media> getItemsOrdered() {
        return itemsOrdered;
    }

    public void addMedia(Media media) {
        if (media == null) return;

        if (itemsOrdered.size() >= MAX_NUMBERS_ORDERED) {
            System.out.println("The cart is full. Cannot add more items.");
            return;
        }

        if (itemsOrdered.contains(media)) {
            System.out.println("This item is already in the cart.");
            return;
        }

        itemsOrdered.add(media);
        System.out.println("The item has been added.");
    }

    public void removeMedia(Media media) {
        if (media == null) return;

        if (itemsOrdered.remove(media)) {
            System.out.println("The item has been removed.");
        } else {
            System.out.println("Item not found in cart.");
        }
    }

    public float totalCost() {
        float total = 0.0f;
        for (Media m : itemsOrdered) total += m.getCost();
        return total;
    }

    public void printCart() {
        System.out.println("\n***********************CART***********************");
        System.out.println("Ordered Items:");
        for (int i = 0; i < itemsOrdered.size(); i++) {
            System.out.println((i + 1) + ". " + itemsOrdered.get(i).toString());
        }
        System.out.println("Total cost: " + totalCost());
        System.out.println("***************************************************");
    }

    public Media searchById(int id) {
        for (Media m : itemsOrdered) {
            if (m.getId() == id) return m;
        }
        return null;
    }

    public Media searchByTitle(String title) {
        if (title == null) return null;
        String key = title.trim().toLowerCase();
        for (Media m : itemsOrdered) {
            String t = m.getTitle();
            if (t != null && t.toLowerCase().contains(key)) return m;
        }
        return null;
    }
}
