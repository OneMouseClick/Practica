package com.example.springdatabasicdemo.services.impl;

import com.example.springdatabasicdemo.dtos.BuyerDto;
import com.example.springdatabasicdemo.models.Buyer;
import com.example.springdatabasicdemo.repositories.BuyerRepository;
import com.example.springdatabasicdemo.services.BuyerService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class BuyerServiceImpl implements BuyerService<Integer> {

    @Autowired
    private BuyerRepository buyerRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public BuyerDto register(BuyerDto buyerDto) {
        Buyer buyer = modelMapper.map(buyerDto, Buyer.class);
        Buyer saved = buyerRepository.save(buyer);
        return modelMapper.map(saved, BuyerDto.class);
    }

    @Override
    public void remove(BuyerDto buyerDto) {
        buyerRepository.deleteById(buyerDto.getId());
    }

    @Override
    public void remove(Integer id) {
        buyerRepository.deleteById(id);
    }

    @Override
    public Optional<BuyerDto> findBuyer(Integer id) {
        return buyerRepository.findById(id).map(b -> modelMapper.map(b, BuyerDto.class));
    }

    @Override
    public List<BuyerDto> getAll() {
        return buyerRepository.findAll().stream()
                .map(b -> modelMapper.map(b, BuyerDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<BuyerDto> findByFullName(String fullName) {
        return buyerRepository.findByFullName(fullName).stream()
                .map(b -> modelMapper.map(b, BuyerDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<BuyerDto> findByPartialName(String partialName) {
        return buyerRepository.findByFullNameContainingIgnoreCase(partialName).stream()
                .map(b -> modelMapper.map(b, BuyerDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<BuyerDto> findWithDeals() {
        return buyerRepository.findBuyersWithDeals().stream()
                .map(b -> modelMapper.map(b, BuyerDto.class))
                .collect(Collectors.toList());
    }
}
