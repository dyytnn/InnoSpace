/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DTO;

/**
 *
 */
public class Workspace {
    private String workspaceID;
    private String facilityID;
    private String roomNumber;
    private Double area;
    private int bedrooms;
    private int bathrooms;
    private String furniture;
    private String status;

    public Workspace(String workspaceID, String facilityID, String roomNumber,
            Double area, int bedrooms, int bathrooms, String furniture ,String status) {
        this.workspaceID = workspaceID;
        this.facilityID = facilityID;
        this.roomNumber = roomNumber;
        this.area = area;
        this.bedrooms = bedrooms;
        this.bathrooms = bathrooms;
        this.furniture = furniture;
        this.status=status;
    }

    public Workspace() {
    }

    public Workspace(Workspace apartment) {
        this.workspaceID = apartment.workspaceID;
        this.facilityID = apartment.facilityID;
        this.roomNumber = apartment.roomNumber;
        this.area = apartment.area;
        this.bedrooms = apartment.bedrooms;
        this.bathrooms = apartment.bathrooms;
        this.furniture = apartment.furniture;
        this.status=apartment.status;
    }

    public String getWorkspaceID() {
        return workspaceID;
    }

    public void setWorkspaceID(String workspaceID) {
        this.workspaceID = workspaceID;
    }

    public String getFacilityID() {
        return facilityID;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setFacilityID(String facilityID) {
        this.facilityID = facilityID;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(String roomNumber) {
        this.roomNumber = roomNumber;
    }

    public Double getArea() {
        return area;
    }

    public void setArea(Double area) {
        this.area = area;
    }

    public int getBedrooms() {
        return bedrooms;
    }

    public void setBedrooms(int bedrooms) {
        this.bedrooms = bedrooms;
    }

    public int getBathrooms() {
        return bathrooms;
    }

    public void setBathrooms(int bathrooms) {
        this.bathrooms = bathrooms;
    }

    public String getEquipment() {
        return furniture;
    }

    public String getStatus() {
        return status;
    }

    public void setEquipment(String furniture) {
        this.furniture = furniture;
    }

    @Override
    public String toString() {
        return "Workspace{" +
                "workspaceID='" + workspaceID + '\'' +
                ", facilityID='" + facilityID + '\'' +
                ", roomNumber='" + roomNumber + '\'' +
                ", area=" + area +
                ", bedrooms=" + bedrooms +
                ", bathrooms=" + bathrooms +
                ", furniture='" + furniture + '\'' +
                ", furniture='" + status + '\'' +
                '}';
    }
}
