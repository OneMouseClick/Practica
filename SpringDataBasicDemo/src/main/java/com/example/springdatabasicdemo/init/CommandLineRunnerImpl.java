package com.example.springdatabasicdemo.init;

import com.example.springdatabasicdemo.dtos.AgentDto;
import com.example.springdatabasicdemo.dtos.BuyerDto;
import com.example.springdatabasicdemo.dtos.DealDto;
import com.example.springdatabasicdemo.dtos.PropertyDto;
import com.example.springdatabasicdemo.services.AgentService;
import com.example.springdatabasicdemo.services.BuyerService;
import com.example.springdatabasicdemo.services.DealService;
import com.example.springdatabasicdemo.services.PropertyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.Set;

@Component
public class CommandLineRunnerImpl implements CommandLineRunner {

    @Autowired
    private BuyerService buyerService;

    @Autowired
    private AgentService agentService;

    @Autowired
    private PropertyService propertyService;

    @Autowired
    private DealService dealService;

    @Override
    public void run(String... args) throws Exception {
        seedData();
    }

    private void seedData() {
        // Создание покупателей
        BuyerDto buyer1 = buyerService.register(new BuyerDto(0, "Petr Ivanov"));
        BuyerDto buyer2 = buyerService.register(new BuyerDto(0, "Ivan Petrov"));

        // Создание агентов
        AgentDto agent1 = agentService.register(new AgentDto(0, "Alexey Smirnov", null));
        AgentDto agent2 = agentService.register(new AgentDto(0, "Maria Sokolova", null));

        // Создание объектов недвижимости
        PropertyDto prop1 = propertyService.register(new PropertyDto(0, "Apartment", "Moscow", 150000.0, Set.of(agent1.getId())));
        PropertyDto prop2 = propertyService.register(new PropertyDto(0, "House", "St.Petersburg", 250000.0, Set.of(agent2.getId())));

        // Создание сделок
        DealDto deal1 = dealService.register(new DealDto(0, LocalDate.now(), 155000.0, prop1.getId(), buyer1.getId(), agent1.getId()));
        DealDto deal2 = dealService.register(new DealDto(0, LocalDate.now(), 260000.0, prop2.getId(), buyer2.getId(), agent2.getId()));

        // Вывод для проверки
        System.out.println("All buyers:");
        buyerService.getAll().forEach(System.out::println);

        System.out.println("All agents:");
        agentService.getAll().forEach(System.out::println);

        System.out.println("All properties:");
        propertyService.getAll().forEach(System.out::println);

        System.out.println("All deals:");
        dealService.getAll().forEach(System.out::println);
    }
}
