package com.booknest.service;

import com.booknest.dao.BookDAO;
import com.booknest.entity.Book;
import java.sql.SQLException;
import java.util.ArrayList;

public class BookService {
    
    private BookDAO bookDAO = new BookDAO();

    public boolean addBook(Book book) throws SQLException{
        return bookDAO.addBook(book);
    }

    public ArrayList<Book> getAllBooks() throws  SQLException{
        return bookDAO.getAllBooks();
    }

    public Book getBookById(int bookId) throws SQLException{
        return bookDAO.getBookById(bookId);
    }

    public boolean updateBook(Book book) throws SQLException{
        return bookDAO.updateBook(book);
    }

    public boolean deleteBook(int bookId) throws SQLException{
        return bookDAO.deleteBook(bookId);
    }
}
