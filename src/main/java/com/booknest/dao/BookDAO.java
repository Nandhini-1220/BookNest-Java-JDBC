package com.booknest.dao;

import com.booknest.entity.Book;
import com.booknest.util.DBConnectionUtil;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.ArrayList;

public class BookDAO {
    
    public boolean addBook(Book book) throws SQLException{
        String sql = "INSERT INTO books VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection connection = DBConnectionUtil.getConnection();
    PreparedStatement statement = connection.prepareStatement(sql)){
            statement.setInt(1, book.getBookId());
            statement.setString(2, book.getTitle());
            statement.setString(3, book.getAuthor());
            statement.setString(4, book.getCategory());
            statement.setInt(5,book.getTotalCopies());
            statement.setInt(6, book.getAvailableCopies());

            return statement.executeUpdate() > 0;
        }
    }

    public ArrayList<Book> getAllBooks() throws SQLException {

        ArrayList<Book> books = new ArrayList<>();
        String sql = "SELECT * FROM books";

        try (Connection connection = DBConnectionUtil.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql);
        ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                Book book = new Book(
                    resultSet.getInt("bookid"),
                    resultSet.getString("title"),
                    resultSet.getString("author"),
                    resultSet.getString("category"),
                    resultSet.getInt("totalcopies"),
                    resultSet.getInt("availablecopies")
                );
                books.add(book);
            }
        }
        return books;
    }

    public Book getBookById(int bookId) throws SQLException {
        String sql = "SELECT * FROM books WHERE bookid = ?";

        try(Connection connection = DBConnectionUtil.getConnection();
            PreparedStatement  statement = connection.prepareStatement(sql)){
                statement.setInt(1, bookId);
                try(ResultSet resultSet = statement.executeQuery()){
                    if(resultSet.next()){
                        return new Book(
                            resultSet.getInt("bookid"),
                            resultSet.getString("title"),
                            resultSet.getString("author"),
                            resultSet.getString("category"),
                            resultSet.getInt("totalcopies"),
                            resultSet.getInt("availablecopies")
                        );
                    }
                }
            }
            return null;
    } 

    public boolean updateBook(Book book) throws SQLException{
        String sql = "UPDATE books SET title = ?, author = ?, category = ?, totalcopies = ?, availablecopies = ? WHERE bookid = ?";
        try(Connection connection = DBConnectionUtil.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)){
                statement.setString(1,book.getTitle());
                statement.setString(2,book.getAuthor());
                statement.setString(3, book.getCategory());
                statement.setInt(4, book.getTotalCopies());
                statement.setInt(5, book.getAvailableCopies());
                statement.setInt(6, book.getBookId());

                return statement.executeUpdate() > 0;
            }
        }

        public boolean deleteBook(int bookId) throws SQLException{
            String sql = "DELETE FROM books WHERE bookid =?";

            try(Connection connection = DBConnectionUtil.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)){
                    statement.setInt(1, bookId);
                    return statement.executeUpdate() > 0;
                }
        }
}
