package com.example.springdatabasicdemo.repositories;

import com.example.springdatabasicdemo.models.Buyer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BuyerRepository extends JpaRepository<Buyer, Integer> {

    // Найти покупателя по полному имени (точное совпадение)
    List<Buyer> findByFullName(String fullName);

    // Найти покупателей по части имени, регистр игнорируется
    List<Buyer> findByFullNameContainingIgnoreCase(String partialName);

    // Найти покупателей, у которых есть хотя бы одна сделка
    @Query("SELECT b FROM Buyer b WHERE SIZE(b.deals) > 0")
    List<Buyer> findBuyersWithDeals();
}
