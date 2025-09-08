package com.example.springdatabasicdemo.repositories;

import com.example.springdatabasicdemo.models.Agent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AgentRepository extends JpaRepository<Agent, Integer> {

    // Поиск по имени (точное совпадение)
    List<Agent> findByName(String name);

    // Поиск по части имени (регистр не учитывается)
    List<Agent> findByNameContainingIgnoreCase(String partialName);

    // Найти агентов, у которых есть хотя бы одно свойство
    @Query("SELECT a FROM Agent a WHERE SIZE(a.properties) > 0")
    List<Agent> findAgentsWithProperties();

    // Найти агентов, у которых есть хотя бы одна сделка
    @Query("SELECT a FROM Agent a WHERE SIZE(a.deals) > 0")
    List<Agent> findAgentsWithDeals();
}
