package com.example.springdatabasicdemo.models;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "properties")
public class Property {

    private int id;
    private String type;
    private String location;
    private double price;
    private Set<Deal> deals = new HashSet<>();
    private Set<Agent> agents = new HashSet<>();

    public Property(String type, String location, double price) {
        this.type = type;
        this.location = location;
        this.price = price;
    }

    // Пустой конструктор для Hibernate
    protected Property() {}

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    public int getId() { return id; }
    protected void setId(int id) { this.id = id; }

    @Column(name = "type", nullable = false, length = 50)
    public String getType() { return type; }
    private void setType(String type) { this.type = type; }

    @Column(name = "location", nullable = false, length = 100)
    public String getLocation() { return location; }
    private void setLocation(String location) { this.location = location; }

    @Column(name = "price", nullable = false)
    public double getPrice() { return price; }
    private void setPrice(double price) { this.price = price; }

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "property")
    public Set<Deal> getDeals() { return deals; }
    public void setDeals(Set<Deal> deals) { this.deals = deals; }

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "property_agents",
            joinColumns = @JoinColumn(name = "property_id"),
            inverseJoinColumns = @JoinColumn(name = "agent_id")
    )
    public Set<Agent> getAgents() { return agents; }
    public void setAgents(Set<Agent> agents) { this.agents = agents; }

    @Override
    public String toString() {
        return "Property {id=" + id + ", type='" + type + "', location='" + location + "', price=" + price + "}";
    }
}
