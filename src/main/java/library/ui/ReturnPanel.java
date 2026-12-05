package library.ui;

import javax.swing.BorderFactory;
import javax.swing.JPanel;
import java.awt.BorderLayout;

public class ReturnPanel extends JPanel {

    public ReturnPanel() {
        setLayout(new BorderLayout());
        setBackground(Style.BACKGROUND);
        setBorder(BorderFactory.createEmptyBorder(20, 24, 20, 24));
        add(Style.title("Return a book"), BorderLayout.NORTH);
        add(Style.note("Not built yet - Sara's screen"), BorderLayout.CENTER);
    }
}
