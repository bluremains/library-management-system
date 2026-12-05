package library.ui;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.BorderLayout;

public class LoginFrame extends JFrame {

    public LoginFrame() {
        setTitle("Library System - Login");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(460, 360);
        setLocationRelativeTo(null);

        JPanel content = new JPanel(new BorderLayout());
        content.setBackground(Style.BACKGROUND);
        content.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        content.add(Style.title("Login"), BorderLayout.NORTH);
        content.add(Style.note("Not built yet - Jedaa and Basmala's screen"), BorderLayout.CENTER);

        JButton enter = Style.button("Enter (temporary)");
        enter.addActionListener(e -> {
            new MainFrame().setVisible(true);
            dispose();
        });
        content.add(enter, BorderLayout.SOUTH);

        add(content);
    }
}
