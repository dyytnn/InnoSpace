/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DTO;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;

/**
 *
 */
public class MonthlyRentBill {
    private String monthlyRentBillID;;
    private String workspaceID;
    private String memberID;
    private LocalDate date;
    private int repaymentPeriod;
    private Double totalPayment;
    private String status;

    public MonthlyRentBill(String monthlyRentBillID, String workspaceID, String memberID, LocalDate date, int repaymentPeriod, Double totalPayment, String status) {
        this.monthlyRentBillID = monthlyRentBillID;
        this.workspaceID = workspaceID;
        this.memberID = memberID;
        this.date = date;
        this.repaymentPeriod = repaymentPeriod;
        this.totalPayment = totalPayment;
        this.status = status;
    }

    public MonthlyRentBill() {
    }

    public MonthlyRentBill(MonthlyRentBill monthlyRentBill){
        this.monthlyRentBillID = monthlyRentBill.monthlyRentBillID;
        this.workspaceID = monthlyRentBill.workspaceID;
        this.memberID = monthlyRentBill.memberID;
        this.date = monthlyRentBill.date;
        this.repaymentPeriod = monthlyRentBill.repaymentPeriod;
        this.totalPayment = monthlyRentBill.totalPayment;
        this.status = monthlyRentBill.status;
    }

    public String getMonthlyRentBillID() {
        return monthlyRentBillID;
    }

    public void setMonthlyRentBillID(String monthlyRentBillID) {
        this.monthlyRentBillID = monthlyRentBillID;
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

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public int getRepaymentPeriod() {
        return repaymentPeriod;
    }

    public void setRepaymentPeriod(int repaymentPeriod) {
        this.repaymentPeriod = repaymentPeriod;
    }

    public Double getTotalPayment() {
        return totalPayment;
    }

    public void setTotalPayment(Double totalPayment) {
        this.totalPayment = totalPayment;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "MonthlyRentBill{" +
                "monthlyRentBillID='" + monthlyRentBillID + '\'' +
                ", workspaceID='" + workspaceID + '\'' +
                ", memberID='" + memberID + '\'' +
                ", date=" + date +
                ", repaymentPeriod=" + repaymentPeriod +
                ", totalPayment=" + totalPayment +
                ", status='" + status + '\'' +
                '}';
    }
}
