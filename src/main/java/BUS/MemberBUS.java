package BUS;

import DAO.WorkspaceDAO;
import DAO.MemberDAO;
import DTO.Workspace;
import DTO.RentalContract;
import DTO.MonthlyRentBill;
import DTO.Member;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.Label;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class MemberBUS {
    private ArrayList<Member> tenants = new ArrayList<>();
    private static MemberBUS instance;

    public static MemberBUS getInstance() {
        if (instance == null) {
            instance = new MemberBUS();
        }
        return instance;
    }

    public MemberBUS() {
        this.tenants = MemberDAO.getInstance().selectAll();
    }

    public ArrayList<Member> getAll() {
        MemberDAO tenantDAO = MemberDAO.getInstance();
        return tenantDAO.selectAll();
    }

    public boolean add(Member tenant) {
        boolean check = MemberDAO.getInstance().insert(tenant) != 0;
        if (check) {
            this.tenants.add(tenant);
        }
        return check;
    }

    public boolean delete(Member tenant) {
        boolean check = MemberDAO.getInstance().delete(tenant.getMemberID()) != 0;
        if (check) {
            this.tenants.remove(tenant);
        }
        return check;
    }

    public boolean update(Member tenant) {
        boolean check = MemberDAO.getInstance().update(tenant) != 0;
        if (check) {
            int index = getIndexByMemberID(tenant.getMemberID());
            if (index != -1) {
                this.tenants.set(index, tenant);
            }
        }
        return check;
    }

    private int getIndexByMemberID(String memberID) {
        for (int i = 0; i < tenants.size(); i++) {
            if (tenants.get(i).getMemberID().equals(memberID)) {
                return i;
            }
        }
        return -1;
    }
    // Phương thức lấy thông tin một Member dựa trên ID
    public Member getMemberById(String memberID) {
        return MemberDAO.getInstance().selectById(memberID);
    }
    public void setInfor(Label fullName, Label phone, Label dob, Label gender, Label cccd, String ID){
        Member tenant = getMemberById(ID);
        if(tenant != null){
            fullName.setText("Họ & Tên: "+ tenant.getLastName() + " " + tenant.getFirstName());
            phone.setText("SDT: "+tenant.getPhoneNumber());
            dob.setText("Dob: "+ tenant.getDateOfBirthDay());
            gender.setText("Giới tính: "+tenant.getGender());
            cccd.setText("CCCD: "+tenant.getCitizenIdentityCard());
        }
    }

    public ArrayList<Member> getMemberWithFacilityID(String facilityID) {
        ArrayList<Member> tenants = new ArrayList<>();
        RentalContractBUS leaseAgreementBUS = new RentalContractBUS();
        for (RentalContract leaseAgreement: leaseAgreementBUS.getAll()){
            if (leaseAgreement.getSpaceManagerID().equals(facilityID)){
                Member tenant = MemberDAO.getInstance().selectById(leaseAgreement.getMemberID());
                tenants.add(tenant);
            }
        }

        return tenants;
    }

    public ArrayList<Member> searchMembers(String keyword, String spaceManagerID) {
        return MemberDAO.getInstance().search(keyword, spaceManagerID);
    }


}
