package hust.soict.dsai.aims.screen;

import hust.soict.dsai.aims.media.CompactDisc;
import hust.soict.dsai.aims.media.Track;
import hust.soict.dsai.aims.store.Store;

import javax.swing.*;
import java.awt.*;

public class AddCompactDiscToStoreScreen extends JFrame {
	private static final long serialVersionUID = 1L;
    private final Store store;

    private final JTextField tfId = new JTextField();
    private final JTextField tfTitle = new JTextField();
    private final JTextField tfCategory = new JTextField();
    private final JTextField tfDirector = new JTextField();
    private final JTextField tfCost = new JTextField();
    private final JTextField tfArtist = new JTextField();
    private final JTextArea taTracks = new JTextArea(6, 30);

    public AddCompactDiscToStoreScreen(Store store) {
        this.store = store;

        setTitle("Add Compact Disc");
        setSize(620, 420);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel form = new JPanel(new GridLayout(6, 2, 10, 10));
        form.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        form.add(new JLabel("ID (int):"));
        form.add(tfId);

        form.add(new JLabel("Title:"));
        form.add(tfTitle);

        form.add(new JLabel("Category:"));
        form.add(tfCategory);

        form.add(new JLabel("Director:"));
        form.add(tfDirector);

        form.add(new JLabel("Cost (float):"));
        form.add(tfCost);

        form.add(new JLabel("Artist:"));
        form.add(tfArtist);

        JPanel tracksPanel = new JPanel(new BorderLayout());
        tracksPanel.setBorder(BorderFactory.createTitledBorder("Tracks (one per line: title,length)"));
        taTracks.setLineWrap(true);
        taTracks.setWrapStyleWord(true);
        tracksPanel.add(new JScrollPane(taTracks), BorderLayout.CENTER);

        JButton btnAdd = new JButton("Add");
        JButton btnCancel = new JButton("Cancel");

        btnAdd.addActionListener(e -> onAdd());
        btnCancel.addActionListener(e -> dispose());

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttons.add(btnAdd);
        buttons.add(btnCancel);

        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(form, BorderLayout.NORTH);
        getContentPane().add(tracksPanel, BorderLayout.CENTER);
        getContentPane().add(buttons, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void onAdd() {
        try {
            int id = Integer.parseInt(tfId.getText().trim());
            String title = tfTitle.getText().trim();
            String category = tfCategory.getText().trim();
            String director = tfDirector.getText().trim();
            float cost = Float.parseFloat(tfCost.getText().trim());
            String artist = tfArtist.getText().trim();

            if (title.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Title cannot be empty.");
                return;
            }

            CompactDisc cd = new CompactDisc(
                    id,
                    title,
                    category.isEmpty() ? null : category,
                    cost,
                    director.isEmpty() ? null : director,
                    0,
                    artist.isEmpty() ? null : artist
            );

            String raw = taTracks.getText().trim();
            if (!raw.isEmpty()) {
                String[] lines = raw.split("\\r?\\n");
                for (String line : lines) {
                    String s = line.trim();
                    if (s.isEmpty()) continue;

                    String[] parts = s.split(",");
                    if (parts.length != 2) {
                        JOptionPane.showMessageDialog(this, "Invalid track line: " + line);
                        return;
                    }
                    String tTitle = parts[0].trim();
                    int tLen = Integer.parseInt(parts[1].trim());
                    cd.addTrack(new Track(tTitle, tLen));
                }
            }

            store.addMedia(cd);
            JOptionPane.showMessageDialog(this, "Compact disc added to store.");
            dispose();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid number format (ID/Cost/Track length).");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }
}
