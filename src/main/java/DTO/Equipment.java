/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DTO;

/**
 *
 */
public class Equipment {
    private String equipmentID;
    private String workspaceID;
    private String nameEquipment;
    private String conditionEquipment;
    private Double price;
    public Equipment(String furniture, String workspaceID, String name, String condition, Double price) {
        this.equipmentID = furniture;
        this.workspaceID = workspaceID;
        this.nameEquipment = name;
        this.conditionEquipment = condition;
        this.price = price;
    }

    public String getEquipmentID() {
        return equipmentID;
    }

    public void setEquipmentID(String equipmentID) {
        this.equipmentID = equipmentID;
    }

    public String getNameEquipment() {
        return nameEquipment;
    }

    public void setNameEquipment(String nameEquipment) {
        this.nameEquipment = nameEquipment;
    }

    public String getConditionEquipment() {
        return conditionEquipment;
    }

    public void setConditionEquipment(String conditionEquipment) {
        this.conditionEquipment = conditionEquipment;
    }

    public Equipment() {
    }
    public Equipment(Equipment f){
        equipmentID = f.equipmentID;
        workspaceID = f.workspaceID;
        nameEquipment = f.nameEquipment;
        conditionEquipment = f.conditionEquipment;
        price = f.price;
    }
    public Double getPrice() {
        return price;
    }
    public void setPrice(Double price) {
        this.price = price;
    }
    public String getCondition() {
        return conditionEquipment;
    }
    public void setCondition(String condition) {
        this.conditionEquipment = condition;
    }
    public String getName() {
        return nameEquipment;
    }
    public void setName(String name) {
        this.nameEquipment = name;
    }
    public String getWorkspaceID() {
        return workspaceID;
    }
    public void setWorkspaceID(String workspaceID) {
        this.workspaceID = workspaceID;
    }
    public String getEquipment() {
        return equipmentID;
    }
    public void setEquipment(String furniture) {
        this.equipmentID = furniture;
    }
    @Override
    public String toString() {
        return "Equipment{" +
                "furniture='" + equipmentID + '\'' +
                ", workspaceID='" + workspaceID + '\'' +
                ", name='" + nameEquipment + '\'' +
                ", condition='" + conditionEquipment + '\'' +
                ", price=" + price +
                '}';
    }
}
