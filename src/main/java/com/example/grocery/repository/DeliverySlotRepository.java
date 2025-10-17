package com.example.grocery.repository;

import com.example.grocery.model.DeliverySlot;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;

public interface DeliverySlotRepository extends JpaRepository<DeliverySlot, Long> {
    List<DeliverySlot> findByDateGreaterThanEqual(LocalDate date);
}
