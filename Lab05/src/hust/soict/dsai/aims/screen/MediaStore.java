package hust.soict.dsai.aims.screen;

import java.awt.Font;
import java.util.function.Consumer;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

import hust.soict.dsai.aims.media.Media;
import hust.soict.dsai.aims.media.Playable;

public class MediaStore extends JPanel {
    private static final long serialVersionUID = 1L;

    private final Media media;

    public MediaStore(Media media, Consumer<Media> onAddToCart, Consumer<Media> onPlay) {
        this.media = media;

        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBorder(BorderFactory.createEtchedBorder());

        JLabel title = new JLabel(this.media.getTitle());
        title.setFont(new Font(title.getFont().getName(), Font.BOLD, 16));
        add(title);

        add(Box.createVerticalStrut(6));

        JLabel cost = new JLabel(String.format("%.2f $", this.media.getCost()));
        add(cost);

        add(Box.createVerticalStrut(10));

        JButton btnAddToCart = new JButton("Add to cart");
        add(btnAddToCart);
        btnAddToCart.addActionListener(e -> {
            if (onAddToCart != null) onAddToCart.accept(this.media);
        });

        if (this.media instanceof Playable) {
            add(Box.createVerticalStrut(6));
            JButton btnPlay = new JButton("Play");
            add(btnPlay);
            btnPlay.addActionListener(e -> {
                if (onPlay != null) onPlay.accept(this.media);
            });
        }
    }

    public Media getMedia() {
        return media;
    }
}
