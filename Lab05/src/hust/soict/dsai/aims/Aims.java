package hust.soict.dsai.aims;

import java.util.Collections;
import java.util.Scanner;

import hust.soict.dsai.aims.cart.Cart;
import hust.soict.dsai.aims.media.Book;
import hust.soict.dsai.aims.media.CompactDisc;
import hust.soict.dsai.aims.media.DigitalVideoDisc;
import hust.soict.dsai.aims.media.Media;
import hust.soict.dsai.aims.media.Playable;
import hust.soict.dsai.aims.media.Track;
import hust.soict.dsai.aims.store.Store;

public class Aims {
    private static final Store store = new Store();
    private static final Cart cart = new Cart();
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        seedData();

        int choice;
        do {
            showMenu();
            choice = readInt("Please choose a number: 0-1-2-3: ");

            switch (choice) {
                case 1:
                    store.printStore();
                    handleStore();
                    break;
                case 2:
                    handleUpdateStore();
                    break;
                case 3:
                    cart.printCart();
                    handleCart();
                    break;
                case 0:
                    System.out.println("Exit.");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 0);
    }

    public static void showMenu() {
        System.out.println("\nAIMS: ");
        System.out.println("--------------------------------");
        System.out.println("1. View store");
        System.out.println("2. Update store");
        System.out.println("3. See current cart");
        System.out.println("0. Exit");
        System.out.println("--------------------------------");
    }

    public static void storeMenu() {
        System.out.println("\nOptions: ");
        System.out.println("--------------------------------");
        System.out.println("1. See a media’s details");
        System.out.println("2. Add a media to cart");
        System.out.println("3. Play a media");
        System.out.println("4. See current cart");
        System.out.println("0. Back");
        System.out.println("--------------------------------");
    }

    public static void mediaDetailsMenu(boolean canPlay) {
        System.out.println("\nOptions: ");
        System.out.println("--------------------------------");
        System.out.println("1. Add to cart");
        if (canPlay) System.out.println("2. Play");
        System.out.println("0. Back");
        System.out.println("--------------------------------");
    }

    public static void cartMenu() {
        System.out.println("\nOptions: ");
        System.out.println("--------------------------------");
        System.out.println("1. Filter medias in cart");
        System.out.println("2. Sort medias in cart");
        System.out.println("3. Remove media from cart");
        System.out.println("4. Play a media");
        System.out.println("5. Place order");
        System.out.println("0. Back");
        System.out.println("--------------------------------");
    }

