package com.example.springdatabasicdemo.models;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "buyers")
public class Buyer {

    private int id;
    private String fullName;
    private Set<Deal> deals = new HashSet<>();

    public Buyer(String fullName) {
        this.fullName = fullName;
    }

    // Пустой конструктор для Hibernate
    protected Buyer() {}

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    public int getId() { return id; }
    protected void setId(int id) { this.id = id; }

    @Column(name = "full_name", nullable = false, length = 100)
    public String getFullName() { return fullName; }
    private void setFullName(String fullName) { this.fullName = fullName; }

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "buyer")
    public Set<Deal> getDeals() { return deals; }
    public void setDeals(Set<Deal> deals) { this.deals = deals; }

    @Override
    public String toString() {
        return "Buyer {id=" + id + ", fullName='" + fullName + "'}";
    }
}
