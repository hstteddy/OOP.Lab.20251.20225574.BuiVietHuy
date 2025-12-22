package hust.soict.dsai.aims.screen;

import hust.soict.dsai.aims.media.Book;
import hust.soict.dsai.aims.store.Store;

import javax.swing.*;
import java.awt.*;

public class AddBookToStoreScreen extends JFrame {
	private static final long serialVersionUID = 1L;
    private final Store store;

    private final JTextField tfId = new JTextField();
    private final JTextField tfTitle = new JTextField();
    private final JTextField tfCategory = new JTextField();
    private final JTextField tfCost = new JTextField();
    private final JTextField tfAuthors = new JTextField();

    public AddBookToStoreScreen(Store store) {
        this.store = store;

        setTitle("Add Book");
        setSize(520, 260);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel form = new JPanel(new GridLayout(5, 2, 10, 10));
        form.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        form.add(new JLabel("ID (int):"));
        form.add(tfId);

        form.add(new JLabel("Title:"));
        form.add(tfTitle);

        form.add(new JLabel("Category:"));
        form.add(tfCategory);

        form.add(new JLabel("Cost (float):"));
        form.add(tfCost);

        form.add(new JLabel("Authors (comma-separated):"));
        form.add(tfAuthors);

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
            int id = Integer.parseInt(tfId.getText().trim());
            String title = tfTitle.getText().trim();
            String category = tfCategory.getText().trim();
            float cost = Float.parseFloat(tfCost.getText().trim());

            if (title.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Title cannot be empty.");
                return;
            }

            Book b = new Book(id, title, category.isEmpty() ? null : category, cost);

            String authors = tfAuthors.getText().trim();
            if (!authors.isEmpty()) {
                for (String a : authors.split(",")) {
                    String name = a.trim();
                    if (!name.isEmpty()) b.addAuthor(name);
                }
            }

            store.addMedia(b);
            JOptionPane.showMessageDialog(this, "Book added to store.");
            dispose();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid ID/Cost format.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }
}
