package com.example.springdatabasicdemo.models;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "deals")
public class Deal {

    private int id;
    private LocalDate dealDate;
    private double finalPrice;
    private Property property;
    private Buyer buyer;
    private Agent agent;

    public Deal(LocalDate dealDate, double finalPrice, Property property, Buyer buyer, Agent agent) {
        this.dealDate = dealDate;
        this.finalPrice = finalPrice;
        this.property = property;
        this.buyer = buyer;
        this.agent = agent;
    }

    // Пустой конструктор для Hibernate
    protected Deal() {}

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    public int getId() { return id; }
    protected void setId(int id) { this.id = id; }

    @Column(name = "deal_date", nullable = false)
    public LocalDate getDealDate() { return dealDate; }
    private void setDealDate(LocalDate dealDate) { this.dealDate = dealDate; }

    @Column(name = "final_price", nullable = false)
    public double getFinalPrice() { return finalPrice; }
    private void setFinalPrice(double finalPrice) { this.finalPrice = finalPrice; }

    @ManyToOne(optional = false)
    @JoinColumn(name = "property_id", nullable = false)
    public Property getProperty() { return property; }
    public void setProperty(Property property) { this.property = property; }

    @ManyToOne(optional = false)
    @JoinColumn(name = "buyer_id", nullable = false)
    public Buyer getBuyer() { return buyer; }
    public void setBuyer(Buyer buyer) { this.buyer = buyer; }

    @ManyToOne(optional = false)
    @JoinColumn(name = "agent_id", nullable = false)
    public Agent getAgent() { return agent; }
    public void setAgent(Agent agent) { this.agent = agent; }

    @Override
    public String toString() {
        return "Deal {id=" + id + ", dealDate=" + dealDate + ", finalPrice=" + finalPrice + "}";
    }
}
