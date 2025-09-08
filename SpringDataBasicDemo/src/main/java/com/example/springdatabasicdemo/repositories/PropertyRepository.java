package com.example.springdatabasicdemo.repositories;

import com.example.springdatabasicdemo.models.Agent;
import com.example.springdatabasicdemo.models.Property;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PropertyRepository extends JpaRepository<Property, Integer> {

    // Найти все объекты недвижимости конкретного типа
    List<Property> findByType(String type);

    // Найти все объекты недвижимости по диапазону цен
    List<Property> findByPriceBetween(double minPrice, double maxPrice);

    // Найти все объекты недвижимости, связанные с конкретным агентом
    List<Property> findByAgents(Agent agent);
}
