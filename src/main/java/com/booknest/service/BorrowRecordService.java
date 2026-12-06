package com.booknest.service;

import com.booknest.dao.BorrowRecordDAO;
import com.booknest.entity.BorrowRecord;
import java.sql.SQLException;
import java.util.ArrayList;

public class BorrowRecordService {
    
    private BorrowRecordDAO borrowRecordDAO = new BorrowRecordDAO();

    public boolean issueBook(BorrowRecord record) throws SQLException{
        return borrowRecordDAO.issueBook(record);
    }

    public boolean returnBook(int recordId) throws SQLException{
        return borrowRecordDAO.returnBook(recordId);
    }

    public ArrayList<BorrowRecord> getBorrowedHistory(int memberId) throws SQLException{
        return borrowRecordDAO.getBorrowedHistory(memberId);
    }
}
