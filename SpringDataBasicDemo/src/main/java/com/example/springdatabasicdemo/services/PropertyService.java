package com.example.springdatabasicdemo.services;

import com.example.springdatabasicdemo.dtos.PropertyDto;

import java.util.List;
import java.util.Optional;

public interface PropertyService<ID> {

    PropertyDto register(PropertyDto property);

    void remove(PropertyDto property);

    void remove(ID id);

    Optional<PropertyDto> findProperty(ID id);

    List<PropertyDto> getAll();

    List<PropertyDto> findPropertiesByType(String type);

    List<PropertyDto> findPropertiesByPriceRange(double minPrice, double maxPrice);

    List<PropertyDto> findPropertiesByAgent(ID agentId);
}
