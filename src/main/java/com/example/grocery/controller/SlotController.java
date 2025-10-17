package com.example.grocery.controller;

import com.example.grocery.model.DeliverySlot;
import com.example.grocery.service.SlotService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/slots")
public class SlotController {

    private final SlotService service;

    public SlotController(SlotService service) {
        this.service = service;
    }

    @GetMapping
    public List<DeliverySlot> upcoming() {
        return service.upcoming();
    }
}
