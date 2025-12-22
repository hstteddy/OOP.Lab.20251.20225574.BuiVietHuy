package hust.soict.dsai.aims.screen;

import hust.soict.dsai.aims.media.DigitalVideoDisc;
import hust.soict.dsai.aims.store.Store;

import javax.swing.*;
import java.awt.*;

public class AddDigitalVideoDiscToStoreScreen extends JFrame {
	private static final long serialVersionUID = 1L;
    private final Store store;

    private final JTextField tfTitle = new JTextField();
    private final JTextField tfCategory = new JTextField();
    private final JTextField tfDirector = new JTextField();
    private final JTextField tfLength = new JTextField();
    private final JTextField tfCost = new JTextField();

    public AddDigitalVideoDiscToStoreScreen(Store store) {
        this.store = store;

        setTitle("Add Digital Video Disc");
        setSize(520, 260);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel form = new JPanel(new GridLayout(5, 2, 10, 10));
        form.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        form.add(new JLabel("Title:"));
        form.add(tfTitle);

        form.add(new JLabel("Category:"));
        form.add(tfCategory);

        form.add(new JLabel("Director:"));
        form.add(tfDirector);

        form.add(new JLabel("Length (int):"));
        form.add(tfLength);

        form.add(new JLabel("Cost (float):"));
        form.add(tfCost);

        JButton btnAdd = new JButton("Add");
        JButton btnCancel = new JButton("Cancel");

        btnAdd.addActionListener(e -> onAdd());
        btnCancel.addActionListener(e -> dispose());

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttons.add(btnAdd);
        buttons.add(btnCancel);

        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(form, BorderLayout.CENTER);
        getContentPane().add(buttons, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void onAdd() {
        try {
            String title = tfTitle.getText().trim();
            String category = tfCategory.getText().trim();
            String director = tfDirector.getText().trim();
            int length = Integer.parseInt(tfLength.getText().trim());
            float cost = Float.parseFloat(tfCost.getText().trim());

            if (title.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Title cannot be empty.");
                return;
            }

            DigitalVideoDisc dvd = new DigitalVideoDisc(
                    title,
                    category.isEmpty() ? null : category,
                    director.isEmpty() ? null : director,
                    length,
                    cost
            );

            store.addMedia(dvd);
            JOptionPane.showMessageDialog(this, "DVD added to store.");
            dispose();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid Length/Cost format.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }
}
