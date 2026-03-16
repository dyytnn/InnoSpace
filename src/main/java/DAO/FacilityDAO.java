package DAO;

import DTO.Facility;
import config.JDBCUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class FacilityDAO implements DAOInterface<Facility> {
  

    public static FacilityDAO getInstance() {
        return new FacilityDAO();
    }

   
    @Override
    public int insert(Facility building) {
        int ketQua = 0;
        try {
            Connection connection = JDBCUtil.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(
                    "INSERT INTO Facility (facilityID, name, city, district, address, numberOfWorkspace) VALUES (?, ?, ?, ?, ?, ?)");

            preparedStatement.setString(1, building.getFacilityId());
            preparedStatement.setString(2, building.getNameFacility());
            preparedStatement.setString(3, building.getCity_Facility());
            preparedStatement.setString(4, building.getDistrict_Facility());
            preparedStatement.setString(5, building.getAddress_Facility());
            preparedStatement.setInt(6, building.getNumberOfWorkspace_Facility());

            ketQua = preparedStatement.executeUpdate();

            preparedStatement.close();
            JDBCUtil.closeConnection(connection);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return ketQua;
    }

    @Override
   


    public int update(Facility building) {
        int ketQua = 0;
        try {
            Connection connection = JDBCUtil.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(
                    "UPDATE Facility SET name = ?, city = ?, district = ?, address = ?, numberOfWorkspace = ? WHERE facilityID = ?");
            preparedStatement.setString(1, building.getNameFacility());
            preparedStatement.setString(2, building.getCity_Facility());
            preparedStatement.setString(3, building.getDistrict_Facility());
            preparedStatement.setString(4, building.getAddress_Facility());
            preparedStatement.setInt(5, building.getNumberOfWorkspace_Facility());
            preparedStatement.setString(6, building.getFacilityId());

            ketQua = preparedStatement.executeUpdate();

            preparedStatement.close();
            JDBCUtil.closeConnection(connection);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return ketQua;
    }

    @Override
    public int delete(String ID) {
        int ketQua = 0;
        try {
            Connection connection = JDBCUtil.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(
                    "DELETE FROM Facility WHERE facilityID = ?");
            preparedStatement.setString(1, ID);

            ketQua = preparedStatement.executeUpdate();

            preparedStatement.close();
            JDBCUtil.closeConnection(connection);
        } catch (SQLException e) {
            e.printStackTrace();
            // Xử lý ngoại lệ
        }
        return ketQua;
    }

    @Override
    public ArrayList<Facility> selectAll() {
        ArrayList<Facility> buildings = new ArrayList<>();
        try {
            Connection connection = JDBCUtil.getConnection();
            Statement statement = connection.createStatement();
            String sql = "SELECT * FROM Facility";
            ResultSet resultSet = statement.executeQuery(sql);

            while (resultSet.next()) {
                String buildingId = resultSet.getString("facilityID");
                String nameFacility = resultSet.getString("name");
                String city_Facility = resultSet.getString("city");
                String district_Facility = resultSet.getString("district");
                String address_Facility = resultSet.getString("address");
                int numberOfWorkspace_Facility = resultSet.getInt("numberOfWorkspace");

                Facility building = new Facility(buildingId, nameFacility, city_Facility, district_Facility, address_Facility, numberOfWorkspace_Facility);
                buildings.add(building);
            }

            resultSet.close();
            statement.close();
            JDBCUtil.closeConnection(connection);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return buildings;
    }

    @Override
    public Facility selectById(String ID) {
        Facility building = null;
        try {
            Connection connection = JDBCUtil.getConnection();
            String sql = "SELECT * FROM Facility WHERE facilityID = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, ID);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                String buildingId = resultSet.getString("facilityID");
                String nameFacility = resultSet.getString("name");
                String city_Facility = resultSet.getString("city");
                String district_Facility = resultSet.getString("district");
                String address_Facility = resultSet.getString("address");
                int numberOfWorkspace_Facility = resultSet.getInt("numberOfWorkspace");

                building = new Facility(buildingId, nameFacility, city_Facility, district_Facility, address_Facility, numberOfWorkspace_Facility);
            }
            resultSet.close();
            preparedStatement.close();
            JDBCUtil.closeConnection(connection);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return building;
    }
}
