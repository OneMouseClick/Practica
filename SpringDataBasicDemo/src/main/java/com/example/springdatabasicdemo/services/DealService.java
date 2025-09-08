package com.example.springdatabasicdemo.services;

import com.example.springdatabasicdemo.dtos.DealDto;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface DealService<ID> {

    DealDto register(DealDto deal);

    void remove(DealDto deal);

    void remove(ID id);

    Optional<DealDto> findDeal(ID id);

    List<DealDto> getAll();

    List<DealDto> findDealsByDate(LocalDate date);

    List<DealDto> findDealsByPriceRange(double minPrice, double maxPrice);

    List<DealDto> findDealsByAgent(ID agentId);

    List<DealDto> findDealsByBuyer(ID buyerId);
}
