package library.ui;

import library.dao.BookDAO;
import library.model.Book;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.sql.SQLException;

public class BooksPanel extends JPanel {

    private final BookDAO bookDAO = new BookDAO();
    private final DefaultTableModel model = new DefaultTableModel(
            new String[]{"ID", "Title", "Author", "Category", "Total", "Available"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private final JTable table = new JTable(model);

    public BooksPanel() {
        setLayout(new BorderLayout());
        setBackground(Style.BACKGROUND);
        setBorder(BorderFactory.createEmptyBorder(20, 24, 20, 24));

        Style.table(table);
        add(Style.title("Books"), BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JButton refresh = Style.button("Refresh");
        refresh.addActionListener(e -> loadBooks());
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.LEFT));
        bottom.setOpaque(false);
        bottom.add(refresh);
        add(bottom, BorderLayout.SOUTH);

        loadBooks();
    }

    private void loadBooks() {
        model.setRowCount(0);
        try {
            for (Book b : bookDAO.findAll()) {
                model.addRow(new Object[]{b.getBookId(), b.getTitle(), b.getAuthor(), b.getCategory(),
                        b.getTotalCopies(), b.getAvailableCopies()});
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Database error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
