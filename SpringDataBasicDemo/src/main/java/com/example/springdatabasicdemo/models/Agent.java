package com.example.springdatabasicdemo.models;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "agents")
public class Agent {

    private int id;
    private String name;
    private Set<Property> properties = new HashSet<>();
    private Set<Deal> deals = new HashSet<>();

    public Agent(String name) {
        this.name = name;
    }

    // Пустой конструктор для Hibernate
    protected Agent() {}

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    public int getId() { return id; }
    protected void setId(int id) { this.id = id; }

    @Column(name = "name", nullable = false, length = 100)
    public String getName() { return name; }
    private void setName(String name) { this.name = name; }

    @ManyToMany(mappedBy = "agents", fetch = FetchType.LAZY)
    public Set<Property> getProperties() { return properties; }
    public void setProperties(Set<Property> properties) { this.properties = properties; }

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "agent")
    public Set<Deal> getDeals() { return deals; }
    public void setDeals(Set<Deal> deals) { this.deals = deals; }

    @Override
    public String toString() {
        return "Agent {id=" + id + ", name='" + name + "'}";
    }
}
