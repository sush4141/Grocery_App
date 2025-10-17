package com.example.grocery.service;

import com.example.grocery.model.DeliverySlot;
import com.example.grocery.repository.DeliverySlotRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class SlotService {

    private final DeliverySlotRepository repo;

    public SlotService(DeliverySlotRepository repo) {
        this.repo = repo;
    }

    public List<DeliverySlot> upcoming() { return repo.findByDateGreaterThanEqual(LocalDate.now()); }
    public DeliverySlot get(Long id) { return repo.findById(id).orElseThrow(); }
    public DeliverySlot save(DeliverySlot s) { return repo.save(s); }
}
