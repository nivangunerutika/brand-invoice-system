package com.brand.entity;

import jakarta.persistence.*;

@Entity
public class Invoice {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String serviceDetails;
    private Integer qty;
    private Double costPerQty;
    private Double amountPayable;
    private String emailId;

    // Getters and Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getServiceDetails() { return serviceDetails; }
    public void setServiceDetails(String serviceDetails) { this.serviceDetails = serviceDetails; }

    public Integer getQty() { return qty; }
    public void setQty(Integer qty) { this.qty = qty; }

    public Double getCostPerQty() { return costPerQty; }
    public void setCostPerQty(Double costPerQty) { this.costPerQty = costPerQty; }

    public Double getAmountPayable() { return amountPayable; }
    public void setAmountPayable(Double amountPayable) { this.amountPayable = amountPayable; }

    public String getEmailId() { return emailId; }
    public void setEmailId(String emailId) { this.emailId = emailId; }
}
