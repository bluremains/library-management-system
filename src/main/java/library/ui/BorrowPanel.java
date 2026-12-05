package library.ui;

import javax.swing.BorderFactory;
import javax.swing.JPanel;
import java.awt.BorderLayout;

public class BorrowPanel extends JPanel {

    public BorrowPanel() {
        setLayout(new BorderLayout());
        setBackground(Style.BACKGROUND);
        setBorder(BorderFactory.createEmptyBorder(20, 24, 20, 24));
        add(Style.title("Borrow a book"), BorderLayout.NORTH);
        add(Style.note("Not built yet - Nour's screen"), BorderLayout.CENTER);
    }
}
