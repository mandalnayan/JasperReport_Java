package com.iispl.model;

import java.io.Serializable;

public class Invoice implements Serializable {

    private static final long serialVersionUID = 1L;

    // =====================
    // Customer Info
    // =====================
    private String name;
    private String address;

    // =====================
    // Billing Info
    // =====================
    private String relationshipNumber;
    private String billNumber;
    private String billDate;
    private String billPeriod;
    private String payByDate;
    private String alternateMobile;

    // =====================
    // Constructors
    // =====================
    public Invoice() {
    }

    public Invoice(String name,
                       String address,
                       String relationshipNumber,
                       String billNumber,
                       String billDate,
                       String billPeriod,
                       String payByDate,
                       String alternateMobile) {

        this.name = name;
        this.address = address;
        this.relationshipNumber = relationshipNumber;
        this.billNumber = billNumber;
        this.billDate = billDate;
        this.billPeriod = billPeriod;
        this.payByDate = payByDate;
        this.alternateMobile = alternateMobile;
    }

    // =====================
    // Getters & Setters
    // =====================
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getRelationshipNumber() {
        return relationshipNumber;
    }

    public void setRelationshipNumber(String relationshipNumber) {
        this.relationshipNumber = relationshipNumber;
    }

    public String getBillNumber() {
        return billNumber;
    }

    public void setBillNumber(String billNumber) {
        this.billNumber = billNumber;
    }

    public String getBillDate() {
        return billDate;
    }

    public void setBillDate(String billDate) {
        this.billDate = billDate;
    }

    public String getBillPeriod() {
        return billPeriod;
    }

    public void setBillPeriod(String billPeriod) {
        this.billPeriod = billPeriod;
    }

    public String getPayByDate() {
        return payByDate;
    }

    public void setPayByDate(String payByDate) {
        this.payByDate = payByDate;
    }

    public String getAlternateMobile() {
        return alternateMobile;
    }

    public void setAlternateMobile(String alternateMobile) {
        this.alternateMobile = alternateMobile;
    }
}

