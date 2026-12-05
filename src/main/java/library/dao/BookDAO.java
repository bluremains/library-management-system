package library.dao;

import library.model.Book;
import library.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BookDAO {

    public List<Book> findAll() throws SQLException {
        String sql = "SELECT book_id, title, author, category, total_copies, available_copies FROM books ORDER BY title";
        List<Book> books = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                books.add(new Book(rs.getInt("book_id"), rs.getString("title"), rs.getString("author"),
                        rs.getString("category"), rs.getInt("total_copies"), rs.getInt("available_copies")));
            }
        }
        return books;
    }
}
