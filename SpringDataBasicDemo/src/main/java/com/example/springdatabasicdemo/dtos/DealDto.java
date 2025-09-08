package com.example.springdatabasicdemo.dtos;

import java.time.LocalDate;

public class DealDto {
    private int id;
    private LocalDate dealDate;
    private double finalPrice;
    private int propertyId;
    private int buyerId;
    private int agentId;

    public DealDto(int id, LocalDate dealDate, double finalPrice, int propertyId, int buyerId, int agentId) {
        this.id = id;
        this.dealDate = dealDate;
        this.finalPrice = finalPrice;
        this.propertyId = propertyId;
        this.buyerId = buyerId;
        this.agentId = agentId;
    }

    public DealDto() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public LocalDate getDealDate() { return dealDate; }
    public void setDealDate(LocalDate dealDate) { this.dealDate = dealDate; }

    public double getFinalPrice() { return finalPrice; }
    public void setFinalPrice(double finalPrice) { this.finalPrice = finalPrice; }

    public int getPropertyId() { return propertyId; }
    public void setPropertyId(int propertyId) { this.propertyId = propertyId; }

    public int getBuyerId() { return buyerId; }
    public void setBuyerId(int buyerId) { this.buyerId = buyerId; }

    public int getAgentId() { return agentId; }
    public void setAgentId(int agentId) { this.agentId = agentId; }

    @Override
    public String toString() {
        return "Deal {id=" + id + ", date=" + dealDate + ", finalPrice=" + finalPrice + "}";
    }
}
