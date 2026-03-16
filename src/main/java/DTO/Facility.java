/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DTO;

import java.util.Objects;

/**
 *
 */
public class Facility {
    private String buildingId;
    private String nameFacility;
    private String city_Facility;
    private String district_Facility;
    private String address_Facility;
    private int numberOfWorkspace_Facility;

    public Facility(String buildingId, String nameFacility, String city_Buiding, String district_Facility,
                    String address_Facility, int numberOfWorkspace_Facility) {
        this.buildingId = buildingId;
        this.nameFacility = nameFacility;
        this.city_Facility = city_Buiding;
        this.district_Facility = district_Facility;
        this.address_Facility = address_Facility;
        this.numberOfWorkspace_Facility = numberOfWorkspace_Facility;
    }

    public Facility() {
        this.buildingId = "";
        this.nameFacility = "";
        this.city_Facility = "";
        this.district_Facility = "";
        this.address_Facility = "";
        this.numberOfWorkspace_Facility = 0;
    }

    public String getFacilityId() {
        return buildingId;
    }

    public void setFacilityId(String buildingId) {
        this.buildingId = buildingId;
    }

    public String getNameFacility() {
        return nameFacility;
    }

    public void setNameFacility(String nameFacility) {
        this.nameFacility = nameFacility;
    }

    public String getCity_Facility() {
        return city_Facility;
    }

    public void setCity_Facility(String city_Facility) {
        this.city_Facility = city_Facility;
    }

    public String getDistrict_Facility() {
        return district_Facility;
    }

    public void setDistrict_Facility(String district_Facility) {
        this.district_Facility = district_Facility;
    }

    public String getAddress_Facility() {
        return address_Facility;
    }

    public void setAddress_Facility(String address_Facility) {
        this.address_Facility = address_Facility;
    }

    public int getNumberOfWorkspace_Facility() {
        return numberOfWorkspace_Facility;
    }

    public void setNumberOfWorkspace_Facility(int numberOfWorkspace_Facility) {
        this.numberOfWorkspace_Facility = numberOfWorkspace_Facility;
    }

    @Override
    public int hashCode() {
        return Objects.hash(address_Facility, buildingId, city_Facility, district_Facility, nameFacility,
                numberOfWorkspace_Facility);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Facility other = (Facility) obj;
        return Objects.equals(address_Facility, other.address_Facility) && Objects.equals(buildingId, other.buildingId)
                && Objects.equals(city_Facility, other.city_Facility)
                && Objects.equals(district_Facility, other.district_Facility)
                && Objects.equals(nameFacility, other.nameFacility)
                && numberOfWorkspace_Facility == other.numberOfWorkspace_Facility;
    }

    @Override
    public String toString() {
        return "Facility [buildingId=" + buildingId + ", nameFacility=" + nameFacility + ", city_Buiding="
                + city_Facility + ", district_Facility=" + district_Facility + ", address_Facility=" + address_Facility
                + ", numberOfWorkspace_Facility=" + numberOfWorkspace_Facility + "]";
    }
}
