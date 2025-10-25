package Lab02.AimsProject;

public class Aims {
    public static void main(String[] args) {
        Cart cart = new Cart();
        DigitalVideoDisc dvd1 = new DigitalVideoDisc("Title 1");
        DigitalVideoDisc dvd2 = new DigitalVideoDisc("Title 2");
        DigitalVideoDisc dvd3 = new DigitalVideoDisc("Title 3");

        cart.addDigitalVideoDisc(dvd1);
        cart.addDigitalVideoDisc(dvd2);
        cart.addDigitalVideoDisc(dvd3);

        System.out.println("Removing Title 2...");
        cart.removeDigitalVideoDisc(dvd2);

        System.out.println("Trying to remove Title 2 again...");
        cart.removeDigitalVideoDisc(dvd2);

        System.out.println("Current total cost: " + cart.totalCost());
    }
}
