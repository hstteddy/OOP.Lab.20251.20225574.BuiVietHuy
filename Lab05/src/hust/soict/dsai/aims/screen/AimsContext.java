package hust.soict.dsai.aims.screen;

import hust.soict.dsai.aims.cart.Cart;
import hust.soict.dsai.aims.store.Store;

public final class AimsContext {
    private static final Store store = new Store();
    private static final Cart cart = new Cart();

    private AimsContext() {}

    public static Store getStore() { return store; }
    public static Cart getCart() { return cart; }
}
