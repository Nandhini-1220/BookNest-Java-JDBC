package com.booknest.dao;

import com.booknest.entity.Member;
import com.booknest.util.DBConnectionUtil;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.ArrayList;

public class MemberDAO {
    
    public boolean addMember(Member member) throws SQLException{
        String sql ="INSERT INTO members VALUES (?, ?, ?, ?)";

        try(Connection connection = DBConnectionUtil.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)) {

                statement.setInt(1, member.getMemberId());
                statement.setString(2, member.getName());
                statement.setString(3, member.getEmail());
                statement.setString(4, member.getPhoneNumber());

                return statement.executeUpdate() > 0;
            }
    }

    public ArrayList<Member> getAllMembers() throws SQLException {

        ArrayList<Member> members = new ArrayList<>();
        String sql ="SELECT * FROM members";

        try(Connection connection = DBConnectionUtil.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql);
            ResultSet resultSet = statement.executeQuery()){
                while(resultSet.next()){
                    Member member = new Member(resultSet.getInt("memberid"), resultSet.getString("name"), resultSet.getString("email"), resultSet.getString("phonenumber"));
                    members.add(member);
                }
            }
        return members;
    }

    public Member getMemberById(int memberId) throws SQLException {
        String sql = "SELECT * FROM members WHERE memberid = ?";

        try(Connection connection = DBConnectionUtil.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)){

                statement.setInt(1, memberId);
                try(ResultSet resultSet = statement.executeQuery()){
                    if(resultSet.next()){
                        return new Member(resultSet.getInt("memberid"), resultSet.getString("name"), resultSet.getString("email"), resultSet.getString("phonenumber"));
                    }
                }
            }
        return null;
    }

    public boolean updateMember(Member member) throws SQLException{
        String sql = "UPDATE members SET name= ?, email = ?, phonenumber = ? WHERE memberid = ?";

        try(Connection connection = DBConnectionUtil.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)){
                statement.setString(1,member.getName());
                statement.setString(2, member.getEmail());
                statement.setString(3, member.getPhoneNumber());
                statement.setInt(4, member.getMemberId());

            return statement.executeUpdate() > 0;
        }
    }

    public boolean deleteMember(int memberId) throws SQLException{
        String sql = "DELETE FROM members WHERE memberid = ?";

        try (Connection connection = DBConnectionUtil.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)){
                statement.setInt(1, memberId);
                return statement.executeUpdate() > 0;
            }
    }
}
