package hust.soict.dsai.aims.store;

import java.util.ArrayList;
import hust.soict.dsai.aims.media.Media;

public class Store {
    private ArrayList<Media> itemsInStore = new ArrayList<>();

    public ArrayList<Media> getItemsInStore() {
        return itemsInStore;
    }

    public void addMedia(Media media) {
        if (media == null) return;

        if (itemsInStore.contains(media)) {
            System.out.println("This item is already in the store.");
            return;
        }

        itemsInStore.add(media);
        System.out.println("The item has been added to the store.");
    }

    public void removeMedia(Media media) {
        if (media == null) return;

        if (itemsInStore.remove(media)) {
            System.out.println("The item has been removed from the store.");
        } else {
            System.out.println("Item not found in store.");
        }
    }

    public void printStore() {
        System.out.println("\n***********************STORE***********************");
        for (int i = 0; i < itemsInStore.size(); i++) {
            System.out.println((i + 1) + ". " + itemsInStore.get(i));
        }
        System.out.println("***************************************************");
    }

    public Media searchById(int id) {
        for (Media m : itemsInStore) {
            if (m.getId() == id) return m;
        }
        return null;
    }

    public Media searchByTitle(String title) {
        if (title == null) return null;
        String key = title.trim().toLowerCase();
        for (Media m : itemsInStore) {
            String t = m.getTitle();
            if (t != null && t.toLowerCase().contains(key)) return m;
        }
        return null;
    }
}
