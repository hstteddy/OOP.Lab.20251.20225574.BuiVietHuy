package hust.soict.dsai.aims.screen;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;

import javax.naming.LimitExceededException;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

import hust.soict.dsai.aims.media.Media;
import hust.soict.dsai.aims.media.Playable;
import hust.soict.dsai.aims.store.Store;

import javafx.application.Platform;
import javafx.embed.swing.JFXPanel;

public class StoreScreen extends JFrame {
    private static final long serialVersionUID = 1L;

    private final Store store;

    private static volatile boolean fxInited = false;

    public StoreScreen(Store store) {
        this.store = store;

        setTitle("AIMS - Store");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JMenuBar menuBar = new JMenuBar();
        JMenu menu = new JMenu("Options");

        JMenuItem viewStore = new JMenuItem("View store");
        menu.add(viewStore);

        JMenuItem viewCart = new JMenuItem("View cart");
        menu.add(viewCart);

        // ✅ NỐI THẬT: mở CartScreen (JavaFX)
        viewCart.addActionListener(e -> openCartScreen());

        menuBar.add(menu);
        setJMenuBar(menuBar);

        getContentPane().setLayout(new BorderLayout(0, 0));
        getContentPane().add(createNorth(), BorderLayout.NORTH);
        getContentPane().add(new JScrollPane(createCenter()), BorderLayout.CENTER);

        setSize(1024, 600);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private JPanel createNorth() {
        JPanel north = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JLabel title = new JLabel("AIMS STORE");
        title.setFont(new Font(title.getFont().getName(), Font.BOLD, 26));
        north.add(title);
        return north;
    }

    private JPanel createCenter() {
        JPanel center = new JPanel(new GridLayout(0, 3, 10, 10));
        if (store != null && store.getItemsInStore() != null) {
            for (Media m : store.getItemsInStore()) {
                center.add(new MediaStore(m, this::handleAddToCart, this::handlePlay));
            }
        }
        return center;
    }

    private void handleAddToCart(Media media) {
        try {
            AimsContext.getCart().addMedia(media);
            JOptionPane.showMessageDialog(this, "Added to cart: " + media.getTitle());
        } catch (LimitExceededException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Cart full", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Add to cart failed: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void handlePlay(Media media) {
        if (!(media instanceof Playable)) {
            JOptionPane.showMessageDialog(this, "This media cannot be played.");
            return;
        }
        try {
            ((Playable) media).play();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Player error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private static void initFxOnce() {
        if (fxInited) return;
        fxInited = true;
        new JFXPanel();
    }

    private void openCartScreen() {
        initFxOnce();
        Platform.runLater(() -> {
            try {
                CartScreen cs = new CartScreen(AimsContext.getCart());
                cs.show();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });
    }
}
