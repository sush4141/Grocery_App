package com.example.grocery.dto;

import lombok.Data;
import java.util.List;

@Data
public class CreateOrderRequest {
    private List<Item> items;
    private Long slotId;
    private String paymentMethod; // mock only

    @Data
    public static class Item { private Long productId; private Integer quantity; }
}
