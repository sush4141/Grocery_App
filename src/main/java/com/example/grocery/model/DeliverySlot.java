package com.example.grocery.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;

@Entity
@Getter
@Setter
public class DeliverySlot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "slot_date")
    private LocalDate date;

    private String startTime;
    private String endTime;
    private Integer capacity;
    private Integer booked = 0;
}
