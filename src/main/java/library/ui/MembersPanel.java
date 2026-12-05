package library.ui;

import javax.swing.BorderFactory;
import javax.swing.JPanel;
import java.awt.BorderLayout;

public class MembersPanel extends JPanel {

    public MembersPanel() {
        setLayout(new BorderLayout());
        setBackground(Style.BACKGROUND);
        setBorder(BorderFactory.createEmptyBorder(20, 24, 20, 24));
        add(Style.title("Members"), BorderLayout.NORTH);
        add(Style.note("Not built yet - Mona's screen"), BorderLayout.CENTER);
    }
}
