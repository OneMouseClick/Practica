package com.example.springdatabasicdemo.controllers;

import com.example.springdatabasicdemo.dtos.PropertyDto;
import com.example.springdatabasicdemo.services.PropertyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/properties")
public class PropertyController {

    @Autowired
    private PropertyService propertyService;

    @GetMapping
    public List<PropertyDto> all() {
        return propertyService.getAll();
    }

    @PostMapping
    public PropertyDto newProperty(@RequestBody PropertyDto newProperty) {
        return propertyService.register(newProperty);
    }

    @GetMapping("/{id}")
    public PropertyDto one(@PathVariable Integer id) throws Throwable {
        return (PropertyDto) propertyService.findProperty(id)
                .orElseThrow(() -> new PropertyNotFoundException(id));
    }

    @DeleteMapping("/{id}")
    public void deleteProperty(@PathVariable Integer id) {
        propertyService.remove(id);
    }

    @GetMapping("/byType")
    public List<PropertyDto> byType(@RequestParam String type) {
        return propertyService.findPropertiesByType(type);
    }

    @GetMapping("/byPriceRange")
    public List<PropertyDto> byPriceRange(@RequestParam double minPrice, @RequestParam double maxPrice) {
        return propertyService.findPropertiesByPriceRange(minPrice, maxPrice);
    }

    @GetMapping("/byAgent/{agentId}")
    public List<PropertyDto> byAgent(@PathVariable Integer agentId) {
        return propertyService.findPropertiesByAgent(agentId);
    }
}