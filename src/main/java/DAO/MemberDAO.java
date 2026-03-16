package DAO;

import DTO.Workspace;
import config.JDBCUtil;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import DTO.Member;

public class MemberDAO implements DAOInterface<Member> {

    public static MemberDAO getInstance() {
        return new MemberDAO();
    }

    @Override
    public int insert(Member tenant) {
        int ketQua = 0;
        try {
            Connection connection = JDBCUtil.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(
                    "INSERT INTO Member (memberID, lastName, firstName, phoneNumber, dob, gender, citizenIdentityCard) VALUES (?, ?, ?, ?, ?, ?, ?)");

            preparedStatement.setString(1, tenant.getMemberID());
            preparedStatement.setString(2, tenant.getLastName());
            preparedStatement.setString(3, tenant.getFirstName());
            preparedStatement.setString(4, tenant.getPhoneNumber());
            preparedStatement.setDate(5, java.sql.Date.valueOf(tenant.getDateOfBirthDay()));
            preparedStatement.setString(6, tenant.getGender());
            preparedStatement.setString(7, tenant.getCitizenIdentityCard());

            ketQua = preparedStatement.executeUpdate();

            preparedStatement.close();
            JDBCUtil.closeConnection(connection);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return ketQua;
    }

    @Override
    public int update(Member tenant) {
        int ketQua = 0;
        try {
            Connection connection = JDBCUtil.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(
                    "UPDATE Member SET lastName = ?, firstName = ?, phoneNumber = ?, dob = ?, gender = ?, citizenIdentityCard = ? WHERE memberID = ?");
            preparedStatement.setString(1, tenant.getLastName());
            preparedStatement.setString(2, tenant.getFirstName());
            preparedStatement.setString(3, tenant.getPhoneNumber());
            preparedStatement.setDate(4, java.sql.Date.valueOf(tenant.getDateOfBirthDay()));
            preparedStatement.setString(5, tenant.getGender());
            preparedStatement.setString(6, tenant.getCitizenIdentityCard());
            preparedStatement.setString(7, tenant.getMemberID());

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
                    "DELETE FROM Member WHERE memberID = ?");
            preparedStatement.setString(1, ID);

            ketQua = preparedStatement.executeUpdate();

            preparedStatement.close();
            JDBCUtil.closeConnection(connection);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return ketQua;
    }

    @Override
    public ArrayList<Member> selectAll() {
        ArrayList<Member> tenants = new ArrayList<>();
        try {
            Connection connection = JDBCUtil.getConnection();
            Statement statement = connection.createStatement();
            String sql = "SELECT * FROM Member";
            ResultSet resultSet = statement.executeQuery(sql);

            while (resultSet.next()) {
                String memberID = resultSet.getString("memberID");
                String lastName = resultSet.getString("lastName");
                String firstName = resultSet.getString("firstName");
                String phoneNumber = resultSet.getString("phoneNumber");
                LocalDate dateOfBirthDay = resultSet.getDate("dob").toLocalDate();
                String gender = resultSet.getString("gender");
                String citizenIdentityCard = resultSet.getString("citizenIdentityCard");

                Member tenant = new Member(memberID, lastName, firstName, phoneNumber, dateOfBirthDay, gender, citizenIdentityCard);
                tenants.add(tenant);
            }

            resultSet.close();
            statement.close();
            JDBCUtil.closeConnection(connection);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return tenants;
    }

    @Override
    public Member selectById(String ID) {
        Member tenant = null;
        try {
            Connection connection = JDBCUtil.getConnection();
            String sql = "SELECT * FROM Member WHERE memberID = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, ID);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                String memberID = resultSet.getString("memberID");
                String lastName = resultSet.getString("lastName");
                String firstName = resultSet.getString("firstName");
                String phoneNumber = resultSet.getString("phoneNumber");
                LocalDate dateOfBirthDay = resultSet.getDate("dob").toLocalDate();
                String gender = resultSet.getString("gender");
                String citizenIdentityCard = resultSet.getString("citizenIdentityCard");

                tenant = new Member(memberID, lastName, firstName, phoneNumber, dateOfBirthDay, gender, citizenIdentityCard);
            }
            resultSet.close();
            preparedStatement.close();
            JDBCUtil.closeConnection(connection);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return tenant;
    }

    private Member createMemberFromResultSet(ResultSet resultSet) throws SQLException {
        String memberID = resultSet.getString("memberID");
        String lastName = resultSet.getString("lastName");
        String firstName = resultSet.getString("firstName");
        String phoneNumber = resultSet.getString("phoneNumber");
        LocalDate dateOfBirthDay = resultSet.getDate("dob").toLocalDate();
        String gender = resultSet.getString("gender");
        String citizenIdentityCard = resultSet.getString("citizenIdentityCard");

        return new Member(memberID, lastName, firstName, phoneNumber, dateOfBirthDay, gender, citizenIdentityCard);
    }

    public ArrayList<Member> search(String keyword, String spaceManagerID){
        ArrayList<Member> searchResults = new ArrayList<>();
        try {
            Connection connection = JDBCUtil.getConnection();
            String sql = "SELECT * FROM MonthlyRentBill A JOIN RentalContract B ON A.workspaceID = B.memberID WHERE (A.memberID LIKE ? OR A.lastName LIKE ? OR A.firstName LIKE ?) AND B.spaceManagerID = ?";

            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, "%" + keyword + "%");
            preparedStatement.setString(2, "%" + keyword + "%");
            preparedStatement.setString(3, "%" + keyword + "%");
            preparedStatement.setString(4, spaceManagerID);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                Member tenant = createMemberFromResultSet(resultSet);
                searchResults.add(tenant);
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
