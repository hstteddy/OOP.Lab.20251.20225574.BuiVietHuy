package hust.soict.dsai.aims.screen;

import hust.soict.dsai.aims.cart.Cart;
import hust.soict.dsai.aims.screen.controller.CartScreenController;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class CartScreen {
    private final Stage stage = new Stage();
    private final Cart cart;

    public CartScreen(Cart cart) {
        this.cart = cart;
        init();
    }

    private void init() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/hust/soict/dsai/aims/screen/cart.fxml"));
            Parent root = loader.load();

            CartScreenController controller = loader.getController();
            controller.setCart(cart);
            controller.setStage(stage);

            stage.setTitle("AIMS - Cart");
            stage.setScene(new Scene(root, 900, 600));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void show() {
        stage.show();
    }
}
