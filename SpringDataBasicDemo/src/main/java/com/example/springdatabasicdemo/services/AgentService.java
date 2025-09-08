package com.example.springdatabasicdemo.services;

import com.example.springdatabasicdemo.dtos.AgentDto;

import java.util.List;
import java.util.Optional;

public interface AgentService<ID> {

    AgentDto register(AgentDto agent);

    void remove(AgentDto agent);

    void remove(ID id);

    Optional<AgentDto> findAgent(ID id);

    List<AgentDto> getAll();

    List<AgentDto> findByName(String name);

    List<AgentDto> findByPartialName(String partialName);

    List<AgentDto> findWithProperties();

    List<AgentDto> findWithDeals();
}
