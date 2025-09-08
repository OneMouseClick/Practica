package com.example.springdatabasicdemo.services;

import com.example.springdatabasicdemo.dtos.BuyerDto;

import java.util.List;
import java.util.Optional;

public interface BuyerService<ID> {

    BuyerDto register(BuyerDto buyer);

    void remove(BuyerDto buyer);

    void remove(ID id);

    Optional<BuyerDto> findBuyer(ID id);

    List<BuyerDto> getAll();

    List<BuyerDto> findByFullName(String fullName);

    List<BuyerDto> findByPartialName(String partialName);

    List<BuyerDto> findWithDeals();
}
