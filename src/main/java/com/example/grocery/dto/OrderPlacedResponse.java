package com.example.grocery.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class OrderPlacedResponse {
    private Long id;
    private Double totalAmount;
}