    private static void handleStore() {
        int c;
        do {
            storeMenu();
            c = readInt("Please choose a number: 0-1-2-3-4: ");

            switch (c) {
                case 1: {
                    String title = readLine("Enter the title: ");
                    Media m = store.searchByTitle(title);
                    if (m == null) {
                        System.out.println("Not found.");
                        break;
                    }
                    System.out.println(m);

                    boolean canPlay = (m instanceof Playable);
                    int d;
                    do {
                        mediaDetailsMenu(canPlay);
                        d = readInt("Please choose a number: 0-1" + (canPlay ? "-2" : "") + ": ");
                        if (d == 1) {
                            cart.addMedia(m);
                            if (m instanceof DigitalVideoDisc) {
                                System.out.println("Number of DVDs in cart: " + countDVDsInCart());
                            }
                        } else if (d == 2 && canPlay) {
                            ((Playable) m).play();
                        } else if (d != 0) {
                            System.out.println("Invalid choice!");
                        }
                    } while (d != 0);
                    break;
                }
                case 2: {
                    String title = readLine("Enter the title: ");
                    Media m = store.searchByTitle(title);
                    if (m == null) {
                        System.out.println("Not found.");
                        break;
                    }
                    cart.addMedia(m);
                    if (m instanceof DigitalVideoDisc) {
                        System.out.println("Number of DVDs in cart: " + countDVDsInCart());
                    }
                    break;
                }
                case 3: {
                    String title = readLine("Enter the title: ");
                    Media m = store.searchByTitle(title);
                    if (m == null) {
                        System.out.println("Not found.");
                        break;
                    }
                    if (m instanceof Playable) ((Playable) m).play();
                    else System.out.println("This media is not playable.");
                    break;
                }
                case 4:
                    cart.printCart();
                    handleCart();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (c != 0);
    }

    private static void handleCart() {
        int c;
        do {
            cartMenu();
            c = readInt("Please choose a number: 0-1-2-3-4-5: ");

            switch (c) {
                case 1: {
                    int f;
                    System.out.println("\nFilter by:");
                    System.out.println("1. By id");
                    System.out.println("2. By title");
                    f = readInt("Choose: 1-2: ");
                    if (f == 1) {
                        int id = readInt("Enter id: ");
                        Media m = cart.searchById(id);
                        System.out.println(m == null ? "Not found." : m);
                    } else if (f == 2) {
                        String title = readLine("Enter title: ");
                        Media m = cart.searchByTitle(title);
                        System.out.println(m == null ? "Not found." : m);
                    } else {
                        System.out.println("Invalid choice!");
                    }
                    break;
                }
                case 2: {
                    int s;
                    System.out.println("\nSort by:");
                    System.out.println("1. By title");
                    System.out.println("2. By cost");
                    s = readInt("Choose: 1-2: ");
                    if (s == 1) {
                        Collections.sort(cart.getItemsOrdered(), Media.COMPARE_BY_TITLE_COST);
                        cart.printCart();
                    } else if (s == 2) {
                        Collections.sort(cart.getItemsOrdered(), Media.COMPARE_BY_COST_TITLE);
                        cart.printCart();
                    } else {
                        System.out.println("Invalid choice!");
                    }
                    break;
                }
                case 3: {
                    int id = readInt("Enter id: ");
                    Media m = cart.searchById(id);
                    if (m == null) System.out.println("Not found.");
                    else cart.removeMedia(m);
                    break;
                }
                case 4: {
                    String title = readLine("Enter the title: ");
                    Media m = cart.searchByTitle(title);
                    if (m == null) System.out.println("Not found.");
                    else if (m instanceof Playable) ((Playable) m).play();
                    else System.out.println("This media is not playable.");
                    break;
                }
                case 5:
                    System.out.println("An order is created.");
                    cart.getItemsOrdered().clear();
                    System.out.println("Your cart is now empty.");
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (c != 0);
    }

    private static void handleUpdateStore() {
        int c;
        do {
            System.out.println("\nUpdate store: ");
            System.out.println("--------------------------------");
            System.out.println("1. Add media to store");
            System.out.println("2. Remove media from store");
            System.out.println("0. Back");
            System.out.println("--------------------------------");

            c = readInt("Please choose a number: 0-1-2: ");

            switch (c) {
                case 1:
                    addMediaToStoreFlow();
                    break;
                case 2: {
                    String title = readLine("Enter the title: ");
                    Media m = store.searchByTitle(title);
                    if (m == null) System.out.println("Not found.");
                    else store.removeMedia(m);
                    break;
                }
                case 0:
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (c != 0);
    }

    private static void addMediaToStoreFlow() {
        System.out.println("\nChoose media type:");
        System.out.println("1. DVD");
        System.out.println("2. Book");
        System.out.println("3. CD");
        int t = readInt("Type: 1-2-3: ");

        switch (t) {
            case 1: {
                String title = readLine("Title: ");
                String category = readLine("Category: ");
                String director = readLine("Director: ");
                int length = readInt("Length: ");
                float cost = readFloat("Cost: ");
                store.addMedia(new DigitalVideoDisc(title, category, director, length, cost));
                break;
            }
            case 2: {
                int id = readInt("Id: ");
                String title = readLine("Title: ");
                String category = readLine("Category: ");
                float cost = readFloat("Cost: ");
                Book b = new Book(id, title, category, cost);

                int n = readInt("How many authors? ");
                for (int i = 0; i < n; i++) b.addAuthor(readLine("Author " + (i + 1) + ": "));
                store.addMedia(b);
                break;
            }
            case 3: {
                int id = readInt("Id: ");
                String title = readLine("Title: ");
                String category = readLine("Category: ");
                String director = readLine("Director: ");
                float cost = readFloat("Cost: ");
                String artist = readLine("Artist: ");

                CompactDisc cd = new CompactDisc(id, title, category, cost, director, 0, artist);

                int n = readInt("How many tracks? ");
                for (int i = 0; i < n; i++) {
                    String tt = readLine("Track title " + (i + 1) + ": ");
                    int len = readInt("Track length: ");
                    cd.addTrack(new Track(tt, len));
                }
                store.addMedia(cd);
                break;
            }
            default:
                System.out.println("Invalid type!");
        }
    }

    private static int countDVDsInCart() {
        int cnt = 0;
        for (Media m : cart.getItemsOrdered()) if (m instanceof DigitalVideoDisc) cnt++;
        return cnt;
    }

    private static void seedData() {
        store.addMedia(new DigitalVideoDisc("The Lion King", "Animation", "Roger Allers", 87, 19.95f));
        store.addMedia(new DigitalVideoDisc("Star Wars", "Science Fiction", "George Lucas", 124, 24.95f));
        store.addMedia(new DigitalVideoDisc("Aladdin", "Animation", "John Musker", 90, 18.99f));

        Book b = new Book(10, "Clean Code", "Programming", 30.0f);
        b.addAuthor("Robert C. Martin");
        store.addMedia(b);

        CompactDisc cd = new CompactDisc(20, "Greatest Hits", "Music", 12.5f, "N/A", 0, "Some Artist");
        cd.addTrack(new Track("Track 1", 200));
        cd.addTrack(new Track("Track 2", 180));
        store.addMedia(cd);
    }

    private static int readInt(String msg) {
        System.out.print(msg);
        while (!sc.hasNextInt()) {
            sc.nextLine();
            System.out.print("Enter an integer: ");
        }
        int v = sc.nextInt();
        sc.nextLine();
        return v;
    }

    private static float readFloat(String msg) {
        System.out.print(msg);
        while (!sc.hasNextFloat()) {
            sc.nextLine();
            System.out.print("Enter a number: ");
        }
        float v = sc.nextFloat();
        sc.nextLine();
        return v;
    }

    private static String readLine(String msg) {
        System.out.print(msg);
        return sc.nextLine();
    }
}
