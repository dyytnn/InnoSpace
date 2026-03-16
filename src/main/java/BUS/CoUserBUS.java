package BUS;

import DAO.CoUserDAO;
import DAO.MonthlyRentBillDAO;
import DAO.MemberDAO;
import DTO.CoUser;
import DTO.MonthlyRentBill;
import DTO.Member;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.chart.PieChart;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Objects;

public class CoUserBUS {
    private ArrayList<CoUser> cohabitants = new ArrayList<>();

    public CoUserBUS() {
        this.cohabitants = CoUserDAO.getInstance().selectAll();
    }
    private static CoUserBUS instance;
    public static CoUserBUS getInstance() {
        if (instance == null) {
            instance = new CoUserBUS();
        }
        return instance;
    }
    public ArrayList<CoUser> getAll() {

        CoUserDAO cohabitantDAO = CoUserDAO.getInstance();
        return cohabitantDAO.selectAll();
    }

    public boolean add(CoUser cohabitant) {
        boolean check = CoUserDAO.getInstance().insert(cohabitant) != 0;
        if (check) {
            this.cohabitants.add(cohabitant);
        }
        return check;
    }

    public boolean delete(CoUser cohabitant) {
        boolean check = CoUserDAO.getInstance().delete(cohabitant.getCoUserID()) != 0;
        if (check) {
            this.cohabitants.remove(cohabitant);
        }
        return check;
    }

    public boolean update(CoUser cohabitant) {
        boolean check = CoUserDAO.getInstance().update(cohabitant) != 0;
        if (check) {
            this.cohabitants.set(getIndexByCoUserID(cohabitant.getCoUserID()), cohabitant);
        }
        return check;
    }

    public int getIndexByCoUserID(String coUserID) {
        int i = 0;
        int index = -1;
        while (i < this.cohabitants.size() && index == -1) {
            if (cohabitants.get(i).getCoUserID().equals(coUserID)) {
                index = i;
            } else {
                i++;
            }
        }
        return index;
    }

    public ArrayList<CoUser> getCoUsersWithMemberId(String memberID) {
        ArrayList<CoUser> cohabitantsWithMemberID = new ArrayList<>();
        for (CoUser cohabitant : cohabitants) {
            if (Objects.equals(cohabitant.getMemberID(), memberID)) {
                cohabitantsWithMemberID.add(cohabitant);
            }
        }
        return  cohabitantsWithMemberID;
    }

    public ArrayList<CoUser> searchCoUsers(String keyword, String spaceManagerID) {
        return CoUserDAO.getInstance().search(keyword, spaceManagerID);
    }
}
