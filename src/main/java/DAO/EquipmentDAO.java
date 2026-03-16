/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import DTO.Workspace;
import DTO.Equipment;
import DTO.Member;
import config.JDBCUtil;

import java.sql.*;
import java.util.ArrayList;

/**
 *
 */
public class EquipmentDAO implements DAOInterface<Equipment>{
    public static EquipmentDAO getInstance(){
        return new EquipmentDAO();
    }

    @Override
    public int insert(Equipment t) {
        int ketQua = 0;
        try {
            Connection connection = JDBCUtil.getConnection();
            String sql = "INSERT INTO Equipment (equipmentID, workspaceID, name, condition, price) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);

            // Thiết lập các giá trị tham số trong câu lệnh SQL
            preparedStatement.setString(1, t.getEquipmentID());
            preparedStatement.setString(2, t.getWorkspaceID());
            preparedStatement.setString(3, t.getNameEquipment());
            preparedStatement.setString(4, t.getConditionEquipment());
            preparedStatement.setDouble(5, t.getPrice());

            ketQua = preparedStatement.executeUpdate();

            preparedStatement.close();
            JDBCUtil.closeConnection(connection);


        } catch (SQLException e) {
            e.printStackTrace();
        }
        return ketQua;
    }

    @Override
    public int update(Equipment t) {
        int ketQua = 0;
        try {
            Connection connection = JDBCUtil.getConnection();
            String sql  = "UPDATE Equipment SET workspaceID = ?, name = ?, condition = ?, price = ? WHERE equipmentID = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);

            // Thiết lập các giá trị tham số trong câu lệnh SQL
            preparedStatement.setString(1, t.getWorkspaceID());
            preparedStatement.setString(2, t.getNameEquipment());
            preparedStatement.setString(3, t.getConditionEquipment());
            preparedStatement.setDouble(4, t.getPrice());
            preparedStatement.setString(5, t.getEquipmentID());

            // Thực thi câu lệnh SQL và nhận kết quả
            ketQua = preparedStatement.executeUpdate();

            // Đóng tài nguyên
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
            String sql = "DELETE FROM Equipment WHERE equipmentID = ?";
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
    public ArrayList<Equipment> selectAll() {
        ArrayList<Equipment> furnitures = new ArrayList<>();
        try {
            Connection connection = JDBCUtil.getConnection();
            Statement statement = connection.createStatement();
            String sql = "SELECT * FROM Equipment";
            ResultSet resultSet = statement.executeQuery(sql);

            while (resultSet.next()) {
                Equipment furniture = createEquipmentFromResultSet(resultSet);
                furnitures.add(furniture);
            }

            resultSet.close();
            statement.close();
            JDBCUtil.closeConnection(connection);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return furnitures;
    }

    @Override
    public Equipment selectById(String t) {
        Equipment furniture = null;
        try {
            Connection connection = JDBCUtil.getConnection();
            String sql = "SELECT * FROM Equipment WHERE equipmentID = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, t);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                furniture = createEquipmentFromResultSet(resultSet);
            }

            resultSet.close();
            preparedStatement.close();
            JDBCUtil.closeConnection(connection);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return furniture;
    }

    private Equipment createEquipmentFromResultSet(ResultSet resultSet) throws SQLException {
        String equipmentID = resultSet.getString("equipmentID");
        String workspaceID = resultSet.getString("workspaceID");
        String nameEquipment = resultSet.getString("name");
        String conditionEquipment = resultSet.getString("condition");
        Double price = resultSet.getDouble("price");

        return new Equipment(equipmentID, workspaceID, nameEquipment, conditionEquipment, price);
    }

    public ArrayList<Equipment> search(String keyword, String spaceManagerID) {
        ArrayList<Equipment> searchResults = new ArrayList<>();
        try {
            Connection connection = JDBCUtil.getConnection();
            String sql = "SELECT * \n" +
                    "FROM Equipment A \n" +
                    "JOIN Workspace B ON A.workspaceID = B.workspaceID \n" +
                    "JOIN SpaceManager C ON B.facilityID = C.facilityID \n" +
                    "WHERE (A.equipmentID LIKE ? OR A.workspaceID LIKE ? OR A.name LIKE ?) \n" +
                    "AND C.spaceManagerID = ?\n";

            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, "%" + keyword + "%");
            preparedStatement.setString(2, "%" + keyword + "%");
            preparedStatement.setString(3, "%" + keyword + "%");
            preparedStatement.setString(4, spaceManagerID);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                Equipment furniture = createEquipmentFromResultSet(resultSet);
                searchResults.add(furniture);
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
