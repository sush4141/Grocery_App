package com.example.grocery.service;

import com.example.grocery.dto.CreateOrderRequest;
import com.example.grocery.model.*;
import com.example.grocery.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {

    @Autowired
    OrderRepository orderRepo;

    @Autowired
    ProductRepository productRepo;

    @Autowired
    OrderItemRepository orderItemRepo;

    @Autowired
    DeliverySlotRepository slotRepo;

    public OrderService(OrderRepository orderRepo, ProductRepository productRepo,
                        OrderItemRepository orderItemRepo, DeliverySlotRepository slotRepo) {
        this.orderRepo = orderRepo;
        this.productRepo = productRepo;
        this.orderItemRepo = orderItemRepo;
        this.slotRepo = slotRepo;
    }

    @Transactional
    public Order create(User user, CreateOrderRequest req) {
        if (user == null) throw new RuntimeException("Login required");

        DeliverySlot slot = slotRepo.findById(req.getSlotId()).orElseThrow(() -> new RuntimeException("Invalid slot"));
        if (slot.getBooked() >= slot.getCapacity())
            throw new RuntimeException("Slot full");

        Order order = new Order();
        order.setUser(user);

        double total = 0.0;
        List<OrderItem> items = new ArrayList<>();
        for (CreateOrderRequest.Item it : req.getItems()) {
            Product p = productRepo.findById(it.getProductId()).orElseThrow(() -> new RuntimeException("Invalid product"));
            if (p.getQuantity() < it.getQuantity())
                throw new RuntimeException("Insufficient stock for " + p.getName());
            p.setQuantity(p.getQuantity() - it.getQuantity());
            productRepo.save(p);

            OrderItem oi = new OrderItem();
            oi.setOrder(order);
            oi.setProduct(p);
            oi.setQuantity(it.getQuantity());
            oi.setPrice(p.getPrice());
            items.add(oi);

            total += p.getPrice() * it.getQuantity();
        }
        order.setItems(items);
        order.setTotalAmount(total);
        order.setDeliverySlot(slot);
        order.setPaymentStatus(PaymentStatus.PAID); // mock success

        slot.setBooked(slot.getBooked() + 1);
        slotRepo.save(slot);

        Order saved = orderRepo.save(order);
        items.forEach(orderItemRepo::save);
        return saved;
    }

    public List<Order> forUser(User user) {
        return orderRepo.findByUser(user);
    }
}
