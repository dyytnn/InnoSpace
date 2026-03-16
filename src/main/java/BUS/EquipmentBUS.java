package BUS;

import DAO.WorkspaceDAO;
import DAO.EquipmentDAO;
import DTO.Workspace;
import DTO.Equipment;
import DTO.MonthlyRentBill;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.Objects;

public class EquipmentBUS {
    private ArrayList<Equipment> listEquipment = new ArrayList<>();
    public EquipmentBUS() {
        this.listEquipment = EquipmentDAO.getInstance().selectAll();
    }

    public ArrayList<Equipment> getAll(){
        return this.listEquipment;
    }

    public boolean add(Equipment furniture){
        boolean check = EquipmentDAO.getInstance().insert(furniture)!=0;
        if (check){
            this.listEquipment.add(furniture);
        }
        return check;
    }

    public boolean delete(Equipment furniture){
        boolean check = EquipmentDAO.getInstance().delete(furniture.getEquipmentID())!=0;
        if (check){
            this.listEquipment.remove(furniture);
        }
        return check;
    }

    public boolean update(Equipment furniture){
        boolean check = EquipmentDAO.getInstance().update(furniture)!=0;
        if (check){
            this.listEquipment.set(getIndexByEquipmentID(furniture.getEquipmentID()), furniture);
        }
        return check;
    }

    public int getIndexByEquipmentID(String equipmentID){
        int i=0;
        int vitri=-1;
        while (i < this.listEquipment.size() && vitri == -1){
            if (listEquipment.get(i).getEquipmentID().equals(equipmentID)){
                vitri = i;
            } else {
                i++;
            }
        }
        return vitri;
    }

    public ArrayList<Equipment> getEquipmentByWorkspaceID(String WorkspaceID){
        ArrayList<Equipment> furnitureByWorkspaceID = new ArrayList<>();
        for (Equipment furniture : listEquipment) {
            if (Objects.equals(furniture.getWorkspaceID(), WorkspaceID)) {
                furnitureByWorkspaceID.add(furniture);
            }
        }
        return  furnitureByWorkspaceID;
    }

    public int importExcel(String url){
        try {
            FileInputStream fis = new FileInputStream(url);
            Workbook workbook = new XSSFWorkbook(fis);
            Sheet sheet = workbook.getSheetAt(0);
            for (int rowIndex = 1; rowIndex <= sheet.getLastRowNum(); rowIndex++) {
                Row row = sheet.getRow(rowIndex);
                if (row != null) {
                    String equipmentID = row.getCell(0).getStringCellValue();
                    String workspaceID = row.getCell(1).getStringCellValue();
                    String nameEquipment = row.getCell(2).getStringCellValue();
                    String conditionEquipment = row.getCell(3).getStringCellValue();
                    double price = row.getCell(4).getNumericCellValue();
                    Equipment furniture = new Equipment(equipmentID, workspaceID, nameEquipment, conditionEquipment, price);
                    listEquipment.add(furniture);
                    add(furniture);
                }
            }

            fis.close();
            workbook.close();
        } catch (Exception e) {
            return 0;
        }
        return 1;
    }

    public ArrayList<Equipment> searchWorkspaces(String keyword, String spaceManagerID) {
        return EquipmentDAO.getInstance().search(keyword, spaceManagerID);
    }
}
