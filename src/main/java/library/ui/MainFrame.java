package library.ui;

import library.util.Session;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import javax.swing.BorderFactory;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;

public class MainFrame extends JFrame {

    public MainFrame() {
        setTitle("Library Management System");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1000, 640);
        setMinimumSize(new Dimension(860, 540));
        setLocationRelativeTo(null);

        JLabel logo = new JLabel("Library System");
        logo.setFont(new Font("SansSerif", Font.BOLD, 20));
        logo.setForeground(Color.WHITE);

        String name = Session.getUser() == null ? "Guest" : Session.getUser().getFullName();
        JLabel hello = new JLabel("Hello, " + name + "   ");
        hello.setForeground(Color.WHITE);

        JButton logout = Style.button("Log out");
        logout.addActionListener(e -> {
            Session.end();
            new LoginFrame().setVisible(true);
            dispose();
        });

        JPanel right = new JPanel();
        right.setOpaque(false);
        right.add(hello);
        right.add(logout);

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(Style.PRIMARY);
        header.setBorder(BorderFactory.createEmptyBorder(12, 24, 12, 24));
        header.add(logo, BorderLayout.WEST);
        header.add(right, BorderLayout.EAST);

        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(new Font("SansSerif", Font.BOLD, 14));
        tabs.addTab("Books", new BooksPanel());
        tabs.addTab("Members", new MembersPanel());
        tabs.addTab("Search", new SearchPanel());
        tabs.addTab("Borrow", new BorrowPanel());
        tabs.addTab("Return", new ReturnPanel());

        add(header, BorderLayout.NORTH);
        add(tabs, BorderLayout.CENTER);
    }
}
