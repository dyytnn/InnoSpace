package BUS;

import DAO.EquipmentDAO;
import DAO.RentalContractDAO;
import DTO.Equipment;
import DTO.RentalContract;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;

import java.lang.reflect.Array;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;

public class RentalContractBUS {
    private ArrayList<RentalContract> leaseAgreements = new ArrayList<>();

    private static RentalContractBUS instance;

    public static RentalContractBUS getInstance() {
        if (instance == null) {
            instance = new RentalContractBUS();
        }
        return instance;
    }

    public RentalContractBUS() {
        this.leaseAgreements = RentalContractDAO.getInstance().selectAll();
    }

    public ArrayList<RentalContract> getAll() {
        RentalContractDAO leaseAgreementDAO = RentalContractDAO.getInstance();
        return leaseAgreementDAO.selectAll();
    }

    public boolean add(RentalContract leaseAgreement) {
        boolean check = RentalContractDAO.getInstance().insert(leaseAgreement) != 0;
        if (check) {
            this.leaseAgreements.add(leaseAgreement);
        }
        return check;
    }

    public boolean delete(RentalContract leaseAgreement) {
        boolean check = RentalContractDAO.getInstance().delete(leaseAgreement.getRentalContractID()) != 0;
        if (check) {
            this.leaseAgreements.remove(leaseAgreement);
        }
        return check;
    }

    public boolean update(RentalContract leaseAgreement) {
        boolean check = RentalContractDAO.getInstance().update(leaseAgreement) != 0;
        if (check) {
            int index = getIndexByRentalContractID(leaseAgreement.getRentalContractID());
            if (index != -1) {
                this.leaseAgreements.set(index, leaseAgreement);
            }
        }
        return check;
    }

    public ArrayList<RentalContract> getRentalContractsWithMemberId(String tenantId) {
        ArrayList<RentalContract> leaseAgreementsWithMemberID = new ArrayList<>();
        for (RentalContract leaseAgreement : leaseAgreements) {
            if (Objects.equals(leaseAgreement.getMemberID(), tenantId)) {
                leaseAgreementsWithMemberID.add(leaseAgreement);
            }
        }
        return leaseAgreementsWithMemberID;
    }

    public ArrayList<RentalContract> getRentalContractsWithWorkspaceID(String WorkspaceID) {
        ArrayList<RentalContract> leaseAgreementsWithWorkspaceID = new ArrayList<>();
        for (RentalContract leaseAgreement : leaseAgreements) {
            if (Objects.equals(leaseAgreement.getWorkspaceID(), WorkspaceID)) {
                leaseAgreementsWithWorkspaceID.add(leaseAgreement);
            }
        }
        return leaseAgreementsWithWorkspaceID;
    }

    public ArrayList<RentalContract> getRentalContractsWithSpaceManagerID(String SpaceManagerID) {
        ArrayList<RentalContract> leaseAgreementsWithFacilityID = new ArrayList<>();
        for (RentalContract leaseAgreement : leaseAgreements) {
            if (Objects.equals(leaseAgreement.getSpaceManagerID(), SpaceManagerID)) {
                leaseAgreementsWithFacilityID.add(leaseAgreement);
            }
        }
        return leaseAgreementsWithFacilityID;
    }

    public int getIndexByRentalContractID(String rentalContractID) {
        for (int i = 0; i < this.leaseAgreements.size(); i++) {
            if (this.leaseAgreements.get(i).getRentalContractID().equals(rentalContractID)) {
                return i;
            }
        }
        return -1; // Not found
    }

    public ArrayList<RentalContract> searchWorkspaces(String keyword, String spaceManagerID) {
        return RentalContractDAO.getInstance().search(keyword, spaceManagerID);
    }
}
