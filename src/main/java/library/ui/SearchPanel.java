package library.ui;

import javax.swing.BorderFactory;
import javax.swing.JPanel;
import java.awt.BorderLayout;

public class SearchPanel extends JPanel {

    public SearchPanel() {
        setLayout(new BorderLayout());
        setBackground(Style.BACKGROUND);
        setBorder(BorderFactory.createEmptyBorder(20, 24, 20, 24));
        add(Style.title("Search books"), BorderLayout.NORTH);
        add(Style.note("Not built yet - Joud's screen"), BorderLayout.CENTER);
    }
}
