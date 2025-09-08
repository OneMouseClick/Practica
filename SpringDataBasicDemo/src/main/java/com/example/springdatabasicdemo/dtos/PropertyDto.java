package com.example.springdatabasicdemo.dtos;

import java.util.Set;

public class PropertyDto {
    private int id;
    private String type;
    private String location;
    private double price;
    private Set<Integer> agentIds; // вместо полной вложенности

    public PropertyDto(int id, String type, String location, double price, Set<Integer> agentIds) {
        this.id = id;
        this.type = type;
        this.location = location;
        this.price = price;
        this.agentIds = agentIds;
    }

    public PropertyDto() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public Set<Integer> getAgentIds() { return agentIds; }
    public void setAgentIds(Set<Integer> agentIds) { this.agentIds = agentIds; }

    @Override
    public String toString() {
        return "Property {id=" + id + ", type=" + type + ", location=" + location + ", price=" + price + "}";
    }
}
