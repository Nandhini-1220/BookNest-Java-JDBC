package com.booknest.dao;

import com.booknest.entity.BorrowRecord;
import com.booknest.util.DBConnectionUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;
import java.util.ArrayList;
import java.time.LocalDate;

public class BorrowRecordDAO {
    
    public boolean issueBook(BorrowRecord record) throws SQLException{
        String checkSql = "SELECT availablecopies FROM books where bookid = ?";
        String insertSql = "INSERT INTO borrowrecords VALUES ( ?, ?, ?, ?, ?, ?, ?)";
        String updateSql = "UPDATE books SET availablecopies = availablecopies - 1 WHERE bookid = ?";

        try(Connection connection = DBConnectionUtil.getConnection()){
            connection.setAutoCommit(false);
            try{
            try(PreparedStatement checkStatement = connection.prepareStatement(checkSql)){
                checkStatement.setInt(1, record.getBookId());
                try(ResultSet resultSet = checkStatement.executeQuery()){
                    if(!resultSet.next() || resultSet.getInt("availableCopies") <= 0){
                        connection.rollback();
                        return false;
                    }
                }
            }

            try(PreparedStatement insertStatement = connection.prepareStatement(insertSql)){
                insertStatement.setInt(1, record.getRecordId());
                insertStatement.setInt(2, record.getBookId());
                insertStatement.setInt(3, record.getMemberId());
                insertStatement.setDate(4,Date.valueOf(record.getIssueDate()));
                insertStatement.setDate(5,Date.valueOf(record.getDueDate()));
                insertStatement.setDate(6, null);
                insertStatement.setString(7, record.getStatus());

                insertStatement.executeUpdate();
            }

            try(PreparedStatement updateStatement = connection.prepareStatement(updateSql)){
                updateStatement.setInt(1, record.getBookId());
                updateStatement.executeUpdate();
            }

            connection.commit();
            return true;
        }catch(SQLException e){
            connection.rollback();
            throw e;
        }
    }
        
    }

    public boolean returnBook(int recordId) throws SQLException{

        String checkSql = "SELECT bookid, status FROM borrowrecords WHERE recordid = ?";
        String updateRecordSql = "UPDATE borrowrecords SET returndate = ?, status = 'RETURNED' WHERE recordid = ?";
        String updateBookSql = "UPDATE books SET availableCopies = availableCopies + 1 WHERE bookid = ?";

        try(Connection connection = DBConnectionUtil.getConnection()){
            connection.setAutoCommit(false);
            try{
                int bookId;
                try(PreparedStatement checkStatement = connection.prepareStatement(checkSql)){
                    checkStatement.setInt(1, recordId);
                    try(ResultSet resultSet = checkStatement.executeQuery()){
                        if(!resultSet.next() || !"ISSUED".equals(resultSet.getString("status"))){
                            connection.rollback();
                            return false;
                        }
                        bookId = resultSet.getInt("bookid");
                    }
                }

                try(PreparedStatement recordStatement = connection.prepareStatement(updateRecordSql)){
                    recordStatement.setDate(1,Date.valueOf(java.time.LocalDate.now()));
                    recordStatement.setInt(2, recordId);
                    recordStatement.executeUpdate();
                }

                try(PreparedStatement bookStatement = connection.prepareStatement(updateBookSql)){
                    bookStatement.setInt(1, bookId);
                    bookStatement.executeUpdate();
                }

                connection.commit();
                return true;
            }catch(SQLException e){
                connection.rollback();
                throw e;
            }
        }
    }

    public ArrayList<BorrowRecord> getBorrowedHistory(int memberId) throws SQLException{
        ArrayList<BorrowRecord> list = new ArrayList<>();

        String sql = "SELECT * FROM borrowrecords WHERE memberid = ?";

        try(Connection connection = DBConnectionUtil.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)){

                statement.setInt(1, memberId);

                try(ResultSet resultSet = statement.executeQuery()){

                    while(resultSet.next()){

                        Date returnDate = resultSet.getDate("returnDate");
                        LocalDate actualReturnDate = (returnDate == null)?null: returnDate.toLocalDate();
                        list.add(new BorrowRecord(resultSet.getInt("recordId"), resultSet.getInt("bookId"), resultSet.getInt("memberId"), resultSet.getDate("issueDate").toLocalDate(), resultSet.getDate("dueDate").toLocalDate(), actualReturnDate, resultSet.getString("status")));
                    }
                }
        }

        return list;
    }
}
