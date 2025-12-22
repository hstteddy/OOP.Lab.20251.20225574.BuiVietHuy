package hust.soict.dsai.aims;

import hust.soict.dsai.aims.cart.Cart;
import hust.soict.dsai.aims.media.DigitalVideoDisc;

public class Aims {
    public static void main(String[] args) {
        Cart cart = new Cart();

        DigitalVideoDisc dvd1 = new DigitalVideoDisc("The Lion King");
        dvd1.setCategory("Animation");
        dvd1.setDirector("Roger Allers");
        dvd1.setLength(87);
        dvd1.setCost(19.95f);

        DigitalVideoDisc dvd2 = new DigitalVideoDisc("Star Wars");
        dvd2.setCategory("Science Fiction");
        dvd2.setDirector("George Lucas");
        dvd2.setLength(124);
        dvd2.setCost(24.95f);

        DigitalVideoDisc dvd3 = new DigitalVideoDisc("Aladdin");
        dvd3.setCategory("Animation");
        dvd3.setDirector("John Musker");
        dvd3.setLength(90);
        dvd3.setCost(18.99f);

        cart.addDigitalVideoDisc(dvd1);
        cart.addDigitalVideoDisc(dvd2, dvd3);

        DigitalVideoDisc dvd4 = new DigitalVideoDisc("Inception");
        dvd4.setCost(20.00f);
        DigitalVideoDisc dvd5 = new DigitalVideoDisc("Interstellar");
        dvd5.setCost(22.00f);

        DigitalVideoDisc[] dvdList = { dvd4, dvd5 };
        cart.addDigitalVideoDisc(dvdList);

        cart.printCart();

        int idToFind = dvd1.getId();
        DigitalVideoDisc foundById = cart.searchByID(idToFind);
        if (foundById != null) {
            System.out.println("Found by ID " + idToFind + ": " + foundById);
        } else {
            System.out.println("No match for ID " + idToFind);
        }

        String titleToFind = "Star";
        DigitalVideoDisc foundByTitle = cart.searchByTitle(titleToFind);
        if (foundByTitle != null) {
            System.out.println("Found by title \"" + titleToFind + "\": " + foundByTitle);
        } else {
            System.out.println("No match for title \"" + titleToFind + "\"");
        }

        cart.removeDigitalVideoDisc(dvd2);
        cart.printCart();
    }
}
