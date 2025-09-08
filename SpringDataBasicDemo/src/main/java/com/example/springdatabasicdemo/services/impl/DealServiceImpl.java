package com.example.springdatabasicdemo.services.impl;

import com.example.springdatabasicdemo.dtos.DealDto;
import com.example.springdatabasicdemo.models.Agent;
import com.example.springdatabasicdemo.models.Buyer;
import com.example.springdatabasicdemo.models.Deal;
import com.example.springdatabasicdemo.models.Property;
import com.example.springdatabasicdemo.repositories.AgentRepository;
import com.example.springdatabasicdemo.repositories.BuyerRepository;
import com.example.springdatabasicdemo.repositories.DealRepository;
import com.example.springdatabasicdemo.repositories.PropertyRepository;
import com.example.springdatabasicdemo.services.DealService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class DealServiceImpl implements DealService<Integer> {

    @Autowired
    private DealRepository dealRepository;

    @Autowired
    private PropertyRepository propertyRepository;

    @Autowired
    private BuyerRepository buyerRepository;

    @Autowired
    private AgentRepository agentRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public DealDto register(DealDto dealDto) {
        Deal deal = modelMapper.map(dealDto, Deal.class);

        if (dealDto.getPropertyId() != 0) {
            Property property = propertyRepository.findById(dealDto.getPropertyId()).orElseThrow();
            deal.setProperty(property);
        }

        if (dealDto.getBuyerId() != 0) {
            Buyer buyer = buyerRepository.findById(dealDto.getBuyerId()).orElseThrow();
            deal.setBuyer(buyer);
        }

        if (dealDto.getAgentId() != 0) {
            Agent agent = agentRepository.findById(dealDto.getAgentId()).orElseThrow();
            deal.setAgent(agent);
        }

        Deal saved = dealRepository.save(deal);
        return modelMapper.map(saved, DealDto.class);
    }


    @Override
    public void remove(DealDto dealDto) {
        dealRepository.deleteById(dealDto.getId());
    }

    @Override
    public void remove(Integer id) {
        dealRepository.deleteById(id);
    }

    @Override
    public Optional<DealDto> findDeal(Integer id) {
        return dealRepository.findById(id).map(d -> modelMapper.map(d, DealDto.class));
    }

    @Override
    public List<DealDto> getAll() {
        return dealRepository.findAll().stream()
                .map(d -> modelMapper.map(d, DealDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<DealDto> findDealsByDate(LocalDate date) {
        return dealRepository.findByDealDate(date).stream()
                .map(d -> modelMapper.map(d, DealDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<DealDto> findDealsByPriceRange(double minPrice, double maxPrice) {
        return dealRepository.findByFinalPriceBetween(minPrice, maxPrice).stream()
                .map(d -> modelMapper.map(d, DealDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<DealDto> findDealsByAgent(Integer agentId) {
        Agent agent = agentRepository.findById(agentId).orElseThrow();
        return dealRepository.findByAgent(agent).stream()
                .map(d -> modelMapper.map(d, DealDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<DealDto> findDealsByBuyer(Integer buyerId) {
        Buyer buyer = buyerRepository.findById(buyerId).orElseThrow();
        return dealRepository.findByBuyer(buyer).stream()
                .map(d -> modelMapper.map(d, DealDto.class))
                .collect(Collectors.toList());
    }
}
