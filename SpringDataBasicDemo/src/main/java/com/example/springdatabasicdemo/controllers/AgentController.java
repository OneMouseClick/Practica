package com.example.springdatabasicdemo.controllers;

import com.example.springdatabasicdemo.dtos.AgentDto;
import com.example.springdatabasicdemo.services.AgentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/agents")
public class AgentController {

    @Autowired
    private AgentService agentService;

    @GetMapping
    public List<AgentDto> all() {
        return agentService.getAll();
    }

    @PostMapping
    public AgentDto newAgent(@RequestBody AgentDto newAgent) {
        return agentService.register(newAgent);
    }

    @GetMapping("/{id}")
    public AgentDto one(@PathVariable Integer id) throws Throwable {
        return (AgentDto) agentService.findAgent(id)
                .orElseThrow(() -> new AgentNotFoundException(id));
    }

    @DeleteMapping("/{id}")
    public void deleteAgent(@PathVariable Integer id) {
        agentService.remove(id);
    }

    @GetMapping("/byName")
    public List<AgentDto> byName(@RequestParam String name) {
        return agentService.findByName(name);
    }

    @GetMapping("/byPartialName")
    public List<AgentDto> byPartialName(@RequestParam String partialName) {
        return agentService.findByPartialName(partialName);
    }

    @GetMapping("/withProperties")
    public List<AgentDto> withProperties() {
        return agentService.findWithProperties();
    }

    @GetMapping("/withDeals")
    public List<AgentDto> withDeals() {
        return agentService.findWithDeals();
    }
}


