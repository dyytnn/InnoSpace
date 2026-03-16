package BUS;

import java.time.LocalDate;
import java.time.Period;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;

import DAO.FacilityDAO;
import DAO.SpaceManagerDAO;
import DAO.MemberDAO;
import DTO.SpaceManager;
import DTO.Member;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Label;
import javafx.scene.text.Text;

public class SpaceManagerBUS {

    private int MAX = 100;

   private final SpaceManagerDAO BlDAO = new SpaceManagerDAO();
    public ArrayList<SpaceManager> listSpaceManagerDAOs = new ArrayList<>();

    private static SpaceManagerBUS instance;

    public static SpaceManagerBUS getInstance() {
        if (instance == null) {
            instance = new SpaceManagerBUS();
        }
        return instance;
    }


    public SpaceManagerBUS() {
        listSpaceManagerDAOs = BlDAO.selectAll();
    }

    public ArrayList<SpaceManager> getAll() {
        return this.listSpaceManagerDAOs;
    }

    public SpaceManager getByIndex(int index) {
        return this.listSpaceManagerDAOs.get(index);
    }

    public boolean insert(SpaceManager buildingManager) {
        boolean check = SpaceManagerDAO.getInstance().insert(buildingManager) > 0;
        if (check) {
            this.listSpaceManagerDAOs.add(buildingManager);
        }
        return check;
    }

    public boolean delete(SpaceManager buildingManager) {
        boolean check = SpaceManagerDAO.getInstance().delete(buildingManager.getSpaceManagerId()) != 0;
        if (check) {
            this.listSpaceManagerDAOs.remove(buildingManager);
        }
        return check;
    }
    public boolean update(SpaceManager buildingManager) {
        boolean updated = SpaceManagerDAO.getInstance().update(buildingManager) != 0;
        if (updated) {
            int index = getIndexByFacilityId(buildingManager.getFacilityId());
            if (index != -1) {
                this.listSpaceManagerDAOs.set(index, buildingManager);
            }
        }
        return updated;
    }

    public SpaceManager getSpaceManagerById(String BMID) {
        return SpaceManagerDAO.getInstance().selectById(BMID);
    }
    private int getIndexByFacilityId(String buildingManegerId) {
        for (int i = 0; i < listSpaceManagerDAOs.size(); i++) {
            if (listSpaceManagerDAOs.get(i).getFacilityId().equals(buildingManegerId)) {
                return i;
            }
        }
        return -1;
    }

    public void setInfor(Text id, Text fullName, Text phone, Text dob, Text gender, Text cccd, String ID){
        SpaceManager buildingManager = getSpaceManagerById(ID);
        System.out.println("___ "+ buildingManager);
        if(buildingManager != null){
            id.setText(buildingManager.getSpaceManagerId());
            fullName.setText(buildingManager.getLastName() + " " + buildingManager.getFirstName());
            phone.setText(buildingManager.getPhoneNumber());
            dob.setText(String.valueOf(buildingManager.getDob()));
            gender.setText(buildingManager.getGender());
            cccd.setText(buildingManager.getCitizenIdentityCard());
        }
    }


    public ArrayList<SpaceManager> search(String text, String type) {
        ArrayList<SpaceManager> result = new ArrayList<>();
        text = text.toLowerCase();
        if (text == null || type == null || type.isEmpty()) {
            return result;
        }

        switch (type) {
            case "Tìm Theo Ten" -> {
                for (SpaceManager i : this.listSpaceManagerDAOs) {
                    if (i.getLastName().toLowerCase().contains(text)) {
                        result.add(i);
                    }

                }
            }

        

          case "Giới Tính" -> {
                    for (SpaceManager i : this.listSpaceManagerDAOs) {
                       
                        if ((i.getGender()).toLowerCase().contains(text)) {
                            result.add(i);
                        }
                    }
                }
            }
            
        System.out.println("Kết quả tìm kiếm: " + result);
        return result;
    }

}
