package com.example.grocery.controller;

import com.example.grocery.dto.CreateOrderRequest;
import com.example.grocery.dto.OrderPlacedResponse;
import com.example.grocery.model.Order;
import com.example.grocery.model.User;
import com.example.grocery.repository.UserRepository;
import com.example.grocery.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    OrderService service;
    @Autowired
    UserRepository userRepository;

    @PostMapping
    public OrderPlacedResponse create(@AuthenticationPrincipal UserDetails principal,
                                      @RequestBody CreateOrderRequest req) {
        if (principal == null) throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Login required");
        User u = userRepository.findByEmail(principal.getUsername()).orElseThrow();
        Order saved = service.create(u, req);
        return new OrderPlacedResponse(saved.getId(), saved.getTotalAmount());
    }

    @GetMapping("/my")
    public List<Order> my(@AuthenticationPrincipal UserDetails principal) {
        if (principal == null) throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Login required");
        User u = userRepository.findByEmail(principal.getUsername()).orElseThrow();
        return service.forUser(u);
    }
}
