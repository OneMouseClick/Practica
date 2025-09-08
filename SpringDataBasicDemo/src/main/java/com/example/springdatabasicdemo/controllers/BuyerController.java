package com.example.springdatabasicdemo.controllers;

import com.example.springdatabasicdemo.dtos.BuyerDto;
import com.example.springdatabasicdemo.services.BuyerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/buyers")
public class BuyerController {

    @Autowired
    private BuyerService buyerService;

    @GetMapping
    public List<BuyerDto> all() {
        return buyerService.getAll();
    }

    @PostMapping
    public BuyerDto newBuyer(@RequestBody BuyerDto newBuyer) {
        return buyerService.register(newBuyer);
    }

    @GetMapping("/{id}")
    public BuyerDto one(@PathVariable Integer id) throws Throwable {
        return (BuyerDto) buyerService.findBuyer(id)
                .orElseThrow(() -> new BuyerNotFoundException(id));
    }

    @DeleteMapping("/{id}")
    public void deleteBuyer(@PathVariable Integer id) {
        buyerService.remove(id);
    }

    @GetMapping("/byFullName")
    public List<BuyerDto> byFullName(@RequestParam String fullName) {
        return buyerService.findByFullName(fullName);
    }

    @GetMapping("/byPartialName")
    public List<BuyerDto> byPartialName(@RequestParam String partialName) {
        return buyerService.findByPartialName(partialName);
    }

    @GetMapping("/withDeals")
    public List<BuyerDto> withDeals() {
        return buyerService.findWithDeals();
    }
}
