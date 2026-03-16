/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import DTO.RentalContract;
import DTO.Member;
import config.JDBCUtil;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;

/**
 *
 */
public class RentalContractDAO implements DAOInterface<RentalContract>{
    public static RentalContractDAO getInstance(){
        return new RentalContractDAO();
    }

    @Override
    public int insert(RentalContract t) {
        int ketQua = 0;
        try {
            Connection connection = JDBCUtil.getConnection();
            String sql = "INSERT INTO RentalContract (rentalContractID, memberID , workspaceID, spaceManagerID, signingDate, leaseStartDate, leaseEndDate, leaseTerm, deposit, monthlyRent) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);

            // Thiết lập các giá trị tham số trong câu lệnh SQL
            preparedStatement.setString(1, t.getRentalContractID());
            preparedStatement.setString(2, t.getMemberID());
            preparedStatement.setString(3, t.getWorkspaceID());
            preparedStatement.setString(4, t.getSpaceManagerID());
            preparedStatement.setDate(5, Date.valueOf(t.getSigningDate()));
            preparedStatement.setDate(6, Date.valueOf(t.getLeaseStartDate()));
            preparedStatement.setDate(7, Date.valueOf(t.getLeaseEndDate()));
            preparedStatement.setDouble(8, t.getLeaseTerm());
            preparedStatement.setDouble(9, t.getDeposit());
            preparedStatement.setDouble(10, t.getMonthlyRent());

            ketQua = preparedStatement.executeUpdate();

            preparedStatement.close();
            JDBCUtil.closeConnection(connection);

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return ketQua;
    }

    @Override
    public int update(RentalContract t) {
        int ketQua = 0;
        try {
            Connection connection = JDBCUtil.getConnection();
            String sql = "UPDATE RentalContract SET memberID = ?, workspaceID = ?, spaceManagerID = ?, signingDate = ?, leaseStartDate = ?, leaseEndDate = ?, leaseTerm = ?, deposit = ?, monthlyRent = ? WHERE rentalContractID = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);

            preparedStatement.setString(1, t.getMemberID());
            preparedStatement.setString(2, t.getWorkspaceID());
            preparedStatement.setString(3, t.getSpaceManagerID());
            preparedStatement.setDate(4, Date.valueOf(t.getSigningDate()));
            preparedStatement.setDate(5, Date.valueOf(t.getLeaseStartDate()));
            preparedStatement.setDate(6, Date.valueOf(t.getLeaseEndDate()));
            preparedStatement.setDouble(7, t.getLeaseTerm());
            preparedStatement.setDouble(8, t.getDeposit());
            preparedStatement.setDouble(9, t.getMonthlyRent());
            preparedStatement.setString(10, t.getRentalContractID());

             ketQua = preparedStatement.executeUpdate();

            preparedStatement.close();
            JDBCUtil.closeConnection(connection);

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return ketQua;
    }

    @Override
    public int delete(String rentalContractID) {
        int ketQua = 0;
        try {
            Connection connection = JDBCUtil.getConnection();

            // Fetch the memberID associated with the rentalContractID
            String fetchMemberSQL = "SELECT memberID FROM RentalContract WHERE rentalContractID = ?";
            PreparedStatement fetchMemberStmt = connection.prepareStatement(fetchMemberSQL);
            fetchMemberStmt.setString(1, rentalContractID);
            ResultSet rs = fetchMemberStmt.executeQuery();

            String memberID = null;
            if (rs.next()) {
                memberID = rs.getString("memberID");
            }
            rs.close();
            fetchMemberStmt.close();

            // Proceed if memberID was found
            if (memberID != null) {
                // Delete from RentalContract
                String deleteLeaseSQL = "DELETE FROM RentalContract WHERE rentalContractID = ?";
                PreparedStatement deleteLeaseStmt = connection.prepareStatement(deleteLeaseSQL);
                deleteLeaseStmt.setString(1, rentalContractID);
                ketQua += deleteLeaseStmt.executeUpdate();
                deleteLeaseStmt.close();

                // Delete from Member
                String deleteMemberSQL = "DELETE FROM Member WHERE memberID = ?";
                PreparedStatement deleteMemberStmt = connection.prepareStatement(deleteMemberSQL);
                deleteMemberStmt.setString(1, memberID);
                ketQua += deleteMemberStmt.executeUpdate();
                deleteMemberStmt.close();
            }

            JDBCUtil.closeConnection(connection);

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return ketQua;
    }


    @Override
    public ArrayList<RentalContract> selectAll() {
        ArrayList<RentalContract> leaseAgreements = new ArrayList<>();
        try {
            Connection connection = JDBCUtil.getConnection();
            Statement statement = connection.createStatement();
            String sql = "SELECT * FROM RentalContract";
            ResultSet resultSet = statement.executeQuery(sql);

            while (resultSet.next()) {
                RentalContract leaseAgreement = createRentalContractFromResultSet(resultSet);
                leaseAgreements.add(leaseAgreement);
            }

            resultSet.close();
            statement.close();
            JDBCUtil.closeConnection(connection);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return leaseAgreements;
    }

    @Override
    public RentalContract selectById(String ID) {
        RentalContract leaseAgreement = null;
        try {
            Connection connection = JDBCUtil.getConnection();
            String sql = "SELECT * FROM RentalContract WHERE rentalContractID = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, ID);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                leaseAgreement = createRentalContractFromResultSet(resultSet);
            }

            resultSet.close();
            preparedStatement.close();
            JDBCUtil.closeConnection(connection);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return leaseAgreement;
    }

    private RentalContract createRentalContractFromResultSet(ResultSet resultSet) throws SQLException {
        String rentalContractID = resultSet.getString("rentalContractID");
        String memberID = resultSet.getString("memberID");
        String workspaceID = resultSet.getString("workspaceID");
        String spaceManagerID = resultSet.getString("spaceManagerID");
        LocalDate signingDate = resultSet.getDate("signingDate").toLocalDate();
        LocalDate leaseStartDate = resultSet.getDate("leaseStartDate").toLocalDate();
        LocalDate leaseEndDate = resultSet.getDate("leaseEndDate").toLocalDate();
        Double leaseTerm = resultSet.getDouble("leaseTerm");
        Double deposit = resultSet.getDouble("deposit");
        Double monthlyRent = resultSet.getDouble("monthlyRent");

        return new RentalContract(rentalContractID, memberID, workspaceID, spaceManagerID, signingDate, leaseStartDate, leaseEndDate, leaseTerm, deposit, monthlyRent);
    }

    public ArrayList<RentalContract> search(String keyword, String spaceManagerID){
        ArrayList<RentalContract> searchResults = new ArrayList<>();
        try {
            Connection connection = JDBCUtil.getConnection();
            String sql = "SELECT * \n" +
                    "FROM RentalContract A \n" +
                    "WHERE (A.rentalContractID LIKE ? OR A.memberID LIKE ? OR A.workspaceID LIKE ?) \n" +
                    "AND A.spaceManagerID = ?";

            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, "%" + keyword + "%");
            preparedStatement.setString(2, "%" + keyword + "%");
            preparedStatement.setString(3, "%" + keyword + "%");
            preparedStatement.setString(4, spaceManagerID);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                RentalContract leaseAgreement = createRentalContractFromResultSet(resultSet);
                searchResults.add(leaseAgreement);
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
