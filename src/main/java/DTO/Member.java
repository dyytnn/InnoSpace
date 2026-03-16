/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DTO;

import java.time.LocalDate;

/**
 *
 */
public class Member {
    private String memberID;
    private String lastName;
    private String firstName;
    private String phoneNumber;
    private LocalDate dateOfBirthDay;
    private String gender;
    private String citizenIdentityCard;

    public Member(String memberID, String lastName, String firstName, String phoneNumber, LocalDate dateOfBirthDay, String gender, String citizenIdentityCard) {
        this.memberID = memberID;
        this.lastName = lastName;
        this.firstName = firstName;
        this.phoneNumber = phoneNumber;
        this.dateOfBirthDay = dateOfBirthDay;
        this.gender = gender;
        this.citizenIdentityCard = citizenIdentityCard;
    }

    public Member() {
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

    public LocalDate getDateOfBirthDay() {
        return dateOfBirthDay;
    }

    public void setDateOfBirthDay(LocalDate dateOfBirthDay) {
        this.dateOfBirthDay = dateOfBirthDay;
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

}
