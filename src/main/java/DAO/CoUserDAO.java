/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import DTO.CoUser;
import DTO.Member;
import config.JDBCUtil;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;

/**
 *
 */
public class CoUserDAO implements DAOInterface<CoUser>{
    public static CoUserDAO getInstance(){
        return new CoUserDAO();
    }

    @Override
    public int insert(CoUser t) {
        int ketQua = 0;
        try {
            Connection connection = JDBCUtil.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(
                    "INSERT INTO CoUser (coUserID, memberID, firstName, lastName, phoneNumber, dob, gender, citizenIdentityCard) VALUES (?, ?, ?, ?, ?, ?, ?, ?)");

            // Thiết lập các giá trị tham số trong câu lệnh SQL
            preparedStatement.setString(1, t.getCoUserID());
            preparedStatement.setString(2, t.getMemberID());
            preparedStatement.setString(3, t.getFirstName());
            preparedStatement.setString(4, t.getLastName());
            preparedStatement.setString(5, t.getPhoneNumber());
            preparedStatement.setDate(6, Date.valueOf(t.getDateOfBirthDay()));
            preparedStatement.setString(7, t.getGender());
            preparedStatement.setString(8, t.getCitizenIdentityCard());

            ketQua = preparedStatement.executeUpdate();

            preparedStatement.close();
            JDBCUtil.closeConnection(connection);

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return ketQua;
    }

    @Override
    public int update(CoUser t) {
        int ketQua = 0;
        try {
            Connection connection = JDBCUtil.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(
                    "UPDATE CoUser SET memberID = ?, firstName = ?, lastName = ?, phoneNumber = ?, dob = ?, gender = ?, citizenIdentityCard = ? WHERE coUserID = ?");

            // Thiết lập các giá trị tham số trong câu lệnh SQL
            preparedStatement.setString(1, t.getMemberID());
            preparedStatement.setString(2, t.getFirstName());
            preparedStatement.setString(3, t.getLastName());
            preparedStatement.setString(4, t.getPhoneNumber());
            preparedStatement.setDate(5, Date.valueOf(t.getDateOfBirthDay()));
            preparedStatement.setString(6, t.getGender());
            preparedStatement.setString(7, t.getCitizenIdentityCard());
            preparedStatement.setString(8, t.getCoUserID());

            ketQua = preparedStatement.executeUpdate();

            preparedStatement.close();
            JDBCUtil.closeConnection(connection);

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return ketQua;
    }

    @Override
    public int delete(String t) {
        int ketQua = 0;
        try {
            Connection connection = JDBCUtil.getConnection();
            String sql = "DELETE FROM CoUser WHERE coUserID = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);

            preparedStatement.setString(1, t);

            ketQua = preparedStatement.executeUpdate();

            preparedStatement.close();
            JDBCUtil.closeConnection(connection);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return ketQua;
    }
    @Override
    public ArrayList<CoUser> selectAll() {
        ArrayList<CoUser> cohabitants = new ArrayList<>();
        try {
            Connection connection = JDBCUtil.getConnection();
            Statement statement = connection.createStatement();
            String sql = "SELECT * FROM CoUser";
            ResultSet resultSet = statement.executeQuery(sql);

            while (resultSet.next()) {
                CoUser cohabitant = createCoUserFromResultSet(resultSet);
                cohabitants.add(cohabitant);
            }

            resultSet.close();
            statement.close();
            JDBCUtil.closeConnection(connection);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return cohabitants;
    }
    @Override
    public CoUser selectById(String t) {
        CoUser cohabitant = null;
        try {
            Connection connection = JDBCUtil.getConnection();
            String sql = "SELECT * FROM CoUser WHERE coUserID = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, t);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                cohabitant = createCoUserFromResultSet(resultSet);
            }

            resultSet.close();
            preparedStatement.close();
            JDBCUtil.closeConnection(connection);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return cohabitant;
    }
    private CoUser createCoUserFromResultSet(ResultSet resultSet) throws SQLException {
        String coUserID = resultSet.getString("coUserID");
        String memberID = resultSet.getString("memberID");
        String lastName = resultSet.getString("lastName");
        String firstName = resultSet.getString("firstName");
        String phoneNumber = resultSet.getString("phoneNumber");
        LocalDate dateOfBirthDay = resultSet.getDate("dob").toLocalDate();
        String gender = resultSet.getString("gender");
        String citizenIdentityCard = resultSet.getString("citizenIdentityCard");

        return new CoUser(coUserID, memberID, firstName, lastName, phoneNumber, dateOfBirthDay, gender, citizenIdentityCard);
    }

    public ArrayList<CoUser> search(String keyword, String spaceManagerID){
        ArrayList<CoUser> searchResults = new ArrayList<>();
        try {
            Connection connection = JDBCUtil.getConnection();
            String sql = "SELECT * \n" +
                    "FROM Member A \n" +
                    "JOIN RentalContract B ON A.memberID = B.memberID \n" +
                    "JOIN CoUser C ON A.memberID = C.MemberID \n" +
                    "WHERE (C.coUserID LIKE ? OR C.lastName LIKE ? OR C.firstName LIKE ?) \n" +
                    "AND B.spaceManagerID = ?;";

            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, "%" + keyword + "%");
            preparedStatement.setString(2, "%" + keyword + "%");
            preparedStatement.setString(3, "%" + keyword + "%");
            preparedStatement.setString(4, spaceManagerID);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                CoUser cohabitant = createCoUserFromResultSet(resultSet);
                searchResults.add(cohabitant);
            }

            resultSet.close();
            preparedStatement.close();
            JDBCUtil.closeConnection(connection);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return searchResults;
    }

    
}
