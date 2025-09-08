package com.example.springdatabasicdemo.repositories;

import com.example.springdatabasicdemo.models.Agent;
import com.example.springdatabasicdemo.models.Buyer;
import com.example.springdatabasicdemo.models.Deal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface DealRepository extends JpaRepository<Deal, Integer> {

    // Найти сделки по конкретной дате
    List<Deal> findByDealDate(LocalDate dealDate);

    // Найти сделки по диапазону цен
    List<Deal> findByFinalPriceBetween(double minPrice, double maxPrice);

    // Найти все сделки конкретного агента
    List<Deal> findByAgent(Agent agent);

    // Найти все сделки конкретного покупателя
    List<Deal> findByBuyer(Buyer buyer);
}
