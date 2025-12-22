package hust.soict.dsai.aims.cart;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import javax.naming.LimitExceededException;

import hust.soict.dsai.aims.media.Media;

public class Cart {
    public static final int MAX_NUMBERS_ORDERED = 20;

    private final List<Media> itemsOrdered = new ArrayList<>();

    public List<Media> getItemsOrdered() {
        return Collections.unmodifiableList(itemsOrdered);
    }

    public boolean addMedia(Media media) throws LimitExceededException {
        if (media == null) return false;

        if (itemsOrdered.size() >= MAX_NUMBERS_ORDERED) {
            throw new LimitExceededException("The cart is almost full.");
        }

        itemsOrdered.add(media);
        return true;
    }

    public boolean removeMedia(Media media) {
        if (media == null) return false;
        return itemsOrdered.remove(media);
    }

    public int numberOfItems() {
        return itemsOrdered.size();
    }

    public void clearCart() {
        itemsOrdered.clear();
    }

    public float totalCost() {
        float sum = 0f;
        for (Media m : itemsOrdered) sum += m.getCost();
        return sum;
    }

    public Media searchByID(int id) {
        for (Media m : itemsOrdered) {
            if (m.getId() == id) return m;
        }
        return null;
    }

    public Media searchById(int id) {
        return searchByID(id);
    }

    public Media searchByTitle(String title) {
        String t = safe(title).toLowerCase();
        for (Media m : itemsOrdered) {
            if (safe(m.getTitle()).toLowerCase().contains(t)) return m;
        }
        return null;
    }

    public void sortByTitle() {
        itemsOrdered.sort(
            Comparator.comparing((Media m) -> safe(m.getTitle()).toLowerCase())
                      .thenComparing(Media::getCost)
        );
    }

    public void sortByCost() {
        itemsOrdered.sort(
            Comparator.comparing(Media::getCost)
                      .thenComparing(m -> safe(m.getTitle()).toLowerCase())
        );
    }

    private static String safe(String s) {
        return s == null ? "" : s;
    }
}
