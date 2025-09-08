package com.example.springdatabasicdemo.services.impl;

import com.example.springdatabasicdemo.dtos.PropertyDto;
import com.example.springdatabasicdemo.models.Agent;
import com.example.springdatabasicdemo.models.Property;
import com.example.springdatabasicdemo.repositories.AgentRepository;
import com.example.springdatabasicdemo.repositories.PropertyRepository;
import com.example.springdatabasicdemo.services.PropertyService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class PropertyServiceImpl implements PropertyService<Integer> {

    @Autowired
    private PropertyRepository propertyRepository;

    @Autowired
    private AgentRepository agentRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public PropertyDto register(PropertyDto propertyDto) {
        Property property = modelMapper.map(propertyDto, Property.class);

        if (propertyDto.getAgentIds() != null) {
            Set<Agent> agents = propertyDto.getAgentIds().stream()
                    .map(id -> agentRepository.findById(id).orElse(null))
                    .filter(a -> a != null)
                    .collect(Collectors.toSet());
            property.setAgents(agents);
        }

        Property saved = propertyRepository.save(property);
        return modelMapper.map(saved, PropertyDto.class);
    }

    @Override
    public void remove(PropertyDto propertyDto) {
        propertyRepository.deleteById(propertyDto.getId());
    }

    @Override
    public void remove(Integer id) {
        propertyRepository.deleteById(id);
    }

    @Override
    public Optional<PropertyDto> findProperty(Integer id) {
        return propertyRepository.findById(id).map(p -> modelMapper.map(p, PropertyDto.class));
    }

    @Override
    public List<PropertyDto> getAll() {
        return propertyRepository.findAll().stream()
                .map(p -> modelMapper.map(p, PropertyDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<PropertyDto> findPropertiesByType(String type) {
        return propertyRepository.findByType(type).stream()
                .map(p -> modelMapper.map(p, PropertyDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<PropertyDto> findPropertiesByPriceRange(double minPrice, double maxPrice) {
        return propertyRepository.findByPriceBetween(minPrice, maxPrice).stream()
                .map(p -> modelMapper.map(p, PropertyDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<PropertyDto> findPropertiesByAgent(Integer agentId) {
        return agentRepository.findById(agentId)
                .map(agent -> propertyRepository.findByAgents(agent).stream()
                        .map(p -> modelMapper.map(p, PropertyDto.class))
                        .collect(Collectors.toList()))
                .orElse(List.of());
    }
}
