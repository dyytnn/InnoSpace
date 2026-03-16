package BUS;

import java.util.ArrayList;
import java.util.HashMap;

import DAO.FacilityDAO;
import DTO.Facility;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.chart.PieChart;
import javafx.scene.control.Label;

public class FacilityBUS {
    private final FacilityDAO BlDAO = new FacilityDAO();
    public ArrayList<Facility> listFacilitys = new ArrayList<>();

    public FacilityBUS() {
        listFacilitys = BlDAO.selectAll();
    }

    public ArrayList<Facility> getAll() {
        return this.listFacilitys;
    }

    public Facility getByIndex(int index) {
        return this.listFacilitys.get(index);
    }
    public boolean insert(Facility building) {
        boolean check = FacilityDAO.getInstance().insert(building) > 0;
        if (check) {
            this.listFacilitys.add(building);
        }
        return check;
    }

    public boolean delete(Facility building) {
        boolean check = FacilityDAO.getInstance().delete(building.getFacilityId()) != 0;
        if (check) {
            this.listFacilitys.remove(building);
        }
        return check;
    }

    public boolean update(Facility building) {
        boolean updated = FacilityDAO.getInstance().update(building) != 0;
        if (updated) {
            int index = getIndexByFacilityId(building.getFacilityId());
            if (index != -1) {
                this.listFacilitys.set(index, building);
            }
        }
        return updated;
    }
    private int getIndexByFacilityId(String buildingId) {
        for (int i = 0; i < listFacilitys.size(); i++) {
            if (listFacilitys.get(i).getFacilityId().equals(buildingId)) {
                return i; // Trả về chỉ mục khi tìm thấy
            }
        }
        return -1; 
    }

    public ArrayList<Facility> search(String text, String type) {
        ArrayList<Facility> result = new ArrayList<>();
        if (text == null || text.isEmpty() || type == null || type.isEmpty()) {
            // Xử lý khi dữ liệu đầu vào không hợp lệ
            return result;
        }

        for (Facility i : this.listFacilitys) {
            System.out.println(i); 
        }

        text = text.toLowerCase();

        switch (type) {
            case "Tất cả"  ->
                {
                    for (Facility i : this.listFacilitys) {
                            result.add(i);
                    }
                }
            case "Tên Tòa Nhà"  ->
                {
                    for (Facility i : this.listFacilitys) {
                      
                        if ((i.getNameFacility()).toLowerCase().contains(text)) {
                            result.add(i);
                        }
                    }
                }
                case "quận" -> {
                    for (Facility i : this.listFacilitys) {
                       
                        if ((i.getDistrict_Facility()).toLowerCase().contains(text)) {
                            result.add(i);
                        }
                    }
                }

               
            
        }
        System.out.println("Kết quả tìm kiếm: " + result);
        return result;
    }

}
