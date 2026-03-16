/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DTO;

import java.time.LocalDate;

/**
 *
 */
public class CoUser {
    private String coUserID;
    private String memberID;
    private String lastName;
    private String firstName;
    private String phoneNumber;
    private LocalDate dob;
    private String gender;
    private String citizenIdentityCard;

    public String getFullName(){
        return lastName +" "+ firstName;
    }

    public CoUser(String coUserID, String memberID, String lastName,
                      String firstName, String phoneNumber, LocalDate dob,
                      String gender, String citizenIdentityCard) {
        this.coUserID = coUserID;
        this.memberID = memberID;
        this.lastName = lastName;
        this.firstName = firstName;
        this.phoneNumber = phoneNumber;
        this.dob = dob;
        this.gender = gender;
        this.citizenIdentityCard = citizenIdentityCard;
    }

    public CoUser() {
    }

    public CoUser(CoUser cohabitant) {
        this.coUserID = cohabitant.coUserID;
        this.memberID = cohabitant.memberID;
        this.lastName = cohabitant.lastName;
        this.firstName = cohabitant.firstName;
        this.phoneNumber = cohabitant.phoneNumber;
        this.dob = cohabitant.dob;
        this.gender = cohabitant.gender;
        this.citizenIdentityCard = cohabitant.citizenIdentityCard;
    }

    public LocalDate getDateOfBirthDay() {
        return dob;
    }

    public void setDateOfBirthDay(LocalDate dob) {
        this.dob = dob;
    }

    public String getCoUserID() {
        return coUserID;
    }

    public void setCoUserID(String coUserID) {
        this.coUserID = coUserID;
    }

    public String getMemberID() {
        return memberID;
    }

    public void setMemberID(String memberID) {
        this.memberID = memberID;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public LocalDate getDob() {
        return dob;
    }

    public void setDob(LocalDate dob) {
        this.dob = dob;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getCitizenIdentityCard() {
        return citizenIdentityCard;
    }

    public void setCitizenIdentityCard(String citizenIdentityCard) {
        this.citizenIdentityCard = citizenIdentityCard;
    }

    @Override
    public String toString() {
        return "CoUser{" +
                "coUserID='" + coUserID + '\'' +
                ", memberID='" + memberID + '\'' +
                ", lastName='" + lastName + '\'' +
                ", firstName='" + firstName + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", dob=" + dob +
                ", gender='" + gender + '\'' +
                ", citizenIdentityCard='" + citizenIdentityCard + '\'' +
                '}';
    }

}
