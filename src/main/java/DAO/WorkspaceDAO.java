/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import DTO.Workspace;

import java.sql.*;

import config.JDBCUtil;

import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 */
public class WorkspaceDAO implements DAOInterface<Workspace>{
    public static WorkspaceDAO getInstance(){
        return new WorkspaceDAO();
    }
    @Override
    public int insert(Workspace apartment) {
        int ketQua = 0;
        try {
            Connection connection = JDBCUtil.getConnection();

            PreparedStatement preparedStatement = connection.prepareStatement(
                    "INSERT INTO Workspace (workspaceID, facilityID, roomNumber, area, bedrooms, bathrooms, furniture, status) VALUES (?, ?, ?, ?, ?, ?, ?, ?)");

            // Thiết lập các giá trị tham số trong câu lệnh SQL
            preparedStatement.setString(1, (apartment.getWorkspaceID() != null) ? apartment.getWorkspaceID() : null);
            preparedStatement.setString(2, (apartment.getFacilityID() != null) ? apartment.getFacilityID() : null);
            preparedStatement.setString(3, apartment.getRoomNumber());
            preparedStatement.setDouble(4, apartment.getArea());
            preparedStatement.setInt(5, apartment.getBedrooms());
            preparedStatement.setInt(6, apartment.getBathrooms());
            preparedStatement.setString(7, (apartment.getEquipment() != null) ? apartment.getEquipment() : null);
            preparedStatement.setString(8, (apartment.getStatus() != null) ? apartment.getStatus() : null);

            // Thực thi câu lệnh SQL và nhận kết quả
            ketQua = preparedStatement.executeUpdate();

            // Đóng các tài nguyên
            preparedStatement.close();
            JDBCUtil.closeConnection(connection);

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return ketQua;
    }
    @Override
    public int update(Workspace apartment) {
        int ketQua = 0;
        try {
            Connection con = JDBCUtil.getConnection();
            String sql = "UPDATE Workspace SET facilityID=?, roomNumber=?, area=?, bedrooms=?, bathrooms=?, furniture=?, status=? WHERE workspaceID=?";
            PreparedStatement pst = con.prepareStatement(sql);

            pst.setString(1, apartment.getFacilityID());
            pst.setString(2, apartment.getRoomNumber());
            pst.setDouble(3, apartment.getArea());
            pst.setInt(4, apartment.getBedrooms());
            pst.setInt(5, apartment.getBathrooms());
            pst.setString(6, apartment.getEquipment());
            pst.setString(7, apartment.getStatus());
            pst.setString(8, apartment.getWorkspaceID());

            ketQua = pst.executeUpdate();

            JDBCUtil.closeConnection(con);
        } catch (SQLException ex) {
            Logger.getLogger(WorkspaceDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return ketQua;
    }
    @Override
    public int delete(String workspaceID) {
        int ketqua = 0;
        try {
            Connection con = JDBCUtil.getConnection();
            String sql = "DELETE FROM Workspace WHERE workspaceID=?";
            PreparedStatement pst = con.prepareStatement(sql);
            
            pst.setString(1, workspaceID);

            ketqua = pst.executeUpdate();

            JDBCUtil.closeConnection(con);
        } catch (SQLException ex) {
            Logger.getLogger(WorkspaceDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return ketqua;
    }
    @Override
    public ArrayList<Workspace> selectAll() {
        ArrayList<Workspace> apartments = new ArrayList<>();
        try {
            Connection connection = JDBCUtil.getConnection();
            Statement statement = connection.createStatement();
            String sql = "SELECT B.workspaceID, " + // Added space after comma
                    "CASE " +
                    "    WHEN LA.workspaceID IS NOT NULL THEN N'Đã được thuê' " +
                    "    ELSE N'Còn trống' " + 
                    "END AS status, B.area, B.bathrooms, B.bedrooms, B.facilityID, B.furniture, B.roomNumber " + 
                                                                                                                    
                                                                                                                 
                                                                                                                  
                    "FROM Workspace B " + // Added space after B
                    "LEFT JOIN RentalContract LA ON B.workspaceID = LA.workspaceID"; 

            ResultSet resultSet = statement.executeQuery(sql);

            while (resultSet.next()) {
                Workspace apartment = createWorkspaceFromResultSet(resultSet);
                apartments.add(apartment);
            }

            resultSet.close();
            statement.close();
            JDBCUtil.closeConnection(connection);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return apartments;
    }

    @Override
    public Workspace selectById(String ID) {
        Workspace apartment = null;
        try {
            Connection connection = JDBCUtil.getConnection();
            String sql = "SELECT B.workspaceID, CASE WHEN LA.workspaceID IS NOT NULL THEN N'Đã được thuê' ELSE N'Còn trống' END AS status, B.area, B.bathrooms, B.bedrooms, B.facilityID, B.furniture, B.roomNumber FROM Workspace B LEFT JOIN RentalContract LA ON B.workspaceID = LA.workspaceID WHERE B.workspaceID = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, ID);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                apartment = createWorkspaceFromResultSet(resultSet);
            }

            resultSet.close();
            preparedStatement.close();
            JDBCUtil.closeConnection(connection);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return apartment;
    }

    private Workspace createWorkspaceFromResultSet(ResultSet resultSet) throws SQLException {
        String workspaceID = resultSet.getString("workspaceID");
        String facilityID = resultSet.getString("facilityID");
        String roomNumber = resultSet.getString("roomNumber");
        Double area = resultSet.getDouble("area");
        int bedrooms = resultSet.getInt("bedrooms");
        int bathrooms = resultSet.getInt("bathrooms");
        String furniture = resultSet.getString("furniture");
        String status = resultSet.getString("status");

        return new Workspace(workspaceID, facilityID, roomNumber, area, bedrooms, bathrooms, furniture, status);
    }

    public ArrayList<Workspace> search(String keyword, String spaceManagerID) {
        ArrayList<Workspace> searchResults = new ArrayList<>();
        try {
            Connection connection = JDBCUtil.getConnection();
            String sql = "SELECT * FROM Workspace A JOIN SpaceManager B ON A.facilityID = B.facilityID WHERE (A.workspaceID LIKE ? OR A.roomNumber LIKE ? OR A.furniture LIKE ?) AND B.spaceManagerID = ?";

            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, "%" + keyword + "%");
            preparedStatement.setString(2, "%" + keyword + "%");
            preparedStatement.setString(3, "%" + keyword + "%");
            preparedStatement.setString(4, spaceManagerID);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                Workspace apartment = createWorkspaceFromResultSet(resultSet);
                searchResults.add(apartment);
            }

            resultSet.close();
            preparedStatement.close();
            JDBCUtil.closeConnection(connection);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return searchResults;
    }
    
    public ArrayList<Workspace> getWorkspacesByFacilityID(String facilityID) {
        ArrayList<Workspace> apartments = new ArrayList<>();
        try {
            Connection connection = JDBCUtil.getConnection();
            String sql = "SELECT * FROM Workspace WHERE facilityID = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, facilityID);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                Workspace apartment = createWorkspaceFromResultSet(resultSet);
                apartments.add(apartment);
            }

            resultSet.close();
            preparedStatement.close();
            JDBCUtil.closeConnection(connection);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return apartments;
    }

    

}
