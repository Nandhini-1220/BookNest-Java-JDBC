package com.booknest.service;

import com.booknest.dao.MemberDAO;
import com.booknest.entity.Member;
import java.sql.SQLException;
import java.util.ArrayList;

public class MemberService {
    
    private MemberDAO memberDAO = new MemberDAO();

    public boolean addMember(Member member) throws SQLException{
        return memberDAO.addMember(member);
    }

    public ArrayList<Member> getAllMembers() throws SQLException{
        return memberDAO.getAllMembers();
    }

    public Member getMemberById(int memberId) throws SQLException{
        return memberDAO.getMemberById(memberId);
    }

    public boolean updateMember(Member member) throws SQLException{
        return memberDAO.updateMember(member);
    }

    public boolean deleteMember(int memberId) throws SQLException{
        return memberDAO.deleteMember(memberId);
    }
}
