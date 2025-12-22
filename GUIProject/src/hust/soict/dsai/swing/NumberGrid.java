package hust.soict.dsai.swing;

import java.awt.BorderLayout;
import java.awt.ComponentOrientation;
import java.awt.Container;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class NumberGrid extends JFrame {
    private static final long serialVersionUID = 1L;

    private final JButton[] btnNumbers = new JButton[10];
    private final JButton btnDelete = new JButton("DEL");
    private final JButton btnReset  = new JButton("C");

    private final JTextField tfDisplay = new JTextField();
    private final JPanel panelButtons = new JPanel(new GridLayout(4, 3)); 

    public NumberGrid() {
        super("Number Grid");

        tfDisplay.setEditable(false);
        tfDisplay.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        Container cp = getContentPane();
        cp.setLayout(new BorderLayout());
        cp.add(tfDisplay, BorderLayout.NORTH);
        cp.add(panelButtons, BorderLayout.CENTER);

        addButtons();

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(240, 240);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void addButtons() {
        ButtonListener listener = new ButtonListener();

        for (int i = 1; i <= 9; i++) {
            btnNumbers[i] = new JButton(String.valueOf(i));
            btnNumbers[i].addActionListener(listener);
            panelButtons.add(btnNumbers[i]);
        }

        btnDelete.addActionListener(listener);
        panelButtons.add(btnDelete);

        btnNumbers[0] = new JButton("0");
        btnNumbers[0].addActionListener(listener);
        panelButtons.add(btnNumbers[0]);

        btnReset.addActionListener(listener);
        panelButtons.add(btnReset);
    }

    private class ButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String cmd = e.getActionCommand();

            if (cmd.length() == 1 && Character.isDigit(cmd.charAt(0))) {
                tfDisplay.setText(tfDisplay.getText() + cmd);
                return;
            }

            if ("DEL".equals(cmd)) {
                String s = tfDisplay.getText();
                if (!s.isEmpty()) {
                    tfDisplay.setText(s.substring(0, s.length() - 1));
                }
                return;
            }

            tfDisplay.setText("");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(NumberGrid::new);
    }
}
