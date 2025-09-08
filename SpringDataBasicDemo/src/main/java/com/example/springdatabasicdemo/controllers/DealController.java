package com.example.springdatabasicdemo.controllers;

import com.example.springdatabasicdemo.dtos.DealDto;
import com.example.springdatabasicdemo.services.DealService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

@RestController
@RequestMapping("/deals")
public class DealController {

    @Autowired
    private DealService dealService;

    @GetMapping
    public List<DealDto> all() {
        return dealService.getAll();
    }

    @PostMapping
    public DealDto newDeal(@RequestBody DealDto newDeal) {
        return dealService.register(newDeal);
    }

    @GetMapping("/{id}")
    public DealDto one(@PathVariable Integer id) throws Throwable {
        return (DealDto) dealService.findDeal(id)
                .orElseThrow(() -> new DealNotFoundException(id));
    }

    @DeleteMapping("/{id}")
    public void deleteDeal(@PathVariable Integer id) {
        dealService.remove(id);
    }

    @GetMapping("/byDate")
    public List<DealDto> byDate(@RequestParam("date") String date) {
        LocalDate localDate = LocalDate.parse(date, DateTimeFormatter.ISO_DATE); // yyyy-MM-dd
        return dealService.findDealsByDate(localDate);
    }

    @GetMapping("/byPriceRange")
    public List<DealDto> byPriceRange(@RequestParam("min") double min,
                                      @RequestParam("max") double max) {
        return dealService.findDealsByPriceRange(min, max);
    }
}

