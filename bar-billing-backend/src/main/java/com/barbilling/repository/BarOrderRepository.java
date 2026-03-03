package com.barbilling.repository;

import com.barbilling.model.BarOrder;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface BarOrderRepository extends MongoRepository<BarOrder, String> {
    List<BarOrder> findByCreatedAtBetween(LocalDateTime start, LocalDateTime end);
}
