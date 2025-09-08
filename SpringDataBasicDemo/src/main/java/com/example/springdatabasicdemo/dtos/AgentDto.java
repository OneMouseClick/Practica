package com.example.springdatabasicdemo.dtos;

import java.util.Set;

public class AgentDto {
    private int id;
    private String name;
    private Set<Integer> propertyIds;

    public AgentDto(int id, String name, Set<Integer> propertyIds) {
        this.id = id;
        this.name = name;
        this.propertyIds = propertyIds;
    }

    public AgentDto() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Set<Integer> getPropertyIds() { return propertyIds; }
    public void setPropertyIds(Set<Integer> propertyIds) { this.propertyIds = propertyIds; }

    @Override
    public String toString() {
        return "Agent {id=" + id + ", name=" + name + "}";
    }
}
