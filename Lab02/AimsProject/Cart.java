package Lab03.AimsProject;

public class Cart {
    public static final int MAX_NUMBERS_ORDERED = 20;

    private DigitalVideoDisc[] itemsOrdered = new DigitalVideoDisc[MAX_NUMBERS_ORDERED];
    private int qtyOrdered = 0;

    // ====== Add 1 disc (giữ như Lab2) ======
    public void addDigitalVideoDisc(DigitalVideoDisc disc) {
        if (disc == null) {
            System.out.println("Cannot add a null disc.");
            return;
        }

        if (qtyOrdered < MAX_NUMBERS_ORDERED) {
            itemsOrdered[qtyOrdered] = disc;
            qtyOrdered++;

            if (qtyOrdered == MAX_NUMBERS_ORDERED) {
                System.out.println("The disc has been added. The cart is almost full!");
            } else {
                System.out.println("The disc has been added.");
            }
        } else {
            System.out.println("The cart is full. Cannot add more discs.");
        }
    }

    // ====== Lab03: Overloading - add 2 discs ======
    public void addDigitalVideoDisc(DigitalVideoDisc disc1, DigitalVideoDisc disc2) {
        addDigitalVideoDisc(disc1);
        addDigitalVideoDisc(disc2);
    }

    // ====== Lab03: Overloading - add a list (array) ======
    public void addDigitalVideoDisc(DigitalVideoDisc[] dvdList) {
        if (dvdList == null) {
            System.out.println("dvdList is null.");
            return;
        }
        for (DigitalVideoDisc dvd : dvdList) {
            addDigitalVideoDisc(dvd);
        }
    }

    // ====== Lab03 (optional but recommended): varargs ======
    public void addDigitalVideoDisc(DigitalVideoDisc... dvds) {
        if (dvds == null) {
            System.out.println("dvds is null.");
            return;
        }
        for (DigitalVideoDisc dvd : dvds) {
            addDigitalVideoDisc(dvd);
        }
    }

    // ====== Remove disc ======
    public void removeDigitalVideoDisc(DigitalVideoDisc disc) {
        if (disc == null) {
            System.out.println("Cannot remove a null disc.");
            return;
        }

        int foundIndex = -1;
        for (int i = 0; i < qtyOrdered; i++) {
            if (itemsOrdered[i] == disc) { // Lab2/Lab3 thường dùng so sánh tham chiếu
                foundIndex = i;
                break;
            }
        }

        if (foundIndex == -1) {
            System.out.println("Disc not found in cart.");
            return;
        }

        // shift left
        for (int j = foundIndex; j < qtyOrdered - 1; j++) {
            itemsOrdered[j] = itemsOrdered[j + 1];
        }
        itemsOrdered[qtyOrdered - 1] = null;
        qtyOrdered--;

        System.out.println("The disc has been removed.");
    }

    // ====== Total cost ======
    public float totalCost() {
        float total = 0.0f;
        for (int i = 0; i < qtyOrdered; i++) {
            total += itemsOrdered[i].getCost();
        }
        return total;
    }

    // ====== Lab03: Print cart ======
    public void printCart() {
        System.out.println("\n***********************CART***********************");
        System.out.println("Ordered Items:");

        for (int i = 0; i < qtyOrdered; i++) {
            // itemsOrdered[i].toString() sẽ được gọi tự động
            System.out.println((i + 1) + ". " + itemsOrdered[i]);
        }

        System.out.printf("Total cost: %.2f $%n", totalCost());
        System.out.println("***************************************************");
    }

    // Nếu đề/test gọi print() thay vì printCart()
    public void print() {
        printCart();
    }

    // ====== Lab03: Search by ID ======
    public DigitalVideoDisc searchByID(int id) {
        for (int i = 0; i < qtyOrdered; i++) {
            if (itemsOrdered[i].getId() == id) {
                return itemsOrdered[i];
            }
        }
        return null;
    }

    // ====== Lab03: Search by title ======
    public DigitalVideoDisc searchByTitle(String title) {
        if (title == null) return null;

        for (int i = 0; i < qtyOrdered; i++) {
            if (itemsOrdered[i].isMatch(title)) {
                return itemsOrdered[i];
            }
        }
        return null;
    }

    // ====== Helpers (optional) ======
    public int getQtyOrdered() {
        return qtyOrdered;
    }

    public DigitalVideoDisc[] getItemsOrdered() {
        return itemsOrdered;
    }
}
