package com.example.springdatabasicdemo.services.impl;

import com.example.springdatabasicdemo.dtos.AgentDto;
import com.example.springdatabasicdemo.models.Agent;
import com.example.springdatabasicdemo.models.Property;
import com.example.springdatabasicdemo.repositories.AgentRepository;
import com.example.springdatabasicdemo.repositories.PropertyRepository;
import com.example.springdatabasicdemo.services.AgentService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class AgentServiceImpl implements AgentService<Integer> {

    @Autowired
    private AgentRepository agentRepository;

    @Autowired
    private PropertyRepository propertyRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public AgentDto register(AgentDto agentDto) {
        Agent agent = modelMapper.map(agentDto, Agent.class);

        if (agentDto.getPropertyIds() != null) {
            Set<Property> properties = agentDto.getPropertyIds().stream()
                    .map(id -> propertyRepository.findById(id).orElse(null))
                    .filter(p -> p != null)
                    .collect(Collectors.toSet());
            agent.setProperties(properties);
        }

        Agent saved = agentRepository.save(agent);
        return modelMapper.map(saved, AgentDto.class);
    }

    @Override
    public void remove(AgentDto agentDto) {
        agentRepository.deleteById(agentDto.getId());
    }

    @Override
    public void remove(Integer id) {
        agentRepository.deleteById(id);
    }

    @Override
    public Optional<AgentDto> findAgent(Integer id) {
        return agentRepository.findById(id).map(a -> modelMapper.map(a, AgentDto.class));
    }

    @Override
    public List<AgentDto> getAll() {
        return agentRepository.findAll().stream()
                .map(a -> modelMapper.map(a, AgentDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<AgentDto> findByName(String name) {
        return agentRepository.findByName(name).stream()
                .map(a -> modelMapper.map(a, AgentDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<AgentDto> findByPartialName(String partialName) {
        return agentRepository.findByNameContainingIgnoreCase(partialName).stream()
                .map(a -> modelMapper.map(a, AgentDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<AgentDto> findWithProperties() {
        return agentRepository.findAgentsWithProperties().stream()
                .map(a -> modelMapper.map(a, AgentDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<AgentDto> findWithDeals() {
        return agentRepository.findAgentsWithDeals().stream()
                .map(a -> modelMapper.map(a, AgentDto.class))
                .collect(Collectors.toList());
    }
}
