package hust.soict.dsai.aims;

import javax.naming.LimitExceededException;
import javax.swing.SwingUtilities;

import hust.soict.dsai.aims.media.Book;
import hust.soict.dsai.aims.media.CompactDisc;
import hust.soict.dsai.aims.media.DigitalVideoDisc;
import hust.soict.dsai.aims.screen.StoreScreen;
import hust.soict.dsai.aims.store.Store;

public class AimsGUI {
    public static void main(String[] args) throws LimitExceededException {
        Store store = new Store();


        DigitalVideoDisc dvd1 = new DigitalVideoDisc("The Lion King");
        store.addMedia(dvd1);

       
        Book book1 = new Book(2, "Clean Code", "Programming", 25.0f);
        book1.addAuthor("Robert C. Martin");
        store.addMedia(book1);

        CompactDisc cd1 = new CompactDisc(3, "Greatest Hits", "Music", 15.0f, "Unknown", 60, "Some Artist");
        store.addMedia(cd1);

        SwingUtilities.invokeLater(() -> new StoreScreen(store));
    }
}
