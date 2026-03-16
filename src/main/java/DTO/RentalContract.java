/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DTO;

import java.time.LocalDate;

/**
 *
 */
public class RentalContract {
    private String rentalContractID;
    private String memberID;
    private String workspaceID;
    private String spaceManagerID;
    private LocalDate signingDate;
    private LocalDate leaseStartDate;
    private LocalDate leaseEndDate;
    private Double leaseTerm;
    private Double deposit;
    private Double monthlyRent;
    public RentalContract(String rentalContractID, String memberID, String workspaceID,
                          String spaceManagerID, LocalDate signingDate, LocalDate leaseStartDate,
                          LocalDate leaseEndDate, Double leaseTerm, Double deposit, Double monthlyRent) {
        this.rentalContractID = rentalContractID;
        this.workspaceID = workspaceID;
        this.memberID = memberID;
        this.spaceManagerID = spaceManagerID;
        this.signingDate = signingDate;
        this.leaseStartDate = leaseStartDate;
        this.leaseEndDate = leaseEndDate;
        this.leaseTerm = leaseTerm;
        this.deposit = deposit;
        this.monthlyRent = monthlyRent;
    }
    public RentalContract() {
    }

    public RentalContract(RentalContract leaseAgreement) {
        this.rentalContractID = leaseAgreement.rentalContractID;
        this.workspaceID = leaseAgreement.workspaceID;
        this.memberID = leaseAgreement.memberID;
        this.spaceManagerID = leaseAgreement.spaceManagerID;
        this.signingDate = leaseAgreement.signingDate;
        this.leaseStartDate = leaseAgreement.leaseStartDate;
        this.leaseEndDate = leaseAgreement.leaseEndDate;
        this.leaseTerm = leaseAgreement.leaseTerm;
        this.deposit = leaseAgreement.deposit;
        this.monthlyRent = leaseAgreement.monthlyRent;
    }
    public String getRentalContractID() {
        return rentalContractID;
    }
    public void setRentalContractID(String rentalContractID) {
        this.rentalContractID = rentalContractID;
    }
    public String getWorkspaceID() {
        return workspaceID;
    }
    public void setWorkspaceID(String workspaceID) {
        this.workspaceID = workspaceID;
    }
    public String getMemberID() {
        return memberID;
    }
    public void setMemberID(String memberID) {
        this.memberID = memberID;
    }
    public String getSpaceManagerID() {
        return spaceManagerID;
    }
    public void setSpaceManagerID(String spaceManagerID) {
        this.spaceManagerID = spaceManagerID;
    }
    public LocalDate getSigningDate() {
        return signingDate;
    }
    public void setSigningDate(LocalDate signingDate) {
        this.signingDate = signingDate;
    }
    public LocalDate getLeaseStartDate() {
        return leaseStartDate;
    }
    public void setLeaseStartDate(LocalDate leaseStartDate) {
        this.leaseStartDate = leaseStartDate;
    }
    public LocalDate getLeaseEndDate() {
        return leaseEndDate;
    }
    public void setLeaseEndDate(LocalDate leaseEndDate) {
        this.leaseEndDate = leaseEndDate;
    }
    public Double getLeaseTerm() {
        return leaseTerm;
    }
    public void setLeaseTerm(Double leaseTerm) {
        this.leaseTerm = leaseTerm;
    }
    public Double getDeposit() {
        return deposit;
    }
    public void setDeposit(Double deposit) {
        this.deposit = deposit;
    }
    public Double getMonthlyRent() {
        return monthlyRent;
    }
    public void setMonthlyRent(Double monthlyRent) {
        this.monthlyRent = monthlyRent;
    }

    @Override
    public String toString() {
        return "RentalContract{" +
                "rentalContractID='" + rentalContractID + '\'' +
                ", memberID='" + memberID + '\'' +
                ", workspaceID='" + workspaceID + '\'' +
                ", spaceManagerID='" + spaceManagerID + '\'' +
                ", signingDate=" + signingDate +
                ", leaseStartDate=" + leaseStartDate +
                ", leaseEndDate=" + leaseEndDate +
                ", leaseTerm=" + leaseTerm +
                ", deposit=" + deposit +
                ", monthlyRent=" + monthlyRent +
                '}';
    }
}
