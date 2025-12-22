package hust.soict.dsai.aims.screen.controller;

import hust.soict.dsai.aims.cart.Cart;
import hust.soict.dsai.aims.media.Media;
import hust.soict.dsai.aims.media.Playable;
import javafx.beans.binding.Bindings;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

public class CartScreenController {

    private Cart cart;
    private Stage stage;

    private ObservableList<Media> backingList;
    private FilteredList<Media> filtered;

    @FXML private TableView<Media> tblMedia;
    @FXML private TableColumn<Media, Integer> colId;
    @FXML private TableColumn<Media, String> colTitle;
    @FXML private TableColumn<Media, String> colCategory;
    @FXML private TableColumn<Media, Float> colCost;

    @FXML private RadioButton rbById;
    @FXML private RadioButton rbByTitle;
    @FXML private ToggleGroup filterGroup;
    @FXML private TextField tfFilter;

    @FXML private Label lblTotalCost;
    @FXML private Label lblNumberOfItems;

    @FXML private Button btnRemove;
    @FXML private Button btnPlay;
    @FXML private Button btnPlaceOrder;

    public void setCart(Cart cart) {
        this.cart = cart;
        setupTable();
        refreshFromCart();
    }

    public void setStage(Stage stage) {
        this.stage = stage;
    }

    @FXML
    public void initialize() {
        if (tblMedia != null) {
            btnRemove.disableProperty().bind(Bindings.isNull(tblMedia.getSelectionModel().selectedItemProperty()));
            btnPlay.disableProperty().bind(Bindings.isNull(tblMedia.getSelectionModel().selectedItemProperty()));
        }

        tfFilter.textProperty().addListener((obs, o, n) -> applyFilter());
        if (filterGroup != null) {
            filterGroup.selectedToggleProperty().addListener((obs, o, n) -> applyFilter());
        }
    }

    private void setupTable() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colTitle.setCellValueFactory(new PropertyValueFactory<>("title"));
        colCategory.setCellValueFactory(new PropertyValueFactory<>("category"));
        colCost.setCellValueFactory(new PropertyValueFactory<>("cost"));

        backingList = FXCollections.observableArrayList();
        filtered = new FilteredList<>(backingList, m -> true);
        tblMedia.setItems(filtered);
    }

    private void refreshFromCart() {
        if (cart == null) return;
        backingList.setAll(cart.getItemsOrdered());
        updateSummary();
    }

    private void updateSummary() {
        lblNumberOfItems.setText(String.valueOf(cart.numberOfItems()));
        lblTotalCost.setText(String.format("%.2f $", cart.totalCost()));
    }

    private void applyFilter() {
        if (filtered == null) return;

        String q = tfFilter.getText();
        String query = (q == null) ? "" : q.trim();

        boolean byId = filterGroup.getSelectedToggle() == rbById;

        filtered.setPredicate(m -> {
            if (query.isEmpty()) return true;
            if (byId) {
                try {
                    int id = Integer.parseInt(query);
                    return m.getId() == id;
                } catch (NumberFormatException ex) {
                    return false;
                }
            } else {
                return m.getTitle() != null && m.getTitle().toLowerCase().contains(query.toLowerCase());
            }
        });
    }

    @FXML
    void onRemove(ActionEvent event) {
        Media m = tblMedia.getSelectionModel().getSelectedItem();
        if (m == null) return;
        cart.removeMedia(m);
        refreshFromCart();
    }

    @FXML
    void onPlay(ActionEvent event) {
        Media m = tblMedia.getSelectionModel().getSelectedItem();
        if (m == null) return;

        if (!(m instanceof Playable)) {
            alert(Alert.AlertType.INFORMATION, "Play", "This media cannot be played.");
            return;
        }

        try {
            ((Playable) m).play();
        } catch (Exception e) {
            alert(Alert.AlertType.ERROR, "Play error", e.getMessage());
        }
    }

    @FXML
    void onPlaceOrder(ActionEvent event) {
        cart.clearCart();
        refreshFromCart();
        alert(Alert.AlertType.INFORMATION, "Order", "Your order has been placed!");
    }

    @FXML
    void onExit(ActionEvent event) {
        if (stage != null) stage.close();
    }

    private void alert(Alert.AlertType type, String title, String content) {
        Alert a = new Alert(type);
        a.setTitle(title);
        a.setHeaderText(null);
        a.setContentText(content);
        a.showAndWait();
    }
}
