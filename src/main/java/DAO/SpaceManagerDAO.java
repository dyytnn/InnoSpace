/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import DTO.SpaceManager;
import config.JDBCUtil;

import java.sql.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

/**
 *
 */
public class SpaceManagerDAO implements DAOInterface<SpaceManager> {
    public static SpaceManagerDAO getInstance() {
        return new SpaceManagerDAO();
    }

    @Override
    public int insert(SpaceManager t) {
        int ketQua = 0;
        try {
            Connection connection = JDBCUtil.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(
                    "INSERT INTO SpaceManager (spaceManagerID, facilityID, lastName, firstName, phoneNumber, dob, gender, citizenIdentityCard, salary) "
                            + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)");

            // Thiết lập các giá trị tham số trong câu lệnh SQL
            preparedStatement.setString(1, t.getSpaceManagerId());
            preparedStatement.setString(2, t.getFacilityId());
            preparedStatement.setString(3, t.getLastName());
            preparedStatement.setString(4, t.getFirstName());
            preparedStatement.setString(5, t.getPhoneNumber());
            preparedStatement.setDate(6, Date.valueOf(t.getDob()));
            preparedStatement.setString(7, t.getGender());
            preparedStatement.setString(8, t.getCitizenIdentityCard());
            preparedStatement.setDouble(9, t.getSalary());

            ketQua = preparedStatement.executeUpdate();
            preparedStatement.close();
            JDBCUtil.closeConnection(connection);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return ketQua;
    }

    @Override
    public int update(SpaceManager t) {
        int ketQua = 0;
        try {
            Connection connection = JDBCUtil.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(
                    "UPDATE SpaceManager SET facilityID = ?, lastName = ?, firstName = ?, phoneNumber = ?, dob = ?, gender = ?, citizenIdentityCard = ?, salary = ?  WHERE spaceManagerID = ?");
            preparedStatement.setString(1, t.getFacilityId());
            preparedStatement.setString(2, t.getLastName());
            preparedStatement.setString(3, t.getFirstName());
            preparedStatement.setString(4, t.getPhoneNumber());
            LocalDate dob = t.getDob(); 
            java.sql.Date sqlDob = java.sql.Date.valueOf(dob);
            preparedStatement.setDate(5, sqlDob);
            preparedStatement.setString(6, t.getGender());
            preparedStatement.setString(7, t.getCitizenIdentityCard());
            preparedStatement.setDouble(8, t.getSalary());
            preparedStatement.setString(9, t.getSpaceManagerId());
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
            PreparedStatement preparedStatement = connection.prepareStatement(
                    "DELETE FROM SpaceManager WHERE spaceManagerID = ?");

            // Thiết lập giá trị tham số trong câu lệnh SQL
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
    public ArrayList<SpaceManager> selectAll() {
        ArrayList<SpaceManager> buildingManagers = new ArrayList<>();
        try {
            Connection connection = JDBCUtil.getConnection();
            Statement statement = connection.createStatement();
            String sql = "SELECT * FROM SpaceManager ";
            ResultSet resultSet = statement.executeQuery(sql);

            while (resultSet.next()) {
                SpaceManager buildingManager = createSpaceManagerFromResultSet(resultSet);
                buildingManagers.add(buildingManager);
            }

            resultSet.close();
            statement.close();
            JDBCUtil.closeConnection(connection);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return buildingManagers;
    }

    @Override
    public SpaceManager selectById(String ID) {
        SpaceManager buildingManager = null;
        try {
            Connection connection = JDBCUtil.getConnection();
            String sql = "SELECT * FROM SpaceManager WHERE spaceManagerID = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, ID);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                buildingManager = createSpaceManagerFromResultSet(resultSet);
            }

            resultSet.close();
            preparedStatement.close();
            JDBCUtil.closeConnection(connection);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return buildingManager;
    }

    private SpaceManager createSpaceManagerFromResultSet(ResultSet resultSet) throws SQLException {
        String buildingManagerId = resultSet.getString("spaceManagerID");
        String buildingId = resultSet.getString("facilityID");
        String lastName_SpaceManager = resultSet.getString("lastName");
        String firstName_SpaceManager = resultSet.getString("firstName");
        String phoneNumber_SpaceManager = resultSet.getString("phoneNumber");
        LocalDate dateOfBirthDay = resultSet.getDate("dob").toLocalDate();
        String gender_SpaceManager = resultSet.getString("gender");
        String citizenIdentityCard_SpaceManager = resultSet.getString("citizenIdentityCard");
        Float salary_SpaceManager = resultSet.getFloat("salary");

        return new SpaceManager(buildingManagerId, buildingId, lastName_SpaceManager, firstName_SpaceManager,
                phoneNumber_SpaceManager, dateOfBirthDay, gender_SpaceManager,
                citizenIdentityCard_SpaceManager, salary_SpaceManager); 
                                                                                       
    }


}
